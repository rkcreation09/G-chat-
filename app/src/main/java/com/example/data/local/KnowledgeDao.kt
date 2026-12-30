package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface KnowledgeDao {
    @Query("SELECT COUNT(*) FROM knowledge_entries")
    fun observeTotalCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM knowledge_entries")
    suspend fun getTotalCount(): Int

    @Query("SELECT COUNT(*) FROM knowledge_entries WHERE is_user_added = 1")
    fun observeUserCount(): Flow<Int>

    @Query("SELECT DISTINCT category FROM knowledge_entries ORDER BY category ASC")
    fun observeCategories(): Flow<List<String>>

    @Query("SELECT * FROM knowledge_entries ORDER BY is_user_added DESC, updated_at DESC LIMIT :limit")
    fun observeRecent(limit: Int = 250): Flow<List<KnowledgeEntity>>

    @Query(
        "SELECT * FROM knowledge_entries " +
            "WHERE category = :category " +
            "ORDER BY is_user_added DESC, updated_at DESC LIMIT :limit",
    )
    fun observeByCategory(category: String, limit: Int = 250): Flow<List<KnowledgeEntity>>

    @Query(
        "SELECT * FROM knowledge_entries " +
            "WHERE is_user_added = 1 " +
            "ORDER BY updated_at DESC LIMIT :limit",
    )
    fun observeUserAdded(limit: Int = 250): Flow<List<KnowledgeEntity>>

    @Query(
        "SELECT k.* FROM knowledge_entries k " +
            "JOIN knowledge_fts f ON k.id = f.rowid " +
            "WHERE knowledge_fts MATCH :ftsQuery " +
            "LIMIT :limit",
    )
    suspend fun searchFts(ftsQuery: String, limit: Int = 40): List<KnowledgeEntity>

    @Query(
        "SELECT k.* FROM knowledge_entries k " +
            "JOIN knowledge_fts f ON k.id = f.rowid " +
            "WHERE knowledge_fts MATCH :ftsQuery " +
            "LIMIT :limit",
    )
    fun observeSearchFts(ftsQuery: String, limit: Int = 120): Flow<List<KnowledgeEntity>>

    @Query(
        "SELECT * FROM knowledge_entries " +
            "WHERE normalized_question LIKE '%' || :query || '%' " +
            "OR answer LIKE '%' || :query || '%' " +
            "OR keywords LIKE '%' || :query || '%' " +
            "LIMIT :limit",
    )
    suspend fun searchLike(query: String, limit: Int = 30): List<KnowledgeEntity>

    @Query(
        "SELECT * FROM knowledge_entries " +
            "WHERE normalized_question LIKE '%' || :query || '%' " +
            "OR answer LIKE '%' || :query || '%' " +
            "OR keywords LIKE '%' || :query || '%' " +
            "LIMIT :limit",
    )
    fun observeSearchLike(query: String, limit: Int = 120): Flow<List<KnowledgeEntity>>

    @Query("SELECT * FROM knowledge_entries WHERE normalized_question = :normalized LIMIT 1")
    suspend fun findExact(normalized: String): KnowledgeEntity?

    @Query("SELECT * FROM knowledge_entries ORDER BY id ASC")
    suspend fun getAllForExport(): List<KnowledgeEntity>

    @Query("SELECT * FROM knowledge_entries WHERE category = :category ORDER BY question ASC")
    suspend fun getByCategory(category: String): List<KnowledgeEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entry: KnowledgeEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAllIgnore(entries: List<KnowledgeEntity>): List<Long>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAll(entries: List<KnowledgeEntity>): List<Long>

    @Update
    suspend fun update(entry: KnowledgeEntity)

    @Query("DELETE FROM knowledge_entries WHERE id = :id")
    suspend fun deleteById(id: Long)
}
