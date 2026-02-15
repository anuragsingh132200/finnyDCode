package expo.modules.notifications.notifications.enums;

import com.facebook.hermes.intl.Constants;

/* JADX INFO: loaded from: classes4.dex */
public enum NotificationPriority {
    MIN(-2, "min"),
    LOW(-1, "low"),
    DEFAULT(0, Constants.COLLATION_DEFAULT),
    HIGH(1, com.clevertap.android.sdk.Constants.PRIORITY_HIGH),
    MAX(2, com.clevertap.android.sdk.Constants.PRIORITY_MAX);

    private final String mEnumValue;
    private final int mNativePriority;

    NotificationPriority(int i, String str) {
        this.mNativePriority = i;
        this.mEnumValue = str;
    }

    public int getNativeValue() {
        return this.mNativePriority;
    }

    public String getEnumValue() {
        return this.mEnumValue;
    }

    public static NotificationPriority fromEnumValue(String str) {
        for (NotificationPriority notificationPriority : values()) {
            if (notificationPriority.getEnumValue().equalsIgnoreCase(str)) {
                return notificationPriority;
            }
        }
        return null;
    }

    public static NotificationPriority fromNativeValue(int i) {
        for (NotificationPriority notificationPriority : values()) {
            if (notificationPriority.getNativeValue() == i) {
                return notificationPriority;
            }
        }
        return null;
    }
}
