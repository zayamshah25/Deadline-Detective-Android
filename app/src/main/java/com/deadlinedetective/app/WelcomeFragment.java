package com.deadlinedetective.app;

import android.os.Bundle;
import android.util.Patterns;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavOptions;
import androidx.navigation.fragment.NavHostFragment;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/** Screen 1: Welcome (landing + sign in + register in one screen). */
public class WelcomeFragment extends Fragment {

    private boolean registerMode = false;

    public WelcomeFragment() {
        super(R.layout.fragment_welcome);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle savedInstanceState) {
        TextInputLayout tilName = v.findViewById(R.id.til_name);
        TextInputLayout tilEmail = v.findViewById(R.id.til_email);
        TextInputLayout tilPassword = v.findViewById(R.id.til_password);
        TextInputEditText etName = v.findViewById(R.id.et_name);
        TextInputEditText etEmail = v.findViewById(R.id.et_email);
        TextInputEditText etPassword = v.findViewById(R.id.et_password);
        MaterialButton submit = v.findViewById(R.id.btn_submit);
        MaterialButtonToggleGroup toggle = v.findViewById(R.id.toggle_mode);

        toggle.check(R.id.btn_mode_login);
        toggle.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (!isChecked) return;
            registerMode = checkedId == R.id.btn_mode_register;
            tilName.setVisibility(registerMode ? View.VISIBLE : View.GONE);
            submit.setText(registerMode ? "Create account" : "Sign in");
        });

        submit.setOnClickListener(x -> {
            boolean ok = true;

            if (registerMode && Ui.text(etName).isEmpty()) {
                tilName.setError("Name is required");
                ok = false;
            } else {
                tilName.setError(null);
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(Ui.text(etEmail)).matches()) {
                tilEmail.setError("Enter a valid email address");
                ok = false;
            } else {
                tilEmail.setError(null);
            }

            if (Ui.text(etPassword).length() < 6) {
                tilPassword.setError("Password must be at least 6 characters");
                ok = false;
            } else {
                tilPassword.setError(null);
            }

            if (ok) {
                NavOptions opts = new NavOptions.Builder()
                        .setPopUpTo(R.id.welcomeFragment, true).build();
                NavHostFragment.findNavController(this)
                        .navigate(R.id.dashboardFragment, null, opts);
            }
        });
    }
}
