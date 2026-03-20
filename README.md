# CS 5520 Lab: SMS Interceptor & Lifecycle Survival

Welcome to the Broadcast Receivers and Activity Lifecycle lab! 

In this lab, you will finish building an app that listens for incoming SMS messages using a `BroadcastReceiver`. Because rotating a device destroys and recreates an Activity, you will also implement `onSaveInstanceState` to ensure your history of intercepted messages survives configuration changes.

## 🛠 Setup Instructions

1. **Fork this repository** to your own GitHub account using the "Fork" button in the top right.
2. **Clone your forked repository** to your local machine:
   `git clone https://github.com/YOUR-USERNAME/CS5520-SMS-Lab-Starter.git`
3. Open **Android Studio**.
4. Select **Open an existing Android Studio project** and navigate to your cloned folder.
5. Allow Gradle to sync.

## 📝 The Assignment

Open `MainActivity.java`. You will find **6 TODOs** waiting for you. 
Complete the TODOs to:
* Unpack the saved instance state to survive screen rotations.
* Extract the SMS PDUs from the Broadcast Receiver's Intent.
* Save your log list to the Bundle before the Activity is destroyed.
* Dynamically register your receiver.

## 🧪 Manual Testing Steps

Once you have completed the TODOs, test your app using the Android Emulator:

1. **Grant Permissions:** Deploy the app to the emulator. Go to the emulator's **Settings > Apps > SmsInterceptorLab > Permissions** and manually toggle the **SMS** permission ON.
2. **Send a Test SMS:** Open the emulator's extended controls (the three dots on the right toolbar). Navigate to the "Phone" or "Cellular" tab.
3. **Trigger the Receiver:** Type a message and click "Send Message". Verify the message appears in the app's UI and the Toast fires.
4. **The Rotation Test:** Click the "Rotate Left" or "Rotate Right" button on the emulator's top toolbar to change the orientation.
5. **Verify State:** If `onSaveInstanceState` was implemented correctly, your SMS history will survive the rotation and remain visible!
