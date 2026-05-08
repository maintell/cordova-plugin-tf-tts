package com.maintell.chinesetts;

import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONException;
import android.util.Log;

public class ChineseTTS extends CordovaPlugin {
    private static final String TAG = "ChineseTTS";

    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if ("speak".equals(action)) {
            String text = args.getString(0);
            cordova.getThreadPool().execute(() -> {
                try {
                    TtsManager.getInstance().speak(text);  // 需适配原项目 TtsManager
                    callbackContext.success();
                } catch (Exception e) {
                    Log.e(TAG, "Speak error", e);
                    callbackContext.error(e.getMessage());
                }
            });
            return true;
        } else if ("init".equals(action)) {
            // 初始化模型
            cordova.getThreadPool().execute(() -> {
                try {
                    TtsManager.getInstance().init(cordova.getActivity());
                    callbackContext.success("初始化成功");
                } catch (Exception e) {
                    callbackContext.error(e.getMessage());
                }
            });
            return true;
        }
        return false;
    }
}