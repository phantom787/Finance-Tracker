package com.financetracker.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "goals",
    foreignKeys = [
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId")]
)
data class Goal(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val userId: Long,
    val name: String,
    val targetAmount: Double,
    val savedAmount: Double = 0.0,
    val deadline: Long, // Timestamp
    val category: String = "General",
    val createdAt: Long = System.currentTimeMillis()
)
