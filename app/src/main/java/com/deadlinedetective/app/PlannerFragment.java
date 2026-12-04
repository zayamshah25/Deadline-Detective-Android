package com.deadlinedetective.app;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.util.Locale;

/** Screen 6: Study planner. Builds a simple timetable from the dummy pending assignments. */
public class PlannerFragment extends Fragment {

    private int startMinutes = 16 * 60;

    public PlannerFragment() {
        super(R.layout.fragment_planner);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        TextInputLayout tilHours = v.findViewById(R.id.til_hours);
        TextInputEditText etHours = v.findViewById(R.id.et_hours);
        TextInputEditText etStart = v.findViewById(R.id.et_start);
        MaterialAutoCompleteTextView actSession = v.findViewById(R.id.act_session);
        View emptyPlan = v.findViewById(R.id.empty_plan);
        View planContainer = v.findViewById(R.id.plan_container);
        ViewGroup llSessions = v.findViewById(R.id.ll_sessions);

        etStart.setText(fmt(startMinutes));
        etStart.setOnClickListener(x -> {
            MaterialTimePicker p = new MaterialTimePicker.Builder()
                    .setTimeFormat(TimeFormat.CLOCK_12H)
                    .setHour(startMinutes / 60)
                    .setMinute(startMinutes % 60)
                    .setTitleText("Study start time")
                    .build();
            p.addOnPositiveButtonClickListener(y -> {
                startMinutes = p.getHour() * 60 + p.getMinute();
                etStart.setText(fmt(startMinutes));
            });
            p.show(getParentFragmentManager(), "time");
        });

        String[] options = {"30 minutes", "45 minutes", "60 minutes", "90 minutes"};
        actSession.setAdapter(new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, options));
        actSession.setText(options[2], false);

        v.findViewById(R.id.btn_generate).setOnClickListener(x -> {
            double hours;
            try {
                hours = Double.parseDouble(Ui.text(etHours));
            } catch (NumberFormatException e) {
                hours = 0;
            }
            if (hours <= 0 || hours > 12) {
                tilHours.setError("Enter between 0.5 and 12 hours");
                return;
            }
            tilHours.setError(null);

            int maxLen = Integer.parseInt(actSession.getText().toString().split(" ")[0]);
            int budget = (int) Math.round(hours * 60);
            int t = startMinutes;
            int studyTotal = 0;
            int breakTotal = 0;
            LayoutInflater inflater = LayoutInflater.from(requireContext());
            llSessions.removeAllViews();

            for (Assignment a : DummyData.pendingByUrgency()) {
                if (budget < 20) break;
                int len = Math.min(Math.min(maxLen, a.hours * 60), budget);
                addRow(inflater, llSessions, fmt(t) + " - " + fmt(t + len), a.title,
                        "Study session | " + len + " min");
                t += len;
                budget -= len;
                studyTotal += len;
                if (budget > 10) {
                    addRow(inflater, llSessions, fmt(t) + " - " + fmt(t + 10), "Short break",
                            "Break | 10 min");
                    t += 10;
                    budget -= 10;
                    breakTotal += 10;
                }
            }

            ((StatCardView) v.findViewById(R.id.plan_study)).setValue(duration(studyTotal));
            ((StatCardView) v.findViewById(R.id.plan_break)).setValue(duration(breakTotal));
            emptyPlan.setVisibility(View.GONE);
            planContainer.setVisibility(View.VISIBLE);
        });
    }

    private void addRow(LayoutInflater inflater, ViewGroup parent, String time, String title, String sub) {
        View row = inflater.inflate(R.layout.item_session, parent, false);
        ((TextView) row.findViewById(R.id.tv_time)).setText(time);
        ((TextView) row.findViewById(R.id.tv_session_title)).setText(title);
        ((TextView) row.findViewById(R.id.tv_session_sub)).setText(sub);
        parent.addView(row);
    }

    private static String fmt(int minutes) {
        int h = (minutes / 60) % 24;
        int m = minutes % 60;
        int h12 = h % 12 == 0 ? 12 : h % 12;
        return String.format(Locale.ENGLISH, "%02d:%02d %s", h12, m, h < 12 ? "AM" : "PM");
    }

    private static String duration(int minutes) {
        return (minutes / 60) + "h " + (minutes % 60) + "m";
    }
}
