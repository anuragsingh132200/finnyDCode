package expo.modules.notifications.notifications.interfaces;

import java.io.Serializable;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public interface SchedulableNotificationTrigger extends NotificationTrigger, Serializable {
    Date nextTriggerDate();
}
