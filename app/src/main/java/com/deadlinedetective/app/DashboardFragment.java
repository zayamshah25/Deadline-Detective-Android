package com.deadlinedetective.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/** Screen 2: Dashboard (stats, progress, Rescue Mode popup, upcoming list). */
public class DashboardFragment extends Fragment {

    public DashboardFragment() {
        super(R.layout.fragment_dashboard);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        NavController nav = NavHostFragment.findNavController(this);

        ((StatCardView) v.findViewById(R.id.stat_total)).setValue(String.valueOf(DummyData.ASSIGNMENTS.size()));
        ((StatCardView) v.findViewById(R.id.stat_pending)).setValue(String.valueOf(DummyData.countPending()));
        ((StatCardView) v.findViewById(R.id.stat_done)).setValue(String.valueOf(DummyData.countCompleted()));
        ((StatCardView) v.findViewById(R.id.stat_overdue)).setValue(String.valueOf(DummyData.countOverdue()));

        int total = DummyData.ASSIGNMENTS.size();
        int pct = total == 0 ? 0 : DummyData.countCompleted() * 100 / total;
        ((ProgressBar) v.findViewById(R.id.progress_overall)).setProgress(pct);
        ((TextView) v.findViewById(R.id.tv_progress)).setText(pct + "% completed");

        v.findViewById(R.id.btn_new).setOnClickListener(x -> nav.navigate(R.id.assignmentFormFragment));
        v.findViewById(R.id.btn_rescue).setOnClickListener(x -> showRescue(nav));

        RecyclerView rv = v.findViewById(R.id.rv_upcoming);
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        AssignmentAdapter adapter = new AssignmentAdapter(a -> Ui.openDetail(nav, a));
        List<Assignment> pending = DummyData.pendingByUrgency();
        adapter.setItems(pending.subList(0, Math.min(3, pending.size())));
        rv.setAdapter(adapter);
    }

    /** Rescue Mode = modal popup (dashed box in the flow diagram). */
    private void showRescue(NavController nav) {
        List<Assignment> pending = DummyData.pendingByUrgency();
        if (pending.isEmpty()) {
            new MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Rescue Mode")
                    .setMessage("Great job! You have no pending assignments.")
                    .setPositiveButton("Close", null)
                    .show();
            return;
        }
        Assignment a = pending.get(0);
        String when = a.daysLeft < 0 ? "Overdue since " + a.deadline
                : "Due " + a.deadline + " (" + a.daysLeft + " days left)";
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle("Your next priority")
                .setMessage(a.title + "\n" + a.subject + "\n" + when)
                .setPositiveButton("Open", (d, w) -> Ui.openDetail(nav, a))
                .setNegativeButton("Close", null)
                .show();
    }
}
