package com.deadlinedetective.app;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.ChipGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Screen 3: Assignment list with search, filter chips and empty state. */
public class AssignmentsFragment extends Fragment {

    private AssignmentAdapter adapter;
    private TextInputEditText etSearch;
    private ChipGroup chips;
    private RecyclerView rv;
    private View emptyView;

    public AssignmentsFragment() {
        super(R.layout.fragment_assignments);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        NavController nav = NavHostFragment.findNavController(this);

        etSearch = v.findViewById(R.id.et_search);
        chips = v.findViewById(R.id.chip_group);
        rv = v.findViewById(R.id.rv_assignments);
        emptyView = v.findViewById(R.id.empty_view);

        adapter = new AssignmentAdapter(a -> Ui.openDetail(nav, a));
        rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        rv.setAdapter(adapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) { }
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) { applyFilter(); }
            @Override public void afterTextChanged(Editable s) { }
        });
        chips.setOnCheckedStateChangeListener((group, ids) -> applyFilter());

        v.findViewById(R.id.fab_add).setOnClickListener(x -> nav.navigate(R.id.assignmentFormFragment));
        applyFilter();
    }

    private void applyFilter() {
        String q = Ui.text(etSearch).toLowerCase(Locale.ROOT);
        int checked = chips.getCheckedChipId();
        List<Assignment> out = new ArrayList<>();
        for (Assignment a : DummyData.ASSIGNMENTS) {
            boolean textOk = q.isEmpty()
                    || a.title.toLowerCase(Locale.ROOT).contains(q)
                    || a.subject.toLowerCase(Locale.ROOT).contains(q);
            boolean stateOk = checked == R.id.chip_all
                    || (checked == R.id.chip_pending && !a.completed)
                    || (checked == R.id.chip_done && a.completed);
            if (textOk && stateOk) out.add(a);
        }
        adapter.setItems(out);
        emptyView.setVisibility(out.isEmpty() ? View.VISIBLE : View.GONE);
        rv.setVisibility(out.isEmpty() ? View.GONE : View.VISIBLE);
    }
}
