package com.cesur.techsupport.model

import com.cesur.techsupport.R

enum class TipoIncidencia(val etiqueta: Int, val imagen: Int) {
    SOFTWARE(R.string.tipo_software, R.drawable.foto_software),
    CONEXION(R.string.tipo_conexion, R.drawable.foto_conexion),
    PERIFERICO(R.string.tipo_periferico, R.drawable.foto_periferico),
    IMPRESORA(R.string.tipo_impresora, R.drawable.foto_impresora),
    PANTALLA_DIGITAL(R.string.tipo_pantalla_digital, R.drawable.foto_pantalla_digital),
    MONITOR(R.string.tipo_monitor, R.drawable.foto_monitor),
    PROYECTOR(R.string.tipo_proyector, R.drawable.foto_proyector)
}
