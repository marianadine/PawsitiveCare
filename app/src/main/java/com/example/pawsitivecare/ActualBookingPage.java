package com.example.pawsitivecare;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.Spanned;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

public class ActualBookingPage extends AppCompatActivity {
    String [] time = {"10:00 am - 11:00 am", "1:00 pm - 2:00 pm", "4:00 pm - 5:00 pm"};
    String [] service = {"Parasite Prevention", "Grooming", "Spaying and Neutering Services", "X-ray/Ultrasound", "Dental Care Services",
            "Rabies Vaccination Services", "Therapeutic Massage Services", "Animal Chiropractic", "Nutritional Counseling Session", "Allergy Testing Process"};

    TextView sfee, tfee;
    Button bookbtn;

    String selectedItem, item;

    public static ArrayList<String> bookedDateTimeSet;

    TextInputEditText nameinput, numberinput, dateinput;
    AutoCompleteTextView autoComplete, autoComplete2;
    TextInputLayout date;

    private String blockCharacterSet = "~#^|$%&*!+×÷=/_€£¥₩@()-':;,?`<>{}[]¡¿";

    private InputFilter filter = new InputFilter() {

        @Override
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {

            if (source != null && blockCharacterSet.contains(("" + source))) {
                return "";
            }
            return null;
        }
    };

