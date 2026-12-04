package com.deadlinedetective.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import java.util.LinkedHashMap;
import java.util.Map;

/** Screen 7: Analytics. Charts are drawn as progress bars (no chart library needed yet). */
public class AnalyticsFragment extends Fragment {

    public AnalyticsFragment() {
        super(R.layout.fragment_analytics);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        int total = DummyData.ASSIGNMENTS.size();
        int rate = total == 0 ? 0 : DummyData.countCompleted() * 100 / total;
        ((StatCardView) v.findViewById(R.id.an_total)).setValue(String.valueOf(total));
        ((StatCardView) v.findViewById(R.id.an_rate)).setValue(rate + "%");
        ((StatCardView) v.findViewById(R.id.an_pending)).setValue(String.valueOf(DummyData.countPending()));
        ((StatCardView) v.findViewById(R.id.an_overdue)).setValue(String.valueOf(DummyData.countOverdue()));

        ViewGroup llSubjects = v.findViewById(R.id.ll_subjects);
        Map<String, int[]> subjects = new LinkedHashMap<>();
        for (Assignment a : DummyData.ASSIGNMENTS) {
            int[] c = subjects.get(a.subject);
            if (c == null) {
                c = new int[2];
                subjects.put(a.subject, c);
            }
            c[0]++;
            if (a.completed) c[1]++;
        }
        for (Map.Entry<String, int[]> e : subjects.entrySet()) {
            int[] c = e.getValue();
            Ui.addProgressRow(llSubjects, e.getKey(), c[1] + "/" + c[0] + " done",
                    c[0] == 0 ? 0 : c[1] * 100 / c[0], R.color.dd_cyan);
        }

        ViewGroup llPriority = v.findViewById(R.id.ll_priority);
        String[] names = {"High", "Medium", "Low"};
        int[] colors = {R.color.dd_red, R.color.dd_amber, R.color.dd_green};
        int[] counts = new int[3];
        for (Assignment a : DummyData.ASSIGNMENTS) {
            for (int i = 0; i < 3; i++) if (names[i].equals(a.priority)) counts[i]++;
        }
        int max = Math.max(1, Math.max(counts[0], Math.max(counts[1], counts[2])));
        for (int i = 0; i < 3; i++) {
            Ui.addProgressRow(llPriority, names[i], String.valueOf(counts[i]),
                    counts[i] * 100 / max, colors[i]);
        }
    }
}
