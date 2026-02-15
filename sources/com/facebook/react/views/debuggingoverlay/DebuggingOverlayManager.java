package com.facebook.react.views.debuggingoverlay;

import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerDelegate;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebuggingOverlayManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@ReactModule(name = DebuggingOverlayManager.REACT_CLASS)
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0017B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H\u0014J\"\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u001a\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016J\u0010\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0015H\u0014J\b\u0010\u0016\u001a\u00020\rH\u0016R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlayManager;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "Lcom/facebook/react/views/debuggingoverlay/DebuggingOverlay;", "Lcom/facebook/react/viewmanagers/DebuggingOverlayManagerInterface;", "<init>", "()V", "delegate", "Lcom/facebook/react/uimanager/ViewManagerDelegate;", "getDelegate", "receiveCommand", "", "view", "commandId", "", "args", "Lcom/facebook/react/bridge/ReadableArray;", "highlightTraceUpdates", "highlightElements", "clearElementsHighlights", "createViewInstance", "context", "Lcom/facebook/react/uimanager/ThemedReactContext;", "getName", "Companion", "ReactAndroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DebuggingOverlayManager extends SimpleViewManager<DebuggingOverlay> implements DebuggingOverlayManagerInterface<DebuggingOverlay> {
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final ViewManagerDelegate<DebuggingOverlay> delegate = new DebuggingOverlayManagerDelegate(this);

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<DebuggingOverlay> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(DebuggingOverlay view, String commandId, ReadableArray args) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        int iHashCode = commandId.hashCode();
        if (iHashCode != -1942063165) {
            if (iHashCode != 1326903961) {
                if (iHashCode == 1385348555 && commandId.equals("highlightElements")) {
                    highlightElements(view, args);
                    return;
                }
            } else if (commandId.equals("highlightTraceUpdates")) {
                highlightTraceUpdates(view, args);
                return;
            }
        } else if (commandId.equals("clearElementsHighlights")) {
            clearElementsHighlights(view);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Received unexpected command in DebuggingOverlayManager"));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c0, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00c2, code lost:
    
        r20.setTraceUpdates(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return;
     */
    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void highlightTraceUpdates(com.facebook.react.views.debuggingoverlay.DebuggingOverlay r20, com.facebook.react.bridge.ReadableArray r21) throws java.lang.Exception {
        /*
            r19 = this;
            r1 = r20
            r0 = r21
            java.lang.String r2 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            if (r0 == 0) goto Lc5
            r2 = 0
            com.facebook.react.bridge.ReadableArray r3 = r0.getArray(r2)
            if (r3 != 0) goto L15
            goto Lc5
        L15:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r4 = r0
            java.util.List r4 = (java.util.List) r4
            int r5 = r3.size()
            r0 = 1
            r6 = r2
        L23:
            if (r6 >= r5) goto Lbf
            com.facebook.react.bridge.ReadableMap r7 = r3.getMap(r6)
            if (r7 != 0) goto L2d
            goto Lba
        L2d:
            java.lang.String r8 = "rectangle"
            com.facebook.react.bridge.ReadableMap r8 = r7.getMap(r8)
            java.lang.String r9 = "DebuggingOverlay"
            if (r8 != 0) goto L46
            com.facebook.react.bridge.ReactNoCrashSoftException r0 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r3 = "Unexpected payload for highlighting trace updates: rectangle field is null"
            r0.<init>(r3)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r9, r0)
            goto Lc0
        L46:
            java.lang.String r10 = "id"
            int r10 = r7.getInt(r10)
            java.lang.String r11 = "color"
            int r7 = r7.getInt(r11)
            java.lang.String r11 = "x"
            double r11 = r8.getDouble(r11)     // Catch: java.lang.Exception -> La0
            float r11 = (float) r11     // Catch: java.lang.Exception -> La0
            java.lang.String r12 = "y"
            double r12 = r8.getDouble(r12)     // Catch: java.lang.Exception -> La0
            float r12 = (float) r12     // Catch: java.lang.Exception -> La0
            double r13 = (double) r11     // Catch: java.lang.Exception -> La0
            java.lang.String r15 = "width"
            double r15 = r8.getDouble(r15)     // Catch: java.lang.Exception -> La0
            double r13 = r13 + r15
            float r13 = (float) r13     // Catch: java.lang.Exception -> La0
            double r14 = (double) r12     // Catch: java.lang.Exception -> La0
            java.lang.String r2 = "height"
            double r17 = r8.getDouble(r2)     // Catch: java.lang.Exception -> La0
            double r14 = r14 + r17
            float r2 = (float) r14     // Catch: java.lang.Exception -> La0
            android.graphics.RectF r8 = new android.graphics.RectF     // Catch: java.lang.Exception -> La0
            com.facebook.react.uimanager.PixelUtil r14 = com.facebook.react.uimanager.PixelUtil.INSTANCE     // Catch: java.lang.Exception -> La0
            float r11 = r14.dpToPx(r11)     // Catch: java.lang.Exception -> La0
            com.facebook.react.uimanager.PixelUtil r14 = com.facebook.react.uimanager.PixelUtil.INSTANCE     // Catch: java.lang.Exception -> La0
            float r12 = r14.dpToPx(r12)     // Catch: java.lang.Exception -> La0
            com.facebook.react.uimanager.PixelUtil r14 = com.facebook.react.uimanager.PixelUtil.INSTANCE     // Catch: java.lang.Exception -> La0
            float r13 = r14.dpToPx(r13)     // Catch: java.lang.Exception -> La0
            com.facebook.react.uimanager.PixelUtil r14 = com.facebook.react.uimanager.PixelUtil.INSTANCE     // Catch: java.lang.Exception -> La0
            float r2 = r14.dpToPx(r2)     // Catch: java.lang.Exception -> La0
            r8.<init>(r11, r12, r13, r2)     // Catch: java.lang.Exception -> La0
            com.facebook.react.views.debuggingoverlay.TraceUpdate r2 = new com.facebook.react.views.debuggingoverlay.TraceUpdate     // Catch: java.lang.Exception -> La0
            r2.<init>(r10, r8, r7)     // Catch: java.lang.Exception -> La0
            boolean r2 = r4.add(r2)     // Catch: java.lang.Exception -> La0
            java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> La0
            goto Lba
        La0:
            r0 = move-exception
            boolean r2 = r0 instanceof com.facebook.react.bridge.NoSuchKeyException
            if (r2 != 0) goto Lab
            boolean r2 = r0 instanceof com.facebook.react.bridge.UnexpectedNativeTypeException
            if (r2 == 0) goto Laa
            goto Lab
        Laa:
            throw r0
        Lab:
            com.facebook.react.bridge.ReactNoCrashSoftException r0 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r2 = "Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"
            r0.<init>(r2)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r9, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r0 = 0
        Lba:
            int r6 = r6 + 1
            r2 = 0
            goto L23
        Lbf:
            r2 = r0
        Lc0:
            if (r2 == 0) goto Lc5
            r1.setTraceUpdates(r4)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager.highlightTraceUpdates(com.facebook.react.views.debuggingoverlay.DebuggingOverlay, com.facebook.react.bridge.ReadableArray):void");
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void highlightElements(DebuggingOverlay view, ReadableArray args) throws Exception {
        ReadableArray array;
        Intrinsics.checkNotNullParameter(view, "view");
        if (args == null || (array = args.getArray(0)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = array.size();
        boolean z = true;
        for (int i = 0; i < size; i++) {
            ReadableMap map = array.getMap(i);
            if (map != null) {
                try {
                    float f = (float) map.getDouble("x");
                    float f2 = (float) map.getDouble("y");
                    Boolean.valueOf(arrayList.add(new RectF(PixelUtil.INSTANCE.dpToPx(f), PixelUtil.INSTANCE.dpToPx(f2), PixelUtil.INSTANCE.dpToPx((float) (((double) f) + map.getDouble("width"))), PixelUtil.INSTANCE.dpToPx((float) (((double) f2) + map.getDouble("height"))))));
                } catch (Exception e) {
                    if ((e instanceof NoSuchKeyException) || (e instanceof UnexpectedNativeTypeException)) {
                        ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                        Unit unit = Unit.INSTANCE;
                        z = false;
                    } else {
                        throw e;
                    }
                }
            }
        }
        if (z) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void clearElementsHighlights(DebuggingOverlay view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.clearElementsHighlights();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public DebuggingOverlay createViewInstance(ThemedReactContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new DebuggingOverlay(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }
}
