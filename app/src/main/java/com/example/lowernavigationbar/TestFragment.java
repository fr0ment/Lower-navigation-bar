package com.example.lowernavigationbar;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class TestFragment extends Fragment {
    private Button btnStartTest;
    private TextView tvResult;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_test, container, false);

        btnStartTest = view.findViewById(R.id.btnStartTest);
        tvResult = view.findViewById(R.id.tvResult);

        btnStartTest.setOnClickListener(v -> showQuestion());

        return view;
    }
    private void showQuestion() {
        String[] options = {"Visual Studio Code", "Android Studio"};

        new AlertDialog.Builder(requireContext())
                .setTitle("Тестирование")
                .setMessage("Какая среда разработки используется для создания Android приложений?")
                .setPositiveButton("Android Studio", (dialog, which) -> {
                    // Правильный ответ
                    showToast("Верно! ✅");
                    showSuccessResult();
                })
                .setNegativeButton("Visual Studio Code", (dialog, which) -> {
                    // Неправильный ответ
                    showToast("Неверно! ❌");
                })
                .setCancelable(false) // Чтобы нельзя было закрыть диалог кликом вне его
                .show();
    }
    private void showSuccessResult() {
        tvResult.setText("Поздравляем! Вы ответили правильно! 🎉");
        tvResult.setVisibility(View.VISIBLE);
        tvResult.setBackgroundColor(0xFFC8E6C9); // светло-зеленый фон
    }
    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}