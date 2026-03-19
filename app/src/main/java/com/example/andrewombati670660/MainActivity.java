package com.example.andrewombati670660;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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

        EditText etPrincipal = findViewById(R.id.etPrincipal);
        EditText etRate = findViewById(R.id.etRate);
        EditText etTime = findViewById(R.id.etTime);
        TextView tvInterest = findViewById(R.id.tvInterest);
        TextView tvOutput = findViewById(R.id.tvOutput);
        Button btnSave = findViewById(R.id.btnSave);

        SQLiteDatabase db = openOrCreateDatabase("LoanDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS loans " +
                "(id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "principal REAL, rate REAL, time_period REAL, interest REAL)");

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


                float principal = Float.parseFloat(etPrincipal.getText().toString());
                float rate = Float.parseFloat(etRate.getText().toString());
                float time = Float.parseFloat(etTime.getText().toString());


                float interest = (principal * rate * time) / 100;


                tvInterest.setText("Interest Payable: " + interest);


                db.execSQL("INSERT INTO loans (principal, rate, time_period, interest) VALUES (" +
                        principal + ", " + rate + ", " + time + ", " + interest + ")");


                Cursor cursor = db.rawQuery("SELECT * FROM loans", null);
                StringBuffer sb = new StringBuffer();
                while (cursor.moveToNext()) {
                    sb.append("P: " + cursor.getFloat(1));
                    sb.append(" | R: " + cursor.getFloat(2));
                    sb.append(" | T: " + cursor.getFloat(3));
                    sb.append(" | I: " + cursor.getFloat(4));
                    sb.append("\n");
                }
                cursor.close();


                tvOutput.setText(sb.toString());

                Toast.makeText(getApplicationContext(), "Saved!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}