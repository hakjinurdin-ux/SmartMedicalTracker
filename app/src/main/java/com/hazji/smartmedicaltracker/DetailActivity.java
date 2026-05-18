package com.hazji.smartmedicaltracker;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_detail), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView tvPatientName = findViewById(R.id.tv_patient_name);
        TextView tvDeviceType = findViewById(R.id.tv_device_type);
        TextView tvMeasurementValue = findViewById(R.id.tv_measurement_value);
        TextView tvStatus = findViewById(R.id.tv_status);

        MedicalRecord record = getIntent().getParcelableExtra("EXTRA_MEDICAL_RECORD");

        if (record != null) {
            tvPatientName.setText("Nama Pasien: " + record.getPatientName());
            tvDeviceType.setText("Alat: " + record.getDeviceType());
            tvMeasurementValue.setText("Nilai: " + record.getMeasurementValue());
            tvStatus.setText("Status: " + record.getStatus());
        }
    }
}
