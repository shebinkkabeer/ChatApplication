package com.example.chatapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity(tableName = "qa_table")
data class QaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val question: String,
    val answer: String,
    val helpfulCount: Int = 0,
    val notHelpfulCount: Int = 0
)