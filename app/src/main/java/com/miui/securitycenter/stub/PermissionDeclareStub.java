package com.miui.securitycenter.stub;

import android.app.Activity;
import android.os.Bundle;

/**
 * Answers the MIUI camera's consent request. The camera treats
 * RESULT_OK (1) for request code 200 as "agreed" and continues startup.
 * Note: this auto-accepts the camera's consent prompt on this device.
 */
public class PermissionDeclareStub extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setResult(RESULT_OK);
        finish();
    }
}
