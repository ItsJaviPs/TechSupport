package com.cesur.techsupport.model

import java.io.Serializable

data class Incidencia(
    val id: Long,
    val titulo: String,
    val equipoAula: String,
    val descripcion: String,
    val fecha: String,
    val hora: String,
    val resuelta: Boolean,
    val tipo: TipoIncidencia
) : Serializable {
    val imagen: Int
        get() = tipo.imagen
}
