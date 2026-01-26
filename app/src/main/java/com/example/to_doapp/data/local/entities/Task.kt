package com.example.to_doapp.data.local.entities

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "tasks")
data class Task (
    @PrimaryKey(autoGenerate = true)
    var id: Int = 0,
    val title: String,
    val description: String?,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
): Parcelable