package com.deadlinedetective.app;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.Holder> {

    public interface Listener {
        void onAssignmentClick(Assignment a);
    }

    private final List<Assignment> items = new ArrayList<>();
    private final Listener listener;

    public AssignmentAdapter(Listener listener) {
        this.listener = listener;
    }

    public void setItems(List<Assignment> list) {
        items.clear();
        items.addAll(list);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_assignment, parent, false);
        return new Holder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder h, int position) {
        Assignment a = items.get(position);
        Context c = h.itemView.getContext();

        h.title.setText(a.title);
        h.subject.setText(a.subject);

        String due;
        if (a.completed) {
            due = "Completed | was due " + a.deadline;
        } else if (a.daysLeft < 0) {
            due = "Overdue | " + a.deadline;
        } else {
            due = "Due " + a.deadline + " | " + a.daysLeft + " days left";
        }
        h.due.setText(due);
        h.due.setTextColor(ContextCompat.getColor(c,
                a.isOverdue() ? R.color.dd_red : R.color.dd_text_muted));

        h.priority.setText(a.priority);
        h.priority.setBackgroundTintList(
                ColorStateList.valueOf(ContextCompat.getColor(c, a.priorityColorRes())));

        if (a.completed) {
            h.title.setPaintFlags(h.title.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            h.title.setPaintFlags(h.title.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        h.itemView.setOnClickListener(v -> listener.onAssignmentClick(a));
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        final TextView title, subject, due, priority;

        Holder(@NonNull View v) {
            super(v);
            title = v.findViewById(R.id.tv_title);
            subject = v.findViewById(R.id.tv_subject);
            due = v.findViewById(R.id.tv_due);
            priority = v.findViewById(R.id.tv_priority);
        }
    }
}
