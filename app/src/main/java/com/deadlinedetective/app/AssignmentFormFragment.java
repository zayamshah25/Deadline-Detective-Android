package com.deadlinedetective.app;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/** Screen 4: Add / Edit assignment form with visual validation errors. */
public class AssignmentFormFragment extends Fragment {

    public AssignmentFormFragment() {
        super(R.layout.fragment_assignment_form);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        NavController nav = NavHostFragment.findNavController(this);
        int id = getArguments() != null ? getArguments().getInt("assignmentId", -1) : -1;
        Assignment existing = id >= 0 ? DummyData.byId(id) : null;

        if (((AppCompatActivity) requireActivity()).getSupportActionBar() != null) {
            ((AppCompatActivity) requireActivity()).getSupportActionBar()
                    .setTitle(existing != null ? "Edit Assignment" : "New Assignment");
        }

        TextInputLayout tilTitle = v.findViewById(R.id.til_title);
        TextInputLayout tilSubject = v.findViewById(R.id.til_subject);
        TextInputLayout tilDeadline = v.findViewById(R.id.til_deadline);
        TextInputLayout tilHours = v.findViewById(R.id.til_hours);
        TextInputEditText etTitle = v.findViewById(R.id.et_title);
        TextInputEditText etSubject = v.findViewById(R.id.et_subject);
        TextInputEditText etDeadline = v.findViewById(R.id.et_deadline);
        TextInputEditText etHours = v.findViewById(R.id.et_hours);
        MaterialAutoCompleteTextView actPriority = v.findViewById(R.id.act_priority);

        String[] priorities = {"Low", "Medium", "High"};
        actPriority.setAdapter(new ArrayAdapter<>(requireContext(),
                android.R.layout.simple_list_item_1, priorities));
        actPriority.setText("Medium", false);

        if (existing != null) {
            etTitle.setText(existing.title);
            etSubject.setText(existing.subject);
            etDeadline.setText(existing.deadline);
            etHours.setText(String.valueOf(existing.hours));
            actPriority.setText(existing.priority, false);
        }

        etDeadline.setOnClickListener(x -> {
            MaterialDatePicker<Long> picker = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select deadline").build();
            picker.addOnPositiveButtonClickListener(sel -> {
                SimpleDateFormat f = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH);
                f.setTimeZone(TimeZone.getTimeZone("UTC"));
                etDeadline.setText(f.format(sel));
            });
            picker.show(getParentFragmentManager(), "date");
        });

        v.findViewById(R.id.btn_cancel).setOnClickListener(x -> nav.navigateUp());

        v.findViewById(R.id.btn_save).setOnClickListener(x -> {
            boolean ok = true;
            String title = Ui.text(etTitle);
            String subject = Ui.text(etSubject);
            String deadline = Ui.text(etDeadline);
            String hoursText = Ui.text(etHours);
            int hours = 0;

            tilTitle.setError(title.isEmpty() ? "Title is required" : null);
            tilSubject.setError(subject.isEmpty() ? "Subject is required" : null);
            tilDeadline.setError(deadline.isEmpty() ? "Please pick a deadline" : null);
            if (title.isEmpty() || subject.isEmpty() || deadline.isEmpty()) ok = false;

            try {
                hours = Integer.parseInt(hoursText);
            } catch (NumberFormatException e) {
                hours = 0;
            }
            if (hours <= 0) {
                tilHours.setError("Enter hours greater than 0");
                ok = false;
            } else {
                tilHours.setError(null);
            }

            if (!ok) return;

            String priority = actPriority.getText().toString();
            if (existing != null) {
                existing.title = title;
                existing.subject = subject;
                existing.deadline = deadline;
                existing.hours = hours;
                existing.priority = priority;
            } else {
                DummyData.ASSIGNMENTS.add(new Assignment(DummyData.nextId(), title, subject,
                        deadline, 7, hours, priority, false));
            }
            Toast.makeText(requireContext(),
                    "Saved (kept in memory only for this demo)", Toast.LENGTH_SHORT).show();
            nav.navigateUp();
        });
    }
}
