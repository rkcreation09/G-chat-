package com.example.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Fts4
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "knowledge_entries",
    indices = [
        Index(value = ["normalized_question"], unique = true),
        Index(value = ["category"]),
        Index(value = ["is_user_added"]),
    ],
)
data class KnowledgeEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,
    @ColumnInfo(name = "question")
    val question: String,
    @ColumnInfo(name = "normalized_question")
    val normalizedQuestion: String,
    @ColumnInfo(name = "answer")
    val answer: String,
    @ColumnInfo(name = "category")
    val category: String = "General",
    @ColumnInfo(name = "keywords")
    val keywords: String = "",
    @ColumnInfo(name = "is_user_added")
    val isUserAdded: Boolean = false,
    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis(),
)

/**
 * Full-Text Search virtual table synchronized automatically by Room.
 * Enables sub-millisecond offline lookup even across 100,000+ facts.
 */
@Fts4(contentEntity = KnowledgeEntity::class)
@Entity(tableName = "knowledge_fts")
data class KnowledgeFtsEntity(
    @ColumnInfo(name = "question")
    val question: String,
    @ColumnInfo(name = "answer")
    val answer: String,
    @ColumnInfo(name = "category")
    val category: String,
    @ColumnInfo(name = "keywords")
    val keywords: String,
)
