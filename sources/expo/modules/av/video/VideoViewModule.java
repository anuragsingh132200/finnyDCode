package expo.modules.av.video;

import android.view.View;
import androidx.tracing.Trace;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewProps;
import expo.modules.av.ViewUtils;
import expo.modules.av.video.scalablevideoview.ScalableType;
import expo.modules.core.arguments.MapArguments;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.TypeConverterProvider;
import expo.modules.kotlin.views.AnyViewProp;
import expo.modules.kotlin.views.ConcreteViewProp;
import expo.modules.kotlin.views.ViewDefinitionBuilder;
import expo.modules.kotlin.views.decorators.CSSPropsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: VideoViewModule.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"Lexpo/modules/av/video/VideoViewModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "expo-av_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class VideoViewModule extends Module {
    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        VideoViewModule videoViewModule = this;
        Trace.beginSection("[ExpoModulesCore] " + (videoViewModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(videoViewModule);
            moduleDefinitionBuilder.Name("ExpoVideoView");
            ModuleDefinitionBuilder moduleDefinitionBuilder2 = moduleDefinitionBuilder;
            ViewDefinitionBuilder viewDefinitionBuilder = new ViewDefinitionBuilder(Reflection.getOrCreateKotlinClass(VideoViewWrapper.class), new LazyKType(Reflection.getOrCreateKotlinClass(VideoViewWrapper.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$$inlined$View$1
                @Override // kotlin.jvm.functions.Function0
                public final KType invoke() {
                    return Reflection.typeOf(VideoViewWrapper.class);
                }
            }, 2, null), moduleDefinitionBuilder2.getConverters());
            CSSPropsKt.UseCSSProps(viewDefinitionBuilder);
            final VideoViewModule$definition$1$1$1 videoViewModule$definition$1$1$1 = new Function1<VideoViewWrapper, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$1$1$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(VideoViewWrapper videoViewWrapper) {
                    invoke2(videoViewWrapper);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(VideoViewWrapper view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.getVideoViewInstance().onDropViewInstance();
                }
            };
            viewDefinitionBuilder.setOnViewDestroys(new Function1<View, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$lambda$0$$inlined$OnViewDestroysGeneric$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(View view) {
                    invoke2(view);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    videoViewModule$definition$1$1$1.invoke((VideoViewWrapper) it);
                }
            });
            viewDefinitionBuilder.Events("onStatusUpdate", "onLoadStart", "onLoad", "onError", "onReadyForDisplay", "onFullscreenUpdate");
            VideoViewModule$definition$1$1$2 videoViewModule$definition$1$1$2 = new Function2<VideoViewWrapper, ReadableMap, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(VideoViewWrapper videoViewWrapper, ReadableMap readableMap) {
                    invoke2(videoViewWrapper, readableMap);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(VideoViewWrapper view, ReadableMap status) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(status, "status");
                    view.getVideoViewInstance().setStatus(new MapArguments(status.toHashMap()), null);
                }
            };
            Map<String, AnyViewProp> props = viewDefinitionBuilder.getProps();
            AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ReadableMap.class), false));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(ReadableMap.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$lambda$0$$inlined$Prop$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(ReadableMap.class);
                    }
                }), null);
            }
            props.put("status", new ConcreteViewProp("status", anyType, videoViewModule$definition$1$1$2));
            VideoViewModule$definition$1$1$3 videoViewModule$definition$1$1$3 = new Function2<VideoViewWrapper, Boolean, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$1$1$3
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(VideoViewWrapper videoViewWrapper, Boolean bool) {
                    invoke(videoViewWrapper, bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(VideoViewWrapper view, boolean z) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    view.getVideoViewInstance().setUseNativeControls(z);
                }
            };
            Map<String, AnyViewProp> props2 = viewDefinitionBuilder.getProps();
            AnyType anyType2 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType2 == null) {
                anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$lambda$0$$inlined$Prop$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), null);
            }
            props2.put("useNativeControls", new ConcreteViewProp("useNativeControls", anyType2, videoViewModule$definition$1$1$3));
            VideoViewModule$definition$1$1$4 videoViewModule$definition$1$1$4 = new Function2<VideoViewWrapper, ReadableMap, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$1$1$4
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(VideoViewWrapper videoViewWrapper, ReadableMap readableMap) {
                    invoke2(videoViewWrapper, readableMap);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(VideoViewWrapper view, ReadableMap source) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(source, "source");
                    view.getVideoViewInstance().setSource(new MapArguments(source.toHashMap()));
                }
            };
            Map<String, AnyViewProp> props3 = viewDefinitionBuilder.getProps();
            AnyType anyType3 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(ReadableMap.class), false));
            if (anyType3 == null) {
                anyType3 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(ReadableMap.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$lambda$0$$inlined$Prop$3
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(ReadableMap.class);
                    }
                }), null);
            }
            props3.put("source", new ConcreteViewProp("source", anyType3, videoViewModule$definition$1$1$4));
            VideoViewModule$definition$1$1$5 videoViewModule$definition$1$1$5 = new Function2<VideoViewWrapper, String, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$1$1$5
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(VideoViewWrapper videoViewWrapper, String str) {
                    invoke2(videoViewWrapper, str);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(VideoViewWrapper view, String resizeModeOrdinalString) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(resizeModeOrdinalString, "resizeModeOrdinalString");
                    view.getVideoViewInstance().setResizeMode(ScalableType.values()[Integer.parseInt(resizeModeOrdinalString)]);
                }
            };
            Map<String, AnyViewProp> props4 = viewDefinitionBuilder.getProps();
            AnyType anyType4 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(String.class), false));
            if (anyType4 == null) {
                anyType4 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(String.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$lambda$0$$inlined$Prop$4
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(String.class);
                    }
                }), null);
            }
            props4.put(ViewProps.RESIZE_MODE, new ConcreteViewProp(ViewProps.RESIZE_MODE, anyType4, videoViewModule$definition$1$1$5));
            moduleDefinitionBuilder2.registerViewDefinition(viewDefinitionBuilder.build());
            moduleDefinitionBuilder.Constants(TuplesKt.to("ScaleNone", String.valueOf(ScalableType.LEFT_TOP.ordinal())), TuplesKt.to("ScaleToFill", String.valueOf(ScalableType.FIT_XY.ordinal())), TuplesKt.to("ScaleAspectFit", String.valueOf(ScalableType.FIT_CENTER.ordinal())), TuplesKt.to("ScaleAspectFill", String.valueOf(ScalableType.CENTER_CROP.ordinal())));
            ModuleDefinitionBuilder moduleDefinitionBuilder3 = moduleDefinitionBuilder;
            TypeConverterProvider converters = moduleDefinitionBuilder3.getConverters();
            AnyType[] anyTypeArr = new AnyType[2];
            AnyType anyType5 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Integer.class), false));
            if (anyType5 == null) {
                anyType5 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Integer.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Integer.TYPE);
                    }
                }), converters);
            }
            anyTypeArr[0] = anyType5;
            AnyType anyType6 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(Boolean.class), false));
            if (anyType6 == null) {
                anyType6 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(Boolean.class), false, new Function0<KType>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$2
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(Boolean.TYPE);
                    }
                }), converters);
            }
            anyTypeArr[1] = anyType6;
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("setFullscreen", anyTypeArr, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.av.video.VideoViewModule$definition$lambda$2$$inlined$AsyncFunctionWithPromise$3
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, final Promise promise) {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    Object obj = objArr[0];
                    final boolean zBooleanValue = ((Boolean) objArr[1]).booleanValue();
                    ViewUtils.INSTANCE.tryRunWithVideoView(this.this$0.getAppContext().getLegacyModuleRegistry(), ((Number) obj).intValue(), new ViewUtils.VideoViewCallback() { // from class: expo.modules.av.video.VideoViewModule$definition$1$2$1
                        @Override // expo.modules.av.ViewUtils.VideoViewCallback
                        public void runWithVideoView(final VideoView videoView) {
                            Intrinsics.checkNotNullParameter(videoView, "videoView");
                            final Promise promise2 = promise;
                            FullscreenVideoPlayerPresentationChangeProgressListener fullscreenVideoPlayerPresentationChangeProgressListener = new FullscreenVideoPlayerPresentationChangeProgressListener() { // from class: expo.modules.av.video.VideoViewModule$definition$1$2$1$runWithVideoView$listener$1
                                @Override // expo.modules.av.video.FullscreenVideoPlayerPresentationChangeProgressListener, expo.modules.av.video.FullscreenVideoPlayerPresentationChangeListener
                                public void onFullscreenPlayerDidDismiss() {
                                    promise2.resolve(videoView.getStatus());
                                }

                                @Override // expo.modules.av.video.FullscreenVideoPlayerPresentationChangeProgressListener, expo.modules.av.video.FullscreenVideoPlayerPresentationChangeListener
                                public void onFullscreenPlayerDidPresent() {
                                    promise2.resolve(videoView.getStatus());
                                }

                                @Override // expo.modules.av.video.FullscreenVideoPlayerPresentationChangeProgressListener
                                protected void onFullscreenPlayerPresentationTriedToInterrupt() {
                                    promise2.reject("E_FULLSCREEN_VIDEO_PLAYER", "This presentation change tries to interrupt an older request. Await the old request and then try again.", null);
                                }

                                @Override // expo.modules.av.video.FullscreenVideoPlayerPresentationChangeProgressListener
                                protected void onFullscreenPlayerPresentationInterrupted() {
                                    promise2.reject("E_FULLSCREEN_VIDEO_PLAYER", "This presentation change has been interrupted by a newer change request.", null);
                                }

                                @Override // expo.modules.av.video.FullscreenVideoPlayerPresentationChangeProgressListener
                                protected void onFullscreenPlayerPresentationError(String errorMessage) {
                                    StringBuilder sb = new StringBuilder("This presentation change has been interrupted by an error.");
                                    if (errorMessage != null) {
                                        sb.append(" ");
                                        sb.append(errorMessage);
                                    }
                                    promise2.reject("E_FULLSCREEN_VIDEO_PLAYER", sb.toString(), null);
                                }
                            };
                            if (zBooleanValue) {
                                videoView.ensureFullscreenPlayerIsPresented(fullscreenVideoPlayerPresentationChangeProgressListener);
                            } else {
                                videoView.ensureFullscreenPlayerIsDismissed(fullscreenVideoPlayerPresentationChangeProgressListener);
                            }
                        }
                    }, promise);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
            moduleDefinitionBuilder3.getAsyncFunctions().put("setFullscreen", asyncFunctionWithPromiseComponent);
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }
}
