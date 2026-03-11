package com.smartfix.auto.guide.data.asset

import android.content.Context
import com.smartfix.auto.guide.domain.model.RepairProcedure
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProcedureJsonParser @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

    fun parseFromAssets(fileName: String): RepairProcedure {
        val jsonString = context.assets.open("procedures/$fileName").bufferedReader().use {
            it.readText()
        }
        return parseFromString(jsonString)
    }

    fun parseFromString(jsonString: String): RepairProcedure {
        return json.decodeFromString<RepairProcedure>(jsonString)
    }

    fun listProcedureFiles(): List<String> {
        return context.assets.list("procedures")
            ?.filter { it.endsWith(".json") }
            ?: emptyList()
    }
}
