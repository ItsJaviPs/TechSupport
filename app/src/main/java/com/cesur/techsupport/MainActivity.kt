package com.cesur.techsupport

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.cesur.techsupport.adapter.IncidenciaAdapter
import com.cesur.techsupport.databinding.ActivityMainBinding
import com.cesur.techsupport.model.Incidencia
import com.cesur.techsupport.model.TipoIncidencia
import com.cesur.techsupport.util.Formatos
import java.time.LocalDateTime

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: IncidenciaAdapter
    private val incidencias = mutableListOf<Incidencia>()

    private val nuevaLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val nueva = result.data?.let {
                IntentCompat.getSerializableExtra(it, NuevaIncidenciaActivity.EXTRA_INCIDENCIA, Incidencia::class.java)
            }
            if (nueva != null) {
                incidencias.add(0, nueva)
                adapter.submitList(incidencias.toList()) {
                    binding.recyclerIncidencias.scrollToPosition(0)
                }
                Toast.makeText(this, R.string.toast_incidencia_guardada, Toast.LENGTH_SHORT).show()
            }
        }
    }

    private val detalleLauncher = registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
        if (result.resultCode == RESULT_OK) {
            val actualizada = result.data?.let {
                IntentCompat.getSerializableExtra(it, IncidenciaDetalleActivity.EXTRA_INCIDENCIA, Incidencia::class.java)
            }
            if (actualizada != null) {
                val posicion = incidencias.indexOfFirst { it.id == actualizada.id }
                if (posicion != -1) {
                    incidencias[posicion] = actualizada
                    adapter.submitList(incidencias.toList())
                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        cargarDatosEjemplo()
        configurarToolbar()
        configurarLista()
        configurarRefresco()
    }

    private fun configurarToolbar() {
        binding.toolbar.inflateMenu(R.menu.menu_main)
        binding.toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_nueva_incidencia -> {
                    abrirNuevaIncidencia()
                    true
                }
                else -> false
            }
        }
    }

    private fun configurarLista() {
        adapter = IncidenciaAdapter { incidencia -> abrirDetalle(incidencia) }
        binding.recyclerIncidencias.layoutManager = LinearLayoutManager(this)
        binding.recyclerIncidencias.adapter = adapter
        adapter.submitList(incidencias.toList())
    }

    private fun configurarRefresco() {
        binding.swipeRefresh.setOnRefreshListener {
            incidencias.sortWith(
                compareBy<Incidencia> { it.resuelta }
                    .thenByDescending { LocalDateTime.parse("${it.fecha} ${it.hora}", Formatos.FECHA_HORA) }
            )
            adapter.submitList(incidencias.toList())
            binding.swipeRefresh.isRefreshing = false
        }
    }

    private fun abrirNuevaIncidencia() {
        val siguienteId = (incidencias.maxOfOrNull { it.id } ?: 0L) + 1L
        val intent = Intent(this, NuevaIncidenciaActivity::class.java)
        intent.putExtra(NuevaIncidenciaActivity.EXTRA_ID, siguienteId)
        nuevaLauncher.launch(intent)
    }

    private fun abrirDetalle(incidencia: Incidencia) {
        val intent = Intent(this, IncidenciaDetalleActivity::class.java)
        intent.putExtra(IncidenciaDetalleActivity.EXTRA_INCIDENCIA, incidencia)
        detalleLauncher.launch(intent)
    }

    private fun cargarDatosEjemplo() {
        incidencias.addAll(
            listOf(
                Incidencia(
                    id = 1L,
                    titulo = "Proyector sin imagen",
                    equipoAula = "Aula 12",
                    descripcion = "El proyector no muestra señal desde el portátil del docente.",
                    fecha = "27/11/2026",
                    hora = "10:35",
                    resuelta = false,
                    tipo = TipoIncidencia.PROYECTOR
                ),
                Incidencia(
                    id = 2L,
                    titulo = "Wi-Fi intermitente",
                    equipoAula = "Laboratorio A",
                    descripcion = "La conexión inalámbrica se cae cada pocos minutos.",
                    fecha = "26/11/2026",
                    hora = "12:10",
                    resuelta = true,
                    tipo = TipoIncidencia.CONEXION
                ),
                Incidencia(
                    id = 3L,
                    titulo = "Impresora atascada",
                    equipoAula = "Sala de profesores",
                    descripcion = "La impresora muestra error de papel atascado.",
                    fecha = "25/11/2026",
                    hora = "09:15",
                    resuelta = false,
                    tipo = TipoIncidencia.IMPRESORA
                ),
                Incidencia(
                    id = 4L,
                    titulo = "Pizarra digital no responde",
                    equipoAula = "Aula 5",
                    descripcion = "El tacto no responde en la zona inferior de la pizarra.",
                    fecha = "24/11/2026",
                    hora = "16:40",
                    resuelta = true,
                    tipo = TipoIncidencia.PANTALLA_DIGITAL
                ),
                Incidencia(
                    id = 5L,
                    titulo = "Windows no inicia",
                    equipoAula = "Aula 3",
                    descripcion = "El equipo se queda en la pantalla de arranque de Windows.",
                    fecha = "23/11/2026",
                    hora = "11:20",
                    resuelta = false,
                    tipo = TipoIncidencia.SOFTWARE
                ),
                Incidencia(
                    id = 6L,
                    titulo = "Ratón sin respuesta",
                    equipoAula = "Aula 8",
                    descripcion = "El ratón inalámbrico no mueve el cursor.",
                    fecha = "22/11/2026",
                    hora = "09:05",
                    resuelta = false,
                    tipo = TipoIncidencia.PERIFERICO
                ),
                Incidencia(
                    id = 7L,
                    titulo = "Monitor sin imagen",
                    equipoAula = "Laboratorio B",
                    descripcion = "El monitor permanece en negro aunque el equipo está encendido.",
                    fecha = "21/11/2026",
                    hora = "13:45",
                    resuelta = true,
                    tipo = TipoIncidencia.MONITOR
                )
            )
        )
    }
}
