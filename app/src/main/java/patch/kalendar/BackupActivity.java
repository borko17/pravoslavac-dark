package patch.kalendar;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Izvoz i uvoz podesavanja u datoteku. Izvrsava se u procesu modula (Pravoslavac nema svoj onActivityResult za nas):
 * Pravoslavac pokrene ovu aktivnost, ona otvori sistemski birac datoteka (SAF), pa preko FontProvider-a preda ili
 * preuzme sadrzaj. Izvoz: Pravoslavac je prije toga upisao JSON (backup_put), ovdje se samo snimi u izabranu datoteku.
 * Uvoz: izabrana datoteka se provjeri i ostavi (backup_take je preuzme Pravoslavac).
 */
public class BackupActivity extends Activity {

    static final String EXTRA_MODE = "mode";
    static final String MODE_EXPORT = "export";
    static final String MODE_IMPORT = "import";
    /** Fajlovi u privatnom prostoru modula (cita/brise ih FontProvider). */
    static final String FILE_OUT = "backup_out.json";
    static final String FILE_IN = "backup_in.json";
    static final String FORMAT = "pravoslavac-dark-backup";

    private static final int REQ = 71;
    private static final int MAX_BYTES = 2 * 1024 * 1024;

    private boolean started;
    private String mode;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        started = b != null && b.getBoolean("started", false);
        mode = getIntent() == null ? null : getIntent().getStringExtra(EXTRA_MODE);
        if (started) return;   // birac je vec otvoren (aktivnost je ponovo napravljena), rezultat stize u onActivityResult
        started = true;
        try {
            Intent i;
            if (MODE_EXPORT.equals(mode)) {
                if (!new File(getFilesDir(), FILE_OUT).isFile()) {
                    toast("Нема података за извоз.");
                    finish();
                    return;
                }
                i = new Intent(Intent.ACTION_CREATE_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("application/json");
                String stamp = new SimpleDateFormat("yyyyMMdd-HHmm", Locale.US).format(new Date());
                i.putExtra(Intent.EXTRA_TITLE, "pravoslavac-dark-podesavanja-" + stamp + ".json");
            } else if (MODE_IMPORT.equals(mode)) {
                i = new Intent(Intent.ACTION_OPEN_DOCUMENT);
                i.addCategory(Intent.CATEGORY_OPENABLE);
                i.setType("*/*");   // .json se na nekim telefonima prijavljuje kao application/octet-stream
            } else {
                finish();
                return;
            }
            startActivityForResult(i, REQ);
        } catch (Throwable t) {
            toast("Није могуће отворити избор датотеке.");
            finish();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        out.putBoolean("started", started);
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req != REQ) return;
        try {
            if (res != RESULT_OK || data == null || data.getData() == null) {
                if (MODE_EXPORT.equals(mode)) new File(getFilesDir(), FILE_OUT).delete();
                return;
            }
            Uri uri = data.getData();
            if (MODE_EXPORT.equals(mode)) doExport(uri);
            else doImport(uri);
        } catch (Throwable t) {
            toast((MODE_EXPORT.equals(mode) ? "Извоз није успио: " : "Увоз није успио: ")
                    + (t.getMessage() != null ? t.getMessage() : t.getClass().getSimpleName()));
        } finally {
            finish();
        }
    }

    private void doExport(Uri uri) throws Exception {
        File f = new File(getFilesDir(), FILE_OUT);
        byte[] bytes = readAll(new java.io.FileInputStream(f), MAX_BYTES);
        OutputStream os = getContentResolver().openOutputStream(uri, "wt");
        if (os == null) throw new java.io.IOException("датотека није доступна");
        try {
            os.write(bytes);
            os.flush();
        } finally {
            os.close();
            f.delete();
        }
        toast("Подешавања су сачувана у датотеку.");
    }

    private void doImport(Uri uri) throws Exception {
        InputStream in = getContentResolver().openInputStream(uri);
        if (in == null) throw new java.io.IOException("датотека није доступна");
        String text = new String(readAll(in, MAX_BYTES), "UTF-8");
        JSONObject o = new JSONObject(text);
        if (!FORMAT.equals(o.optString("format")) || o.optJSONObject("prefs") == null) {
            toast("Ово није датотека подешавања Pravoslavac Dark.");
            return;
        }
        File f = new File(getFilesDir(), FILE_IN);
        FileOutputStream fo = new FileOutputStream(f);
        try {
            fo.write(text.getBytes("UTF-8"));
        } finally {
            fo.close();
        }
        toast("Датотека је учитана.");
    }

    private static byte[] readAll(InputStream in, int max) throws java.io.IOException {
        try {
            ByteArrayOutputStream o = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) {
                o.write(buf, 0, n);
                if (o.size() > max) throw new java.io.IOException("датотека је превелика");
            }
            return o.toByteArray();
        } finally {
            in.close();
        }
    }

    private void toast(String s) {
        Toast.makeText(getApplicationContext(), s, Toast.LENGTH_LONG).show();
    }
}
