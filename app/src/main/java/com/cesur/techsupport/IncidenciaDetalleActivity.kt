package com.cesur.techsupport

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.cesur.techsupport.databinding.ActivityIncidenciaDetalleBinding
import com.cesur.techsupport.model.Incidencia
import com.cesur.techsupport.util.mostrarEstado

class IncidenciaDetalleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_INCIDENCIA = "incidencia"
    }

    private lateinit var binding: ActivityIncidenciaDetalleBinding
    private lateinit var incidencia: Incidencia

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityIncidenciaDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        incidencia = IntentCompat.getSerializableExtra(intent, EXTRA_INCIDENCIA, Incidencia::class.java)
            ?: run {
                finish()
                return
            }

        binding.toolbar.setNavigationOnClickListener { finish() }
        mostrarIncidencia()

        binding.btnCambiarEstado.setOnClickListener {
            incidencia = incidencia.copy(resuelta = !incidencia.resuelta)
            mostrarIncidencia()
            setResult(RESULT_OK, Intent().putExtra(EXTRA_INCIDENCIA, incidencia))
        }
    }

    private fun mostrarIncidencia() {
        binding.txtTitulo.text = incidencia.titulo
        binding.txtEquipoAula.text = getString(R.string.detalle_equipo_aula, incidencia.equipoAula)
        binding.txtFecha.text = getString(R.string.detalle_fecha, incidencia.fecha)
        binding.txtHora.text = getString(R.string.detalle_hora, incidencia.hora)
        binding.txtEstado.mostrarEstado(incidencia.resuelta)
        binding.imgIncidencia.setImageResource(incidencia.imagen)
        binding.txtDescripcion.text = incidencia.descripcion
        binding.btnCambiarEstado.setText(
            if (incidencia.resuelta) R.string.boton_marcar_pendiente else R.string.boton_marcar_resuelta
        )
    }
}
