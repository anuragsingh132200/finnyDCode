package com.clevertap.android.sdk.inbox;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.clevertap.android.sdk.R;

/* JADX INFO: loaded from: classes3.dex */
class CTSimpleMessageViewHolder extends CTInboxBaseMessageViewHolder {
    private final Button cta1;
    private final Button cta2;
    private final Button cta3;
    private final TextView message;
    private final TextView timestamp;
    private final TextView title;

    CTSimpleMessageViewHolder(View view) {
        super(view);
        view.setTag(this);
        this.title = (TextView) view.findViewById(R.id.messageTitle);
        this.message = (TextView) view.findViewById(R.id.messageText);
        this.timestamp = (TextView) view.findViewById(R.id.timestamp);
        this.cta1 = (Button) view.findViewById(R.id.cta_button_1);
        this.cta2 = (Button) view.findViewById(R.id.cta_button_2);
        this.cta3 = (Button) view.findViewById(R.id.cta_button_3);
        this.mediaImage = (ImageView) view.findViewById(R.id.media_image);
        this.relativeLayout = (RelativeLayout) view.findViewById(R.id.simple_message_relative_layout);
        this.frameLayout = (FrameLayout) view.findViewById(R.id.simple_message_frame_layout);
        this.squareImage = (ImageView) view.findViewById(R.id.square_media_image);
        this.clickLayout = (RelativeLayout) view.findViewById(R.id.click_relative_layout);
        this.ctaLinearLayout = (LinearLayout) view.findViewById(R.id.cta_linear_layout);
        this.bodyRelativeLayout = (LinearLayout) view.findViewById(R.id.body_linear_layout);
        this.progressBarFrameLayout = (FrameLayout) view.findViewById(R.id.simple_progress_frame_layout);
        this.mediaLayout = (RelativeLayout) view.findViewById(R.id.media_layout);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04f0 A[Catch: NoClassDefFoundError -> 0x06c9, TryCatch #5 {NoClassDefFoundError -> 0x06c9, blocks: (B:68:0x040c, B:70:0x041b, B:72:0x0453, B:69:0x0414, B:73:0x046f, B:75:0x047e, B:77:0x048d, B:79:0x0495, B:76:0x0486, B:80:0x04ae, B:82:0x04b5, B:84:0x04d7, B:85:0x04f0, B:87:0x04fb, B:88:0x0504, B:90:0x050a, B:91:0x051b, B:93:0x0553, B:94:0x056f, B:96:0x0575, B:97:0x0586, B:99:0x05c2, B:100:0x05e2, B:102:0x05e8, B:104:0x05f2, B:105:0x0603, B:107:0x063b, B:108:0x0657, B:110:0x0670, B:111:0x0688, B:113:0x068e, B:115:0x06b0), top: B:142:0x02f6, inners: #0, #1, #2, #4 }] */
    @Override // com.clevertap.android.sdk.inbox.CTInboxBaseMessageViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void configureWithMessage(com.clevertap.android.sdk.inbox.CTInboxMessage r21, com.clevertap.android.sdk.inbox.CTInboxListViewFragment r22, int r23) {
        /*
            Method dump skipped, instruction units count: 1833
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.clevertap.android.sdk.inbox.CTSimpleMessageViewHolder.configureWithMessage(com.clevertap.android.sdk.inbox.CTInboxMessage, com.clevertap.android.sdk.inbox.CTInboxListViewFragment, int):void");
    }
}
