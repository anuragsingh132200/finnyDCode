package expo.modules.notifications.notifications.interfaces;

import android.app.Notification;
import expo.modules.notifications.notifications.model.NotificationBehavior;
import io.sentry.protocol.OperatingSystem;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: NotificationBuilder.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004H&J\u000e\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lexpo/modules/notifications/notifications/interfaces/NotificationBuilder;", "", "setAllowedBehavior", "behavior", "Lexpo/modules/notifications/notifications/model/NotificationBehavior;", OperatingSystem.JsonKeys.BUILD, "Landroid/app/Notification;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "expo-notifications_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface NotificationBuilder {
    Object build(Continuation<? super Notification> continuation);

    NotificationBuilder setAllowedBehavior(NotificationBehavior behavior);
}
