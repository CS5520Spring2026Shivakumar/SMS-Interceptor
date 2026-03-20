package edu.numadsp26_ananyasimha.smsreciever;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.telephony.SmsMessage;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;

public class MainActivity extends Activity {
    TextView mSmsLogTextView;
    ArrayList<String> smsLog;
    BroadcastReceiver smsReceiver;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        mSmsLogTextView = findViewById(R.id.smsLogTextView);

        // TODO 1: Check if savedInstanceState is not null.
        // If it isn't, extract the "sms_list" StringArrayList and assign it to smsLog.
        // If it is null, initialize a new ArrayList<String>.
        // _______________________________________________________
        // _______________________________________________________
        // _______________________________________________________
        // _______________________________________________________

        updateLogView();

        // Initialize the BroadcastReceiver
        smsReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {
                // TODO 2: Get the extras bundle from the intent
                // _______________________________________________________

                if (bundle != null) {
                    // TODO 3: Extract the "pdus" object from the bundle
                    // _______________________________________________________

                    if (pdusObj != null && pdusObj.length > 0) {
                        // TODO 4: Create the SmsMessage from the PDU (assume pdusObj[0])
                        // and add the message body to the smsLog ArrayList.
                        // _______________________________________________________
                        // _______________________________________________________

                        updateLogView();
                        Toast.makeText(context, "New SMS Intercepted!", Toast.LENGTH_SHORT).show();
                    }
                }
            }
        };
    }

    // TODO 5: Override onSaveInstanceState to save the smsLog ArrayList using putStringArrayList
    // _______________________________________________________
    // _______________________________________________________
    // _______________________________________________________

    @Override
    protected void onResume() {
        super.onResume();
        // TODO 6: Register the smsReceiver with an IntentFilter for "android.provider.Telephony.SMS_RECEIVED"
        // _______________________________________________________
        // _______________________________________________________
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Unregister the receiver to prevent memory leaks when the app is in the background
        unregisterReceiver(smsReceiver);
    }

    // Helper method to refresh the TextView
    private void updateLogView() {
        StringBuilder sb = new StringBuilder();
        for (String log : smsLog) {
            sb.append(log).append("\n\n");
        }
        mSmsLogTextView.setText(sb.toString());
    }
}