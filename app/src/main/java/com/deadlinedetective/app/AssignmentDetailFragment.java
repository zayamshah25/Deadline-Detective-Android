package com.deadlinedetective.app;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

/** Screen 5: Assignment detail (edit, complete/undo, delete with confirmation). */
public class AssignmentDetailFragment extends Fragment {

    private Assignment a;
    private View root;

    public AssignmentDetailFragment() {
        super(R.layout.fragment_assignment_detail);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        root = v;
        NavController nav = NavHostFragment.findNavController(this);
        int id = getArguments() != null ? getArguments().getInt("assignmentId", -1) : -1;
        a = DummyData.byId(id);
        if (a == null) {
            nav.navigateUp();
            return;
        }
        refresh();

        v.findViewById(R.id.btn_toggle).setOnClickListener(x -> {
            a.completed = !a.completed;
            refresh();
        });

        v.findViewById(R.id.btn_edit).setOnClickListener(x -> {
            Bundle b = new Bundle();
            b.putInt("assignmentId", a.id);
            nav.navigate(R.id.assignmentFormFragment, b);
        });

        v.findViewById(R.id.btn_delete).setOnClickListener(x ->
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Delete assignment?")
                        .setMessage("This will remove \"" + a.title + "\" from the list.")
                        .setPositiveButton("Delete", (d, w) -> {
                            DummyData.ASSIGNMENTS.remove(a);
                            nav.navigateUp();
                        })
                        .setNegativeButton("Cancel", null)
                        .show());
    }

    private void refresh() {
        ((TextView) root.findViewById(R.id.tv_title)).setText(a.title);
        ((TextView) root.findViewById(R.id.tv_subject)).setText(a.subject);
        ((TextView) root.findViewById(R.id.tv_status)).setText(a.completed ? "Completed" : "Pending");

        String extra = a.completed ? "" : (a.daysLeft < 0 ? " (overdue)" : " (" + a.daysLeft + " days left)");
        ((TextView) root.findViewById(R.id.tv_deadline)).setText("Deadline: " + a.deadline + extra);
        ((TextView) root.findViewById(R.id.tv_hours)).setText("Estimated effort: " + a.hours + " hours");

        TextView pr = root.findViewById(R.id.tv_priority);
        pr.setText(a.priority);
        pr.setBackgroundTintList(ColorStateList.valueOf(
                ContextCompat.getColor(requireContext(), a.priorityColorRes())));

        ((MaterialButton) root.findViewById(R.id.btn_toggle))
                .setText(a.completed ? "Undo completion" : "Mark as complete");
    }
}
