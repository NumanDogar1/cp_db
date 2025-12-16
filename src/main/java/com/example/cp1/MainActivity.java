package com.example.cp1;
import com.example.cp1.DBHelper;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    LinearLayout layoutSignup, layoutSignin, layoutReset;

    // Sign Up fields
    EditText etEmailSignup, etUsernameSignup, etBranch, etDob, etPasswordSignup;
    Button btnSignup;

    // Sign In fields
    EditText etUsernameSignin, etPasswordSignin;
    Button btnSignin, btnDeleteAcc, btnForgetPass;

    // Reset fields
    EditText etEmailReset, etNewPassword;
    Button btnDeleteReset, btnReset;

    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DBHelper(this);

        // Spinner + Layouts
        spinner = findViewById(R.id.spinnerScreens);
        layoutSignup = findViewById(R.id.layoutSignup);
        layoutSignin = findViewById(R.id.layoutSignin);
        layoutReset = findViewById(R.id.layoutReset);

        // Sign Up
        etEmailSignup = findViewById(R.id.etEmailSignup);
        etUsernameSignup = findViewById(R.id.etUsernameSignup);
        etBranch = findViewById(R.id.etBranch);
        etDob = findViewById(R.id.etDob);
        etPasswordSignup = findViewById(R.id.etPasswordSignup);
        btnSignup = findViewById(R.id.btnSignup);

        // Sign In
        etUsernameSignin = findViewById(R.id.etUsernameSignin);
        etPasswordSignin = findViewById(R.id.etPasswordSignin);
        btnSignin = findViewById(R.id.btnSignin);
        btnDeleteAcc = findViewById(R.id.btnDeleteAcc);
        btnForgetPass = findViewById(R.id.btnForgetPass);

        // Reset
        etEmailReset = findViewById(R.id.etEmailReset);
        etNewPassword = findViewById(R.id.etNewPassword);
        btnDeleteReset = findViewById(R.id.btnDeleteReset);
        btnReset = findViewById(R.id.btnReset);

        // Spinner logic
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                layoutSignup.setVisibility(View.GONE);
                layoutSignin.setVisibility(View.GONE);
                layoutReset.setVisibility(View.GONE);

                if (position == 0) layoutSignup.setVisibility(View.VISIBLE);
                else if (position == 1) layoutSignin.setVisibility(View.VISIBLE);
                else if (position == 2) layoutReset.setVisibility(View.VISIBLE);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });

        // Sign Up button
        btnSignup.setOnClickListener(v -> {
            boolean inserted = dbHelper.insertUser(
                    etEmailSignup.getText().toString(),
                    etUsernameSignup.getText().toString(),
                    etBranch.getText().toString(),
                    etDob.getText().toString(),
                    etPasswordSignup.getText().toString()
            );
            Toast.makeText(this, inserted ? "User Registered" : "Error", Toast.LENGTH_SHORT).show();
        });

        // Sign In button
        btnSignin.setOnClickListener(v -> {
            boolean valid = dbHelper.checkUser(
                    etUsernameSignin.getText().toString(),
                    etPasswordSignin.getText().toString()
            );
            Toast.makeText(this, valid ? "Login Success" : "Invalid Credentials", Toast.LENGTH_SHORT).show();
        });

        // Delete Account button
        btnDeleteAcc.setOnClickListener(v -> {
            boolean deleted = dbHelper.deleteUser(etUsernameSignin.getText().toString());
            Toast.makeText(this, deleted ? "Account Deleted" : "Not Found", Toast.LENGTH_SHORT).show();
        });

        // Forget Password button → switch to Reset layout
        btnForgetPass.setOnClickListener(v -> spinner.setSelection(2));

        // Reset buttons
        btnDeleteReset.setOnClickListener(v -> {
            boolean deleted = dbHelper.deleteUser(etEmailReset.getText().toString());
            Toast.makeText(this, deleted ? "Deleted by Email" : "Not Found", Toast.LENGTH_SHORT).show();
        });

        btnReset.setOnClickListener(v -> {
            boolean reset = dbHelper.resetPassword(
                    etEmailReset.getText().toString(),
                    etNewPassword.getText().toString()
            );
            Toast.makeText(this, reset ? "Password Reset" : "Email Not Found", Toast.LENGTH_SHORT).show();
        });
    }
}
