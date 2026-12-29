package com.devicehistory.helper;

import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class ClearOwnerReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) return;
        String action = intent.getAction();
        if ("com.devicehistory.helper.CLEAR_OWNER".equals(action) || "com.devicehistory.helper.ACTION_CLEAR_OWNER".equals(action)) {
            try {
                DevicePolicyManager dpm =
                        (DevicePolicyManager) context.getSystemService(Context.DEVICE_POLICY_SERVICE);
                if (dpm != null && dpm.isDeviceOwnerApp(context.getPackageName())) {
                    dpm.clearDeviceOwnerApp(context.getPackageName());
                    Log.i("ClearOwnerReceiver", "Device Owner cleared successfully.");
                }
            } catch (Exception e) {
                Log.e("ClearOwnerReceiver", "Failed to clear Device Owner", e);
            }
        }
    }
}
