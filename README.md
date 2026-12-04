# SecurityCenterStub

Answers the MIUI camera's SYSTEM_PERMISSION_DECLARE request with RESULT_OK,
so the camera continues startup on builds without MIUI Security Center.

Build: push to GitHub. The "build-stub" workflow produces app-debug.apk
under the run's Artifacts.

Install on phone: pm install -r app-debug.apk (as root).
Remove: pm uninstall com.miui.securitycenter

Note: auto-accepts the camera's consent prompt.
