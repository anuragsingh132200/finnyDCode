package com.clevertap.android.sdk.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.clevertap.android.sdk.CleverTapInstanceConfig;
import com.clevertap.android.sdk.Constants;
import com.clevertap.android.sdk.Logger;
import com.clevertap.android.sdk.inbox.CTMessageDAO;
import com.clevertap.android.sdk.usereventlogs.UserEventLogDAO;
import com.clevertap.android.sdk.usereventlogs.UserEventLogDAOImpl;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import io.sentry.SentryEvent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FilenameUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DBAdapter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0000\u0018\u0000 S2\u00020\u0001:\u0001SB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007J$\u0010\u0016\u001a\u00020\u00112\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007J\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0014J\u0013\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001c¢\u0006\u0002\u0010\u001dJ\u001c\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020 0\u001f2\b\u0010!\u001a\u0004\u0018\u00010\u0014J\u001c\u0010\"\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010\u0014J\u0006\u0010$\u001a\u00020%J%\u0010&\u001a\u0012\u0012\u0004\u0012\u00020(0)j\b\u0012\u0004\u0012\u00020(`'2\u0006\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0002\u0010*J\u001c\u0010+\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007J$\u0010,\u001a\u00020\u00112\u0010\u0010\u0017\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0018\u00010\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0007J\u0010\u0010-\u001a\u00020.2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0014J\u0006\u0010/\u001a\u00020.J$\u00100\u001a\u00020%2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\b\u0010#\u001a\u0004\u0018\u00010\u00142\u0006\u00101\u001a\u00020 H\u0007J\u0016\u00102\u001a\u00020.2\f\u00103\u001a\b\u0012\u0004\u0012\u00020(0\u0018H\u0007J\u0006\u00104\u001a\u00020.J\u0018\u00105\u001a\u00020.2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u00106\u001a\u00020%J\u000e\u00107\u001a\u00020.2\u0006\u00108\u001a\u000209J\u0016\u0010:\u001a\u00020;2\u0006\u00108\u001a\u0002092\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020=J\u0018\u0010@\u001a\u00020.2\u0006\u0010A\u001a\u00020\u00142\u0006\u00108\u001a\u000209H\u0007J\u001e\u0010B\u001a\u00020.2\u0006\u00108\u001a\u0002092\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00140\u0018H\u0007J\u001d\u0010D\u001a\u00020.2\u000e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u001cH\u0007¢\u0006\u0002\u0010FJ\u0018\u0010G\u001a\u00020%2\u0006\u00101\u001a\u00020 2\u0006\u00108\u001a\u000209H\u0007J\u000e\u0010H\u001a\u00020.2\u0006\u00108\u001a\u000209J\b\u0010I\u001a\u00020\tH\u0007J\b\u0010J\u001a\u00020\u0011H\u0003J\u0018\u0010K\u001a\u00020.2\u0006\u00108\u001a\u0002092\u0006\u0010L\u001a\u00020%H\u0002J\r\u0010M\u001a\u00020.H\u0001¢\u0006\u0002\bNJ\u0010\u0010O\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u0014H\u0002J\u0010\u0010P\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0010\u0010Q\u001a\u00020\u00142\u0006\u0010R\u001a\u00020=H\u0002R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/clevertap/android/sdk/db/DBAdapter;", "", "context", "Landroid/content/Context;", Constants.KEY_CONFIG, "Lcom/clevertap/android/sdk/CleverTapInstanceConfig;", "<init>", "(Landroid/content/Context;Lcom/clevertap/android/sdk/CleverTapInstanceConfig;)V", "userEventLogDao", "Lcom/clevertap/android/sdk/usereventlogs/UserEventLogDAO;", SentryEvent.JsonKeys.LOGGER, "Lcom/clevertap/android/sdk/Logger;", "kotlin.jvm.PlatformType", "Lcom/clevertap/android/sdk/Logger;", "dbHelper", "Lcom/clevertap/android/sdk/db/DatabaseHelper;", "rtlDirtyFlag", "", "deleteMessageForId", "messageId", "", "userId", "deleteMessagesForIDs", "messageIDs", "", "doesPushNotificationIdExist", "id", "fetchPushNotificationIds", "", "()[Ljava/lang/String;", "fetchUserProfilesByAccountId", "", "Lorg/json/JSONObject;", "accountId", "fetchUserProfileByAccountIdAndDeviceID", Constants.DEVICE_ID_TAG, "getLastUninstallTimestamp", "", "getMessages", "Lkotlin/collections/ArrayList;", "Lcom/clevertap/android/sdk/inbox/CTMessageDAO;", "Ljava/util/ArrayList;", "(Ljava/lang/String;)Ljava/util/ArrayList;", "markReadMessageForId", "markReadMessagesForIds", "removeUserProfilesForAccountId", "", "storeUninstallTimestamp", "storeUserProfile", "obj", "upsertMessages", "inboxMessages", "cleanUpPushNotifications", "storePushNotificationId", "ttl", "cleanupStaleEvents", "table", "Lcom/clevertap/android/sdk/db/Table;", "fetchEvents", "Lcom/clevertap/android/sdk/db/QueueData;", Constants.KEY_LIMIT, "", "fetchCombinedEvents", "batchSize", "cleanupEventsFromLastId", "lastId", "cleanupEventsByIds", "events", "updatePushNotificationIds", "ids", "([Ljava/lang/String;)V", "storeObject", "removeEvents", "userEventLogDAO", "belowMemThreshold", "cleanInternal", "expiration", "deleteDB", "deleteDB$clevertap_core_release", "fetchPushNotificationId", "getDatabaseName", "getTemplateMarkersList", "count", "Companion", "clevertap-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DBAdapter {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String DATABASE_NAME = "clevertap";
    private static final long DATA_EXPIRATION = 432000000;
    public static final long DB_OUT_OF_MEMORY_ERROR = -2;
    private static final long DB_UNDEFINED_CODE = -3;
    public static final long DB_UPDATE_ERROR = -1;
    public static final String NOT_ENOUGH_SPACE_LOG = "There is not enough space left on the device to store data, data discarded";
    private final DatabaseHelper dbHelper;
    private final Logger logger;
    private boolean rtlDirtyFlag;
    private volatile UserEventLogDAO userEventLogDao;

    public DBAdapter(Context context, CleverTapInstanceConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Logger logger = config.getLogger();
        this.logger = logger;
        String databaseName = getDatabaseName(config);
        Intrinsics.checkNotNullExpressionValue(logger, "logger");
        this.dbHelper = new DatabaseHelper(context, config, databaseName, logger);
        this.rtlDirtyFlag = true;
    }

    /* JADX INFO: compiled from: DBAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\b\n\u0000\u0012\u0004\b\t\u0010\u0003R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0080T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/clevertap/android/sdk/db/DBAdapter$Companion;", "", "<init>", "()V", "DATA_EXPIRATION", "", "DB_UPDATE_ERROR", "DB_OUT_OF_MEMORY_ERROR", "DB_UNDEFINED_CODE", "getDB_UNDEFINED_CODE$annotations", "DATABASE_NAME", "", "NOT_ENOUGH_SPACE_LOG", "clevertap-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static /* synthetic */ void getDB_UNDEFINED_CODE$annotations() {
        }

        private Companion() {
        }
    }

    public final synchronized boolean deleteMessageForId(String messageId, String userId) {
        boolean z = false;
        if (messageId == null || userId == null) {
            return false;
        }
        String tableName = Table.INBOX_MESSAGES.getTableName();
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, "_id = ? AND messageUser = ?", new String[]{messageId, userId});
            z = true;
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing stale records from " + tableName, e);
        }
        return z;
    }

    public final synchronized boolean deleteMessagesForIDs(List<String> messageIDs, String userId) {
        boolean z = false;
        if (messageIDs == null || userId == null) {
            return false;
        }
        String tableName = Table.INBOX_MESSAGES.getTableName();
        String templateMarkersList = getTemplateMarkersList(messageIDs.size());
        List mutableList = CollectionsKt.toMutableList((Collection) messageIDs);
        mutableList.add(userId);
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, "_id IN (" + templateMarkersList + ") AND messageUser = ?", (String[]) mutableList.toArray(new String[0]));
            z = true;
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing stale records from " + tableName, e);
        }
        return z;
    }

    public final synchronized boolean doesPushNotificationIdExist(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return Intrinsics.areEqual(id, fetchPushNotificationId(id));
    }

    public final synchronized String[] fetchPushNotificationIds() {
        if (!this.rtlDirtyFlag) {
            return new String[0];
        }
        String tableName = Table.PUSH_NOTIFICATIONS.getTableName();
        ArrayList arrayList = new ArrayList();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, null, "isRead = 0", null, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    while (cursor2.moveToNext()) {
                        int columnIndex = cursor2.getColumnIndex("data");
                        if (columnIndex >= 0) {
                            String string = cursor2.getString(columnIndex);
                            this.logger.verbose("Fetching PID - " + string);
                            arrayList.add(string);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (SQLiteException e) {
            this.logger.verbose("Could not fetch records out of database " + tableName + FilenameUtils.EXTENSION_SEPARATOR, e);
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public final synchronized Map<String, JSONObject> fetchUserProfilesByAccountId(String accountId) {
        if (accountId == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String tableName = Table.USER_PROFILES.getTableName();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, null, "_id = ?", new String[]{accountId}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    int columnIndex = cursor2.getColumnIndex("data");
                    int columnIndex2 = cursor2.getColumnIndex(Column.DEVICE_ID);
                    if (columnIndex >= 0) {
                        while (cursor2.moveToNext()) {
                            String string = cursor2.getString(columnIndex);
                            String string2 = cursor2.getString(columnIndex2);
                            if (string != null) {
                                try {
                                    JSONObject jSONObject = new JSONObject(string);
                                    Intrinsics.checkNotNull(string2);
                                    linkedHashMap.put(string2, jSONObject);
                                } catch (JSONException e) {
                                    this.logger.verbose("Error parsing JSON for profile", e);
                                    Unit unit = Unit.INSTANCE;
                                }
                            }
                        }
                    }
                    Unit unit2 = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (SQLiteException e2) {
            this.logger.verbose("Could not fetch records out of database " + tableName + FilenameUtils.EXTENSION_SEPARATOR, e2);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized org.json.JSONObject fetchUserProfileByAccountIdAndDeviceID(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "Could not fetch records out of database "
            monitor-enter(r12)
            r1 = 0
            if (r13 == 0) goto L88
            if (r14 != 0) goto La
            goto L88
        La:
            com.clevertap.android.sdk.db.Table r2 = com.clevertap.android.sdk.db.Table.USER_PROFILES     // Catch: java.lang.Throwable -> L85
            java.lang.String r2 = r2.getTableName()     // Catch: java.lang.Throwable -> L85
            com.clevertap.android.sdk.db.DatabaseHelper r3 = r12.dbHelper     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            android.database.sqlite.SQLiteDatabase r3 = r3.getReadableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            java.lang.String r6 = "_id = ? AND deviceID = ?"
            r4 = 2
            java.lang.String[] r7 = new java.lang.String[r4]     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            r4 = 0
            r7[r4] = r13     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            r13 = 1
            r7[r13] = r14     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            r9 = 0
            r10 = 0
            r5 = 0
            r8 = 0
            r4 = r2
            android.database.Cursor r13 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            if (r13 == 0) goto L5d
            java.io.Closeable r13 = (java.io.Closeable) r13     // Catch: android.database.sqlite.SQLiteException -> L5f java.lang.Throwable -> L85
            r14 = r13
            android.database.Cursor r14 = (android.database.Cursor) r14     // Catch: java.lang.Throwable -> L52
            boolean r3 = r14.moveToFirst()     // Catch: java.lang.Throwable -> L52
            if (r3 == 0) goto L44
            java.lang.String r3 = "data"
            int r3 = r14.getColumnIndex(r3)     // Catch: java.lang.Throwable -> L52
            if (r3 < 0) goto L44
            java.lang.String r14 = r14.getString(r3)     // Catch: java.lang.Throwable -> L52
            goto L45
        L44:
            r14 = r1
        L45:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4d
            kotlin.io.CloseableKt.closeFinally(r13, r1)     // Catch: android.database.sqlite.SQLiteException -> L4b java.lang.Throwable -> L85
            goto L7b
        L4b:
            r13 = move-exception
            goto L61
        L4d:
            r3 = move-exception
            r11 = r3
            r3 = r14
            r14 = r11
            goto L54
        L52:
            r14 = move-exception
            r3 = r1
        L54:
            throw r14     // Catch: java.lang.Throwable -> L55
        L55:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r13, r14)     // Catch: android.database.sqlite.SQLiteException -> L5a java.lang.Throwable -> L85
            throw r4     // Catch: android.database.sqlite.SQLiteException -> L5a java.lang.Throwable -> L85
        L5a:
            r13 = move-exception
            r14 = r3
            goto L61
        L5d:
            r14 = r1
            goto L7b
        L5f:
            r13 = move-exception
            r14 = r1
        L61:
            com.clevertap.android.sdk.Logger r3 = r12.logger     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L85
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L85
            java.lang.StringBuilder r0 = r4.append(r2)     // Catch: java.lang.Throwable -> L85
            r2 = 46
            java.lang.StringBuilder r0 = r0.append(r2)     // Catch: java.lang.Throwable -> L85
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L85
            java.lang.Throwable r13 = (java.lang.Throwable) r13     // Catch: java.lang.Throwable -> L85
            r3.verbose(r0, r13)     // Catch: java.lang.Throwable -> L85
        L7b:
            if (r14 == 0) goto L83
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: org.json.JSONException -> L83 java.lang.Throwable -> L85
            r13.<init>(r14)     // Catch: org.json.JSONException -> L83 java.lang.Throwable -> L85
            r1 = r13
        L83:
            monitor-exit(r12)
            return r1
        L85:
            r13 = move-exception
            monitor-exit(r12)     // Catch: java.lang.Throwable -> L85
            throw r13
        L88:
            monitor-exit(r12)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.clevertap.android.sdk.db.DBAdapter.fetchUserProfileByAccountIdAndDeviceID(java.lang.String, java.lang.String):org.json.JSONObject");
    }

    public final synchronized long getLastUninstallTimestamp() {
        long j;
        String tableName = Table.UNINSTALL_TS.getTableName();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, null, null, null, null, null, "created_at DESC", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    j = cursor2.moveToFirst() ? cursor2.getLong(cursor2.getColumnIndexOrThrow("created_at")) : 0L;
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (Exception e) {
            this.logger.verbose("Could not fetch records out of database " + tableName + FilenameUtils.EXTENSION_SEPARATOR, e);
        }
        return j;
    }

    public final synchronized ArrayList<CTMessageDAO> getMessages(String userId) {
        ArrayList<CTMessageDAO> arrayList;
        Intrinsics.checkNotNullParameter(userId, "userId");
        String tableName = Table.INBOX_MESSAGES.getTableName();
        arrayList = new ArrayList<>();
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, null, "messageUser = ?", new String[]{userId}, null, null, "created_at DESC");
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    while (cursor2.moveToNext()) {
                        CTMessageDAO cTMessageDAO = new CTMessageDAO();
                        cTMessageDAO.setId(cursor2.getString(cursor2.getColumnIndexOrThrow("_id")));
                        cTMessageDAO.setJsonData(new JSONObject(cursor2.getString(cursor2.getColumnIndexOrThrow("data"))));
                        cTMessageDAO.setWzrkParams(new JSONObject(cursor2.getString(cursor2.getColumnIndexOrThrow("wzrkParams"))));
                        cTMessageDAO.setDate(cursor2.getLong(cursor2.getColumnIndexOrThrow("created_at")));
                        cTMessageDAO.setExpires(cursor2.getLong(cursor2.getColumnIndexOrThrow("expires")));
                        cTMessageDAO.setRead(cursor2.getInt(cursor2.getColumnIndexOrThrow("isRead")));
                        cTMessageDAO.setUserId(cursor2.getString(cursor2.getColumnIndexOrThrow(Column.USER_ID)));
                        cTMessageDAO.setTags(cursor2.getString(cursor2.getColumnIndexOrThrow("tags")));
                        cTMessageDAO.setCampaignId(cursor2.getString(cursor2.getColumnIndexOrThrow(Column.CAMPAIGN)));
                        arrayList.add(cTMessageDAO);
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (Exception e) {
            this.logger.verbose("Error retrieving records from " + tableName, e);
        }
        return arrayList;
    }

    public final synchronized boolean markReadMessageForId(String messageId, String userId) {
        boolean z = false;
        if (messageId == null || userId == null) {
            return false;
        }
        String tableName = Table.INBOX_MESSAGES.getTableName();
        ContentValues contentValues = new ContentValues();
        contentValues.put("isRead", (Integer) 1);
        try {
            this.dbHelper.getWritableDatabase().update(Table.INBOX_MESSAGES.getTableName(), contentValues, "_id = ? AND messageUser = ?", new String[]{messageId, userId});
            z = true;
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing stale records from " + tableName, e);
        }
        return z;
    }

    public final synchronized boolean markReadMessagesForIds(List<String> messageIDs, String userId) {
        boolean z = false;
        if (messageIDs == null || userId == null) {
            return false;
        }
        String tableName = Table.INBOX_MESSAGES.getTableName();
        String templateMarkersList = getTemplateMarkersList(messageIDs.size());
        List mutableList = CollectionsKt.toMutableList((Collection) messageIDs);
        mutableList.add(userId);
        ContentValues contentValues = new ContentValues();
        contentValues.put("isRead", (Integer) 1);
        try {
            this.dbHelper.getWritableDatabase().update(Table.INBOX_MESSAGES.getTableName(), contentValues, "_id IN (" + templateMarkersList + ") AND messageUser = ?", (String[]) mutableList.toArray(new String[0]));
            z = true;
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing stale records from " + tableName, e);
        }
        return z;
    }

    public final synchronized void removeUserProfilesForAccountId(String id) {
        if (id == null) {
            return;
        }
        String tableName = Table.USER_PROFILES.getTableName();
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, "_id = ?", new String[]{id});
        } catch (SQLiteException unused) {
            this.logger.verbose("Error removing user profile from " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final synchronized void storeUninstallTimestamp() {
        if (!belowMemThreshold()) {
            this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
            return;
        }
        String tableName = Table.UNINSTALL_TS.getTableName();
        ContentValues contentValues = new ContentValues();
        contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
        try {
            this.dbHelper.getWritableDatabase().insert(tableName, null, contentValues);
        } catch (SQLiteException unused) {
            this.logger.verbose("Error adding data to table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final synchronized long storeUserProfile(String id, String deviceId, JSONObject obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        long jInsertWithOnConflict = -1;
        if (id != null && deviceId != null) {
            if (!belowMemThreshold()) {
                this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
                return -2L;
            }
            String tableName = Table.USER_PROFILES.getTableName();
            this.logger.verbose("Inserting or updating userProfile for accountID = " + id + " + deviceID = " + deviceId);
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", obj.toString());
            contentValues.put("_id", id);
            contentValues.put(Column.DEVICE_ID, deviceId);
            try {
                jInsertWithOnConflict = this.dbHelper.getWritableDatabase().insertWithOnConflict(tableName, null, contentValues, 5);
            } catch (SQLiteException unused) {
                this.logger.verbose("Error adding data to table " + tableName + " Recreating DB");
                deleteDB$clevertap_core_release();
            }
            return jInsertWithOnConflict;
        }
        return -1L;
    }

    public final synchronized void upsertMessages(List<? extends CTMessageDAO> inboxMessages) {
        Intrinsics.checkNotNullParameter(inboxMessages, "inboxMessages");
        if (!belowMemThreshold()) {
            this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
            return;
        }
        for (CTMessageDAO cTMessageDAO : inboxMessages) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", cTMessageDAO.getId());
            contentValues.put("data", cTMessageDAO.getJsonData().toString());
            contentValues.put("wzrkParams", cTMessageDAO.getWzrkParams().toString());
            contentValues.put(Column.CAMPAIGN, cTMessageDAO.getCampaignId());
            contentValues.put("tags", cTMessageDAO.getTags());
            contentValues.put("isRead", Integer.valueOf(cTMessageDAO.isRead()));
            contentValues.put("expires", Long.valueOf(cTMessageDAO.getExpires()));
            contentValues.put("created_at", Long.valueOf(cTMessageDAO.getDate()));
            contentValues.put(Column.USER_ID, cTMessageDAO.getUserId());
            try {
                Long.valueOf(this.dbHelper.getWritableDatabase().insertWithOnConflict(Table.INBOX_MESSAGES.getTableName(), null, contentValues, 5));
            } catch (SQLiteException unused) {
                this.logger.verbose("Error adding data to table " + Table.INBOX_MESSAGES.getTableName());
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final synchronized void cleanUpPushNotifications() {
        cleanInternal(Table.PUSH_NOTIFICATIONS, 0L);
    }

    public final synchronized void storePushNotificationId(String id, long ttl) {
        if (id == null) {
            return;
        }
        if (!belowMemThreshold()) {
            this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
            return;
        }
        String tableName = Table.PUSH_NOTIFICATIONS.getTableName();
        if (ttl <= 0) {
            ttl = System.currentTimeMillis() + Constants.DEFAULT_PUSH_TTL;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", id);
        contentValues.put("created_at", Long.valueOf(ttl));
        contentValues.put("isRead", (Integer) 0);
        try {
            this.dbHelper.getWritableDatabase().insert(tableName, null, contentValues);
            this.rtlDirtyFlag = true;
            this.logger.verbose("Stored PN - " + id + " with TTL - " + ttl);
        } catch (SQLiteException unused) {
            this.logger.verbose("Error adding data to table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final synchronized void cleanupStaleEvents(Table table) {
        Intrinsics.checkNotNullParameter(table, "table");
        cleanInternal(table, DATA_EXPIRATION);
    }

    public final synchronized QueueData fetchEvents(Table table, int limit) {
        QueueData queueData;
        int size;
        Intrinsics.checkNotNullParameter(table, "table");
        queueData = new QueueData();
        String tableName = table.getTableName();
        try {
            boolean z = true;
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, new String[]{"_id", "data", "created_at"}, null, null, null, null, "created_at ASC", String.valueOf(limit + 1));
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (cursor2.getCount() <= limit) {
                        z = false;
                    }
                    queueData.setHasMore$clevertap_core_release(z);
                    for (int i = 0; cursor2.moveToNext() && i != limit; i++) {
                        String string = cursor2.getString(cursor2.getColumnIndexOrThrow("_id"));
                        try {
                            queueData.getData().put(new JSONObject(cursor2.getString(cursor2.getColumnIndexOrThrow("data"))));
                            if (table == Table.PROFILE_EVENTS) {
                                List<String> profileEventIds$clevertap_core_release = queueData.getProfileEventIds$clevertap_core_release();
                                Intrinsics.checkNotNull(string);
                                profileEventIds$clevertap_core_release.add(string);
                            } else {
                                List<String> eventIds$clevertap_core_release = queueData.getEventIds$clevertap_core_release();
                                Intrinsics.checkNotNull(string);
                                eventIds$clevertap_core_release.add(string);
                            }
                        } catch (JSONException e) {
                            this.logger.verbose("Error parsing event data for id: " + string + " from table: " + tableName, e);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (Exception e2) {
            this.logger.verbose("Could not fetch records from table " + tableName, e2);
        }
        if (table == Table.PROFILE_EVENTS) {
            size = queueData.getProfileEventIds$clevertap_core_release().size();
        } else {
            size = queueData.getEventIds$clevertap_core_release().size();
        }
        this.logger.verbose("Fetched " + size + " events from " + tableName);
        return queueData;
    }

    public final synchronized QueueData fetchCombinedEvents(int batchSize) {
        QueueData queueData;
        queueData = new QueueData();
        QueueData queueDataFetchEvents = fetchEvents(Table.PROFILE_EVENTS, batchSize);
        int length = queueDataFetchEvents.getData().length();
        for (int i = 0; i < length; i++) {
            queueData.getData().put(queueDataFetchEvents.getData().getJSONObject(i));
        }
        queueData.getProfileEventIds$clevertap_core_release().addAll(queueDataFetchEvents.getProfileEventIds$clevertap_core_release());
        queueData.setHasMore$clevertap_core_release(queueDataFetchEvents.getHasMore());
        int size = batchSize - queueData.getProfileEventIds$clevertap_core_release().size();
        if (size > 0 || !queueData.getHasMore()) {
            QueueData queueDataFetchEvents2 = fetchEvents(Table.EVENTS, size);
            int length2 = queueDataFetchEvents2.getData().length();
            for (int i2 = 0; i2 < length2; i2++) {
                queueData.getData().put(queueDataFetchEvents2.getData().getJSONObject(i2));
            }
            queueData.getEventIds$clevertap_core_release().addAll(queueDataFetchEvents2.getEventIds$clevertap_core_release());
            queueData.setHasMore$clevertap_core_release(queueDataFetchEvents2.getHasMore());
        }
        this.logger.verbose("Fetched combined batch: " + queueData.getProfileEventIds$clevertap_core_release().size() + " profile events, " + queueData.getEventIds$clevertap_core_release().size() + " events");
        return queueData;
    }

    public final synchronized void cleanupEventsFromLastId(String lastId, Table table) {
        Intrinsics.checkNotNullParameter(lastId, "lastId");
        Intrinsics.checkNotNullParameter(table, "table");
        String tableName = table.getTableName();
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, "_id <= ?", new String[]{lastId});
        } catch (SQLiteException unused) {
            this.logger.verbose("Error removing sent data from table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final synchronized void cleanupEventsByIds(Table table, List<String> events) {
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(events, "events");
        if (events.isEmpty()) {
            return;
        }
        String tableName = table.getTableName();
        try {
            for (List list : CollectionsKt.chunked(events, 100)) {
                this.logger.verbose("Deleted " + this.dbHelper.getWritableDatabase().delete(tableName, "_id IN (" + CollectionsKt.joinToString$default(list, Constants.SEPARATOR_COMMA, null, null, 0, null, new Function1() { // from class: com.clevertap.android.sdk.db.DBAdapter$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DBAdapter.cleanupEventsByIds$lambda$9$lambda$8((String) obj);
                    }
                }, 30, null) + ')', (String[]) list.toArray(new String[0])) + " events from " + tableName);
            }
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing events from " + tableName, e);
            deleteDB$clevertap_core_release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence cleanupEventsByIds$lambda$9$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return "?";
    }

    public final synchronized void updatePushNotificationIds(String[] ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.length == 0) {
            return;
        }
        if (!belowMemThreshold()) {
            this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
            return;
        }
        String tableName = Table.PUSH_NOTIFICATIONS.getTableName();
        ContentValues contentValues = new ContentValues();
        contentValues.put("isRead", (Integer) 1);
        try {
            this.dbHelper.getWritableDatabase().update(tableName, contentValues, "data IN (" + getTemplateMarkersList(ids.length) + ')', ids);
            this.rtlDirtyFlag = false;
        } catch (SQLiteException unused) {
            this.logger.verbose("Error adding data to table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final synchronized long storeObject(JSONObject obj, Table table) {
        long jSimpleQueryForLong;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(table, "table");
        if (!belowMemThreshold()) {
            this.logger.verbose(NOT_ENOUGH_SPACE_LOG);
            return -2L;
        }
        String tableName = table.getTableName();
        ContentValues contentValues = new ContentValues();
        contentValues.put("data", obj.toString());
        contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
        try {
            this.dbHelper.getWritableDatabase().insert(tableName, null, contentValues);
            jSimpleQueryForLong = this.dbHelper.getWritableDatabase().compileStatement("SELECT COUNT(*) FROM " + tableName).simpleQueryForLong();
        } catch (SQLiteException unused) {
            this.logger.verbose("Error adding data to table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
            jSimpleQueryForLong = -1;
        }
        return jSimpleQueryForLong;
    }

    public final synchronized void removeEvents(Table table) {
        Intrinsics.checkNotNullParameter(table, "table");
        String tableName = table.getTableName();
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, null, null);
        } catch (SQLiteException unused) {
            this.logger.verbose("Error removing all events from table " + tableName + " Recreating DB");
            deleteDB$clevertap_core_release();
        }
    }

    public final UserEventLogDAO userEventLogDAO() {
        UserEventLogDAOImpl userEventLogDAOImpl = this.userEventLogDao;
        if (userEventLogDAOImpl == null) {
            synchronized (this) {
                userEventLogDAOImpl = this.userEventLogDao;
                if (userEventLogDAOImpl == null) {
                    DatabaseHelper databaseHelper = this.dbHelper;
                    Logger logger = this.logger;
                    Intrinsics.checkNotNullExpressionValue(logger, "logger");
                    UserEventLogDAOImpl userEventLogDAOImpl2 = new UserEventLogDAOImpl(databaseHelper, logger, Table.USER_EVENT_LOGS_TABLE);
                    this.userEventLogDao = userEventLogDAOImpl2;
                    userEventLogDAOImpl = userEventLogDAOImpl2;
                }
            }
        }
        return userEventLogDAOImpl;
    }

    private final boolean belowMemThreshold() {
        return this.dbHelper.belowMemThreshold();
    }

    private final void cleanInternal(Table table, long expiration) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - expiration) / ((long) 1000);
        String tableName = table.getTableName();
        try {
            this.dbHelper.getWritableDatabase().delete(tableName, "created_at <= " + jCurrentTimeMillis, null);
        } catch (SQLiteException e) {
            this.logger.verbose("Error removing stale event records from " + tableName + ". Recreating DB.", e);
            deleteDB$clevertap_core_release();
        }
    }

    public final void deleteDB$clevertap_core_release() {
        this.dbHelper.deleteDatabase();
    }

    private final String fetchPushNotificationId(String id) {
        String tableName = Table.PUSH_NOTIFICATIONS.getTableName();
        String string = "";
        try {
            Cursor cursorQuery = this.dbHelper.getReadableDatabase().query(tableName, null, "data =?", new String[]{id}, null, null, null);
            if (cursorQuery != null) {
                Cursor cursor = cursorQuery;
                try {
                    Cursor cursor2 = cursor;
                    if (cursor2.moveToFirst()) {
                        string = cursor2.getString(cursor2.getColumnIndexOrThrow("data"));
                    }
                    this.logger.verbose("Fetching PID for check - " + string);
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
        } catch (Exception e) {
            this.logger.verbose("Could not fetch records out of database " + tableName + FilenameUtils.EXTENSION_SEPARATOR, e);
        }
        return string;
    }

    private final String getDatabaseName(CleverTapInstanceConfig config) {
        return config.isDefaultInstance() ? DATABASE_NAME : "clevertap_" + config.getAccountId();
    }

    private final String getTemplateMarkersList(int count) {
        StringBuilder sb = new StringBuilder();
        if (count > 0) {
            sb.append("?");
            int i = count - 1;
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(", ?");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
