package com.example.todolist

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

// Adapter 负责将 Task 数据绑定到 RecyclerView 的每一项
class TaskAdapter(
    private val taskList: MutableList<Task>,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    // ViewHolder 持有每个 item 的 view 引用
    inner class TaskViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cbTask: CheckBox = itemView.findViewById(R.id.cbTask)
        val tvTaskName: TextView = itemView.findViewById(R.id.tvTaskName)
        val tvDeadline: TextView = itemView.findViewById(R.id.tvDeadline)
        val btnDeleteItem: ImageButton = itemView.findViewById(R.id.btnDeleteItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        // 加载 item_task 布局
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = taskList[position]

        holder.tvTaskName.text = task.name
        holder.tvDeadline.text = "Deadline: ${task.deadline}"

        // 设置 checkbox 状态（避免回收复用导致的错误状态）
        holder.cbTask.setOnCheckedChangeListener(null)
        holder.cbTask.isChecked = task.isCompleted

        // 根据完成状态设置 strikethrough
        updateStrikeThrough(holder.tvTaskName, task.isCompleted)

        // 监听 checkbox 点击 → 切换 strikethrough
        holder.cbTask.setOnCheckedChangeListener { _, isChecked ->
            task.isCompleted = isChecked
            updateStrikeThrough(holder.tvTaskName, isChecked)
        }

        holder.btnDeleteItem.setOnClickListener {
            onDeleteClick(holder.adapterPosition)
        }
    }

    override fun getItemCount(): Int = taskList.size

    // 辅助函数：添加或移除删除线
    private fun updateStrikeThrough(textView: TextView, isCompleted: Boolean) {
        if (isCompleted) {
            // 添加删除线（bitwise OR 叠加到现有 flags 上）
            textView.paintFlags = textView.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
        } else {
            // 移除删除线（bitwise AND + INV 去掉该 flag）
            textView.paintFlags = textView.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
        }
    }
}