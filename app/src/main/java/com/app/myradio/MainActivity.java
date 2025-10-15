package com.app.myradio;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.appcompat.widget.AppCompatButton;

public class MainActivity extends AppCompatActivity {

    private EditText keywordInput;
    private Button btnGenerate;
    private CardView inputCard, resultCard;
    private AppCompatButton btnCopy, btnShare, btnReset;
    private TextView textResult, textResultLabel;
    private LinearLayout actionButtons;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        keywordInput = findViewById(R.id.keywordInput);
        btnGenerate = findViewById(R.id.btnGenerate);
        inputCard = findViewById(R.id.inputCard);
        resultCard = findViewById(R.id.resultCard);
        btnCopy = findViewById(R.id.btnCopy);
        btnShare = findViewById(R.id.btnShare);
        btnReset = findViewById(R.id.btnReset);
        textResult = findViewById(R.id.textResult);
        textResultLabel = findViewById(R.id.textResultLabel);
        actionButtons = findViewById(R.id.actionButtons);

        btnCopy.setVisibility(View.GONE);
        btnShare.setVisibility(View.GONE);

        btnGenerate.setOnClickListener(v -> {
            String keyword = keywordInput.getText().toString().trim();
            if (keyword.isEmpty()) {
                Toast.makeText(this, "Please enter a keyword or topic.", Toast.LENGTH_SHORT).show();
                return;
            }
            // Call hashtag generation logic here (replace with your own)
            String hashtags = generateHashtags(keyword);
            textResult.setText(hashtags);
            btnCopy.setVisibility(View.VISIBLE);
            btnShare.setVisibility(View.VISIBLE);
        });

        btnCopy.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                ClipboardManager clipboard = (ClipboardManager) getSystemService(CLIPBOARD_SERVICE);
                ClipData clip = ClipData.newPlainText("Hashtags", result);
                clipboard.setPrimaryClip(clip);
                Toast.makeText(this, "Copied!", Toast.LENGTH_SHORT).show();
            }
        });

        btnShare.setOnClickListener(v -> {
            String result = textResult.getText().toString();
            if (!result.isEmpty()) {
                Intent shareIntent = new Intent(Intent.ACTION_SEND);
                shareIntent.setType("text/plain");
                shareIntent.putExtra(Intent.EXTRA_TEXT, result);
                startActivity(Intent.createChooser(shareIntent, "Share hashtags"));
            }
        });

        btnReset.setOnClickListener(v -> {
            keywordInput.setText("");
            textResult.setText("");
            btnCopy.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
        });
    }

    // Dummy hashtag generator - replace with your own logic or API
    private String generateHashtags(String keyword) {
        keyword = keyword.replaceAll("\\s+", "");
        return "#" + keyword + " #" + keyword + "life #" + keyword + "community #insta" + keyword
                + " #" + keyword + "love #" + keyword + "vibes #" + keyword + "daily";
    }
}