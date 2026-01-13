package edu.cinec.salonappointment;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.Dialog;
import android.app.TimePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TimePicker;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class haircut extends AppCompatActivity {

    Calendar calendar;
    Button date, time;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_haircut);

        time = findViewById(R.id.time);
        date = findViewById(R.id.date);

        // Initialize calendar instance
        calendar = Calendar.getInstance();

        // Set OnClickListener for the "Wednesday" button (Date Picker)
        setDatePicker(R.id.date);

        // Set OnClickListener for the "Thursday" button (Time Picker)
        setTimePicker(R.id.time);

        // Set OnClickListener for the "View" button
        Button viewButton = findViewById(R.id.btn);
        viewButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Get selected data
                String selectedService = "Hair Cutting";
                String selectedDate = date.getText().toString();
                String selectedTime = time.getText().toString();
                double totalAmount = 500.00; // Replace with your actual calculation

                // Create intent to start checkout activity
                Intent checkoutIntent = new Intent(haircut.this, checkout.class);

                // Pass data to checkout activity
                checkoutIntent.putExtra("selectedService", selectedService);
                checkoutIntent.putExtra("selectedDate", selectedDate);
                checkoutIntent.putExtra("selectedTime", selectedTime);
                checkoutIntent.putExtra("totalAmount", totalAmount);

                // Start checkout activity
                startActivity(checkoutIntent);
            }
        });
    }

    // Method to set OnClickListener for a button (Date Picker)
    private void setDatePicker(int buttonId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showDatePickerDialog(view);
            }
        });
    }

    // Method to show the date picker dialog
    public void showDatePickerDialog(View view) {
        DatePickerDialog.OnDateSetListener dateSetListener = new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker datePicker, int year, int monthOfYear, int dayOfMonth) {
                calendar.set(Calendar.YEAR, year);
                calendar.set(Calendar.MONTH, monthOfYear);
                calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);

                // Update the EditText with the selected date
                updateDateEditText();
            }
        };

        // Set the minimum date to today
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, dateSetListener,
                calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH));
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
        datePickerDialog.show();
    }

    // Method to update the date EditText
    private void updateDateEditText() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        date.setText(dateFormat.format(calendar.getTime()));
    }

    // Method to set OnClickListener for a button (Time Picker)
    private void setTimePicker(int buttonId) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                showTimePickerDialog(view);
            }
        });
    }

    // Method to show the time picker dialog
    public void showTimePickerDialog(View view) {
        final String[] times = {"10:00 AM", "11:00 AM", "01:00 PM", "03:00 PM", "04:30 PM", "06:00 PM"};
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select Time")
                .setSingleChoiceItems(times, -1, new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        String selectedTime = times[i];

                        // Update the EditText with the selected time
                        time.setText(selectedTime);

                        // Display the selected time in an AlertDialog
                        AlertDialog.Builder alertDialogBuilder = new AlertDialog.Builder(haircut.this);
                        alertDialogBuilder.setTitle("Selected Time");
                        alertDialogBuilder.setMessage("You selected: " + selectedTime);
                        alertDialogBuilder.setPositiveButton("OK", null);
                        alertDialogBuilder.show();

                        dialogInterface.dismiss(); // Close the time picker dialog
                    }
                });

        // Create and show the time picker dialog
        Dialog dialog = builder.create();
        dialog.show();
    }
}
