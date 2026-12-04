package com.deadlinedetective.app;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 8: Profile (edit name, change password, log out). */
public class ProfileFragment extends Fragment {

    public ProfileFragment() {
        super(R.layout.fragment_profile);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        NavController nav = NavHostFragment.findNavController(this);

        TextInputLayout tilName = v.findViewById(R.id.til_name);
        TextInputEditText etName = v.findViewById(R.id.et_name);
        TextInputLayout tilNew = v.findViewById(R.id.til_new);
        TextInputLayout tilConfirm = v.findViewById(R.id.til_confirm);
        TextInputEditText etNew = v.findViewById(R.id.et_new);
        TextInputEditText etConfirm = v.findViewById(R.id.et_confirm);

        v.findViewById(R.id.btn_save_name).setOnClickListener(x -> {
            String name = Ui.text(etName);
            if (name.isEmpty()) {
                tilName.setError("Name cannot be empty");
                return;
            }
            tilName.setError(null);
            ((TextView) v.findViewById(R.id.tv_name)).setText(name);
            Toast.makeText(requireContext(), "Name updated (demo only)", Toast.LENGTH_SHORT).show();
        });

        v.findViewById(R.id.btn_change).setOnClickListener(x -> {
            boolean ok = true;
            if (Ui.text(etNew).length() < 6) {
                tilNew.setError("Password must be at least 6 characters");
                ok = false;
            } else {
                tilNew.setError(null);
            }
            if (!Ui.text(etNew).equals(Ui.text(etConfirm))) {
                tilConfirm.setError("Passwords do not match");
                ok = false;
            } else {
                tilConfirm.setError(null);
            }
            if (ok) {
                Toast.makeText(requireContext(), "Password updated (demo only)", Toast.LENGTH_SHORT).show();
            }
        });

        v.findViewById(R.id.btn_logout).setOnClickListener(x ->
                new MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Log out?")
                        .setPositiveButton("Log out", (d, w) -> nav.navigate(R.id.welcomeFragment, null,
                                new NavOptions.Builder().setPopUpTo(R.id.nav_graph, true).build()))
                        .setNegativeButton("Cancel", null)
                        .show());
    }
}
