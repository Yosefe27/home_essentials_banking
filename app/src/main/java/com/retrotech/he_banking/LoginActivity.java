package com.retrotech.he_banking;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.telephony.TelephonyManager;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email, password;
    CheckBox checkBox;
    TextView signin;
    TextView signup;
    String str_device_id, login_status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.email);
        password = findViewById(R.id.login_password);
        checkBox = findViewById(R.id.stay_logged_in);
        signin = findViewById(R.id.btn_login);
        signup = findViewById(R.id.sign_up_text);

        try {
            final TelephonyManager tm = (TelephonyManager) getBaseContext().getSystemService(Context.TELEPHONY_SERVICE);
            str_device_id = "dummy_device"; // just placeholder
        } catch (SecurityException e) {
            str_device_id = "unknown_device";
        }

        // Input filter to block certain characters
        InputFilter filter = new InputFilter() {
            public CharSequence filter(CharSequence source, int start, int end,
                                       Spanned dest, int dstart, int dend) {
                char[] chars = {'\'', '"', '\\', '*', '(', ')', '<', '>', '?', '!', ' ', '+', '-', ';', ','};
                for (int i = start; i < end; i++) {
                    if (new String(chars).contains(String.valueOf(source.charAt(i)))) {
                        return "";
                    }
                }
                return null;
            }
        };
        email.setFilters(new InputFilter[]{filter});
        password.setFilters(new InputFilter[]{filter});

        signup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
                finish();
            }
        });

        signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (checkBox.isChecked()) {
                    login_status = "1";
                } else {
                    login_status = "0";
                }
                String str_email_address = email.getText().toString().trim();
                String str_password = password.getText().toString().trim();
                if (str_email_address.isEmpty() || str_password.isEmpty()) {
                    errorDialog("Please Ensure All Fields are Filled");
                } else {
                    startLogin(str_email_address, str_password, str_device_id);
                }
            }
        });
    }

    private void startLogin(final String email_address, final String password, final String device_id) {
        String role = null;
        String name = null;

        // Hardcoded accounts
        if (email_address.equals("facilitator") && password.equals("1234")) {
            role = "Facilitator";
            name = "Facilitator User";
        } else if (email_address.equals("writer") && password.equals("1234")) {
            role = "Book Writer";
            name = "Writer User";
        } else if (email_address.equals("member") && password.equals("1234")) {
            role = "Ordinary Member";
            name = "Member User";
        }

        if (role != null) {
            // Save fake login details into SharedPreferences
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
            SharedPreferences.Editor editor = preferences.edit();

            editor.putString("pref_login_status", login_status);
            editor.putString("login_status", login_status);
            editor.putString("name", name);
            editor.putString(Constants.GROUP_ID, "1"); // dummy group id
            editor.putString("id", "101"); // dummy user id
            editor.putString("user_role", role); // dynamic based on login
            editor.putString(Constants.GROUP_NAME, "Test Group");
            editor.putString("a", "dummy_value");
            editor.apply();

            // Go to MainActivity
            Intent intent = new Intent(getApplicationContext(), MainActivity.class);
            finish();
            startActivity(intent);

        } else {
            errorDialog("Invalid credentials.\nTry:\nfacilitator / 1234\nwriter / 1234\nmember / 1234");
        }
    }

    public void errorDialog(String error_text) {
        ViewGroup viewGroup = findViewById(android.R.id.content);
        final TextView main_text;
        final Button btn_ok;
        final LinearLayout linear_buttons;

        final View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_error, viewGroup, false);
        btn_ok = dialogView.findViewById(R.id.btn_ok);
        main_text = dialogView.findViewById(R.id.main_text);
        linear_buttons = dialogView.findViewById(R.id.linear_buttons);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        final AlertDialog reportsAlert = builder.create();
        if (reportsAlert.getWindow() != null)
            reportsAlert.getWindow().getAttributes().windowAnimations = R.style.SlidingDialogAnimation;

        reportsAlert.show();
        reportsAlert.getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        btn_ok.setVisibility(View.VISIBLE);
        linear_buttons.setVisibility(View.GONE);
        reportsAlert.setCancelable(false);
        reportsAlert.setCanceledOnTouchOutside(false);

        main_text.setText(error_text);

        btn_ok.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                reportsAlert.dismiss();
            }
        });
    }
}
