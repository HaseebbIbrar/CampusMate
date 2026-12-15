
package com.example.campusmate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class AttendanceAdapter extends RecyclerView.Adapter<AttendanceAdapter.AttendanceViewHolder> {

    private ArrayList<Attendance> attendanceList;
    private DatabaseHelper databaseHelper;
    private OnAttendanceChangedListener listener;

    public interface OnAttendanceChangedListener {
        void onAttendanceChanged();
    }

    public AttendanceAdapter(ArrayList<Attendance> attendanceList,
                             DatabaseHelper databaseHelper,
                             OnAttendanceChangedListener listener) {

        this.attendanceList = attendanceList;
        this.databaseHelper = databaseHelper;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AttendanceViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_attendance, parent, false);

        return new AttendanceViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull AttendanceViewHolder holder, int position) {

        Attendance attendance = attendanceList.get(position);

        holder.tvSubjectName.setText(attendance.getSubject());

        holder.tvAttendanceCount.setText(
                "Present: " + attendance.getPresentClasses() +
                        "   Absent: " + attendance.getAbsentClasses() +
                        "   Total: " + attendance.getTotalClasses()
        );

        double percentage = attendance.getPercentage();

        holder.tvAttendancePercentage.setText(
                String.format(Locale.getDefault(),
                        "Attendance: %.1f%%", percentage)
        );

        holder.progressAttendance.setProgress((int) percentage);

        if (percentage >= 75) {
            holder.tvAttendancePercentage.setTextColor(
                    android.graphics.Color.rgb(22, 163, 74));
        } else {
            holder.tvAttendancePercentage.setTextColor(
                    android.graphics.Color.rgb(239, 68, 68));
        }

        holder.btnPresent.setOnClickListener(v -> {

            boolean updated = databaseHelper.markAttendance(
                    attendance.getId(), true);

            if (updated) {
                listener.onAttendanceChanged();
            }
        });

        holder.btnAbsent.setOnClickListener(v -> {

            boolean updated = databaseHelper.markAttendance(
                    attendance.getId(), false);

            if (updated) {
                listener.onAttendanceChanged();
            }
        });
    }

    @Override
    public int getItemCount() {
        return attendanceList.size();
    }

    public static class AttendanceViewHolder
            extends RecyclerView.ViewHolder {

        TextView tvSubjectName;
        TextView tvAttendanceCount;
        TextView tvAttendancePercentage;

        ProgressBar progressAttendance;

        Button btnPresent, btnAbsent;

        public AttendanceViewHolder(@NonNull View itemView) {
            super(itemView);

            tvSubjectName = itemView.findViewById(R.id.tvSubjectName);
            tvAttendanceCount = itemView.findViewById(R.id.tvAttendanceCount);
            tvAttendancePercentage = itemView.findViewById(R.id.tvAttendancePercentage);

            progressAttendance = itemView.findViewById(R.id.progressAttendance);

            btnPresent = itemView.findViewById(R.id.btnPresent);
            btnAbsent = itemView.findViewById(R.id.btnAbsent);
        }
    }
}
