package com.example.taskmate.adapter;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.taskmate.R;
import com.example.taskmate.activity.EditTaskActivity;
import com.example.taskmate.model.Task;

import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    private Context context;
    private List<Task> list;

    public TaskAdapter(Context context, List<Task> list) {
        this.context = context;
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_task, parent, false);

        return new ViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Task task = list.get(position);

        holder.txtJudul.setText(task.getJudul());
        holder.txtDeskripsi.setText(task.getDeskripsi());
        holder.txtDeadline.setText("📅 Deadline : " + task.getDeadline());

        String status = task.getStatus();

        holder.txtStatus.setText(status);

        switch (status) {

            case "Pending":

                holder.txtStatus.setTextColor(Color.WHITE);
                holder.txtStatus.setBackgroundColor(Color.parseColor("#F44336"));
                break;

            case "Progress":

                holder.txtStatus.setTextColor(Color.WHITE);
                holder.txtStatus.setBackgroundColor(Color.parseColor("#FF9800"));
                break;

            case "Completed":

                holder.txtStatus.setTextColor(Color.WHITE);
                holder.txtStatus.setBackgroundColor(Color.parseColor("#4CAF50"));
                break;

            default:

                holder.txtStatus.setTextColor(Color.BLACK);
                holder.txtStatus.setBackgroundColor(Color.LTGRAY);

        }

        holder.itemView.setOnClickListener(v -> {

            Intent intent = new Intent(context, EditTaskActivity.class);

            intent.putExtra("id", task.getId());
            intent.putExtra("judul", task.getJudul());
            intent.putExtra("deskripsi", task.getDeskripsi());
            intent.putExtra("deadline", task.getDeadline());
            intent.putExtra("status", task.getStatus());

            context.startActivity(intent);

        });

        holder.itemView.setOnLongClickListener(v -> {

            Toast.makeText(context,
                    task.getJudul(),
                    Toast.LENGTH_SHORT).show();

            return true;

        });

    }

    @Override
    public int getItemCount() {

        return list.size();

    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        CardView cardTask;

        TextView txtJudul,
                txtDeskripsi,
                txtDeadline,
                txtStatus;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            cardTask = itemView.findViewById(R.id.cardTask);

            txtJudul = itemView.findViewById(R.id.txtJudul);
            txtDeskripsi = itemView.findViewById(R.id.txtDeskripsi);
            txtDeadline = itemView.findViewById(R.id.txtDeadline);
            txtStatus = itemView.findViewById(R.id.txtStatus);

        }

    }

}