    private static final int REQUEST_CODE_BOOKING = 1; // Define a request code

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == REQUEST_CODE_BOOKING) {
            if (resultCode == RESULT_OK) {
                // Booking is done, clear the TextInputEditText
                nameinput.setText("");
                numberinput.setText("");
                dateinput.setText("");
                autoComplete.setText("");
                autoComplete2.setText("");
                sfee.setText("PHP");
                tfee.setText("PHP");
            }
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_actual_booking_page);

        nameinput = findViewById(R.id.nameinput);
        nameinput.setFilters(new InputFilter[] { filter });

        date = findViewById(R.id.date);
        date.setEndIconOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Execute your function here
                Calendar currentDate = Calendar.getInstance();
                showDatePickerDialog(currentDate);            }
        });

        // ------------------------------------------------------------------------------------- //

        sfee = findViewById(R.id.sfee);
        tfee = findViewById(R.id.tfee);

        autoComplete = findViewById(R.id.timeinput);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, R.layout.items, R.id.item, time);
        autoComplete.setAdapter(adapter);

        autoComplete.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                item = adapterView.getItemAtPosition(i).toString();
            }
        });

        autoComplete2 = findViewById(R.id.serviceinput);
        ArrayAdapter <String> adapter2 = new ArrayAdapter<>(this, R.layout.items, R.id.item, service);
        autoComplete2.setAdapter(adapter2);

        autoComplete2.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                selectedItem = (String) parent.getItemAtPosition(position);

                if (position == 0) {
                    sfee.setText("PHP 500");
                    int servicefee = 500;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 1) {
                    sfee.setText("PHP 300");
                    int servicefee = 300;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 2) {
                    sfee.setText("PHP 2000");
                    int servicefee = 2000;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 3) {
                    sfee.setText("PHP 1500");
                    int servicefee = 1500;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 4) {
                    sfee.setText("PHP 800");
                    int servicefee = 800;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 5) {
                    sfee.setText("PHP 300");
                    int servicefee = 300;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 6) {
                    sfee.setText("PHP 400");
                    int servicefee = 400;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 7) {
                    sfee.setText("PHP 1000");
                    int servicefee = 1000;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 8) {
                    sfee.setText("PHP 700");
                    int servicefee = 700;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                } else if (position == 9) {
                    sfee.setText("PHP 1200");
                    int servicefee = 1200;
                    int totalfee = servicefee + 50;

                    tfee.setText("PHP " + totalfee);

                }
            }
        });

        // ------------------------------------------------------------------------------------- //

        bookbtn = findViewById(R.id.bookbtnproceed);

        nameinput = findViewById(R.id.nameinput);
        numberinput = findViewById(R.id.numberinput);
        dateinput = findViewById(R.id.dateinput);

        bookedDateTimeSet = new ArrayList<>();

        bookbtn.setOnClickListener(view -> {
            String nameinput2 = nameinput.getText().toString();
            String numberinput2 = numberinput.getText().toString();
            String numberw0 = "0" + numberinput2;
            String datebooked = getCurrentDate();
            String appdate = dateinput.getText().toString();
            String timebooked = item;

            String dateandtime = appdate + " " + timebooked;

            String servicebooked = selectedItem;
            String sfee2 = sfee.getText().toString();
            String tfee2 = tfee.getText().toString();

            if (nameinput2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Please input your full name. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (nameinput2.length() > 25) {
                Toast.makeText(getApplicationContext(), "25-Character Limit. Please put your First and Last name only. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (numberinput2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Please input your phone number. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (numberinput2.length() != 10) {
                Toast.makeText(getApplicationContext(), "Invalid phone number, please try again. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (appdate.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Please select your date of appointment. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (item == null) {
                Toast.makeText(getApplicationContext(), "Please select your time of appointment. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (selectedItem == null) {
                Toast.makeText(getApplicationContext(), "Please select the type of service. Thank you!", Toast.LENGTH_SHORT).show();
            } else if (bookedDateTimeSet.contains(dateandtime)) {
                Toast.makeText(getApplicationContext(), "This date and time is already booked. Please choose another. Thank you!", Toast.LENGTH_SHORT).show();
            } else {
                Intent in = new Intent(ActualBookingPage.this, Receipt.class);
                in.putExtra("Name", nameinput2);
                in.putExtra("Number", numberw0);
                in.putExtra("DateBooked", datebooked);
                in.putExtra("AppDate", appdate);
                in.putExtra("TimeBooked", timebooked);
                in.putExtra("ServiceBooked", servicebooked);
                in.putExtra("ServiceFee", sfee2);
                in.putExtra("TotalFee", tfee2);

                startActivityForResult(in, REQUEST_CODE_BOOKING);
                Toast.makeText(getApplicationContext(), "Please check the details before saving. Thank you!", Toast.LENGTH_LONG).show();

                bookedDateTimeSet.add(dateandtime);
            }
        });
    }

    private void showDatePickerDialog(Calendar currentDate) {
        Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                        calendar.set(year, monthOfYear, dayOfMonth);
                        // Format the selected date
                        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
                        if (dayOfWeek == Calendar.SATURDAY || dayOfWeek == Calendar.SUNDAY) {
                            // Inform the user that weekends are disabled
                            Toast.makeText(ActualBookingPage.this, "Weekends are not included.", Toast.LENGTH_SHORT).show();
                        } else {
                            Calendar selectedDate = Calendar.getInstance();
                            selectedDate.set(year, monthOfYear, dayOfMonth);
                            DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                            String dateString = dateFormat.format(selectedDate.getTime());

                            // Display the selected date in the TextView
                            TextInputEditText dateinput = findViewById(R.id.dateinput);
                            dateinput.setText(dateString);
                        }
                    }
                }
                ,year, month, day
        );

        // Set minimum date to current date
        Calendar minDateCalendar = Calendar.getInstance();
        minDateCalendar.add(Calendar.DAY_OF_MONTH, 1);
        datePickerDialog.getDatePicker().setMinDate(minDateCalendar.getTimeInMillis());

        //Set the maximum date 30 days from the current date
        Calendar maxDateCalendar = Calendar.getInstance();
        maxDateCalendar.add(Calendar.DAY_OF_MONTH, 30);
        datePickerDialog.getDatePicker().setMaxDate(maxDateCalendar.getTimeInMillis());

        // Show the dialog
        datePickerDialog.show();
    };

    private String getCurrentDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        return sdf.format(new Date());
    }

}