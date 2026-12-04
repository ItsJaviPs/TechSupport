package com.cesur.techsupport.util

import android.content.res.ColorStateList
import android.widget.TextView
import androidx.core.content.ContextCompat
import com.cesur.techsupport.R

fun TextView.mostrarEstado(resuelta: Boolean) {
    if (resuelta) {
        setText(R.string.estado_resuelta)
        backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.estado_resuelta))
    } else {
        setText(R.string.estado_pendiente)
        backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(context, R.color.estado_pendiente))
    }
}
