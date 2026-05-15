package com.proyectofp.aoapp.presentation.view;

import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.proyectofp.aoapp.R;
import com.proyectofp.aoapp.utils.PrefConfig;
import com.proyectofp.aoapp.utils.TaskModel;

import java.util.List;

public class HistoryActivity extends AppCompatActivity {

    private Button buttonVoltar;
    private RecyclerView recycleHistory;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getSupportActionBar() != null) getSupportActionBar().hide();
        setContentView(R.layout.history_layout);

        buttonVoltar = findViewById(R.id.volver2);
        recycleHistory = findViewById(R.id.recycleHistory);
        recycleHistory.setLayoutManager(new LinearLayoutManager(this));

        List<TaskModel> taskList = PrefConfig.readListFromPref(this);
        if (taskList == null) taskList = new java.util.ArrayList<>();

        HistoryAdapter adapter = new HistoryAdapter(taskList);
        recycleHistory.setAdapter(adapter);

        buttonVoltar.setOnClickListener(v -> finish());
    }

    private static class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
        private final List<TaskModel> items;

        HistoryAdapter(List<TaskModel> items) {
            this.items = items;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            LinearLayout layout = new LinearLayout(parent.getContext());
            layout.setOrientation(LinearLayout.HORIZONTAL);
            layout.setLayoutParams(new RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
            ));

            float density = parent.getContext().getResources().getDisplayMetrics().density;

            // ---- DATA (fecha)
            TextView txtDate = new TextView(parent.getContext());
            LinearLayout.LayoutParams paramsDate = new LinearLayout.LayoutParams(
                    (int)(105 * density), LinearLayout.LayoutParams.WRAP_CONTENT);
            paramsDate.setMarginStart((int)(32 * density));
            txtDate.setLayoutParams(paramsDate);
            txtDate.setTextSize(17);
            txtDate.setSingleLine(true);
            txtDate.setEllipsize(TextUtils.TruncateAt.END);
            txtDate.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);  // Alineado a la izquierda y centrado verticalmente

            // ---- TEMPO (tiempo)
            TextView txtTime = new TextView(parent.getContext());
            LinearLayout.LayoutParams paramsTime = new LinearLayout.LayoutParams(
                    (int)(85 * density), LinearLayout.LayoutParams.WRAP_CONTENT);
            paramsTime.setMarginStart((int)(14 * density));
            txtTime.setLayoutParams(paramsTime);
            txtTime.setTextSize(17);
            txtTime.setSingleLine(true);
            txtTime.setEllipsize(TextUtils.TruncateAt.END);
            txtTime.setGravity(Gravity.CENTER); // Centrado horizontal y vertical

            // ---- PUNTOS (score)
            TextView txtScore = new TextView(parent.getContext());
            LinearLayout.LayoutParams paramsScore = new LinearLayout.LayoutParams(
                    (int)(110 * density), LinearLayout.LayoutParams.WRAP_CONTENT);
            paramsScore.setMarginStart((int)(25 * density));
            txtScore.setLayoutParams(paramsScore);
            txtScore.setTextSize(17);
            txtScore.setTypeface(null, Typeface.BOLD);
            txtScore.setSingleLine(true);
            txtScore.setEllipsize(TextUtils.TruncateAt.END);
            txtScore.setGravity(Gravity.CENTER); // Centrado total

            layout.addView(txtDate);
            layout.addView(txtTime);
            layout.addView(txtScore);

            return new ViewHolder(layout, txtDate, txtTime, txtScore);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            TaskModel task = items.get(position);
            holder.txtDate.setText(task.getDate());
            holder.txtTime.setText(task.getTime());
            holder.txtScore.setText(task.getScore());
        }

        @Override
        public int getItemCount() {
            return items.size();
        }

        static class ViewHolder extends RecyclerView.ViewHolder {
            final TextView txtDate, txtTime, txtScore;

            ViewHolder(@NonNull LinearLayout itemView, TextView date, TextView time, TextView score) {
                super(itemView);
                this.txtDate = date;
                this.txtTime = time;
                this.txtScore = score;
            }
        }
    }
}
