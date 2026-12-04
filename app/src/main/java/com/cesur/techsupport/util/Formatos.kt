package com.cesur.techsupport.util

import java.time.format.DateTimeFormatter

object Formatos {
    val FECHA: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    val HORA: DateTimeFormatter = DateTimeFormatter.ofPattern("HH:mm")
    val FECHA_HORA: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")
}
