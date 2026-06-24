package com.example.chatapplication.data.seeder

import android.content.Context
import com.example.chatapplication.data.local.dao.QaDao
import com.example.chatapplication.data.local.entity.QaEntity
import com.example.chatapplication.data.model.QaDto
import com.google.gson.Gson
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import com.google.gson.reflect.TypeToken


class QaSeeder @Inject constructor(
    @ApplicationContext private val context: Context,
    private val dao: QaDao
) {

    suspend fun seedIfNeeded() {
        if (dao.getAll().isNotEmpty()) return

        val json = context.assets.open("qa_data.json")
            .bufferedReader()
            .use { it.readText() }

        val type = object : TypeToken<List<QaDto>>() {}.type
        val data: List<QaDto> = Gson().fromJson(json, type)

        val entities = data.map {
            QaEntity(
                question = it.question,
                answer = it.answer
            )
        }

        dao.insertAll(entities)
    }
}