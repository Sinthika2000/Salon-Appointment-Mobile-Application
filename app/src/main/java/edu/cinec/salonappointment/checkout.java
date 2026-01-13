package edu.cinec.salonappointment;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.telephony.SmsManager;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
public class checkout extends AppCompatActivity {

     TextView textViewService;
     TextView textViewDate;
     TextView textViewTime;
     TextView textViewTotal;
    Button btnConfirm;
     Button btnCancel;
    FirebaseDatabase database;
    DatabaseReference reference;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        // Initialize views
        textViewService = findViewById(R.id.textViewService);
        textViewDate = findViewById(R.id.textViewDate);
        textViewTime = findViewById(R.id.textViewTime);
        textViewTotal = findViewById(R.id.textViewTotal);
        btnConfirm = findViewById(R.id.btnconform);
        btnCancel = findViewById(R.id.btncancel);


        // Initialize Firebase database reference
        database = FirebaseDatabase.getInstance();
        reference = database.getReference("appointments");

        // Retrieve data from the intent
        Intent intent = getIntent();
        String selectedService = intent.getStringExtra("selectedService");
        String selectedDate = intent.getStringExtra("selectedDate");
        String selectedTime = intent.getStringExtra("selectedTime");
        double totalAmount = intent.getDoubleExtra("totalAmount", 0.0);

        // Display data in TextViews
        textViewService.setText("Selected Service: " + selectedService);
        textViewDate.setText("Selected Date: " + selectedDate);
        textViewTime.setText("Selected Time: " + selectedTime);
        textViewTotal.setText("Total Amount: Rs" + totalAmount);


        // Set onClickListener for the confirm button
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Insert data into the Firebase database
                insertAppointmentIntoFirebase(selectedService, selectedDate, selectedTime, totalAmount);

                // Display success message
                Toast.makeText(checkout.this, "Appointment successfully saved!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(checkout.this, confirm.class);
                startActivity(intent);

            }
        });

        // Set onClickListener for the cancel button
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Display cancellation message
                Toast.makeText(checkout.this, "Your cancellation is okay.", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(checkout.this, dashboard.class);
                startActivity(intent);
            }
        });
    }

//    // Method to show AlertDialog for entering mobile number
//    private void showMobileNumberDialog() {
//        AlertDialog.Builder builder = new AlertDialog.Builder(this);
//        builder.setTitle("Enter Mobile Number");
//
//        final EditText input = new EditText(this);
//        input.setInputType(InputType.TYPE_CLASS_PHONE);
//        builder.setView(input);
//
//        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//                String mobileNumber = input.getText().toString().trim();
//
//
//                // Send appointment success message to the entered mobile number
//                sendAppointmentSuccessMessage(mobileNumber);
//
//                // Display success message
//                Toast.makeText(checkout.this, "Appointment successfully saved!", Toast.LENGTH_SHORT).show();
//
//                // Navigate to the confirmation activity
//                Intent intent = new Intent(checkout.this, confirm.class);
//                startActivity(intent);
//            }
//        });
//
//        builder.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
//            @Override
//            public void onClick(DialogInterface dialog, int which) {
//                dialog.cancel();
//            }
//        });
//
//        builder.show();
//    }show

    // Method to send appointment success message to the entered mobile number
    private void sendAppointmentSuccessMessage(String mobileNumber) {
        String message = "Your appointment has been successfully scheduled.";

        // Use SmsManager to send SMS
        SmsManager smsManager = SmsManager.getDefault();
        smsManager.sendTextMessage(mobileNumber, null, message, null, null);
    }

    // Method to insert appointment data into the Firebase database
    private void insertAppointmentIntoFirebase(String service, String date, String time, double amount) {
        // Create a new appointment object
        Appointment appointment = new Appointment(service, date, time, amount);

        // Push the appointment to the Firebase database
        reference.push().setValue(appointment);
    }
}
