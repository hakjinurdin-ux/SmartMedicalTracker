package com.hazji.smartmedicaltracker;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etPatientName, etMeasurementValue;
    private RadioGroup rgDeviceType;
    private Button btnProcess;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etPatientName = findViewById(R.id.et_patient_name);
        etMeasurementValue = findViewById(R.id.et_measurement_value);
        rgDeviceType = findViewById(R.id.rg_device_type);
        btnProcess = findViewById(R.id.btn_process);

        btnProcess.setOnClickListener(v -> processAndSend());
    }

    private void processAndSend() {
        String patientName = etPatientName.getText().toString().trim();
        String measurementStr = etMeasurementValue.getText().toString().trim();
        int selectedDeviceId = rgDeviceType.getCheckedRadioButtonId();

        if (TextUtils.isEmpty(patientName) || TextUtils.isEmpty(measurementStr) || selectedDeviceId == -1) {
            Toast.makeText(this, "Mohon lengkapi semua input", Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton rbSelected = findViewById(selectedDeviceId);
        String deviceType = rbSelected.getText().toString();
        double measurementValue;
        try {
            measurementValue = Double.parseDouble(measurementStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Nilai tidak valid", Toast.LENGTH_SHORT).show();
            return;
        }

        String status = "Normal";

        if (deviceType.equals("Termometer Digital")) {
            if (measurementValue > 37.5) {
                status = "Anomali";
            }
        } else if (deviceType.equals("Oksimeter")) {
            if (measurementValue < 95) {
                status = "Anomali";
            }
        } else if (deviceType.equals("Tensimeter")) {
            if (measurementValue > 130) {
                status = "Anomali";
            }
        }

        MedicalRecord record = new MedicalRecord(patientName, deviceType, measurementValue, status);

        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra("EXTRA_MEDICAL_RECORD", record);
        startActivity(intent);
    }
}