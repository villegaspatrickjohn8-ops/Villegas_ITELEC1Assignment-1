// MainActivity.java

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

/**
 * This class demonstrates the Android Activity lifecycle by logging
 * each state change to the console.
 *
 * To see the logs, run this app in Android Studio and open the Logcat window.
 * You can then interact with the app by rotating the screen, pressing the
 * home button, or navigating away to observe the lifecycle methods being called.
 */
public class MainActivity extends AppCompatActivity {

    // A constant tag for logging purposes
    private static final String TAG = "LifecycleDemo";

    /**
     * Called when the activity is first created.
     * This is where you should perform all your normal static setup, such as
     * creating views, setting up lists, and binding data to the layout.
     *
     * @param savedInstanceState If the activity is being re-initialized after
     * previously being shut down then this Bundle contains
     * the data it most recently supplied in onSaveInstanceState().
     * Note: Otherwise it is null.
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // You would typically set the content view here
        // setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate() called: Activity is being created.");
    }

    /**
     * Called when the activity is becoming visible to the user.
     * Followed by onResume() if the activity comes to the foreground, or onStop()
     * if it becomes hidden.
     */
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() called: Activity is becoming visible.");
    }

    /**
     * Called when the activity has become visible and is ready to interact with the user.
     * This is where the activity spends most of its time while the user is interacting with it.
     */
    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() called: Activity is in the foreground.");
    }

    /**
     * Called when the system is about to start resuming a subsequent activity.
     * This method is a good place to save any unsaved changes and stop animations or
     * other resource-consuming operations, as the user is no longer interacting with the app.
     */
    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() called: Activity is about to be paused.");
    }

    /**
     * Called when the activity is no longer visible to the user.
     * This happens when another activity has completely taken over, and the activity
     * is now in the background.
     */
    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() called: Activity is no longer visible.");
    }

    /**
     * The final call received before the activity is destroyed.
     * This can happen either because the system is destroying this activity to save space
     * or because the user is finishing it (e.g., by pressing the back button).
     * This is the last chance to release all resources.
     */
    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() called: Activity is being destroyed.");
    }

    /**
     * A helper method to log an informational message.
     * You can call this from any of the lifecycle methods if you need more specific logging.
     */
    private void logMessage(String message) {
        Log.i(TAG, message);
    }
}
