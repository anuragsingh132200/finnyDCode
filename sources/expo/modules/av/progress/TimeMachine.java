package expo.modules.av.progress;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: ProgressLooper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0010\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u00030\u0007j\u0002`\bH&R\u0012\u0010\t\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lexpo/modules/av/progress/TimeMachine;", "", "scheduleAt", "", "intervalMillis", "", "callback", "Lkotlin/Function0;", "Lexpo/modules/av/progress/TimeMachineTick;", "time", "getTime", "()J", "expo-av_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface TimeMachine {
    long getTime();

    void scheduleAt(long intervalMillis, Function0<Unit> callback);
}
