package com.smartfix.auto.guide.data.local.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.smartfix.auto.guide.data.local.entity.SafetyRuleEntity

@Dao
interface SafetyRuleDao {

    @Query("SELECT * FROM safety_rules WHERE ruleId = :ruleId")
    suspend fun getRuleById(ruleId: String): SafetyRuleEntity?

    @Query("SELECT * FROM safety_rules")
    suspend fun getAllRules(): List<SafetyRuleEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRule(rule: SafetyRuleEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRules(rules: List<SafetyRuleEntity>)
}
