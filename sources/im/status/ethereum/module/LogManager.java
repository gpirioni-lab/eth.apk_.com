package im.status.ethereum.module;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.text.format.Formatter;
import android.util.Log;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.List;
import java.util.Stack;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LogManager.kt */
public final class LogManager extends ReactContextBaseJavaModule {
    public static final Companion Companion = new Companion((DefaultConstructorMarker) null);
    private static final String TAG = "LogManager";
    private static final String logsZipFileName = "Status-debug-logs.zip";
    private static final String statusLogFileName = "Status.log";
    private final ReactApplicationContext reactContext;
    private final Utils utils;

    /* compiled from: LogManager.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public String getName() {
        return TAG;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LogManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        Intrinsics.checkNotNullParameter(reactApplicationContext, "reactContext");
        this.reactContext = reactApplicationContext;
        this.utils = new Utils(reactApplicationContext);
    }

    private final void showErrorMessage(String str) {
        new AlertDialog.Builder(getCurrentActivity()).setTitle("Error").setMessage(str).setNegativeButton("Exit", new LogManager$$ExternalSyntheticLambda0()).show();
    }

    /* access modifiers changed from: private */
    public static final void showErrorMessage$lambda$0(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    private final void dumpAdbLogsTo(FileOutputStream fileOutputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("logcat -d -b main ReactNativeJS:D StatusModule:D StatusService:D StatusNativeLogs:D *:S").getInputStream()));
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream));
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                bufferedWriter.write(readLine);
                bufferedWriter.newLine();
            } else {
                bufferedWriter.close();
                bufferedReader.close();
                return;
            }
        }
    }

    private final boolean zip(File[] fileArr, File file, Stack<String> stack) {
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(file)));
            byte[] bArr = new byte[32768];
            for (File file2 : fileArr) {
                if (file2 != null) {
                    if (file2.exists()) {
                        Log.v("Compress", "Adding: " + file2.getAbsolutePath());
                        try {
                            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file2), 32768);
                            zipOutputStream.putNextEntry(new ZipEntry(file2.getName()));
                            while (true) {
                                int read = bufferedInputStream.read(bArr, 0, 32768);
                                if (read == -1) {
                                    break;
                                }
                                zipOutputStream.write(bArr, 0, read);
                            }
                            bufferedInputStream.close();
                        } catch (IOException e) {
                            String message = e.getMessage();
                            Intrinsics.checkNotNull(message);
                            Log.e(TAG, message);
                            String message2 = e.getMessage();
                            Intrinsics.checkNotNull(message2);
                            stack.push(message2);
                        }
                    }
                }
            }
            zipOutputStream.close();
            return true;
        } catch (Exception e2) {
            String message3 = e2.getMessage();
            Intrinsics.checkNotNull(message3);
            Log.e(TAG, message3);
            e2.printStackTrace();
            return false;
        }
    }

    @ReactMethod
    public final void sendLogs(String str, String str2, boolean z, Callback callback) {
        File[] listFiles;
        String str3 = str;
        Callback callback2 = callback;
        Intrinsics.checkNotNullParameter(str3, "dbJson");
        Intrinsics.checkNotNullParameter(str2, "jsLogs");
        Intrinsics.checkNotNullParameter(callback2, "callback");
        Log.d(TAG, "sendLogs");
        if (this.utils.checkAvailability()) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            File file = new File(reactApplicationContext.getCacheDir(), Utils.LOGS_DIRECTORY_NAME);
            file.mkdir();
            File file2 = new File(file, "db.json");
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file2));
                outputStreamWriter.write(str3);
                outputStreamWriter.close();
            } catch (IOException e) {
                Log.e(TAG, "File write failed: " + e);
                String localizedMessage = e.getLocalizedMessage();
                Intrinsics.checkNotNull(localizedMessage);
                showErrorMessage(localizedMessage);
            }
            File file3 = new File(file, logsZipFileName);
            File file4 = new File(file, statusLogFileName);
            try {
                if (file3.exists() || file3.createNewFile()) {
                    long usableSpace = file3.getUsableSpace();
                    if (usableSpace < 20971520) {
                        String str4 = "Insufficient space available on device (" + Formatter.formatShortFileSize(reactApplicationContext, usableSpace) + ") to write logs.\nPlease free up some space.";
                        Log.e(TAG, str4);
                        showErrorMessage(str4);
                        file2.delete();
                        file4.delete();
                        file3.deleteOnExit();
                        return;
                    }
                }
                dumpAdbLogsTo(new FileOutputStream(file4));
                Stack stack = new Stack();
                List mutableListOf = CollectionsKt__CollectionsKt.mutableListOf(file2, file4);
                File logDirectory = this.utils.getLogDirectory(z);
                if (!(logDirectory == null || !logDirectory.exists() || (listFiles = logDirectory.listFiles()) == null)) {
                    for (File file5 : listFiles) {
                        if (file5.isFile()) {
                            Log.d(TAG, "Adding log file: " + file5.getName());
                            Intrinsics.checkNotNull(file5);
                            mutableListOf.add(file5);
                        }
                    }
                }
                if (!zip((File[]) mutableListOf.toArray(new File[0]), file3, stack) || !file3.exists()) {
                    Log.d(TAG, "File " + file3.getAbsolutePath() + " does not exist");
                } else {
                    file3.setReadable(true, false);
                    callback2.invoke(FileProvider.getUriForFile(reactApplicationContext, reactApplicationContext.getPackageName() + ".provider", file3).toString());
                }
                file2.delete();
                file4.delete();
                file3.deleteOnExit();
            } catch (Exception e2) {
                String message = e2.getMessage();
                Intrinsics.checkNotNull(message);
                Log.e(TAG, message);
                String localizedMessage2 = e2.getLocalizedMessage();
                Intrinsics.checkNotNull(localizedMessage2);
                showErrorMessage(localizedMessage2);
                e2.printStackTrace();
            } catch (Throwable th) {
                file2.delete();
                file4.delete();
                file3.deleteOnExit();
                throw th;
            }
        }
    }

    @ReactMethod
    public final void shareLogs(String str, Callback callback) {
        Intrinsics.checkNotNullParameter(str, "fileUri");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Log.d(TAG, "shareLogs: " + str);
        try {
            Uri parse = Uri.parse(str);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/zip");
            intent.addFlags(1);
            intent.putExtra("android.intent.extra.STREAM", parse);
            intent.addFlags(268435456);
            Intent createChooser = Intent.createChooser(intent, "Share Logs");
            createChooser.addFlags(268435456);
            this.reactContext.startActivity(createChooser);
        } catch (Exception e) {
            String message = e.getMessage();
            Log.e(TAG, "Error sharing file: " + message);
            callback.invoke(e.getMessage());
        }
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String logFileDirectory(boolean z) {
        Log.d(TAG, "logFileDirectory: usePublicLogDir=" + z);
        File logDirectory = this.utils.getLogDirectory(z);
        if (logDirectory != null) {
            return logDirectory.getAbsolutePath();
        }
        return null;
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String setProfileLogLevel(String str) {
        Intrinsics.checkNotNullParameter(str, "setProfileLogLevelRequest");
        Log.d(TAG, "setProfileLogLevel: " + str);
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("SetProfileLogLevel", str, new LogManager$setProfileLogLevel$1(str));
    }

    @ReactMethod(isBlockingSynchronousMethod = true)
    public final String setProfileLogEnabled(String str) {
        Intrinsics.checkNotNullParameter(str, "setProfileLogEnabledRequest");
        Log.d(TAG, "setProfileLogEnabled: " + str);
        return StatusBackendClient.Companion.executeStatusGoRequestWithResult("SetLogEnabled", str, new LogManager$setProfileLogEnabled$1(str));
    }

    @ReactMethod
    public final void setPreLoginLogLevel(String str) {
        Intrinsics.checkNotNullParameter(str, "setPreLoginLogLevelRequest");
        Log.d(TAG, "setPreLoginLogLevel: " + str);
        StatusBackendClient.Companion.executeStatusGoRequest("SetPreLoginLogLevel", str, new LogManager$setPreLoginLogLevel$1(str));
    }

    @ReactMethod
    public final void setPreLoginLogEnabled(String str) {
        Intrinsics.checkNotNullParameter(str, "setPreLoginLogEnabledRequest");
        Log.d(TAG, "setPreLoginLogEnabled: " + str);
        StatusBackendClient.Companion.executeStatusGoRequest("SetPreLoginLogEnabled", str, new LogManager$setPreLoginLogEnabled$1(str));
    }
}
