package com.tuempresa.farmaregistro;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FormActivity extends AppCompatActivity {

    private EditText etName, etEmail;
    private RadioGroup rgService;
    private CheckBox cbTerms;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        rgService = findViewById(R.id.rgService);
        cbTerms = findViewById(R.id.cbTerms);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        Button btnExit = findViewById(R.id.btnExit);

        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validateForm()) {
                    String name = etName.getText().toString();
                    String email = etEmail.getText().toString();
                    int selectedId = rgService.getCheckedRadioButtonId();
                    RadioButton rbSelected = findViewById(selectedId);
                    String service = rbSelected.getText().toString();

                    Intent intent = new Intent(FormActivity.this, SummaryActivity.class);
                    intent.putExtra("USER_NAME", name);
                    intent.putExtra("USER_EMAIL", email);
                    intent.putExtra("USER_SERVICE", service);
                    startActivity(intent);
                }
            }
        });

        btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Finaliza todas las actividades y cierra la app
                finishAffinity();
                System.exit(0);
            }
        });
    }

    private boolean validateForm() {
        if (etName.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, getString(R.string.error_name), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (etEmail.getText().toString().trim().isEmpty()) {
            Toast.makeText(this, getString(R.string.error_email), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (rgService.getCheckedRadioButtonId() == -1) {
            Toast.makeText(this, getString(R.string.error_service), Toast.LENGTH_SHORT).show();
            return false;
        }
        if (!cbTerms.isChecked()) {
            Toast.makeText(this, getString(R.string.error_terms), Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }
}