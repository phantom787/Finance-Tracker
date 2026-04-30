package com.financetracker.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "chamas",
    foreignKeys = [
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["adminId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("adminId")]
)
data class Chama(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val description: String,
    val adminId: Long,
    val goalAmount: Double = 0.0, // New field for savings goal
    val totalContribution: Double = 0.0,
    val memberCount: Int = 1,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "chama_members",
    primaryKeys = ["chamaId", "userId"],
    foreignKeys = [
        ForeignKey(entity = Chama::class, parentColumns = ["id"],
                   childColumns = ["chamaId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("userId")]
)
data class ChamaMember(
    val chamaId: Long,
    val userId: Long,
    val role: String = "MEMBER", // ADMIN, MEMBER
    val joinedAt: Long = System.currentTimeMillis()
)

@Entity(
    tableName = "chama_contributions",
    foreignKeys = [
        ForeignKey(entity = Chama::class, parentColumns = ["id"],
                   childColumns = ["chamaId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = User::class, parentColumns = ["id"],
                   childColumns = ["userId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("chamaId"), Index("userId")]
)
data class ChamaContribution(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val chamaId: Long,
    val userId: Long,
    val amount: Double,
    val date: Long = System.currentTimeMillis(),
    val reference: String? = null // M-Pesa reference
)
