package com.example.todolist

// 数据类，存储每个任务的信息
data class Task(
    val name: String,          // 任务名称
    val deadline: String,      // 截止时间字符串
    var isCompleted: Boolean = false  // 是否完成（用于 strikethrough）
)