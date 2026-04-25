package com.example.agecalculator;

import android.app.DatePickerDialog;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private TextView tvSelectedDate;
    private int birthYear, birthMonth, birthDay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setGravity(Gravity.CENTER);
        mainLayout.setPadding(50, 50, 50, 50);
        
        GradientDrawable gradient = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{Color.parseColor("#667eea"), Color.parseColor("#764ba2")}
        );
        mainLayout.setBackground(gradient);
        
        TextView title = new TextView(this);
        title.setText("🎂 حاسبة العمر");
        title.setTextSize(28);
        title.setTextColor(Color.WHITE);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 0, 0, 50);
        mainLayout.addView(title);
        
        LinearLayout dateContainer = new LinearLayout(this);
        dateContainer.setOrientation(LinearLayout.VERTICAL);
        dateContainer.setBackgroundColor(Color.WHITE);
        dateContainer.setPadding(30, 20, 30, 20);
        dateContainer.setElevation(10);
        
        TextView labelDate = new TextView(this);
        labelDate.setText("📅 تاريخ الميلاد:");
        labelDate.setTextSize(18);
        labelDate.setTextColor(Color.parseColor("#333333"));
        labelDate.setPadding(0, 0, 0, 10);
        dateContainer.addView(labelDate);
        
        Button btnSelectDate = new Button(this);
        btnSelectDate.setText("اضغط لاختيار التاريخ");
        btnSelectDate.setTextSize(16);
        btnSelectDate.setBackgroundColor(Color.parseColor("#667eea"));
        btnSelectDate.setTextColor(Color.WHITE);
        btnSelectDate.setPadding(20, 15, 20, 15);
        dateContainer.addView(btnSelectDate);
        
        tvSelectedDate = new TextView(this);
        tvSelectedDate.setText("لم يتم الاختيار بعد");
        tvSelectedDate.setTextSize(14);
        tvSelectedDate.setTextColor(Color.GRAY);
        tvSelectedDate.setPadding(0, 15, 0, 0);
        tvSelectedDate.setGravity(Gravity.CENTER);
        dateContainer.addView(tvSelectedDate);
        
        mainLayout.addView(dateContainer);
        
        Button btnCalculate = new Button(this);
        btnCalculate.setText("احسب العمر");
        btnCalculate.setTextSize(18);
        btnCalculate.setBackgroundColor(Color.parseColor("#FF5722"));
        btnCalculate.setTextColor(Color.WHITE);
        btnCalculate.setPadding(30, 20, 30, 20);
        btnCalculate.setAllCaps(false);
        
        LinearLayout.LayoutParams btnParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        btnParams.setMargins(0, 30, 0, 30);
        btnCalculate.setLayoutParams(btnParams);
        mainLayout.addView(btnCalculate);
        
        tvResult = new TextView(this);
        tvResult.setText("✨ أدخل تاريخ ميلادك");
        tvResult.setTextSize(16);
        tvResult.setGravity(Gravity.CENTER);
        tvResult.setPadding(30, 30, 30, 30);
        tvResult.setBackgroundColor(Color.WHITE);
        tvResult.setTextColor(Color.parseColor("#333333"));
        mainLayout.addView(tvResult);
        
        TextView info = new TextView(this);
        info.setText("💡 سيتم حساب عمرك بالسنوات والشهور والأيام");
        info.setTextSize(12);
        info.setTextColor(Color.parseColor("#DDDDDD"));
        info.setGravity(Gravity.CENTER);
        info.setPadding(0, 30, 0, 0);
        mainLayout.addView(info);
        
        setContentView(mainLayout);
        
        Calendar today = Calendar.getInstance();
        birthYear = today.get(Calendar.YEAR) - 20;
        birthMonth = today.get(Calendar.MONTH);
        birthDay = today.get(Calendar.DAY_OF_MONTH);
        tvSelectedDate.setText(birthYear + "-" + (birthMonth + 1) + "-" + birthDay);
        
        btnSelectDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
        
        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateAge();
            }
        });
    }
    
    private void showDatePickerDialog() {
        Calendar cal = Calendar.getInstance();
        int year = cal.get(Calendar.YEAR);
        int month = cal.get(Calendar.MONTH);
        int day = cal.get(Calendar.DAY_OF_MONTH);
        
        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
            new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    birthYear = year;
                    birthMonth = month;
                    birthDay = dayOfMonth;
                    tvSelectedDate.setText(year + "-" + (month + 1) + "-" + dayOfMonth);
                }
            }, year, month, day);
        
        datePickerDialog.show();
    }
    
    private void calculateAge() {
        Calendar today = Calendar.getInstance();
        Calendar birthDate = Calendar.getInstance();
        birthDate.set(birthYear, birthMonth, birthDay);
        
        if (birthDate.after(today)) {
            tvResult.setText("❌ تاريخ الميلاد لا يمكن أن يكون في المستقبل");
            tvResult.setBackgroundColor(Color.parseColor("#FFEEEE"));
            tvResult.setTextColor(Color.parseColor("#CC3333"));
            return;
        }
        
        int years = today.get(Calendar.YEAR) - birthDate.get(Calendar.YEAR);
        int months = today.get(Calendar.MONTH) - birthDate.get(Calendar.MONTH);
        int days = today.get(Calendar.DAY_OF_MONTH) - birthDate.get(Calendar.DAY_OF_MONTH);
        
        if (days < 0) {
            months--;
            Calendar tempCal = Calendar.getInstance();
            tempCal.set(today.get(Calendar.YEAR), today.get(Calendar.MONTH), 1);
            tempCal.add(Calendar.DAY_OF_MONTH, -1);
            days += tempCal.get(Calendar.DAY_OF_MONTH);
        }
        
        if (months < 0) {
            years--;
            months += 12;
        }
        
        long timeDiff = today.getTimeInMillis() - birthDate.getTimeInMillis();
        long totalDays = timeDiff / (1000 * 60 * 60 * 24);
        
        String result = "🎉 عمرك الآن:\n\n" +
                       "📆 " + years + " سنة\n" +
                       "📅 " + months + " شهر\n" +
                       "🌟 " + days + " يوم\n\n" +
                       "━━━━━━━━━━━━━━\n" +
                       "🗓️ إجمالي الأيام: " + totalDays + " يوم";
        
        tvResult.setText(result);
        tvResult.setBackgroundColor(Color.parseColor("#E8F5E9"));
        tvResult.setTextColor(Color.parseColor("#2E7D32"));
    }
}