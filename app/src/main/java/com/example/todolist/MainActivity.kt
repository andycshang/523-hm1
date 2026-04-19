package com.example.todolist

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    // 任务列表数据源
    private val taskList = mutableListOf<Task>()
    // RecyclerView 的 Adapter
    private lateinit var taskAdapter: TaskAdapter
    // 存储用户选择的截止时间
    private var selectedDeadline: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 获取 UI 组件引用
        val etTaskName: EditText = findViewById(R.id.etTaskName)
        val btnPickTime: Button = findViewById(R.id.btnPickTime)
        val tvSelectedTime: TextView = findViewById(R.id.tvSelectedTime)
        val btnAddTask: Button = findViewById(R.id.btnAddTask)
        val btnDeleteTask: Button = findViewById(R.id.btnDeleteTask)
        val rvTasks: RecyclerView = findViewById(R.id.rvTasks)
        val tvTaskCount: TextView = findViewById(R.id.tvTaskCount)

        // 初始化 RecyclerView
        taskAdapter = TaskAdapter(taskList) { position ->
            taskList.removeAt(position)
            taskAdapter.notifyItemRemoved(position)
            tvTaskCount.text = "Total Tasks: ${taskList.size}"
        }
        rvTasks.layoutManager = LinearLayoutManager(this)
        rvTasks.adapter = taskAdapter

        // ===== 时间选择按钮 =====
        btnPickTime.setOnClickListener {
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            // 创建 TimePickerDialog
            val timePickerDialog = TimePickerDialog(
                this,
                { _, selectedHour, selectedMinute ->
                    // 格式化时间为 "HH:MM" 格式
                    selectedDeadline = String.format("%02d:%02d", selectedHour, selectedMinute)
                    tvSelectedTime.text = "Deadline: $selectedDeadline"
                },
                hour,
                minute,
                true  // true = 24小时制, false = 12小时制
            )
            timePickerDialog.show()
        }

        // ===== 添加任务按钮 =====
        btnAddTask.setOnClickListener {
            val taskName = etTaskName.text.toString().trim()

            // 输入验证
            if (taskName.isEmpty()) {
                Toast.makeText(this, "Please enter a task name", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (selectedDeadline.isEmpty()) {
                Toast.makeText(this, "Please pick a deadline time", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 创建新任务并添加到列表
            val newTask = Task(taskName, selectedDeadline)
            taskList.add(newTask)

            // 通知 adapter 数据更新
            taskAdapter.notifyItemInserted(taskList.size - 1)

            // 更新任务计数
            tvTaskCount.text = "Total Tasks: ${taskList.size}"

            // 清空输入
            etTaskName.text.clear()
            selectedDeadline = ""
            tvSelectedTime.text = "No deadline selected"
        }

        // ===== 删除任务按钮（删除最后一个任务） =====
        btnDeleteTask.setOnClickListener {
            if (taskList.isNotEmpty()) {
                val lastIndex = taskList.size - 1
                taskList.removeAt(lastIndex)
                taskAdapter.notifyItemRemoved(lastIndex)

                // 更新任务计数
                tvTaskCount.text = "Total Tasks: ${taskList.size}"
            } else {
                Toast.makeText(this, "No tasks to delete", Toast.LENGTH_SHORT).show()
            }
        }
    }
}