package com.cesur.techsupport

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cesur.techsupport.databinding.ActivityNuevaIncidenciaBinding
import com.cesur.techsupport.model.Incidencia
import com.cesur.techsupport.model.TipoIncidencia
import com.cesur.techsupport.util.Formatos
import java.time.LocalDate
import java.time.LocalTime

class NuevaIncidenciaActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_ID = "id"
        const val EXTRA_INCIDENCIA = "incidencia"
    }

    private lateinit var binding: ActivityNuevaIncidenciaBinding
    private var fecha: LocalDate = LocalDate.now()
    private var hora: LocalTime = LocalTime.now().withSecond(0).withNano(0)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityNuevaIncidenciaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.toolbar.setNavigationOnClickListener { finish() }

        val etiquetas = TipoIncidencia.entries.map { getString(it.etiqueta) }
        binding.spinnerTipo.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, etiquetas)

        actualizarBotones()
        binding.btnFecha.setOnClickListener { elegirFecha() }
        binding.btnHora.setOnClickListener { elegirHora() }
        binding.btnGuardar.setOnClickListener { guardar() }
    }

    private fun actualizarBotones() {
        binding.btnFecha.text = getString(R.string.boton_fecha, fecha.format(Formatos.FECHA))
        binding.btnHora.text = getString(R.string.boton_hora, hora.format(Formatos.HORA))
    }

    private fun elegirFecha() {
        DatePickerDialog(
            this,
            { _, anio, mes, dia ->
                fecha = LocalDate.of(anio, mes + 1, dia)
                actualizarBotones()
            },
            fecha.year,
            fecha.monthValue - 1,
            fecha.dayOfMonth
        ).show()
    }

    private fun elegirHora() {
        TimePickerDialog(
            this,
            { _, horas, minutos ->
                hora = LocalTime.of(horas, minutos)
                actualizarBotones()
            },
            hora.hour,
            hora.minute,
            true
        ).show()
    }

    private fun guardar() {
        val titulo = binding.edtTitulo.text.toString().trim()
        val equipoAula = binding.edtEquipoAula.text.toString().trim()
        val descripcion = binding.edtDescripcion.text.toString().trim()
        val posicion = binding.spinnerTipo.selectedItemPosition

        binding.tilTitulo.error = if (titulo.isEmpty()) getString(R.string.error_titulo) else null
        binding.tilEquipoAula.error = if (equipoAula.isEmpty()) getString(R.string.error_equipo_aula) else null
        binding.tilDescripcion.error = if (descripcion.isEmpty()) getString(R.string.error_descripcion) else null

        val tipo = TipoIncidencia.entries.getOrNull(posicion)
        if (tipo == null) {
            Toast.makeText(this, R.string.error_imagen, Toast.LENGTH_SHORT).show()
        }

        if (titulo.isEmpty() || equipoAula.isEmpty() || descripcion.isEmpty() || tipo == null) {
            return
        }

        val incidencia = Incidencia(
            id = intent.getLongExtra(EXTRA_ID, 0L),
            titulo = titulo,
            equipoAula = equipoAula,
            descripcion = descripcion,
            fecha = fecha.format(Formatos.FECHA),
            hora = hora.format(Formatos.HORA),
            resuelta = false,
            tipo = tipo
        )
        setResult(RESULT_OK, Intent().putExtra(EXTRA_INCIDENCIA, incidencia))
        finish()
    }
}
