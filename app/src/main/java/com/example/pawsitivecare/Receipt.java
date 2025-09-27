package com.example.pawsitivecare;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.pdf.PdfDocument;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

public class Receipt extends AppCompatActivity {

    TextView name, number, db, ab, sb, tb, sfeereceipt, tfeereceipt;
    String namereceipt, numberreceipt, datebooked, appdate, timebooked, servicebooked, sfeereceipt2, tfeereceipt2, dateandtime;
    Button save, edit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receipt);

        name = findViewById(R.id.namereceipt);
        number = findViewById(R.id.numberreceipt);
        db = findViewById(R.id.db);
        ab = findViewById(R.id.ab);
        sb = findViewById(R.id.sb);
        tb = findViewById(R.id.tb);
        sfeereceipt = findViewById(R.id.sfeereceipt);
        tfeereceipt = findViewById(R.id.tfeereceipt);

        namereceipt = getIntent().getStringExtra("Name");
        numberreceipt = getIntent().getStringExtra("Number");
        datebooked = getIntent().getStringExtra("DateBooked");
        appdate = getIntent().getStringExtra("AppDate");
        timebooked = getIntent().getStringExtra("TimeBooked");
        servicebooked = getIntent().getStringExtra("ServiceBooked");
        sfeereceipt2 = getIntent().getStringExtra("ServiceFee");
        tfeereceipt2 = getIntent().getStringExtra("TotalFee");

        dateandtime = appdate + " " + timebooked;

        name.setText(namereceipt);
        number.setText(numberreceipt);
        db.setText(datebooked);
        ab.setText(appdate);
        tb.setText(timebooked);
        sb.setText(servicebooked);
        sfeereceipt.setText(sfeereceipt2);
        tfeereceipt.setText(tfeereceipt2);

        save = findViewById(R.id.save);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.putExtra("bookingDone", true); // You can pass any data as needed
                setResult(RESULT_OK, intent);
                finish();

                //------------- notification -------------//
                NotificationCompat.Builder builder = new NotificationCompat.Builder(Receipt.this, "test")
                        .setSmallIcon(R.drawable.pawlogo)
                        .setContentTitle("Appointment Booked!")
                        .setStyle(new NotificationCompat.BigTextStyle()
                                .bigText("Thank you for booking an appointment with us! " + "\n\nName: " + namereceipt + "\nService Booked: " + servicebooked +
                                "\nDate: " + datebooked + "\nTime: " + timebooked + "\n\nPlease note that charges for actual vet appointments " +
                                "may vary, we look forward serving your furry friends soon!"))
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT);

                NotificationManager notificationManager = getSystemService(NotificationManager.class);
                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    NotificationChannel channel = new NotificationChannel("test",
                            "Simple Notification", NotificationManager.IMPORTANCE_DEFAULT);
                    notificationManager.createNotificationChannel(channel);
                }
                notificationManager.notify(1,builder.build());

                //------------- save as pdf -------------//
                convertXMLtoPDF();
                Toast.makeText(getApplicationContext(), "PDF saved", Toast.LENGTH_SHORT).show();

            }
        });

        edit = findViewById(R.id.edit);

        edit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();

                ArrayList<String> bookedDateandTime = (ArrayList<String>) ActualBookingPage.bookedDateTimeSet;
                bookedDateandTime.remove(dateandtime);
            }
        });
    }

    private void convertXMLtoPDF() {
        LayoutInflater inflater = LayoutInflater.from(this);
        View view = inflater.inflate(R.layout.activity_receipt, null);

        name = view.findViewById(R.id.namereceipt);
        number = view.findViewById(R.id.numberreceipt);
        db = view.findViewById(R.id.db);
        ab = view.findViewById(R.id.ab);
        sb = view.findViewById(R.id.sb);
        tb = view.findViewById(R.id.tb);
        sfeereceipt = view.findViewById(R.id.sfeereceipt);
        tfeereceipt = view.findViewById(R.id.tfeereceipt);

        save = view.findViewById(R.id.save);
        save.setVisibility(View.INVISIBLE);

        edit = view.findViewById(R.id.edit);
        edit.setVisibility(View.INVISIBLE);

        name.setText(namereceipt);
        number.setText(numberreceipt);
        db.setText(datebooked);
        ab.setText(appdate);
        tb.setText(timebooked);
        sb.setText(servicebooked);
        sfeereceipt.setText(sfeereceipt2);
        tfeereceipt.setText(tfeereceipt2);

        DisplayMetrics displayMetrics = new DisplayMetrics();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            this.getDisplay().getRealMetrics(displayMetrics);
        } else {
            this.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }

        view.measure(View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, View.MeasureSpec.EXACTLY));

        view.layout(0,0, displayMetrics.widthPixels, displayMetrics.heightPixels);
        PdfDocument document = new PdfDocument();

        int viewWidth = view.getMeasuredWidth();
        int viewHeight = view.getMeasuredHeight();

        PdfDocument.PageInfo pageInfo = new PdfDocument.PageInfo.Builder(viewWidth, viewHeight, 1).create();
        PdfDocument.Page page = document.startPage(pageInfo);

        Canvas canvas = page.getCanvas();
        view.draw(canvas);

        document.finishPage(page);

        File downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
        String fileName = "file_" + System.currentTimeMillis() + ".pdf";
        File file = new File(downloadsDir, fileName);
        try {
            FileOutputStream fos = new FileOutputStream(file);
            document.writeTo(fos);
            document.close();
            fos.close();
        } catch (FileNotFoundException e) {
            Log.d("mylog", "Error while writing " + e.toString());
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}