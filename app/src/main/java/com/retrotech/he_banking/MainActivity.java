package com.retrotech.he_banking;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.retrotech.he_banking.adapters.MainActivityAdapter;
import com.retrotech.he_banking.models.MainActivityModel;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.navigation.NavigationView;

import java.util.ArrayList;
import java.util.List;

@SuppressWarnings("ALL")
public class MainActivity extends AppCompatActivity {

    String str_a, str_name, str_user_role;
    DrawerLayout drawer;
    NavigationView navigationView;
    BottomNavigationView bottomNavigationView;
    FloatingActionButton btn_profile;
    String group_name;
    String group_id;
    String user_name;
    String role;

    ArrayList<MainActivityModel> models = new ArrayList<>();
    RecyclerView recyclerView;
    MainActivityAdapter mainActivityAdapter;
    TextView txt_welcome; // 🔹 Added for welcome banner

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btn_profile = findViewById(R.id.btn_profile);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
        }

        // 🔹 Welcome TextView
        txt_welcome = findViewById(R.id.txt_welcome);
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        str_name = preferences.getString("name", "User");
        str_user_role = preferences.getString("user_role", "Member");

        // Show welcome message
        txt_welcome.setText("Welcome " + str_name + " (" + str_user_role + ")");

        // RecyclerView setup
        recyclerView = findViewById(R.id.mainRecycler);
        models = (ArrayList<MainActivityModel>) getData();
        mainActivityAdapter = new MainActivityAdapter(models, getBaseContext());
        RecyclerView.LayoutManager layoutManager = new GridLayoutManager(MainActivity.this, 3);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(mainActivityAdapter);

        btn_profile.setOnClickListener(v -> {
            if (str_user_role.equals("Facilitator")) {
                Intent intent = new Intent(getApplicationContext(), FacilitatorProfileActivity.class);
                startActivity(intent);
                finish();
            } else {
                Intent intent = new Intent(getApplicationContext(), MemberProfileActivity.class);
                startActivity(intent);
                finish();
            }
        });

        mainActivityAdapter.setClickListener(v -> {
            int position = recyclerView.getChildLayoutPosition(v);
            MainActivityModel mainActivityModel = models.get(position);
            int card = mainActivityModel.getCardNumber();
            Bundle bundle = new Bundle();
            switch (card) {
                case 1:
                    Intent bookAdmin = new Intent(getBaseContext(), BookWriterAdminDashboard.class);
                    bundle.putString(Constants.GROUP_NAME, group_name);
                    bundle.putString(Constants.GROUP_ID, group_id);
                    bundle.putString(Constants.USER_NAME, user_name);
                    bookAdmin.putExtras(bundle);
                    startActivity(bookAdmin);
                    finish();
                    break;
                case 2:
                    Intent bookSaving = new Intent(getBaseContext(), BookWriterSavingsOptionsDashboard.class);
                    bundle.putString(Constants.GROUP_NAME, group_name);
                    bundle.putString(Constants.GROUP_ID, group_id);
                    bundle.putString(Constants.USER_NAME, user_name);
                    bookSaving.putExtras(bundle);
                    startActivity(bookSaving);
                    finish();
                    break;
                case 3:
                    Intent bookLoan = new Intent(getBaseContext(), BookWriterLoanRequestDashboard.class);
                    startActivity(bookLoan);
                    finish();
                    break;
                case 4:
                    Intent bookRepayment = new Intent(getBaseContext(), BookWriterRepaymentDashboard.class);
                    startActivity(bookRepayment);
                    finish();
                    break;
                case 5:
                    Intent bookFines = new Intent(getBaseContext(), BookWriterFinesDashboard.class);
                    startActivity(bookFines);
                    finish();
                    break;
                case 6:
                    Intent bookSocial = new Intent(getBaseContext(), BookWriterSocialDashboard.class);
                    startActivity(bookSocial);
                    finish();
                    break;
                case 7:
                    Intent bookRegister = new Intent(getBaseContext(), BookWriterMemberRegisterDashboard.class);
                    startActivity(bookRegister);
                    finish();
                    break;
                case 8:
                    Intent groupAdmin = new Intent(getBaseContext(), FacilitatorGroupAdminDashboard.class);
                    startActivity(groupAdmin);
                    finish();
                    break;
                case 9:
                    Intent groupSaving = new Intent(getBaseContext(), ViewGroupSavingsFacilitatorActivity.class);
                    startActivity(groupSaving);
                    finish();
                    break;
                case 10:
                    Intent groupLoan = new Intent(getBaseContext(), ViewLoanFacilitatorActivity.class);
                    startActivity(groupLoan);
                    finish();
                    break;
                case 11:
                    Intent groupRepayments = new Intent(getBaseContext(), ViewRepaymentFacilitatorActivity.class);
                    startActivity(groupRepayments);
                    finish();
                    break;
                case 12:
                    Intent groupFines = new Intent(getBaseContext(), ViewFinesFacilitatorActivity.class);
                    startActivity(groupFines);
                    finish();
                    break;
                case 13:
                    Intent facilitatorRegister = new Intent(getApplicationContext(), FacilitatorRegisterActivity.class);
                    startActivity(facilitatorRegister);
                    finish();
                    break;
                case 14:
                    Intent groupSocial = new Intent(getBaseContext(), ViewSocialFundFacilitatorActivity.class);
                    startActivity(groupSocial);
                    finish();
                    break;
                case 15:
                    Intent ordinaryMembers = new Intent(getBaseContext(), OrdinaryMembersActivity.class);
                    startActivity(ordinaryMembers);
                    finish();
                    break;
                case 16:
                    Intent ordinarySavingDashboard = new Intent(getBaseContext(), OrdinaryMemberSavingsDashboard.class);
                    startActivity(ordinarySavingDashboard);
                    finish();
                    break;
                case 17:
                    Intent ordinaryLoanDashboard = new Intent(getBaseContext(), OrdinaryMemberLoanRequestDashboard.class);
                    startActivity(ordinaryLoanDashboard);
                    finish();
                    break;
                case 18:
                    Intent ordinaryRepaymentDashboard = new Intent(getBaseContext(), OrdinaryMemberRepaymentDashboard.class);
                    startActivity(ordinaryRepaymentDashboard);
                    finish();
                    break;
                case 19:
                    Intent ordinaryFines = new Intent(getBaseContext(), ViewTotalFineOrdinaryMemberActivity.class);
                    startActivity(ordinaryFines);
                    finish();
                    break;
                case 21:
                    Intent ordinarySocialDashboard = new Intent(getBaseContext(), OrdinaryMemberSocialFundDashboard.class);
                    startActivity(ordinarySocialDashboard);
                    finish();
                    break;
                case 22:
                    Intent attendance_register = new Intent(getBaseContext(), OrdinaryMemberViewRegister.class);
                    startActivity(attendance_register);
                    finish();
                    break;
            }
        });

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            switch (item.getItemId()) {
                case R.id.action_profile:
                    str_user_role = preferences.getString("user_role", "");
                    if (str_user_role.equals("Facilitator")) {
                        Intent intent = new Intent(MainActivity.this, FacilitatorProfileActivity.class);
                        startActivity(intent);
                        finish();
                    } else {
                        Intent intent = new Intent(MainActivity.this, MemberProfileActivity.class);
                        startActivity(intent);
                        finish();
                    }
                    return true;
            }
            return false;
        });
    }

    public void dialogLogout() {
        ViewGroup viewGroup = findViewById(android.R.id.content);
        TextView btn_yes, btn_no;
        final View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_logout, viewGroup, false);
        btn_yes = dialogView.findViewById(R.id.btn_yes);
        btn_no = dialogView.findViewById(R.id.btn_no);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(dialogView);
        final AlertDialog reportsAlert = builder.create();
        if (reportsAlert.getWindow() != null)
            reportsAlert.getWindow().getAttributes().windowAnimations = R.style.SlidingDialogAnimation;

        reportsAlert.show();
        reportsAlert.getWindow().setBackgroundDrawableResource(android.R.color.white);
        btn_no.setOnClickListener(view -> reportsAlert.dismiss());
        btn_yes.setOnClickListener(view -> {
            SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("pref_login_status", "0");
            editor.apply();
            reportsAlert.dismiss();
            finish();
            Intent intent = new Intent(getApplicationContext(), SplashActivity.class);
            startActivity(intent);
        });
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_tool_bar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                if (str_user_role.equals("Facilitator")) {
                    Intent intent = new Intent(MainActivity.this, FacilitatorProfileActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(MainActivity.this, MemberProfileActivity.class);
                    startActivity(intent);
                    finish();
                }
                return true;
            case R.id.action_logout:
                dialogLogout();
                break;
            case R.id.action_member_profile:
                if (str_user_role.equals("Facilitator")) {
                    Intent intent = new Intent(MainActivity.this, FacilitatorProfileActivity.class);
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(MainActivity.this, MemberProfileActivity.class);
                    startActivity(intent);
                    finish();
                }
                break;
        }
        return super.onOptionsItemSelected(item);
    }

    private List<MainActivityModel> getData() {
        ArrayList<MainActivityModel> mainModel = new ArrayList<>();
        SharedPreferences preferences = PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
        str_a = preferences.getString("a", "");
        str_name = preferences.getString("name", "");
        str_user_role = preferences.getString("user_role", "");

        if (str_user_role.equals("Book Writer")) {
            mainModel.add(new MainActivityModel("Member Admin", R.drawable.ic_admin, R.color.container_color, 1));
            mainModel.add(new MainActivityModel("Savings", R.drawable.ic_saving, R.color.container_color, 2));
            mainModel.add(new MainActivityModel("Loan Requests", R.drawable.ic_loan, R.color.container_color, 3));
            mainModel.add(new MainActivityModel("Repayments", R.drawable.ic_payments, R.color.container_color, 4));
            mainModel.add(new MainActivityModel("Fines", R.drawable.ic_fine, R.color.container_color, 5));
            mainModel.add(new MainActivityModel("Social Funds", R.drawable.ic_social_fund, R.color.container_color, 6));
            mainModel.add(new MainActivityModel("Member Register", R.drawable.ic_register, R.color.container_color, 7));
        } else if (str_user_role.equals("Facilitator")) {
            mainModel.add(new MainActivityModel("Group Admin", R.drawable.ic_admin, R.color.container_color, 8));
            mainModel.add(new MainActivityModel("Group Savings", R.drawable.ic_saving, R.color.container_color, 9));
            mainModel.add(new MainActivityModel("Group Loans", R.drawable.ic_loan, R.color.container_color, 10));
            mainModel.add(new MainActivityModel("Repayment", R.drawable.ic_payments, R.color.container_color, 11));
            mainModel.add(new MainActivityModel("Group Fines", R.drawable.ic_fine, R.color.container_color, 12));
            mainModel.add(new MainActivityModel("Member Register", R.drawable.ic_register, R.color.container_color, 13));
            mainModel.add(new MainActivityModel("Social Funds", R.drawable.ic_social_fund, R.color.container_color, 14));
        } else {
            mainModel.add(new MainActivityModel("Deposits", R.drawable.ic_member, R.color.container_color, 15));
            mainModel.add(new MainActivityModel("Withdraws", R.drawable.ic_saving, R.color.container_color, 16));
            mainModel.add(new MainActivityModel("Transfers", R.drawable.ic_loan, R.color.container_color, 17));
            mainModel.add(new MainActivityModel("Transactions", R.drawable.ic_payments, R.color.container_color, 18));
            mainModel.add(new MainActivityModel("Loans", R.drawable.ic_fine, R.color.container_color, 19));
            mainModel.add(new MainActivityModel("Other Services", R.drawable.ic_social_fund, R.color.container_color, 21));
            //mainModel.add(new MainActivityModel("Profile", R.drawable.ic_register, R.color.container_color, 22));
        }
        return mainModel;
    }

    @Override
    public void onBackPressed() {
        if (str_user_role.equals("Facilitator")) {
            Intent intent = new Intent(getApplicationContext(), FacilitatorProfileActivity.class);
            startActivity(intent);
            finish();
        } else {
            Intent intent = new Intent(getApplicationContext(), MemberProfileActivity.class);
            startActivity(intent);
            finish();
        }
    }
}
