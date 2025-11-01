package com.example.lowernavigationbar;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton; // Изменили импорт
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;

public class NotificationsFragment extends Fragment {
    private static final String CHANNEL_ID = "student_notification_channel";
    private static final int NOTIFICATION_ID = 1;
    private ImageButton btnSendNotification;
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_notifications, container, false);

        btnSendNotification = view.findViewById(R.id.btnSendNotification);
        createNotificationChannel();
        btnSendNotification.setOnClickListener(v -> sendStudentNotification());
        return view;
    }
    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Студенческие уведомления";
            String description = "Канал для уведомлений с информацией о студентах";
            int importance = NotificationManager.IMPORTANCE_DEFAULT;

            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);

            NotificationManager notificationManager = requireContext().getSystemService(NotificationManager.class);
            notificationManager.createNotificationChannel(channel);
        }
    }
    private void sendStudentNotification() {
        if (NotificationManagerCompat.from(requireContext()).areNotificationsEnabled()) {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(requireContext(), CHANNEL_ID)
                    .setSmallIcon(R.drawable.ic_notifications)
                    .setContentTitle("Информация о студенте")
                    .setContentText("Паньшин Илья, группа: 423901 ИСТ")
                    .setStyle(new NotificationCompat.BigTextStyle()
                            .bigText("Студент: Паньшин Илья\nГруппа: 423901 ИСТ"))
                    .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                    .setAutoCancel(true);

            NotificationManagerCompat notificationManager = NotificationManagerCompat.from(requireContext());
            notificationManager.notify(NOTIFICATION_ID, builder.build());

            showToast("Уведомление успешно отправлено!");
        } else {
            showToast("Разрешение на уведомления не предоставлено!");
        }
    }
    private void showToast(String message) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
    }
}