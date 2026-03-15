package com.tuempresa.farmaregistro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SummaryActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_summary);

        TextView tvName = findViewById(R.id.tvSummaryName);
        TextView tvEmail = findViewById(R.id.tvSummaryEmail);
        TextView tvService = findViewById(R.id.tvSummaryService);
        Button btnBack = findViewById(R.id.btnBack);

        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String name = extras.getString("USER_NAME", "");
            String email = extras.getString("USER_EMAIL", "");
            String service = extras.getString("USER_SERVICE", "");

            tvName.setText(getString(R.string.summary_name, name));
            tvEmail.setText(getString(R.string.summary_email, email));
            tvService.setText(getString(R.string.summary_service, service));
        }

        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SummaryActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });
    }
}