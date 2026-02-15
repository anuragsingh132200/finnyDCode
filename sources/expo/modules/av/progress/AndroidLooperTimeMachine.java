package expo.modules.av.progress;

import android.os.Handler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidLooperTimeMachine.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0010\u0010\b\u001a\f\u0012\u0004\u0012\u00020\u00050\tj\u0002`\nH\u0016R\u0014\u0010\u000b\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lexpo/modules/av/progress/AndroidLooperTimeMachine;", "Lexpo/modules/av/progress/TimeMachine;", "<init>", "()V", "scheduleAt", "", "intervalMillis", "", "callback", "Lkotlin/Function0;", "Lexpo/modules/av/progress/TimeMachineTick;", "time", "getTime", "()J", "expo-av_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidLooperTimeMachine implements TimeMachine {
    @Override // expo.modules.av.progress.TimeMachine
    public void scheduleAt(long intervalMillis, final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        new Handler().postDelayed(new Runnable() { // from class: expo.modules.av.progress.AndroidLooperTimeMachine$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                callback.invoke();
            }
        }, intervalMillis);
    }

    @Override // expo.modules.av.progress.TimeMachine
    public long getTime() {
        return System.currentTimeMillis();
    }
}
