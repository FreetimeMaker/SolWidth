package com.freetime.solwidth.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RewardDao {
    @Query("SELECT * FROM rewards ORDER BY timestamp DESC")
    fun getAllRewards(): Flow<List<RewardEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReward(reward: RewardEntity)

    @Query("SELECT SUM(amountSolWidth) FROM rewards")
    fun getTotalRewards(): Flow<Double?>

    @Query("DELETE FROM rewards")
    suspend fun clearAll()
}
