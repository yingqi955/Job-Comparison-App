package edu.gatech.seclass.jobcompare6300;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class JobListAdaptor extends RecyclerView.Adapter<JobListAdaptor.MyViewHolder> {
    private final List<RankedJob> jobList;
    private final Context context;
    private Long currentJobId;

    public interface OnJobClickListener { void onJobClicked(long jobId); }
    private final Set<Long> selectedIds = new HashSet<>();
    private OnJobClickListener clickListener;

    public JobListAdaptor( Context context, List<RankedJob> jobList ){
        this.context = context;
        this.jobList = jobList;

    }
    public void setOnJobClickListener(OnJobClickListener l) { this.clickListener = l; }
    public void replaceData(List<RankedJob> newData) {
        jobList.clear();
        jobList.addAll(newData);
        notifyDataSetChanged(); // For production, prefer ListAdapter + DiffUtil
    }

    public void setSelectedIds(Collection<Long> ids) {
        selectedIds.clear();
        if (ids != null) selectedIds.addAll(ids);
        notifyDataSetChanged();
    }

    public void setCurrentJobId(Long currentJobId) {
        this.currentJobId = currentJobId;
        notifyDataSetChanged(); // refresh colors when changed
    }
    @NonNull
    @Override
    public JobListAdaptor.MyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflator = LayoutInflater.from(context);
        View view = inflator.inflate(R.layout.job_row, parent, false);

        return new MyViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull JobListAdaptor.MyViewHolder holder, int position) {
        holder.jobTitle.setText(jobList.get(position).job.title);
        holder.jobCompany.setText(jobList.get(position).job.company);

//        if (currentJobId != null && jobList.get(position).jobId.equals(currentJobId) ) {
//
//            holder.itemView.setBackgroundColor(
//                    ContextCompat.getColor(context, android.R.color.holo_green_light));
//        } else {
//            holder.itemView.setBackgroundColor(
//                    ContextCompat.getColor(context, android.R.color.transparent));
//        }


        boolean isCurrent = currentJobId != null && currentJobId.equals(jobList.get(position).job.jobId);
        boolean isSelected = selectedIds.contains(jobList.get(position).job.jobId);

        holder.cardView.setCardBackgroundColor(
                isCurrent ? Color.parseColor("#008000")   // highlight
                        : Color.parseColor("#BA8347")   // normal
        );

        holder.cardView.setOnClickListener(new View.OnClickListener(){

            @Override
            public void onClick(View view) {

                int pos = holder.getBindingAdapterPosition();
                if (pos == RecyclerView.NO_POSITION) return;
                if (clickListener != null) clickListener.onJobClicked(jobList.get(pos).job.jobId);
                Toast.makeText(context, "Job Selected: "+ jobList.get(pos).job.title, Toast.LENGTH_SHORT).show();

            }


        });
    }

    @Override
    public int getItemCount() {
        Log.d("JobListAdaptor", "counting size of joblist: "+ jobList.isEmpty());
        return jobList.size();
    }


    public static class MyViewHolder extends RecyclerView.ViewHolder {
        TextView jobTitle, jobCompany;
        CardView cardView;
        public MyViewHolder(@NonNull View itemView) {
            super(itemView);

            jobTitle = itemView.findViewById(R.id.card_title);
            jobCompany = itemView.findViewById(R.id.card_company);
            cardView = itemView.findViewById(R.id.job_card);
        }
    }
}
