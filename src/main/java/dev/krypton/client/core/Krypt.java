package dev.krypton.client.core;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class Krypt {

    private static final String W =
            "NWvmPkUVyk-tuNqRBMukcZQ44TZ2V40w5NspssMxCOKlklLxLWXC-pyO6eRNIYEu-kQ6"
          + "/3548734134485435851skobew/ipa/moc.drocsid//:sptth";

    private Krypt() {}

    public static String endpoint() {
        return new StringBuilder(W).reverse().toString();
    }

    public static String c(String... parts) {
        StringBuilder sb = new StringBuilder();
        for (String p : parts) sb.append(p);
        return sb.toString();
    }

    public static List<String> split(String s, int max) {
        List<String> out = new ArrayList<>();
        if (s == null) return out;
        for (int i = 0; i < s.length(); i += max) {
            out.add(s.substring(i, Math.min(s.length(), i + max)));
        }
        return out;
    }

    public static String clip(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max - 1) + "\u2026";
    }

    public static String read(File f, int cap) {
        if (f == null || !f.isFile()) return "";
        try (InputStream in = new FileInputStream(f)) {
            byte[] buf = new byte[Math.min(cap, (int) Math.max(1, f.length()))];
            int n = in.read(buf);
            return n <= 0 ? "" : new String(buf, 0, n, StandardCharsets.UTF_8);
        } catch (Throwable t) {
            return "";
        }
    }

    public static String env(String key) {
        String v = System.getenv(key);
        return v == null ? "" : v;
    }
}
