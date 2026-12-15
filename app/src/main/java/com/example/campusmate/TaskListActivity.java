
package com.example.campusmate;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class TaskListActivity extends AppCompatActivity {

    RecyclerView recyclerTasks;

    TextView tvTaskCount, tvEmpty;

    DatabaseHelper databaseHelper;

    TaskAdapter taskAdapter;

    ArrayList<Task> taskList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_task_list);

        recyclerTasks = findViewById(R.id.recyclerTasks);
        tvTaskCount = findViewById(R.id.tvTaskCount);
        tvEmpty = findViewById(R.id.tvEmpty);

        databaseHelper = new DatabaseHelper(this);

        recyclerTasks.setLayoutManager(
                new LinearLayoutManager(this)
        );

        loadTasks();
    }

    private void loadTasks() {

        taskList = databaseHelper.getTaskList();

        taskAdapter = new TaskAdapter(
                taskList,
                databaseHelper,
                this::loadTasks
        );

        recyclerTasks.setAdapter(taskAdapter);

        tvTaskCount.setText(
                "Total Assignments: " + taskList.size()
        );

        if (taskList.isEmpty()) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerTasks.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerTasks.setVisibility(View.VISIBLE);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTasks();
    }
}
