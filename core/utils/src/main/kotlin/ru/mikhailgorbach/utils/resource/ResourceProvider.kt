package ru.mikhailgorbach.utils.resource

import android.content.Context

class ResourceProvider(private val context: Context) {

    fun getString(id: Int): String = context.getString(id)
    fun getStringArray(id: Int): Array<String> = context.resources.getStringArray(id)
}