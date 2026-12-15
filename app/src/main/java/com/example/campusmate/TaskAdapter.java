
package com.example.campusmate;

import android.app.AlertDialog;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {

    private ArrayList<Task> taskList;
    private DatabaseHelper databaseHelper;
    private OnTaskChangedListener listener;

    public interface OnTaskChangedListener {
        void onTaskChanged();
    }

    public TaskAdapter(ArrayList<Task> taskList,
                       DatabaseHelper databaseHelper,
                       OnTaskChangedListener listener) {

        this.taskList = taskList;
        this.databaseHelper = databaseHelper;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                             int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);

        return new TaskViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TaskViewHolder holder,
                                 int position) {

        Task task = taskList.get(position);

        holder.tvTitle.setText(task.getTitle());
        holder.tvSubject.setText("Subject: " + task.getSubject());
        holder.tvDescription.setText(task.getDescription());
        holder.tvDueDate.setText("Due Date: " + task.getDueDate());
        holder.tvPriority.setText(task.getPriority());

        holder.tvStatus.setText(task.getStatus());

        if (task.getPriority().equalsIgnoreCase("High")) {
            holder.tvPriority.setTextColor(Color.RED);
        } else if (task.getPriority().equalsIgnoreCase("Medium")) {
            holder.tvPriority.setTextColor(Color.rgb(217, 119, 6));
        } else {
            holder.tvPriority.setTextColor(Color.rgb(22, 163, 74));
        }

        if (task.getStatus().equalsIgnoreCase("Completed")) {

            holder.tvStatus.setTextColor(Color.rgb(22, 163, 74));
            holder.btnComplete.setText("Completed");
            holder.btnComplete.setEnabled(false);

        } else {

            holder.tvStatus.setTextColor(Color.rgb(217, 119, 6));
            holder.btnComplete.setText("Complete");
            holder.btnComplete.setEnabled(true);
        }

        holder.btnComplete.setOnClickListener(v -> {

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Complete Assignment")
                    .setMessage("Mark this assignment as completed?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        databaseHelper.updateTaskStatus(
                                task.getId(),
                                "Completed"
                        );

                        listener.onTaskChanged();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        holder.btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(v.getContext())
                    .setTitle("Delete Assignment")
                    .setMessage("Are you sure you want to delete this assignment?")
                    .setPositiveButton("Delete", (dialog, which) -> {

                        databaseHelper.deleteTask(task.getId());

                        listener.onTaskChanged();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {

        TextView tvTitle, tvSubject, tvDescription;
        TextView tvDueDate, tvPriority, tvStatus;

        Button btnComplete, btnDelete;

        public TaskViewHolder(@NonNull View itemView) {
            super(itemView);

            tvTitle = itemView.findViewById(R.id.tvTaskTitle);
            tvSubject = itemView.findViewById(R.id.tvSubject);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvDueDate = itemView.findViewById(R.id.tvDueDate);
            tvPriority = itemView.findViewById(R.id.tvPriority);
            tvStatus = itemView.findViewById(R.id.tvStatus);

            btnComplete = itemView.findViewById(R.id.btnComplete);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
