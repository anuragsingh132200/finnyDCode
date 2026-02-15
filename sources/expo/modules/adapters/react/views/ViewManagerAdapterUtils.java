package expo.modules.adapters.react.views;

/* JADX INFO: loaded from: classes4.dex */
public class ViewManagerAdapterUtils {
    public static String normalizeEventName(String str) {
        return str.startsWith("on") ? "top" + str.substring(2) : str;
    }
}
