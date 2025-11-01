package com.example.lowernavigationbar;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
public class MainActivity extends AppCompatActivity {
    private FeedbackFragment feedbackFragment;
    private TestFragment testFragment;
    private NotificationsFragment notificationsFragment;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        feedbackFragment = new FeedbackFragment();
        testFragment = new TestFragment();
        notificationsFragment = new NotificationsFragment();
        BottomNavigationView bottomNavigationView = findViewById(R.id.bottomNavigationView);
        setCurrentFragment(feedbackFragment);
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.feedback) {
                setCurrentFragment(feedbackFragment);
                return true;
            } else if (itemId == R.id.test) {
                setCurrentFragment(testFragment);
                return true;
            } else if (itemId == R.id.notifications) {
                setCurrentFragment(notificationsFragment);
                return true;
            }
            return false;
        });
    }
    private void setCurrentFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.flFragment, fragment)
                .commit();
    }
}