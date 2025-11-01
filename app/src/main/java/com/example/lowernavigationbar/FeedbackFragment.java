package com.example.lowernavigationbar;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.google.android.material.textfield.TextInputEditText;

public class FeedbackFragment extends Fragment {
    private TextInputEditText etFullName, etEmail;
    private Button btnSubmit;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feedback, container, false);

        etFullName = view.findViewById(R.id.etFullName);
        etEmail = view.findViewById(R.id.etEmail);
        btnSubmit = view.findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitFeedback();
            }
        });

        return view;
    }
    private void submitFeedback() {
        String fullName = etFullName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();

        if (fullName.isEmpty()) {
            showToast("Пожалуйста, введите ваше ФИО");
            return;
        }
        if (email.isEmpty()) {
            showToast("Пожалуйста, введите ваш email");
            return;
        }
        if (!isValidEmail(email)) {
            showToast("Пожалуйста, введите корректный email адрес");
            return;
        }
        showConfirmationDialog(fullName, email);
    }
    private boolean isValidEmail(String email) {
        String emailPattern = "[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}";
        return email.matches(emailPattern);
    }
    private void showConfirmationDialog(String fullName, String email) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        builder.setTitle("Заявка отправлена!")
                .setMessage("ФИО: " + fullName + "\nEmail: " + email + "\n\nВаша заявка успешно отправлена и будет обработана в ближайшее время.")
                .setPositiveButton("OK", (dialog, which) -> {
                    clearForm();
                    showToast("Заявка успешно отправлена!");
                })
                .setCancelable(false)
                .show();
    }
    private void clearForm() {
        etFullName.setText("");
        etEmail.setText("");
    }

    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show();
    }
}