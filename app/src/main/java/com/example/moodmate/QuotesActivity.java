package com.example.moodmate;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

public class QuotesActivity extends AppCompatActivity {

    private TextView quoteText;
    private FirebaseAuth auth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quotes);

        quoteText = findViewById(R.id.quoteText);
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // This fetches the latest mood and displays a placeholder quote for demo
        String uid = auth.getCurrentUser().getUid();
        db.collection("users").document(uid).collection("moods")
                .orderBy("timestamp", Query.Direction.DESCENDING)
                .limit(1)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    String mood = "yourself";
                    if (!queryDocumentSnapshots.isEmpty()) {
                        mood = queryDocumentSnapshots.getDocuments().get(0).getString("mood");
                    }
                    quoteText.setText(getQuote(mood));
                });
    }

    // Return a motivational quote based on mood
    private String getQuote(String mood) {
        switch (mood) {
            case "Happy":
                return "Keep sharing your sunshine!";
            case "Sad":
                return "Every day may not be good... but there's something good in every day.";
            case "Calm":
                return "Serenity fuels strong decisions.";
            case "Angry":
                return "Breathe in peace, exhale stress.";
            case "Excited":
                return "Let this excitement move you forward!";
            default:
                return "Keep going forward—you're doing great!";
        }
    }
}
