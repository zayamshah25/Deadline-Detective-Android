package com.deadlinedetective.app;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.navigation.NavController;

/** Small helpers shared by several screens. */
public class Ui {

    public static String text(EditText e) {
        return e.getText() == null ? "" : e.getText().toString().trim();
    }

    public static void openDetail(NavController nav, Assignment a) {
        Bundle b = new Bundle();
        b.putInt("assignmentId", a.id);
        nav.navigate(R.id.assignmentDetailFragment, b);
    }

    /** Adds a label + value + progress bar row (used by Analytics). */
    public static void addProgressRow(ViewGroup parent, String label, String value,
                                      int percent, int colorRes) {
        View row = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_progress_row, parent, false);
        ((TextView) row.findViewById(R.id.tv_label)).setText(label);
        ((TextView) row.findViewById(R.id.tv_value)).setText(value);
        ProgressBar pb = row.findViewById(R.id.progress);
        pb.setProgress(percent);
        pb.setProgressTintList(ColorStateList.valueOf(
                ContextCompat.getColor(parent.getContext(), colorRes)));
        parent.addView(row);
    }
}
