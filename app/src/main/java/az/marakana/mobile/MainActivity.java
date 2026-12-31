package az.marakana.mobile;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.graphics.Paint;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.os.Bundle;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Html;
import android.text.Editable;
import android.text.InputType;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.GestureDetector;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyProperties;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import java.time.LocalDate;

/**
 * Marakana Mobile Native v2.
 *
 * This app does NOT open /mobile in WebView. The Android UI is native and only
 * communicates with the existing Marakana PC mobile REST API.
 */
public class MainActivity extends Activity {
    // v152: Drawer əvəzinə ikonlu ana ekran; yuxarı solda aktiv sessiyanın username dəyəri.
    // v151: İcarə Paneli > Müştərilər bölməsində yeni sayt qeydiyyatı gözləyən müştərini mobil tətbiqdən Təsdiqlə etmək olur.
    // v142: Hesab Satışı > Hesablar/Satılanlar/Satılmayanlar/İcarə bölmələrində axtarışın sağında Sırala düyməsi əlavə edildi; Tarixə görə və Son dəyişikliyə görə sıralama dəstəklənir.
    // v143: Hesab Satışı sıralanan bölmələrdə axtarış xanası 48dp edilərək Sırala düyməsi ilə eyni hündürlüyə gətirildi.
    // v146: v145 Filtr build xətası düzəldildi; filterButton dəyişəni async callback daxilində düzgün scope-da saxlanılır.
    // v145: Hesab Satışında axtarış xanası bir qədər də kiçildi, Filtr düyməsi əlavə edildi; Növ/Konsol filtrləri seçilir və bölmə dəyişəndə avtomatik sıfırlanır.
// v144: Hesab Satışında başlıqdan axtarış sətrinə qədər üst idarələr sabitdir; yalnız aşağıdakı hesab/müştəri siyahısı scroll olur. Müştəri bölməsində Yeni hesab/Yeni müştəri düymələri də digər bölmələrlə eyniləşdirildi.
    // v141: Hesab Satışı > Yeni hesab yarat: eyni e-mailə bağlı oyun/Bundle dəyişdirilə bilmir; Online/Universal PS4/Universal PS5 növlərindən yalnız çatışmayanlar yaradıla bilir və hər üçü varsa yeni yaradılış bloklanır.
    // v140: Mobil Mesaj qutusunda Master istifadəçi mesajı bütün filiallara və ya seçilmiş konkret filiala göndərə bilir; hədəf/status görünüşü server capability ilə qorunur.
    // v139: Bir PC tapılsa belə avtomatik qoşulmur; seçim pəncərəsi açılır və operator mütləq "Qoşul" basır.
    // Birdən çox PC tapılarsa heç biri avtomatik seçilmir; operator istədiyi PC-ni seçir.
    // v138: Local discovery artıq eyni LAN-dakı bütün Marakana PC-ləri toplayır; operator siyahıdan istədiyini seçib qoşulur.
    // v137: Local IP ekranına eyni LAN daxilində Marakana PC-ni avtomatik tapıb qoşulan təhlükəsiz discovery əlavə edildi.
    // v136: Sol paneldə filial adları cache-dən dərhal görünür; Online/Offline statusları arxa planda yenilənir və menyu aşağı-yuxarı sürüşmür.
    // v135: Online rejimdə WordPress plugin-i olan modullar Gateway-i keçmədən birbaşa REST API-yə gedir; PC-live Terminallar/Mətbəx/login/QR Gateway-də qalır.
    // v134: Online rejimdə sol panelə filial siyahısı və çıxış etmədən filiallararası avtomatik sessiya keçidi əlavə edildi.
    // v133: Online Remote Gateway rejimində mətbəx fon xidməti foreground mətbəx ekranı ilə eyni anda serveri yükləməsin.
    public static volatile boolean APP_FOREGROUND = false;
    public static volatile boolean KITCHEN_FOREGROUND_ACTIVE = false;
    private static final String PREFS = "marakana_native_mobile";
    private static final String KEY_SERVER = "server_base";
    private static final String KEY_LOCAL_SERVER = "local_server_base";
    private static final String KEY_CONNECTION_MODE = "connection_mode";
    private static final String CONNECTION_MODE_LOCAL = "local";
    private static final String CONNECTION_MODE_ONLINE = "online";
    private static final String KEY_REMOTE_TOKEN_ENC = "remote_master_token_enc";
    private static final String KEY_REMOTE_TOKEN_IV = "remote_master_token_iv";
    private static final String KEY_REMOTE_BRANCH_ID = "remote_branch_id";
    private static final String KEY_REMOTE_BRANCH_NAME = "remote_branch_name";
    private static final String KEY_REMOTE_BRANCHES_CACHE = "remote_branches_cache";
    private static final String REMOTE_GATEWAY_BASE = "https://marakana.az";
    private static final String REMOTE_GATEWAY_API = "/wp-json/marakana-remote/v1";
    private static final String DIRECT_DEBT_MOBILE_API = "/wp-json/marakana-debt/v2/mobile";
    private static final String DIRECT_RENTAL_MOBILE_API = "/wp-json/marakana-rental/v2/mobile";
    private static final String DIRECT_BRANCH_MESSAGES_API = "/wp-json/marakana-branch-messages/v1";
    private static final String KEY_USERNAME = "username";
    private static final String KEY_ROLE = "role";
    private static final String KEY_ADMIN_DEBT_ONLY = "admin_debt_only";
    private static final String KEY_AUTO_LOGIN = "auto_login";
    private static final String KEY_PASSWORD_ENC = "password_enc";
    private static final String KEY_PASSWORD_IV = "password_iv";
    private static final String KEY_WHATSAPP_PACKAGE = "whatsapp_default_package";
    private static final String KEY_KITCHEN_NOTIFICATION_SOUND = "kitchen_notification_sound";
    private static final String KEY_KITCHEN_BG_PASSWORD_ENC = "kitchen_bg_password_enc";
    private static final String KEY_KITCHEN_BG_PASSWORD_IV = "kitchen_bg_password_iv";
    private static final String KEY_KITCHEN_BG_SNAPSHOT_INITIALIZED = "kitchen_bg_snapshot_initialized";
    private static final String KEY_KITCHEN_BG_KNOWN_TICKETS = "kitchen_bg_known_tickets";
    private static final String KEY_KITCHEN_CLEARED_TICKET_IDS = "kitchen_cleared_ticket_ids";
    private static final String KITCHEN_NOTIFICATION_SILENT = "__silent__";
    private static final String KITCHEN_NOTIFICATION_CHANNEL_PREFIX = "marakana_kitchen_orders_";
    private static final int REQUEST_NOTIFICATION_PERMISSION = 7301;
    private static final int REQUEST_KITCHEN_SOUND = 7302;
    private static final String KEYSTORE_ALIAS = "marakana_mobile_login_key";
    private static final String KEY_ACCOUNT_SALES_SITE = "account_sales_site";
    private static final String KEY_ACCOUNT_SALES_API_KEY_ENC = "account_sales_api_key_enc";
    private static final String KEY_ACCOUNT_SALES_API_KEY_IV = "account_sales_api_key_iv";
    // v154: Filiallar profil/ana ekran seçim pəncərəsində Online/Offline göstərilir; giriş/keçid məntiqi saxlanılır.
    // v133: Online relay sürət düzəlişi: login rol probe-ları cache ilə ləğv edildi, mətbəx foreground/background dublikat poll dayandırıldı, result long-poll istifadə olunur.
    // v132: Eyni APK həm Local IP, həm də marakana.az Remote Gateway üzərindən filial seçimi ilə işləyir.
    // v120: Hazırdır göndəriləndə üstündən xətt çəkilmiş/silinmiş məhsullar PC-yə hazır cavab kimi göndərilmir; yalnız aktiv məhsullar hazır sayılır.
    // v123: Hesab Satışı axtarış mətni bölmələr arasında saxlanılır; Düzənlə / Sat / İcarə ver sonrası istifadəçi gəldiyi bölmədə qalır.
    // v126: Eyni e-mail üzrə Online hesab tapıldıqda oyun sahəsi tam read-only/disabled kilidlənir; silmək, yazmaq və fərqli oyun seçmək mümkün deyil.\n    // v125: Eyni e-mail üzrə Online artıq varsa yeni Universal PS4/PS5 hesabları Online hesabın eyni oyun/Bundle siyahısına kilidlənir; fərqli oyun seçilə bilmir.
    // v124: Sat əməliyyatında Universal PS4 -> PS4, Universal PS5 -> PS5 avtomatik/fiks; Online manual qalır. Konsol seçimindən PS4/PS5 kombinə seçimi çıxarıldı.
    // v122: Hesab növləri Online / Universal PS4 / Universal PS5 oldu; eyni e-mail üzrə Online artıq varsa yeni hesabda Online seçimi gizlənir.
    // v122: Yeni hesabda konsol seçimi yoxdur; konsol yalnız Sat / İcarə ver axınında seçilir. Offline adı Universal PS4 oldu.
    // v118: Mətbəx sifarişində terminaldan çıxarılan və ya azaldılan məhsullar üstündən xətt çəkilmiş göstərilir.
// v117: Hesablar axtarışında yazılan e-mail Yeni hesab yarat formasına avtomatik ötürülür.
    // v116: Hesablar bölməsində istifadəçinin sabitlədiyi hesab ID-ləri lokal saxlanılır.
    private static final String KEY_ACCOUNT_SALES_PINNED_RECORDS = "account_sales_pinned_records";
    private static final String ACCOUNT_SALES_SORT_DATE = "date";
    private static final String ACCOUNT_SALES_SORT_UPDATED = "updated";
    private static final String KEY_ACCOUNT_SALES_SORT_PREFIX = "account_sales_sort_";
    private static final String ACCOUNT_SALES_DEFAULT_SITE = "https://marakana.az";
    private static final String ACCOUNT_SALES_API_PATH = "/wp-json/marakana-account-sales/v1";
    private static final String[] ACCOUNT_SALES_SECTIONS = {"accounts", "sold", "unsold", "rental", "customers", "settings"};
    private JSONArray accountSalesGameChoices = new JSONArray();
    private JSONArray accountSalesCustomerChoices = new JSONArray();
    private JSONArray accountSalesOnlineEmails = new JSONArray();
    // v125: Online hesabın e-mail -> oyun/Bundle məlumatı; yeni Universal variantlarda oyun mənbəyi budur.
    private JSONArray accountSalesOnlineAccounts = new JSONArray();
    // v141: Yeni hesab yarat axınında eyni e-mail üzrə bütün mövcud hesab növləri və oyun kilidi üçün tam hesab siyahısı cache-i.
    private JSONArray accountSalesEmailAccounts = new JSONArray();
    // v123: Hesab Satışı bölmələri arasında istifadəçi özü silməyənədək axtarış mətni qorunur.
    private String accountSalesSearchQuery = "";
    // v145: Hesab Satışı Növ/Konsol filtrləri yalnız cari bölmə sessiyası üçündür; bölmə dəyişəndə sıfırlanır.
    private final LinkedHashSet<String> accountSalesSelectedTypeFilters = new LinkedHashSet<>();
    private final LinkedHashSet<String> accountSalesSelectedConsoleFilters = new LinkedHashSet<>();
    // v123: Düzənlə / Sat / İcarə ver əməliyyatlarından sonra dəqiq gəlinən bölməyə qayıtmaq üçün son aktiv bölmə.
    private String accountSalesActiveSection = "accounts";
    // v111: Müştəri detalında hesab düzəlişindən sonra eyni səhifəyə qayıtmaq üçün kontekst.
    private JSONObject accountSalesCustomerDetailContext = null;

    private static final int BG = Color.rgb(240, 245, 250);
    private static final int CARD = Color.WHITE;
    private static final int TEXT = Color.rgb(31, 50, 69);
    private static final int MUTED = Color.rgb(105, 127, 149);
    private static final int BLUE = Color.rgb(48, 132, 239);
    private static final int GREEN = Color.rgb(28, 133, 90);
    private static final int ORANGE = Color.rgb(181, 90, 37);
    private static final int BORDER = Color.rgb(216, 227, 238);

    private final ExecutorService io = Executors.newCachedThreadPool();
    private SharedPreferences prefs;
    private MarakanaUpdateManager mobileUpdateManager;
    private LinearLayout root;
    private LinearLayout content;
    // v153: bütün giriş edilmiş ekranlar üçün sabit alt naviqasiya sahəsi.
    private LinearLayout persistentBottomNavigationHost;
    private ProgressBar busy;
    private EditText serverAddressInput = null;

    private String connectionMode = CONNECTION_MODE_LOCAL;
    private String serverBase = "";
    private String sessionToken = "";
    private String username = "";
    private String role = "hall";
    private String roleLabel = "Zal";
    private boolean adminDebtOnly = false;
    private String sessionPassword = "";
    private boolean canHall = false;
    private boolean canKitchen = false;
    private boolean canAdmin = false;
    // v50: Kamera/deep-link/HTTP Admin QR keçidini login tamamlanana qədər saxla.
    private String pendingAdminApprovalDeepLink = "";
    private final Map<String, LinkedHashMap<String, OrderCartItem>> orderCarts = new HashMap<>();
    // v133: Login ekranındakı /users cavabından rol icazələrini cache edib Online girişdə əlavə login/logout probe-larını aradan qaldırırıq.
    private final Map<String, Set<String>> loginUserRoleCache = new java.util.concurrent.ConcurrentHashMap<>();
    private FrameLayout activeOrderCartButton = null;
    private String activeOrderCartStation = "";
    private Runnable currentBackAction = null;
    private boolean dashboardVisible = false;
    private boolean openKitchenAfterNotificationLogin = false;
    private AlertDialog dashboardBranchesDialog = null;
    private long lastExitBackPressedAt = 0L;
    private static final long EXIT_BACK_INTERVAL_MS = 2000L;
    // v154: köhnə sol drawer və qlobal swipe vəziyyət dəyişənləri tam silindi.
    private static final String[] DEBT_CATEGORIES = {"İşçi", "Müştəri", "Firma"};
    private static final String[] KITCHEN_CATEGORIES = {"Hazırlanır", "Hazırdır"};
    private static final long KITCHEN_LIVE_REFRESH_MS = 750L;
    private static final long ONLINE_KITCHEN_LIVE_REFRESH_MS = 2500L;
    private final Handler kitchenRefreshHandler = new Handler(Looper.getMainLooper());
    // v177: Açılış videosu çıxarılıb; login və dashboard gecikmədən göstərilir.
    private Runnable kitchenRefreshRunnable = null;
    private boolean kitchenAutoRefreshActive = false;
    private boolean activityVisible = false;
    private int kitchenRefreshGeneration = 0;
    private LinearLayout kitchenLiveRecordsHost = null;
    private String kitchenLiveCategory = "Hazırlanır";
    private String kitchenLastTicketsSignature = "";
    private final Set<String> kitchenKnownTicketKeys = new HashSet<>();
    private final Set<Integer> kitchenClearedTicketIds = new HashSet<>();
    private boolean kitchenNotificationSnapshotInitialized = false;
    private int kitchenNotificationSequence = 41000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        String storedMode = normalizeConnectionMode(prefs.getString(KEY_CONNECTION_MODE, ""));
        if (storedMode.isEmpty()) {
            // v131 və daha köhnə quraşdırmalar avtomatik əvvəlki Local IP rejimində qalır.
            storedMode = CONNECTION_MODE_LOCAL;
        }
        connectionMode = storedMode;
        String storedLocalServer = prefs.getString(KEY_LOCAL_SERVER, prefs.getString(KEY_SERVER, ""));
        serverBase = isOnlineMode() ? REMOTE_GATEWAY_BASE : normalizeServerBase(storedLocalServer);
        loadKitchenClearedTicketIds();
        username = prefs.getString(KEY_USERNAME, "");
        role = prefs.getString(KEY_ROLE, "hall");
        adminDebtOnly = prefs.getBoolean(KEY_ADMIN_DEBT_ONLY, false);
        captureAdminApprovalDeepLink(getIntent());
        // v50: Tətbiq QR/deep-link ilə soyuq start olarsa əvvəlcədən yadda qalan
        // filialı yox, QR-ın aid olduğu PC serverini giriş hədəfi et.
        preparePendingAdminApprovalServerForLogin();
        boolean openKitchenFromNotification = getIntent() != null && getIntent().getBooleanExtra("open_kitchen", false);
        openKitchenAfterNotificationLogin = openKitchenFromNotification;
        buildRoot();
        // v177: Açılış videosu yoxdur. Yeniləmə yoxlaması girişdən və ana dashboard
        // tam render olunandan sonra arxa planda aparılır; yoxlama zamanı popup açılmır.
        mobileUpdateManager = new MarakanaUpdateManager(this);
        if ("kitchen".equals(role) && hasKitchenBackgroundPassword()) {
            startKitchenBackgroundService();
        }
        if (!hasConfiguredConnection()) {
            showServerSetup();
        } else if (openKitchenFromNotification && "kitchen".equals(role) && !username.isEmpty()) {
            String kitchenPassword = loadKitchenBackgroundPassword();
            if (!kitchenPassword.isEmpty()) autoLogin(username, kitchenPassword, "kitchen", false);
            else showLogin();
        } else if (prefs.getBoolean(KEY_AUTO_LOGIN, false) && !username.isEmpty()) {
            String savedPassword = loadSavedPassword();
            if (!savedPassword.isEmpty()) autoLogin(username, savedPassword, role, adminDebtOnly);
            else showLogin();
        } else {
            showLogin();
        }
    }

    private void maybeCheckMobileUpdates() {
        if (mobileUpdateManager != null && dashboardVisible
                && sessionToken != null && !sessionToken.trim().isEmpty()) {
            mobileUpdateManager.checkAfterDashboardShown();
        }
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        // Məcburi yeniləmə təsdiqi açıqdırsa kənar QR/deep-link keçidləri icra edilmir.
        if (mobileUpdateManager != null && mobileUpdateManager.isUpdateRequired()) return;
        // v177: Launcher-dən yenidən önə gətirildikdə video açılmır.
        // Mövcud QR/deep-link marşrutlaşdırması dəyişmir.
        if (captureAdminApprovalDeepLink(intent)) {
            String previousServer = normalizeServerBase(serverBase);
            preparePendingAdminApprovalServerForLogin();
            if ((sessionToken == null || sessionToken.trim().isEmpty())
                    && !normalizeServerBase(serverBase).equalsIgnoreCase(previousServer)) {
                showLogin();
                toast("Filial serveri QR-a uyğun seçildi.");
            }
            handlePendingAdminApprovalDeepLink();
        }
    }

    private boolean captureAdminApprovalDeepLink(Intent intent) {
        if (intent == null) return false;
        Uri data = intent.getData();
        if (data == null) return false;
        String scheme = data.getScheme() == null ? "" : data.getScheme().trim();
        String host = data.getHost() == null ? "" : data.getHost().trim();
        String path = data.getPath() == null ? "" : data.getPath().trim();
        boolean customApproval = ("marakana".equalsIgnoreCase(scheme) || "marakanaadmin".equalsIgnoreCase(scheme) || "intent".equalsIgnoreCase(scheme))
                && "admin-approval".equalsIgnoreCase(host);
        boolean httpApproval = ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                && ("/api/mobile/admin/qr/open".equals(path) || "/api/mobile/admin/qr/fallback".equals(path));
        if (!customApproval && !httpApproval) return false;
        String challenge = data.getQueryParameter("challenge");
        if (challenge == null || challenge.trim().isEmpty()) {
            toast("Admin QR təsdiq kodu boşdur.");
            return true;
        }
        pendingAdminApprovalDeepLink = data.toString();
        return true;
    }

    private void handlePendingAdminApprovalDeepLink() {
        if (pendingAdminApprovalDeepLink == null || pendingAdminApprovalDeepLink.trim().isEmpty()) return;
        if (sessionToken == null || sessionToken.trim().isEmpty()) return;
        final String approvalLink = pendingAdminApprovalDeepLink;
        pendingAdminApprovalDeepLink = "";
        // v50: Cari filialdakı lokal canAdmin göstəricisi başqa filial üçün qərar vermir.
        // QR hansı PC-yə aiddirsə, həmin serverdə istifadəçinin real Admin icazəsi
        // /api/mobile/admin/qr/approve tərəfindən yoxlanılır.
        approveAdminQrChallenge(approvalLink);
    }

    private String extractAdminApprovalServerQuietly(String rawValue) {
        String raw = rawValue == null ? "" : rawValue.trim();
        if (raw.isEmpty()) return "";
        try {
            Uri link = Uri.parse(raw);
            String scheme = link.getScheme() == null ? "" : link.getScheme().trim();
            String path = link.getPath() == null ? "" : link.getPath().trim();
            boolean httpApproval = ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && ("/api/mobile/admin/qr/open".equals(path) || "/api/mobile/admin/qr/fallback".equals(path));
            String serverValue = link.getQueryParameter("server");
            String target = serverValue == null ? "" : normalizeServerBase(serverValue.trim());
            if (target.isEmpty() && httpApproval && link.getAuthority() != null && !link.getAuthority().trim().isEmpty()) {
                target = normalizeServerBase(scheme + "://" + link.getAuthority().trim());
            }
            if (!target.isEmpty()) return target;
        } catch (Exception ignored) {}
        try {
            JSONObject obj = new JSONObject(raw);
            return normalizeServerBase(obj.optString("server", "").trim());
        } catch (Exception ignored) {}
        return "";
    }

    private void preparePendingAdminApprovalServerForLogin() {
        if (sessionToken != null && !sessionToken.trim().isEmpty()) return;
        if (pendingAdminApprovalDeepLink == null || pendingAdminApprovalDeepLink.trim().isEmpty()) return;
        String target = extractAdminApprovalServerQuietly(pendingAdminApprovalDeepLink);
        if (target.isEmpty()) return;
        String current = normalizeServerBase(serverBase);
        if (target.equalsIgnoreCase(current)) return;
        activateLocalConnection(target);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (prefs != null && sessionToken != null && !sessionToken.isEmpty()) syncMarakanaPush();
        scheduleNotificationBadge();
        if (mobileUpdateManager != null) mobileUpdateManager.onHostResume();
        // Eyni activity launcher-dən yenidən açıldıqda (singleTask) köhnə manifestlə
        // sonsuza qədər qalmasın, lakin tez-tez tab dəyişmək serveri yükləməsin.
        if (dashboardVisible && content != null)
            content.post(this::maybeCheckMobileUpdates);
        // v50: Chrome-dan tətbiqə keçid zamanı intent artıq tutulubsa, sessiya hazır olan
        // kimi pending Admin QR təsdiqini yenidən işlət.
        handlePendingAdminApprovalDeepLink();
    }

    @Override
    protected void onStart() {
        super.onStart();
        activityVisible = true;
        if(prefs!=null)prefs.registerOnSharedPreferenceChangeListener(inboxChangeListener);
        scheduleNotificationBadge();
        APP_FOREGROUND = true;
        scheduleTerminalRefresh(0L);
        if (kitchenAutoRefreshActive && kitchenRefreshRunnable != null) {
            kitchenRefreshHandler.removeCallbacks(kitchenRefreshRunnable);
            kitchenRefreshHandler.post(kitchenRefreshRunnable);
        }
    }

    @Override
    protected void onStop() {
        activityVisible = false;
        notificationBadgeHandler.removeCallbacks(notificationBadgeTask);
        if(prefs!=null)prefs.unregisterOnSharedPreferenceChangeListener(inboxChangeListener);
        terminalRefreshHandler.removeCallbacks(terminalRefreshTask);
        APP_FOREGROUND = false;
        if (kitchenRefreshRunnable != null) {
            kitchenRefreshHandler.removeCallbacks(kitchenRefreshRunnable);
        }
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        APP_FOREGROUND = false;
        KITCHEN_FOREGROUND_ACTIVE = false;
        stopKitchenAutoRefresh();
        if (mobileUpdateManager != null) mobileUpdateManager.destroy();
        super.onDestroy();
        io.shutdownNow();
    }

    @Override
    public void onBackPressed() {
        if (mobileUpdateManager != null && mobileUpdateManager.isUpdateRequired()) return;
        if (dashboardBranchesDialog != null && dashboardBranchesDialog.isShowing()) {
            dashboardBranchesDialog.dismiss();
            dashboardBranchesDialog = null;
            return;
        }

        if (currentBackAction != null) {
            Runnable action = currentBackAction;
            currentBackAction = null;
            lastExitBackPressedAt = 0L;
            action.run();
            return;
        }

        if (!sessionToken.isEmpty() && !dashboardVisible) {
            lastExitBackPressedAt = 0L;
            showDashboard();
            return;
        }

        long now = System.currentTimeMillis();
        if (now - lastExitBackPressedAt <= EXIT_BACK_INTERVAL_MS) {
            lastExitBackPressedAt = 0L;
            super.onBackPressed();
            return;
        }

        lastExitBackPressedAt = now;
        toast("Proqramdan çıxmaq üçün geri düyməsinə bir daha basın.");
    }

    private int dp(int v) { return Math.round(v * getResources().getDisplayMetrics().density); }

    private int getStatusBarInset() {
        int result = 0;
        int resId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resId > 0) result = getResources().getDimensionPixelSize(resId);
        return result;
    }

    private GradientDrawable bg(int color, int radius, int strokeColor) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        if (strokeColor != Color.TRANSPARENT) d.setStroke(dp(1), strokeColor);
        return d;
    }

    private TextView text(String value, float sp, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(sp);
        t.setTextColor(color);
        t.setGravity(Gravity.CENTER_VERTICAL);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private Button button(String label, int background, int foreground) {
        Button b = new Button(this);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(15);
        b.setTextColor(foreground);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setMinHeight(0);
        b.setMinimumHeight(0);
        b.setPadding(dp(14), 0, dp(14), 0);
        b.setBackground(bg(background, 14, background == CARD ? BORDER : background));
        b.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        return b;
    }

    private EditText input(String hint) {
        EditText e = new EditText(this);
        e.setHint(hint);
        e.setSingleLine(true);
        e.setTextColor(TEXT);
        e.setHintTextColor(Color.rgb(145, 159, 174));
        e.setTextSize(15);
        e.setPadding(dp(14), 0, dp(14), 0);
        e.setBackground(bg(CARD, 14, BORDER));
        e.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        installSearchClearBehavior(e, hint);
        return e;
    }

    private boolean isSearchLikeHint(String hint) {
        if (hint == null) return false;
        return hint.toLowerCase(Locale.ROOT).contains("axtar");
    }

    private void updateSearchClearIcon(EditText field) {
        if (field == null) return;
        CharSequence hintSeq = field.getHint();
        if (!isSearchLikeHint(hintSeq == null ? "" : hintSeq.toString())) return;
        boolean hasText = field.getText() != null && field.getText().length() > 0;
        field.setCompoundDrawablePadding(dp(8));
        field.setCompoundDrawablesWithIntrinsicBounds(
                null,
                null,
                hasText ? getDrawable(android.R.drawable.ic_menu_close_clear_cancel) : null,
                null
        );
    }

    private void installSearchClearBehavior(EditText field, String hint) {
        if (field == null || !isSearchLikeHint(hint)) return;
        updateSearchClearIcon(field);
        field.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                updateSearchClearIcon(field);
            }
        });
        field.setOnTouchListener((v, event) -> {
            if (event.getAction() == MotionEvent.ACTION_UP) {
                android.graphics.drawable.Drawable end = field.getCompoundDrawables()[2];
                if (end != null && event.getX() >= (field.getWidth() - field.getPaddingRight() - end.getBounds().width() - dp(6))) {
                    field.setText("");
                    field.requestFocus();
                    return true;
                }
            }
            return false;
        });
    }


    private String normalizeAzerbaijanPhone(String value) {
        String raw = value == null ? "" : value.trim();
        if (raw.isEmpty()) return "";
        String digits = raw.replaceAll("[^0-9]", "");
        if (digits.startsWith("994") && digits.length() == 12) {
            return "+994" + digits.substring(3);
        }
        if (digits.startsWith("0") && digits.length() == 10) {
            return "+994" + digits.substring(1);
        }
        if (!digits.startsWith("0") && digits.length() == 9) {
            return "+994" + digits;
        }
        return raw;
    }

    private void applyPhoneNormalization(EditText field) {
        if (field == null) return;
        String current = field.getText() == null ? "" : field.getText().toString();
        String normalized = normalizeAzerbaijanPhone(current);
        if (!normalized.equals(current)) {
            field.setText(normalized);
            field.setSelection(field.getText().length());
        }
    }

    private void installPhoneAutoFormat(EditText field) {
        if (field == null) return;
        applyPhoneNormalization(field);
        final boolean[] selfChange = new boolean[]{false};
        field.addTextChangedListener(new android.text.TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(android.text.Editable s) {
                if (selfChange[0]) return;
                String current = s == null ? "" : s.toString();
                String normalized = normalizeAzerbaijanPhone(current);
                if (!normalized.equals(current) && normalized.startsWith("+994")) {
                    selfChange[0] = true;
                    field.setText(normalized);
                    field.setSelection(field.getText().length());
                    selfChange[0] = false;
                }
            }
        });
        field.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) applyPhoneNormalization(field);
        });
    }

    private LinearLayout card() {
        LinearLayout c = new LinearLayout(this);
        c.setOrientation(LinearLayout.VERTICAL);
        c.setPadding(dp(16), dp(14), dp(16), dp(14));
        c.setBackground(bg(CARD, 18, BORDER));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, dp(12));
        c.setLayoutParams(lp);
        return c;
    }

    private void buildRoot() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(BG);
        setContentView(root);

        busy = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
        busy.setIndeterminate(true);
        busy.setVisibility(View.GONE);
        root.addView(busy, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(3)));

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        root.addView(content, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        // v153: tək, sabit alt panel — məzmunu örtmür, bütün ekranlarda eyni yerdə qalır.
        persistentBottomNavigationHost = new LinearLayout(this);
        persistentBottomNavigationHost.setOrientation(LinearLayout.VERTICAL);
        persistentBottomNavigationHost.setVisibility(View.GONE);
        root.addView(persistentBottomNavigationHost,
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(86)));
    }

    private void clear() {
        notificationBadgeHandler.removeCallbacks(notificationBadgeTask);
        notificationBadge=null;
        terminalRefreshHandler.removeCallbacks(terminalRefreshTask);
        terminalListHost = null;
        terminalListStatus = null;
        stopKitchenAutoRefresh();
        activeOrderCartButton = null;
        activeOrderCartStation = "";
        content.removeAllViews();
        dashboardVisible = false;
        // Mövcud bölməyə görə tablar sonradan qoşulur, form/detallarda yalnız Əsas qalır.
        showPersistentBottomNavigation(null);
    }

    // v153: bütün bölmələrin alt panelində ən birinci Əsas düyməsi.
    // Bölmə tabları mövcud View və onClick-ləri ilə bu vahid bara köçürülür.
    private void showPersistentBottomNavigation(LinearLayout sectionFooter) {
        if (persistentBottomNavigationHost == null) return;
        persistentBottomNavigationHost.removeAllViews();
        if (sessionToken == null || sessionToken.trim().isEmpty() || dashboardVisible) {
            persistentBottomNavigationHost.setVisibility(View.GONE);
            return;
        }
        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER);
        bar.setPadding(dp(5), dp(6), dp(5), dp(6));
        bar.setBackground(bg(Color.WHITE, 22, BORDER));
        bar.setElevation(dp(8));
        LinearLayout.LayoutParams barLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        barLp.setMargins(dp(8), 0, dp(8), dp(7));
        persistentBottomNavigationHost.addView(bar, barLp);

        LinearLayout home = buildRentalFooterTab("⌂", "Əsas", false);
        home.setContentDescription("Əsas — ana ekrana qayıt");
        home.setOnClickListener(v -> showDashboard());
        bar.addView(home, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f));

        if (sectionFooter != null) {
            while (sectionFooter.getChildCount() > 0) {
                View tab = sectionFooter.getChildAt(0);
                sectionFooter.removeViewAt(0);
                LinearLayout.LayoutParams tabLp = new LinearLayout.LayoutParams(
                        0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
                tabLp.leftMargin = dp(3);
                bar.addView(tab, tabLp);
            }
        }
        persistentBottomNavigationHost.setVisibility(View.VISIBLE);
    }

    private void setBusy(boolean value) {
        runOnUiThread(() -> busy.setVisibility(value ? View.VISIBLE : View.GONE));
    }

    private ScrollView screenWithBody(String title, boolean back, Runnable backAction) {
        return screenWithBody(title, back, backAction, null);
    }

    private ScrollView screenWithBody(String title, boolean back, Runnable backAction, Runnable refreshAction) {
        currentBackAction = back ? backAction : null;
        clear();
        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(14), dp(12), dp(14), dp(14));
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        LinearLayout header = buildMainHeader(title, back, backAction);
        shell.addView(header);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        // v154: sol menyu yoxdur; native scroll və pull-to-refresh işləyir.
        addPullToRefreshContent(shell, scroll, refreshAction);
        return scroll;
    }

    private ScrollView screenWithOrderCartHeader(String title, String station, Runnable backAction) {
        return screenWithOrderCartHeader(title, station, backAction, null);
    }

    private ScrollView screenWithOrderCartHeader(String title, String station, Runnable backAction, Runnable refreshAction) {
        currentBackAction = backAction;
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(14), dp(12), dp(14), dp(14));
        content.addView(shell, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));

        LinearLayout header = buildMainHeader(title, true, backAction);
        activeOrderCartStation = station;
        activeOrderCartButton = buildOrderCartHeaderButton(station);
        header.addView(activeOrderCartButton, new LinearLayout.LayoutParams(dp(52), dp(48)));
        shell.addView(header);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        addPullToRefreshContent(shell, scroll, refreshAction);
        return scroll;
    }

    // v104: YouTube tipli pull-to-refresh. Yalnız siyahı yuxarı həddə olanda
    // ekranın mərkəzindən aşağı dartmaq cari məlumat ekranını yenidən yükləyir.
    private void addPullToRefreshContent(LinearLayout shell, ScrollView scroll, Runnable refreshAction) {
        if (refreshAction == null) {
            shell.addView(scroll, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    0,
                    1f
            ));
            return;
        }

        SwipeRefreshLayout swipeRefresh = new SwipeRefreshLayout(this);
        swipeRefresh.setDistanceToTriggerSync(dp(72));
        swipeRefresh.setProgressViewOffset(false, -dp(28), dp(52));
        swipeRefresh.setOnChildScrollUpCallback((parent, child) -> scroll.canScrollVertically(-1));
        swipeRefresh.addView(scroll, new SwipeRefreshLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
        ));
        swipeRefresh.setOnRefreshListener(() -> {
            swipeRefresh.setRefreshing(false);
            swipeRefresh.post(refreshAction);
        });
        shell.addView(swipeRefresh, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
        ));
    }

    private FrameLayout buildOrderCartHeaderButton(String station) {
        FrameLayout holder = new FrameLayout(this);
        holder.setClickable(true);
        holder.setFocusable(true);
        holder.setContentDescription("Səbət");
        holder.setBackgroundColor(Color.TRANSPARENT);

        TextView icon = text("🛒", 25, TEXT, false);
        icon.setGravity(Gravity.CENTER);
        FrameLayout.LayoutParams iconLp = new FrameLayout.LayoutParams(
                dp(46),
                dp(46),
                Gravity.CENTER
        );
        holder.addView(icon, iconLp);

        TextView badge = text("", 10, Color.WHITE, true);
        badge.setTag("order_cart_badge");
        badge.setGravity(Gravity.CENTER);
        badge.setMinWidth(dp(20));
        badge.setMinHeight(dp(20));
        badge.setPadding(dp(4), 0, dp(4), 0);
        GradientDrawable badgeBg = new GradientDrawable();
        badgeBg.setColor(Color.rgb(220, 45, 55));
        badgeBg.setCornerRadius(dp(20));
        badge.setBackground(badgeBg);

        FrameLayout.LayoutParams badgeLp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                dp(20),
                Gravity.TOP | Gravity.END
        );
        badgeLp.setMargins(0, 0, 0, 0);
        holder.addView(badge, badgeLp);

        holder.setOnClickListener(v -> showOrderCart(station));
        updateOrderCartHeaderBadge(station);
        return holder;
    }

    private void updateOrderCartHeaderBadge(String station) {
        if (activeOrderCartButton == null) return;
        if (!station.equals(activeOrderCartStation)) return;

        View badgeView = activeOrderCartButton.findViewWithTag("order_cart_badge");
        if (!(badgeView instanceof TextView)) return;

        TextView badge = (TextView) badgeView;
        int count = cartTotalQty(station);
        if (count <= 0) {
            badge.setVisibility(View.GONE);
            badge.setText("");
        } else {
            badge.setVisibility(View.VISIBLE);
            badge.setText(count > 99 ? "99+" : String.valueOf(count));
        }
    }

    private LinearLayout buildMainHeader(String title, boolean back, Runnable backAction) {
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(4), getStatusBarInset() + dp(6), dp(4), dp(10));

        if (back) {
            Button b = button("‹", CARD, TEXT);
            b.setTextSize(26);
            b.setLayoutParams(new LinearLayout.LayoutParams(dp(52), dp(46)));
            b.setOnClickListener(v -> { if (backAction != null) backAction.run(); });
            header.addView(b);
        } else if (!sessionToken.isEmpty()) {
            Button home = button("⌂", CARD, BLUE);
            home.setTextSize(26);
            home.setContentDescription("Ana ekran");
            home.setLayoutParams(new LinearLayout.LayoutParams(dp(52), dp(46)));
            home.setOnClickListener(v -> showDashboard());
            header.addView(home);
        }

        TextView h = text(title, 21, TEXT, true);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(0, dp(48), 1f);
        hp.setMargins((back || !sessionToken.isEmpty()) ? dp(10) : 0, 0, 0, 0);
        header.addView(h, hp);
        return header;
    }

    private void addBranchSectionLabel(LinearLayout panel, String label) {
        TextView title = text(label, 11, MUTED, true);
        title.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(30));
        lp.setMargins(dp(4), 0, 0, dp(4));
        panel.addView(title, lp);
    }

    private void addOnlineBranchSelectionSection(LinearLayout menu) {
        addBranchSectionLabel(menu, "FİLİALLAR");

        // v136: filial sahəsinin hündürlüyü sabitdir. Statuslar gec gəlsə və ya
        // filial sayı yenilənsə belə MENYU/Terminallar/Mətbəx aşağı-yuxarı tullanmasın.
        ScrollView branchScroll = new ScrollView(this);
        branchScroll.setFillViewport(false);
        branchScroll.setVerticalScrollBarEnabled(false);
        branchScroll.setNestedScrollingEnabled(true);
        LinearLayout branchHost = new LinearLayout(this);
        branchHost.setOrientation(LinearLayout.VERTICAL);
        branchScroll.addView(branchHost, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        menu.addView(branchScroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(162)));

        int currentId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
        String currentName = prefs.getString(KEY_REMOTE_BRANCH_NAME, "").trim();
        if (currentName.isEmpty()) currentName = currentId > 0 ? "Filial #" + currentId : "Filial seçilməyib";

        // Əvvəlki uğurlu /branches cavabından saxlanmış adları dərhal göstəririk.
        // Online/Offline statusu isə filial seçimi pəncərəsi açılanda ayrıca təzələnir.
        JSONArray cachedBranches = loadRemoteBranchesCache();
        Set<Integer> renderedIds = new HashSet<>();
        boolean renderedAny = false;
        if (currentId > 0) {
            Button current = createBranchChoiceButton(currentId, currentName, null, currentId);
            branchHost.addView(current, branchChoiceLayoutParams());
            renderedIds.add(currentId);
            renderedAny = true;
        }
        for (int i = 0; i < cachedBranches.length(); i++) {
            JSONObject item = cachedBranches.optJSONObject(i);
            if (item == null) continue;
            int id = item.optInt("id", 0);
            if (id <= 0 || renderedIds.contains(id)) continue;
            String name = item.optString("name", "Filial #" + id).trim();
            if (name.isEmpty()) name = "Filial #" + id;
            Button branch = createBranchChoiceButton(id, name, null, currentId);
            branchHost.addView(branch, branchChoiceLayoutParams());
            renderedIds.add(id);
            renderedAny = true;
        }
        if (!renderedAny) {
            TextView waiting = text("Filial siyahısı hazırlanır…", 12, MUTED, false);
            waiting.setPadding(dp(12), dp(10), dp(12), dp(10));
            branchHost.addView(waiting, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
        }

        String remoteToken = loadRemoteTokenSecurely();
        if (remoteToken.isEmpty()) return;

        io.execute(() -> {
            try {
                JSONObject result = remoteGatewayCall("GET", REMOTE_GATEWAY_API + "/branches", null, remoteToken, 9000);
                JSONArray branches = result.optJSONArray("branches");
                List<Integer> ids = new ArrayList<>();
                List<String> names = new ArrayList<>();
                List<Boolean> states = new ArrayList<>();
                if (branches != null) {
                    saveRemoteBranchesCache(branches);
                    for (int i = 0; i < branches.length(); i++) {
                        JSONObject item = branches.optJSONObject(i);
                        if (item == null) continue;
                        int id = item.optInt("id", 0);
                        if (id <= 0) continue;
                        String name = item.optString("name", item.optString("branch_name", "Filial #" + id)).trim();
                        boolean online = item.optBoolean("online", false);
                        ids.add(id);
                        names.add(name.isEmpty() ? "Filial #" + id : name);
                        states.add(online);
                    }
                }

                runOnUiThread(() -> {
                    // Yalnız filial siyahısının içini yeniləyirik; digər ekranlara toxunmuruq.
                    branchHost.removeAllViews();
                    if (ids.isEmpty()) {
                        TextView emptyBranches = text("Filial siyahısı alınmadı.", 12, MUTED, false);
                        emptyBranches.setPadding(dp(12), dp(10), dp(12), dp(10));
                        branchHost.addView(emptyBranches, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
                        return;
                    }

                    int selectedId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
                    for (int i = 0; i < ids.size(); i++) {
                        Button branch = createBranchChoiceButton(ids.get(i), names.get(i), states.get(i), selectedId);
                        branchHost.addView(branch, branchChoiceLayoutParams());
                    }
                });
            } catch (Exception ex) {
                // Cache-dəki filial adlarını ekranda saxlayırıq. Sadəcə status yenilənmədiyini bildiririk.
                runOnUiThread(() -> {
                    if (branchHost.getChildCount() == 0) {
                        TextView retry = text("Statuslar yenilənmədi. Paneli yenidən açın.", 12, MUTED, false);
                        retry.setPadding(dp(12), dp(10), dp(12), dp(10));
                        branchHost.addView(retry, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
                    }
                });
            }
        });
    }

    private LinearLayout.LayoutParams branchChoiceLayoutParams() {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        lp.setMargins(0, 0, 0, dp(6));
        return lp;
    }

    private Button createBranchChoiceButton(int id, String rawName, Boolean onlineState, int selectedId) {
        String name = rawName == null ? "" : rawName.trim();
        if (name.isEmpty()) name = "Filial #" + id;
        boolean selected = id == selectedId;
        boolean statusKnown = onlineState != null;
        boolean online = statusKnown && onlineState;

        String prefix = selected ? "✓ " : (statusKnown ? (online ? "● " : "○ ") : "◌ ");
        String suffix = statusKnown ? (online ? "  •  Online" : "  •  Offline") : "  •  Yoxlanılır…";
        int bgColor = selected ? Color.rgb(238, 246, 255) : CARD;
        int textColor = selected ? BLUE : (statusKnown ? (online ? TEXT : MUTED) : MUTED);

        Button branch = button(prefix + name + suffix, bgColor, textColor);
        branch.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        branch.setAllCaps(false);
        final String branchName = name;
        branch.setOnClickListener(v -> {
            if (selected) {
                toast("Hazırda " + branchName + " filialındasınız.");
                return;
            }
            if (!statusKnown) {
                toast(branchName + " filialının Online/Offline statusu yoxlanılır.");
                return;
            }
            if (!online) {
                toast(branchName + " hazırda Offline-dir. PC online olduqda keçid edə bilərsiniz.");
                return;
            }
            if (dashboardBranchesDialog != null) {
                dashboardBranchesDialog.dismiss();
                dashboardBranchesDialog = null;
            }
            switchOnlineBranch(id, branchName);
        });
        return branch;
    }

    private JSONArray loadRemoteBranchesCache() {
        String raw = prefs.getString(KEY_REMOTE_BRANCHES_CACHE, "");
        if (raw == null || raw.trim().isEmpty()) return new JSONArray();
        try { return new JSONArray(raw); }
        catch (Exception ignored) { return new JSONArray(); }
    }

    private void saveRemoteBranchesCache(JSONArray branches) {
        if (branches == null) return;
        JSONArray clean = new JSONArray();
        Set<Integer> seen = new HashSet<>();
        for (int i = 0; i < branches.length(); i++) {
            JSONObject item = branches.optJSONObject(i);
            if (item == null) continue;
            int id = item.optInt("id", 0);
            if (id <= 0 || seen.contains(id)) continue;
            String name = item.optString("name", item.optString("branch_name", "Filial #" + id)).trim();
            if (name.isEmpty()) name = "Filial #" + id;
            try {
                JSONObject cached = new JSONObject();
                cached.put("id", id);
                cached.put("name", name);
                clean.put(cached);
                seen.add(id);
            } catch (Exception ignored) {}
        }
        if (clean.length() > 0) prefs.edit().putString(KEY_REMOTE_BRANCHES_CACHE, clean.toString()).apply();
    }

    private LinearLayout scrollBody(ScrollView scroll) {
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(0, dp(4), 0, dp(22));
        scroll.addView(body, new ScrollView.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return body;
    }

    private String normalizeServerBase(String raw) {
        String v = raw == null ? "" : raw.trim();
        if (v.isEmpty()) return "";
        if (!v.toLowerCase(Locale.ROOT).startsWith("http://") && !v.toLowerCase(Locale.ROOT).startsWith("https://")) v = "http://" + v;
        while (v.endsWith("/")) v = v.substring(0, v.length() - 1);
        String lower = v.toLowerCase(Locale.ROOT);
        if (lower.endsWith("/mobile")) v = v.substring(0, v.length() - 7);
        else if (lower.endsWith("/api")) v = v.substring(0, v.length() - 4);
        return v;
    }

    private String normalizeConnectionMode(String raw) {
        String value = raw == null ? "" : raw.trim().toLowerCase(Locale.ROOT);
        if (CONNECTION_MODE_ONLINE.equals(value)) return CONNECTION_MODE_ONLINE;
        if (CONNECTION_MODE_LOCAL.equals(value)) return CONNECTION_MODE_LOCAL;
        return "";
    }

    private boolean isOnlineMode() {
        return CONNECTION_MODE_ONLINE.equals(connectionMode);
    }

    private boolean hasConfiguredConnection() {
        if (isOnlineMode()) {
            return prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) > 0 && !loadRemoteTokenSecurely().isEmpty();
        }
        return !normalizeServerBase(serverBase).isEmpty();
    }

    private void activateLocalConnection(String base) {
        MarakanaPush.disable(this);
        connectionMode = CONNECTION_MODE_LOCAL;
        serverBase = normalizeServerBase(base);
        prefs.edit()
                .putString(KEY_CONNECTION_MODE, CONNECTION_MODE_LOCAL)
                .putString(KEY_LOCAL_SERVER, serverBase)
                .putString(KEY_SERVER, serverBase)
                .apply();
    }

    private void activateOnlineConnection(String token, int branchId, String branchName) {
        if (!token.equals(loadRemoteTokenSecurely())) MarakanaPush.disable(this);
        saveRemoteTokenSecurely(token);
        connectionMode = CONNECTION_MODE_ONLINE;
        serverBase = REMOTE_GATEWAY_BASE;
        prefs.edit()
                .putString(KEY_CONNECTION_MODE, CONNECTION_MODE_ONLINE)
                .putInt(KEY_REMOTE_BRANCH_ID, Math.max(0, branchId))
                .putString(KEY_REMOTE_BRANCH_NAME, branchName == null ? "" : branchName.trim())
                .apply();
    }

    private void switchOnlineBranch(int targetBranchId, String targetBranchName) {
        if (!isOnlineMode()) {
            toast("Filial keçidi yalnız Online rejimdə işləyir.");
            return;
        }
        int currentBranchId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
        if (targetBranchId <= 0 || targetBranchId == currentBranchId) {
            toast("Bu filial artıq seçilib.");
            return;
        }

        String remoteToken = loadRemoteTokenSecurely();
        if (remoteToken.isEmpty()) {
            toast("Master Token tapılmadı.");
            return;
        }

        String loginUser = username == null ? "" : username.trim();
        String loginPassword = sessionPassword == null ? "" : sessionPassword;
        if (loginPassword.isEmpty()) loginPassword = loadSavedPassword();
        String preferredRole = role == null ? "hall" : role.trim().toLowerCase(Locale.ROOT);
        boolean preferredDebtOnly = adminDebtOnly;
        String oldSessionToken = sessionToken == null ? "" : sessionToken.trim();
        int oldBranchId = currentBranchId;

        stopKitchenAutoRefresh();
        KITCHEN_FOREGROUND_ACTIVE = false;
        stopKitchenBackgroundService(false);
        orderCarts.clear();
        loginUserRoleCache.clear();

        activateOnlineConnection(remoteToken, targetBranchId, targetBranchName);
        sessionToken = "";
        canHall = false;
        canKitchen = false;
        canAdmin = false;

        ScrollView sv = screenWithBody("Filial dəyişdirilir", false, null);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER_HORIZONTAL);
        TextView title = text(targetBranchName, 22, TEXT, true);
        title.setGravity(Gravity.CENTER);
        body.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(64)));
        TextView info = text("Yeni filiala qoşulur…", 14, MUTED, false);
        info.setGravity(Gravity.CENTER);
        body.addView(info, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));

        if (loginUser.isEmpty() || loginPassword.isEmpty()) {
            showLogin();
            toast("Filial dəyişdirildi. Bu filial üçün şifrəni daxil edin.");
            return;
        }

        final String finalPassword = loginPassword;
        final String finalRole = preferredRole;
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject loginResult = loginToOnlineBranch(targetBranchId, loginUser, finalPassword, finalRole);
                String newToken = loginResult.optString("token", "").trim();
                if (newToken.isEmpty()) throw new RuntimeException("Yeni filial sessiyası yaradılmadı.");

                sessionToken = newToken;
                username = loginResult.optString("username", loginUser).trim();
                role = loginResult.optString("role", finalRole).trim().toLowerCase(Locale.ROOT);
                if (role.isEmpty()) role = finalRole;
                roleLabel = loginResult.optString("role_label", role);
                sessionPassword = finalPassword;
                adminDebtOnly = "admin".equals(role) && preferredDebtOnly;

                prefs.edit()
                        .putString(KEY_USERNAME, username)
                        .putString(KEY_ROLE, role)
                        .putBoolean(KEY_ADMIN_DEBT_ONLY, adminDebtOnly)
                        .apply();

                canHall = "hall".equals(role);
                canKitchen = "kitchen".equals(role);
                canAdmin = "admin".equals(role);
                refreshAllowedMobileRolesOnlineAsync(username, role);

                if (!oldSessionToken.isEmpty() && oldBranchId > 0) {
                    final int logoutBranchId = oldBranchId;
                    final String logoutToken = oldSessionToken;
                    io.execute(() -> {
                        try { remoteMobileRequestForBranch(logoutBranchId, "/api/mobile/logout", "POST", new JSONObject(), logoutToken); }
                        catch (Exception ignored) {}
                    });
                }

                runOnUiThread(() -> {
                    updateKitchenBackgroundServiceForRole(finalPassword);
                    reopenCurrentRoleHome();
                    toast(targetBranchName + " filialına keçildi.");
                });
            } catch (Exception ex) {
                runOnUiThread(() -> {
                    showLogin();
                    toast(targetBranchName + " seçildi, amma avtomatik giriş alınmadı. Şifrəni yenidən daxil edin.");
                });
            } finally {
                setBusy(false);
            }
        });
    }

    private JSONObject loginToOnlineBranch(int branchId, String loginUser, String loginPassword, String preferredRole) throws Exception {
        List<String> candidates = new ArrayList<>();
        String normalizedRole = preferredRole == null ? "hall" : preferredRole.trim().toLowerCase(Locale.ROOT);
        if (!normalizedRole.equals("hall") && !normalizedRole.equals("kitchen") && !normalizedRole.equals("admin")) {
            normalizedRole = "hall";
        }
        candidates.add(normalizedRole);
        for (String candidate : new String[]{"hall", "kitchen", "admin"}) {
            if (!candidates.contains(candidate)) candidates.add(candidate);
        }

        Exception lastError = null;
        for (String candidate : candidates) {
            try {
                JSONObject payload = new JSONObject();
                payload.put("username", loginUser);
                payload.put("password", loginPassword);
                payload.put("role", candidate);
                JSONObject result = remoteMobileRequestForBranch(branchId, "/api/mobile/login", "POST", payload, "");
                String token = result.optString("token", "").trim();
                if (token.isEmpty()) throw new RuntimeException("Mobil sessiya yaradılmadı.");
                return result;
            } catch (Exception ex) {
                lastError = ex;
            }
        }
        if (lastError != null) throw lastError;
        throw new RuntimeException("Bu istifadəçi üçün mobil giriş icazəsi tapılmadı.");
    }

    private String currentConnectionLabel() {
        if (isOnlineMode()) {
            String branchName = prefs.getString(KEY_REMOTE_BRANCH_NAME, "").trim();
            if (branchName.isEmpty()) branchName = "Filial #" + prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
            return "Online • " + branchName;
        }
        String local = normalizeServerBase(serverBase);
        return local.isEmpty() ? "Local IP" : "Local • " + local;
    }

    private String extractServerBaseFromQr(String raw) {
        String value = raw == null ? "" : raw.trim();
        if (value.isEmpty()) return "";

        // QR JSON formatında olarsa tanınan sahələrdən ünvanı götür.
        try {
            JSONObject obj = new JSONObject(value);
            String[] keys = {"server", "server_url", "base", "base_url", "url", "mobile_url"};
            for (String key : keys) {
                String candidate = obj.optString(key, "").trim();
                if (!candidate.isEmpty()) {
                    value = candidate;
                    break;
                }
            }
        } catch (Exception ignored) {}

        // QR mətnində əlavə yazı varsa ilk http/https ünvanını çıxar.
        try {
            java.util.regex.Matcher matcher = java.util.regex.Pattern
                    .compile("(https?://[^\\s]+)", java.util.regex.Pattern.CASE_INSENSITIVE)
                    .matcher(value);
            if (matcher.find()) value = matcher.group(1);
        } catch (Exception ignored) {}

        // Sonda QR mətnindən qala bilən sadə durğu işarələrini təmizlə.
        value = value.replaceAll("[\\)\\]\\}>,;]+$", "");
        return normalizeServerBase(value);
    }


    private SecretKey getOrCreateLoginKey() throws Exception {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        if (keyStore.containsAlias(KEYSTORE_ALIAS)) {
            return ((KeyStore.SecretKeyEntry) keyStore.getEntry(KEYSTORE_ALIAS, null)).getSecretKey();
        }
        KeyGenerator generator = KeyGenerator.getInstance(KeyProperties.KEY_ALGORITHM_AES, "AndroidKeyStore");
        KeyGenParameterSpec spec = new KeyGenParameterSpec.Builder(
                KEYSTORE_ALIAS,
                KeyProperties.PURPOSE_ENCRYPT | KeyProperties.PURPOSE_DECRYPT)
                .setBlockModes(KeyProperties.BLOCK_MODE_GCM)
                .setEncryptionPaddings(KeyProperties.ENCRYPTION_PADDING_NONE)
                .build();
        generator.init(spec);
        return generator.generateKey();
    }

    private void savePasswordSecurely(String password) {
        try {
            if (password == null || password.isEmpty()) {
                clearSavedPassword();
                return;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateLoginKey());
            byte[] encrypted = cipher.doFinal(password.getBytes(StandardCharsets.UTF_8));
            String enc = Base64.encodeToString(encrypted, Base64.NO_WRAP);
            String iv = Base64.encodeToString(cipher.getIV(), Base64.NO_WRAP);
            prefs.edit().putString(KEY_PASSWORD_ENC, enc).putString(KEY_PASSWORD_IV, iv).apply();
        } catch (Exception ex) {
            clearSavedPassword();
        }
    }

    private String loadSavedPassword() {
        String enc = prefs.getString(KEY_PASSWORD_ENC, "");
        String iv = prefs.getString(KEY_PASSWORD_IV, "");
        if (enc.isEmpty() || iv.isEmpty()) return "";
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP));
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateLoginKey(), spec);
            byte[] raw = cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP));
            return new String(raw, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            clearSavedPassword();
            return "";
        }
    }

    private void clearSavedPassword() {
        prefs.edit().remove(KEY_PASSWORD_ENC).remove(KEY_PASSWORD_IV).putBoolean(KEY_AUTO_LOGIN, false).apply();
    }

    private void saveRemoteTokenSecurely(String token) {
        try {
            String value = token == null ? "" : token.trim();
            if (value.isEmpty()) {
                prefs.edit().remove(KEY_REMOTE_TOKEN_ENC).remove(KEY_REMOTE_TOKEN_IV).apply();
                return;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateLoginKey());
            byte[] encrypted = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
            prefs.edit()
                    .putString(KEY_REMOTE_TOKEN_ENC, Base64.encodeToString(encrypted, Base64.NO_WRAP))
                    .putString(KEY_REMOTE_TOKEN_IV, Base64.encodeToString(cipher.getIV(), Base64.NO_WRAP))
                    .apply();
        } catch (Exception ex) {
            prefs.edit().remove(KEY_REMOTE_TOKEN_ENC).remove(KEY_REMOTE_TOKEN_IV).apply();
        }
    }

    private String loadRemoteTokenSecurely() {
        String enc = prefs.getString(KEY_REMOTE_TOKEN_ENC, "");
        String iv = prefs.getString(KEY_REMOTE_TOKEN_IV, "");
        if (enc.isEmpty() || iv.isEmpty()) return "";
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP));
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateLoginKey(), spec);
            byte[] raw = cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP));
            return new String(raw, StandardCharsets.UTF_8).trim();
        } catch (Exception ex) {
            return "";
        }
    }

    private void saveKitchenBackgroundPassword(String password) {
        try {
            if (password == null || password.isEmpty()) {
                clearKitchenBackgroundPassword();
                return;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateLoginKey());
            byte[] encrypted = cipher.doFinal(password.getBytes(StandardCharsets.UTF_8));
            prefs.edit()
                    .putString(KEY_KITCHEN_BG_PASSWORD_ENC, Base64.encodeToString(encrypted, Base64.NO_WRAP))
                    .putString(KEY_KITCHEN_BG_PASSWORD_IV, Base64.encodeToString(cipher.getIV(), Base64.NO_WRAP))
                    .apply();
        } catch (Exception ex) {
            clearKitchenBackgroundPassword();
        }
    }

    private String loadKitchenBackgroundPassword() {
        String enc = prefs.getString(KEY_KITCHEN_BG_PASSWORD_ENC, "");
        String iv = prefs.getString(KEY_KITCHEN_BG_PASSWORD_IV, "");
        if (enc.isEmpty() || iv.isEmpty()) return "";
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP));
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateLoginKey(), spec);
            byte[] raw = cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP));
            return new String(raw, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            clearKitchenBackgroundPassword();
            return "";
        }
    }

    private boolean hasKitchenBackgroundPassword() {
        return !prefs.getString(KEY_KITCHEN_BG_PASSWORD_ENC, "").isEmpty()
                && !prefs.getString(KEY_KITCHEN_BG_PASSWORD_IV, "").isEmpty();
    }

    private void clearKitchenBackgroundPassword() {
        prefs.edit()
                .remove(KEY_KITCHEN_BG_PASSWORD_ENC)
                .remove(KEY_KITCHEN_BG_PASSWORD_IV)
                .remove(KEY_KITCHEN_BG_SNAPSHOT_INITIALIZED)
                .remove(KEY_KITCHEN_BG_KNOWN_TICKETS)
                .apply();
    }

    private void startKitchenBackgroundService() {
        Intent serviceIntent = new Intent(this, KitchenBackgroundService.class);
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(serviceIntent);
            else startService(serviceIntent);
        } catch (Exception ignored) {}
    }

    private void stopKitchenBackgroundService(boolean clearCredentials) {
        try { stopService(new Intent(this, KitchenBackgroundService.class)); } catch (Exception ignored) {}
        if (clearCredentials) clearKitchenBackgroundPassword();
    }

    private void updateKitchenBackgroundServiceForRole(String passwordForKitchen) {
        if ("kitchen".equals(role)) {
            saveKitchenBackgroundPassword(passwordForKitchen);
            startKitchenBackgroundService();
        } else {
            stopKitchenBackgroundService(true);
        }
    }

    private void autoLogin(String savedUser, String savedPassword, String savedRole, boolean savedDebtOnly) {
        ScrollView sv = screenWithBody("Marakana Mobile", false, null);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER);
        TextView t = text("Giriş edilir…", 20, TEXT, true);
        t.setGravity(Gravity.CENTER);
        body.addView(t, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(90)));
        performLogin(savedUser, savedPassword, savedRole, savedDebtOnly, true, false);
    }

    private void performLogin(String u, String p, String selectedRole, boolean debtOnly, boolean rememberPassword, boolean showLoginOnFailure) {
        setBusy(true);
        io.execute(() -> {
            try {
                String preferredRole = selectedRole == null ? "hall" : selectedRole.trim().toLowerCase(Locale.ROOT);
                if (!preferredRole.equals("hall") && !preferredRole.equals("kitchen") && !preferredRole.equals("admin")) {
                    preferredRole = "hall";
                }

                List<String> candidates = new ArrayList<>();
                candidates.add(preferredRole);
                for (String candidate : new String[]{"hall", "kitchen", "admin"}) {
                    if (!candidates.contains(candidate)) candidates.add(candidate);
                }

                JSONObject result = null;
                String loggedRole = "";
                Exception lastError = null;
                for (String candidate : candidates) {
                    try {
                        JSONObject payload = new JSONObject();
                        payload.put("username", u);
                        payload.put("password", p);
                        payload.put("role", candidate);
                        JSONObject candidateResult = request(serverBase, "/api/mobile/login", "POST", payload, "");
                        String candidateToken = candidateResult.optString("token", "");
                        if (candidateToken.isEmpty()) throw new RuntimeException("Mobil sessiya yaradılmadı.");
                        result = candidateResult;
                        loggedRole = candidate;
                        break;
                    } catch (Exception roleError) {
                        lastError = roleError;
                    }
                }

                if (result == null) {
                    if (lastError != null) throw lastError;
                    throw new RuntimeException("Bu istifadəçi üçün mobil giriş icazəsi tapılmadı.");
                }

                sessionToken = result.optString("token", "");
                username = result.optString("username", u);
                role = result.optString("role", loggedRole);
                roleLabel = result.optString("role_label", role);
                adminDebtOnly = role.equals("admin") && debtOnly && preferredRole.equals("admin");
                sessionPassword = p;
                if (isOnlineMode()) {
                    // Online rejimdə hər rol üçün ayrıca login+logout etmək 4-5 relay dövrəsi yaradırdı.
                    // Login ekranında artıq alınmış /users rol cache-i ilə menyunu dərhal açırıq.
                    if (!applyCachedAllowedMobileRoles(username, role)) {
                        canHall = "hall".equals(role);
                        canKitchen = "kitchen".equals(role);
                        canAdmin = "admin".equals(role);
                        refreshAllowedMobileRolesOnlineAsync(username, role);
                    }
                } else {
                    canHall = "hall".equals(role);
                    canKitchen = "kitchen".equals(role);
                    canAdmin = false;
                    // Legacy role probe is not a permission grant.
                }
                acceptMobileFeatures(result.optJSONObject("features"));
                SharedPreferences.Editor editor = prefs.edit()
                        .putString(KEY_USERNAME, username)
                        .putString(KEY_ROLE, role)
                        .putBoolean(KEY_ADMIN_DEBT_ONLY, adminDebtOnly)
                        .putBoolean(KEY_AUTO_LOGIN, rememberPassword);
                editor.apply();
                if (rememberPassword) savePasswordSecurely(p); else clearSavedPassword();
                runOnUiThread(() -> {
                    updateKitchenBackgroundServiceForRole(p);
                    if (openKitchenAfterNotificationLogin && "kitchen".equals(role)) {
                        openKitchenAfterNotificationLogin = false;
                        showKitchen();
                    } else {
                        openKitchenAfterNotificationLogin = false;
                        showDashboard();
                    }
                    handlePendingAdminApprovalDeepLink();
                });
            } catch (Exception ex) {
                if (!showLoginOnFailure) {
                    clearSavedPassword();
                    runOnUiThread(() -> {
                        showLogin();
                        toast("Avtomatik giriş alınmadı. Şifrəni yenidən daxil edin.");
                    });
                } else {
                    showError(ex);
                }
            } finally {
                setBusy(false);
            }
        });
    }

    private void cacheAllowedRolesFromUsers(JSONArray usersArray) {
        if (usersArray == null) return;
        for (int i = 0; i < usersArray.length(); i++) {
            JSONObject item = usersArray.optJSONObject(i);
            if (item == null) continue;
            String user = item.optString("username", "").trim().toLowerCase(Locale.ROOT);
            if (user.isEmpty()) continue;
            Set<String> roles = new HashSet<>();
            JSONArray roleArray = item.optJSONArray("roles");
            if (roleArray != null) {
                for (int j = 0; j < roleArray.length(); j++) {
                    String r = roleArray.optString(j, "").trim().toLowerCase(Locale.ROOT);
                    if (r.equals("hall") || r.equals("kitchen") || r.equals("admin")) roles.add(r);
                }
            }
            loginUserRoleCache.put(user, roles);
        }
    }

    private boolean applyCachedAllowedMobileRoles(String loginUser, String activeRole) {
        String key = loginUser == null ? "" : loginUser.trim().toLowerCase(Locale.ROOT);
        Set<String> roles = loginUserRoleCache.get(key);
        if (roles == null) return false;
        canHall = roles.contains("hall");
        canKitchen = roles.contains("kitchen");
        canAdmin = roles.contains("admin");
        String active = activeRole == null ? "" : activeRole.trim().toLowerCase(Locale.ROOT);
        if (active.equals("hall")) canHall = true;
        else if (active.equals("kitchen")) canKitchen = true;
        else if (active.equals("admin")) canAdmin = true;
        return true;
    }

    private void refreshAllowedMobileRolesOnlineAsync(String loginUser, String activeRole) {
        io.execute(() -> {
            try {
                JSONObject current = request(serverBase, "/api/mobile/permissions", "GET", null, sessionToken);
                runOnUiThread(() -> {
                    acceptMobileFeatures(current.optJSONObject("features"));
                    if (dashboardVisible) showDashboard();
                });
            } catch (Exception ignored) { }
        });
    }

    // v163: permissions are supplied by the authenticated PC server.
    private JSONObject mobileFeatures = new JSONObject();

    private void acceptMobileFeatures(JSONObject features) {
        mobileFeatures = features == null ? new JSONObject() : features;
        canHall = mobileFeatures.optBoolean("terminals", false);
        canKitchen = mobileFeatures.optBoolean("kitchen", false);
        canAdmin = mobileFeatures.optBoolean("debt", false)
                || mobileFeatures.optBoolean("rental", false)
                || mobileFeatures.optBoolean("account_sales", false)
                || mobileFeatures.optBoolean("messages", false)
                || mobileFeatures.optBoolean("admin_qr", false);
    }

    private boolean allowedMobileFeature(String feature) {
        return sessionToken != null && !sessionToken.trim().isEmpty()
                && mobileFeatures.optBoolean(feature, false);
    }

    private boolean requireMobileFeature(String feature) {
        if (allowedMobileFeature(feature)) return true;
        toast("Səlahiyyətiniz yoxdur");
        return false;
    }

    private void refreshMobilePermissionsAsync() {
        final String requestServer = serverBase;
        final String requestToken = sessionToken;
        if (requestToken == null || requestToken.trim().isEmpty()) return;
        io.execute(() -> {
            try {
                JSONObject result = request(requestServer, "/api/mobile/permissions", "GET", null, requestToken);
                JSONObject fresh = result.optJSONObject("features");
                if (fresh == null) return;
                runOnUiThread(() -> {
                    if (!requestToken.equals(sessionToken)) return;
                    if (!fresh.toString().equals(mobileFeatures.toString())) {
                        acceptMobileFeatures(fresh);
                        syncMarakanaPush();
                        if (dashboardVisible) showDashboard();
                    }
                });
            } catch (Exception ignored) { }
        });
    }

    // v160: Kassir (Zal/Mətbəx) və Local IP rejimində admin modulları gizlidir.
    // Bu yalnız UI qaydasıdır; hər API sorğusunda server icazəsi qüvvədə qalır.
    private boolean cashierOrLocalRestricted() {
        return !canAdmin;
    }

    private void refreshAllowedMobileRoles(String loginUser, String password, String activeRole) {
        try {
            JSONObject grants = request(serverBase, "/api/mobile/permissions", "GET", null, sessionToken);
            acceptMobileFeatures(grants.optJSONObject("features"));
        } catch (Exception ignored) {
            acceptMobileFeatures(null); // no authenticated grants -> deny access
        }
    }

    // v135: WordPress direct modullarında Online rejimdə PC-də ayrıca admin sessiyası
    // yaratmaq lazım deyil. İstifadəçinin login zamanı alınmış canAdmin icazəsi UI gate-dir,
    // server auth isə Master Token + filial scope-dur. Local rejim köhnə rol-switch axınını saxlayır.
    private void openAdminPluginModule(boolean debtOnly, Runnable openTarget) {
        if (!canAdmin) { toast("Səlahiyyətiniz yoxdur"); return; }
        if (isOnlineMode()) {
            adminDebtOnly = debtOnly;
            if (openTarget != null) openTarget.run();
            return;
        }
        switchMobileRole("admin", debtOnly, openTarget);
    }

    private void switchMobileRole(String targetRole, boolean debtOnly, Runnable openTarget) {
        String normalizedTarget = targetRole == null ? "hall" : targetRole.trim().toLowerCase(Locale.ROOT);
        if (normalizedTarget.isEmpty()) normalizedTarget = "hall";
        if ("admin".equals(normalizedTarget) && !canAdmin) {
            toast("Səlahiyyətiniz yoxdur");
            return;
        }
        if (normalizedTarget.equals(role)) {
            adminDebtOnly = "admin".equals(normalizedTarget) && debtOnly;
            if ("kitchen".equals(normalizedTarget)) {
                String sameRolePassword = sessionPassword;
                if (sameRolePassword.isEmpty()) sameRolePassword = loadKitchenBackgroundPassword();
                if (!sameRolePassword.isEmpty()) updateKitchenBackgroundServiceForRole(sameRolePassword);
            }
            if (openTarget != null) openTarget.run();
            return;
        }

        String password = sessionPassword;
        if (password.isEmpty()) password = loadSavedPassword();
        if (password.isEmpty()) {
            toast("Bu bölməyə keçid üçün sessiya şifrəsi tapılmadı. Yenidən daxil olun.");
            return;
        }

        final String roleToUse = normalizedTarget;
        final String passwordToUse = password;
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject payload = new JSONObject();
                payload.put("username", username);
                payload.put("password", passwordToUse);
                payload.put("role", roleToUse);
                JSONObject result = request(serverBase, "/api/mobile/login", "POST", payload, "");
                String newToken = result.optString("token", "");
                if (newToken.isEmpty()) throw new RuntimeException("Yeni mobil sessiya yaradılmadı.");
                String oldToken = sessionToken;
                sessionToken = newToken;
                role = result.optString("role", roleToUse);
                roleLabel = result.optString("role_label", role);
                adminDebtOnly = "admin".equals(role) && debtOnly;
                prefs.edit().putString(KEY_ROLE, role).putBoolean(KEY_ADMIN_DEBT_ONLY, adminDebtOnly).apply();
                acceptMobileFeatures(result.optJSONObject("features"));
                runOnUiThread(this::syncMarakanaPush);
                if (!oldToken.isEmpty() && !oldToken.equals(newToken)) {
                    if (isOnlineMode()) {
                        final String tokenToLogout = oldToken;
                        final String baseToLogout = serverBase;
                        // v133: Online rol keçidində köhnə sessiyanın logout cavabını gözləmək UI-ni lazımsız gecikdirirdi.
                        io.execute(() -> {
                            try { request(baseToLogout, "/api/mobile/logout", "POST", new JSONObject(), tokenToLogout); }
                            catch (Exception ignored) {}
                        });
                    } else {
                        try { request(serverBase, "/api/mobile/logout", "POST", new JSONObject(), oldToken); }
                        catch (Exception ignored) {}
                    }
                }
                runOnUiThread(() -> {
                    updateKitchenBackgroundServiceForRole(passwordToUse);
                    if (openTarget != null) openTarget.run();
                });
            } catch (Exception ex) {
                showError(ex);
            } finally {
                setBusy(false);
            }
        });
    }

    // v161: Entirely embedded CameraX QR reader (no external QR scanner app).
    private static final int REQUEST_SCAN_SERVER_QR = 6901;
    private static final int REQUEST_SCAN_ADMIN_QR = 6902;

    private void startEmbeddedQrScanner(boolean forAdmin) {
        try {
            Intent scannerIntent = new Intent(this, EmbeddedQrScannerActivity.class);
            scannerIntent.putExtra("admin_mode", forAdmin);
            startActivityForResult(scannerIntent, forAdmin ? REQUEST_SCAN_ADMIN_QR : REQUEST_SCAN_SERVER_QR);
        } catch (Exception ex) {
            toast("Daxili kamera oxuyucusu açıla bilmədi: " + ex.getMessage());
        }
    }

    private void startQrServerScanner() {
        startEmbeddedQrScanner(false);
    }

    private void startAdminApprovalQrScanner() {
        startEmbeddedQrScanner(true);
    }

    // v168: A single confirmation action chooses the route from the authenticated
    // connection mode. Online + Master Token -> central WordPress approval;
    // Local IP (or branch-scoped online session) -> current PC approval.
    private static final String BRANCH_APPROVAL_API = "/wp-json/marakana-branches/v1/admin-approvals";
    private LinearLayout centralAdminQueueContainer;
    // v169: UI-thread only, one in-flight decision per central approval request.
    private final Set<String> centralAdminDecisionsInFlight = new HashSet<>();

    private boolean isOnlineMasterApprovalMode() {
        String token = loadRemoteTokenSecurely();
        return isOnlineMode() && token != null && token.startsWith("MFM-");
    }

    private boolean canUseCentralAdminApproval() {
        return isOnlineMasterApprovalMode() && "admin".equals(role)
                && allowedMobileFeature("admin_qr");
    }

    private void showAdminApprovalOptions() {
        if (!requireMobileFeature("admin_qr")) return;
        if (sessionToken == null || sessionToken.trim().isEmpty()) {
            toast("Admin təsdiqi üçün əvvəlcə serverə daxil olun.");
            return;
        }
        // Master Token can never silently fall back to branch-local approval
        // if the current account lacks central administrator permissions.
        if (isOnlineMasterApprovalMode() && !canUseCentralAdminApproval()) {
            toast("Səlahiyyətiniz yoxdur");
            return;
        }
        final boolean global = canUseCentralAdminApproval();
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(18), dp(12), dp(18), dp(16));
        body.addView(text("PC ekranındakı QR-ni oxut və ya 6 rəqəmli kodu daxil et.", 14, TEXT, false));
        Button scan = button("▣  Daxili kamera ilə QR oxut", Color.rgb(36, 118, 218), Color.WHITE);
        LinearLayout.LayoutParams scanParams = new LinearLayout.LayoutParams(-1, dp(54));
        scanParams.setMargins(0, dp(14), 0, dp(12));
        body.addView(scan, scanParams);
        body.addView(text("6 rəqəmli təsdiq kodu", 15, TEXT, true));
        EditText codeField = new EditText(this);
        codeField.setSingleLine(true);
        codeField.setHint("638592");
        codeField.setTextSize(25);
        codeField.setGravity(Gravity.CENTER);
        // v167: Digits-only keyboard and six-character input length retained.
        codeField.setInputType(InputType.TYPE_CLASS_NUMBER);
        codeField.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        body.addView(codeField, new LinearLayout.LayoutParams(-1, dp(58)));
        body.addView(text("Kod PC ekranında hər 60 saniyədən bir dəyişir.", 12, MUTED, false));
        // One action for both modes; no manual local-vs-remote choice.
        Button confirm = button("Təsdiqlə", Color.rgb(25, 121, 79), Color.WHITE);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, dp(52));
        lp.setMargins(0, dp(12), 0, 0);
        body.addView(confirm, lp);

        Button refresh = null;
        LinearLayout queue = null;
        if (global) {
            body.addView(text("Bütün filiallardan gələn Admin sorğuları", 16, TEXT, true));
            body.addView(text("Filial seçmədən gözləyən sorğunu təsdiqlə və ya rədd et.", 12, MUTED, false));
            refresh = button("↻  Sorğuları yenilə", Color.rgb(36, 118, 218), Color.WHITE);
            LinearLayout.LayoutParams rp = new LinearLayout.LayoutParams(-1, dp(45));
            rp.setMargins(0, dp(10), 0, 0);
            body.addView(refresh, rp);
            queue = new LinearLayout(this);
            queue.setOrientation(LinearLayout.VERTICAL);
            body.addView(queue, new LinearLayout.LayoutParams(-1, -2));
        }

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);
        scroll.addView(body);
        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Admin QR")
                .setView(scroll)
                .setNegativeButton("Bağla", null)
                .create();
        scan.setOnClickListener(v -> { dialog.dismiss(); startAdminApprovalQrScanner(); });

        // v169: Exactly six digits triggers approval automatically. The short
        // debounce is for typing/paste; only one lookup/approval can be active.
        final Handler codeHandler = new Handler(Looper.getMainLooper());
        final Runnable[] pendingAutoSubmit = {null};
        final Runnable[] submitAction = {null};
        final boolean[] submitting = {false};
        submitAction[0] = () -> {
            if (pendingAutoSubmit[0] != null) {
                codeHandler.removeCallbacks(pendingAutoSubmit[0]);
                pendingAutoSubmit[0] = null;
            }
            if (submitting[0] || !dialog.isShowing()) return;
            final String code = codeField.getText().toString().replaceAll("[^0-9]", "");
            if (!code.matches("[0-9]{6}")) {
                codeField.setError("6 rəqəmli kod daxil edin.");
                return;
            }
            // Do not fall back to local mode when a Master session loses rights.
            if (isOnlineMasterApprovalMode() && !canUseCentralAdminApproval()) {
                toast("Səlahiyyətiniz yoxdur");
                return;
            }
            submitting[0] = true;
            codeField.setEnabled(false);
            confirm.setEnabled(false);
            final boolean remote = isOnlineMasterApprovalMode();
            final String targetBase = serverBase;
            final String targetToken = sessionToken;
            final String master = remote ? loadRemoteTokenSecurely() : "";
            io.execute(() -> {
                try {
                    if (remote) {
                        JSONObject lookup = new JSONObject();
                        lookup.put("manual_code", code);
                        JSONObject response = remoteGatewayCall("POST", BRANCH_APPROVAL_API + "/lookup", lookup, master, 10000);
                        JSONObject found = response.optJSONObject("request");
                        if (found == null) throw new Exception("Mərkəzdə aktiv sorğu tapılmadı.");
                        String requestId = found.optString("request_id", "");
                        if (!requestId.matches("[a-f0-9]{48}")) throw new Exception("Sorğu identifikatoru yanlışdır.");
                        JSONObject payload = new JSONObject();
                        payload.put("request_id", requestId);
                        payload.put("decision", "approved");
                        JSONObject result = remoteGatewayCall("POST", BRANCH_APPROVAL_API + "/decide", payload, master, 10000);
                        if (!result.optBoolean("ok", false)) throw new Exception("Təsdiq cavabı alınmadı.");
                    } else {
                        JSONObject payload = new JSONObject();
                        payload.put("manual_code", code);
                        JSONObject result = request(targetBase, "/api/mobile/admin/qr/approve", "POST", payload, targetToken);
                        if (!result.optBoolean("approved", false)) throw new Exception("6 rəqəmli təsdiq qəbul edilmədi.");
                    }
                    runOnUiThread(() -> {
                        submitting[0] = false;
                        if (dialog.isShowing()) dialog.dismiss();
                        toast(remote ? "Uzaqdan Admin icazəsi verildi." : "Admin təsdiqi uğurla göndərildi.");
                    });
                } catch (Exception ex) {
                    final String error = String.valueOf(ex.getMessage());
                    runOnUiThread(() -> {
                        submitting[0] = false;
                        if (!dialog.isShowing()) return;
                        codeField.setEnabled(true);
                        confirm.setEnabled(true);
                        // Force an explicit re-entry after an unsuccessful code.
                        codeField.setText("");
                        if (remote && (error.contains("404") || error.contains("tapılmadı"))) {
                            toast("Kod mərkəzdə tapılmadı. Filial PC-də 'Uzaqdan təsdiq aktivdir' yazısını yoxlayın.");
                        } else {
                            toast("Admin təsdiqi alınmadı: " + error);
                        }
                    });
                }
            });
        };
        confirm.setOnClickListener(v -> submitAction[0].run());
        codeField.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override public void afterTextChanged(Editable editable) {
                if (pendingAutoSubmit[0] != null) {
                    codeHandler.removeCallbacks(pendingAutoSubmit[0]);
                    pendingAutoSubmit[0] = null;
                }
                if (submitting[0]) return;
                final String snapshot = editable.toString();
                if (!snapshot.matches("[0-9]{6}")) return;
                pendingAutoSubmit[0] = () -> {
                    pendingAutoSubmit[0] = null;
                    if (dialog.isShowing() && snapshot.equals(codeField.getText().toString()) && !submitting[0]) {
                        submitAction[0].run();
                    }
                };
                codeHandler.postDelayed(pendingAutoSubmit[0], 350);
            }
        });
        if (global && refresh != null && queue != null) {
            final LinearLayout list = queue;
            centralAdminQueueContainer = list;
            refresh.setOnClickListener(v -> loadCentralAdminRequests(list));
        }
        final LinearLayout dialogQueue = queue;
        dialog.setOnDismissListener(d -> {
            if (pendingAutoSubmit[0] != null) codeHandler.removeCallbacks(pendingAutoSubmit[0]);
            if (dialogQueue != null && centralAdminQueueContainer == dialogQueue) centralAdminQueueContainer = null;
        });
        dialog.show();
        if (global && queue != null) loadCentralAdminRequests(queue);
    }

    private void loadCentralAdminRequests(LinearLayout list) {
        if (!canUseCentralAdminApproval() || list == null) return;
        list.removeAllViews();
        list.addView(text("Filial sorğuları yoxlanılır...", 13, MUTED, false));
        final String master = loadRemoteTokenSecurely();
        io.execute(() -> {
            try {
                JSONObject response = remoteGatewayCall("GET", BRANCH_APPROVAL_API + "/pending", null, master, 10000);
                JSONArray found = response.optJSONArray("requests");
                final JSONArray requests = found == null ? new JSONArray() : found;
                runOnUiThread(() -> {
                    if (centralAdminQueueContainer == list) renderCentralAdminRequests(list, requests);
                });
            } catch (Exception ex) {
                runOnUiThread(() -> {
                    if (centralAdminQueueContainer == list) {
                        list.removeAllViews();
                        list.addView(text("Mərkəzi sorğular alınmadı. Filiallar serverini və interneti yoxlayın. "
                                + String.valueOf(ex.getMessage()), 12, MUTED, false));
                    }
                });
            }
        });
    }

    private void renderCentralAdminRequests(LinearLayout list, JSONArray requests) {
        if (list == null || !canUseCentralAdminApproval()) return;
        list.removeAllViews();
        if (requests.length() == 0) {
            TextView empty = text("Mərkəzə göndərilmiş aktiv sorğu yoxdur. Filial PC-də QR altında "
                    + "'Uzaqdan təsdiq aktivdir' yazısı görünməlidir.", 13, MUTED, false);
            empty.setPadding(0, dp(12), 0, dp(12));
            list.addView(empty);
            return;
        }
        for (int i = 0; i < requests.length(); i++) {
            JSONObject item = requests.optJSONObject(i);
            if (item == null) continue;
            final String requestId = item.optString("request_id", "");
            final String branch = item.optString("branch_name", "Filial #" + item.optInt("branch_id", 0));
            final String title = item.optString("title", "Admin təsdiqi");
            final String prompt = item.optString("prompt", "");
            long seconds = Math.max(0L, item.optLong("expires_at", 0) - System.currentTimeMillis() / 1000L);
            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(12), dp(13), dp(12), dp(13));
            card.setBackground(bg(CARD, 12, BORDER));
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(-1, -2);
            cp.setMargins(0, dp(12), 0, 0);
            list.addView(card, cp);
            card.addView(text(branch + " · " + seconds + " san.", 15, TEXT, true));
            card.addView(text(title, 14, TEXT, true));
            if (!prompt.trim().isEmpty()) card.addView(text(prompt, 12, MUTED, false));
            LinearLayout actions = new LinearLayout(this);
            actions.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(-1, dp(48));
            ap.setMargins(0, dp(8), 0, 0);
            card.addView(actions, ap);
            Button accept = button("Təsdiqlə", Color.rgb(25, 121, 79), Color.WHITE);
            Button decline = button("Rədd et", Color.rgb(167, 41, 45), Color.WHITE);
            actions.addView(accept, new LinearLayout.LayoutParams(0, -1, 1f));
            LinearLayout.LayoutParams half = new LinearLayout.LayoutParams(0, -1, 1f);
            half.leftMargin = dp(8);
            actions.addView(decline, half);
            if (centralAdminDecisionsInFlight.contains(requestId)) {
                accept.setEnabled(false);
                decline.setEnabled(false);
            }
            accept.setOnClickListener(v -> {
                accept.setEnabled(false);
                decline.setEnabled(false);
                confirmRemoteAdminDecision(requestId, "approved", accept, decline);
            });
            decline.setOnClickListener(v -> {
                accept.setEnabled(false);
                decline.setEnabled(false);
                confirmRemoteAdminDecision(requestId, "rejected", accept, decline);
            });
        }
    }

    // v169: No second confirmation popup. A tap on a request action is the
    // explicit approval/rejection decision; duplicate taps cannot send twice.
    private void confirmRemoteAdminDecision(String id, String decision, Button accept, Button decline) {
        if (!canUseCentralAdminApproval() || !id.matches("[a-f0-9]{48}")) {
            accept.setEnabled(true);
            decline.setEnabled(true);
            toast("Səlahiyyətiniz yoxdur");
            return;
        }
        if (centralAdminDecisionsInFlight.contains(id)) return;
        centralAdminDecisionsInFlight.add(id);
        final boolean approve = "approved".equals(decision);
        final String master = loadRemoteTokenSecurely();
        io.execute(() -> {
            try {
                JSONObject payload = new JSONObject();
                payload.put("request_id", id);
                payload.put("decision", decision);
                JSONObject result = remoteGatewayCall("POST", BRANCH_APPROVAL_API + "/decide", payload, master, 10000);
                if (!result.optBoolean("ok", false)) throw new Exception("Təsdiq cavabı alınmadı.");
                runOnUiThread(() -> {
                    centralAdminDecisionsInFlight.remove(id);
                    toast(approve ? "Uzaqdan icazə verildi." : "Sorğu rədd edildi.");
                    if (centralAdminQueueContainer != null) loadCentralAdminRequests(centralAdminQueueContainer);
                });
            } catch (Exception ex) {
                final String error = String.valueOf(ex.getMessage());
                runOnUiThread(() -> {
                    centralAdminDecisionsInFlight.remove(id);
                    accept.setEnabled(true);
                    decline.setEnabled(true);
                    toast("Admin sorğusu icra olunmadı: " + error);
                });
            }
        });
    }

    private void approveAdminQrChallenge(String scannedValue) {
        String challenge = "";
        String qrServer = "";
        String raw = scannedValue == null ? "" : scannedValue.trim();
        try {
            Uri link = Uri.parse(raw);
            String scheme = link.getScheme() == null ? "" : link.getScheme().trim();
            String host = link.getHost() == null ? "" : link.getHost().trim();
            String path = link.getPath() == null ? "" : link.getPath().trim();
            boolean customApproval = ("marakana".equalsIgnoreCase(scheme) || "marakanaadmin".equalsIgnoreCase(scheme) || "intent".equalsIgnoreCase(scheme))
                    && "admin-approval".equalsIgnoreCase(host);
            boolean httpApproval = ("http".equalsIgnoreCase(scheme) || "https".equalsIgnoreCase(scheme))
                    && ("/api/mobile/admin/qr/open".equals(path) || "/api/mobile/admin/qr/fallback".equals(path));
            if (customApproval || httpApproval) {
                String value = link.getQueryParameter("challenge");
                challenge = value == null ? "" : value.trim();
                String serverValue = link.getQueryParameter("server");
                qrServer = serverValue == null ? "" : normalizeServerBase(serverValue.trim());
                if (qrServer.isEmpty() && httpApproval && link.getAuthority() != null && !link.getAuthority().trim().isEmpty()) {
                    qrServer = normalizeServerBase(scheme + "://" + link.getAuthority().trim());
                }
            } else {
                // v45 ilə yaradılmış köhnə JSON QR-lar da işləməyə davam etsin.
                JSONObject obj = new JSONObject(raw);
                String type = obj.optString("type", "").trim();
                if (!"marakana_admin_approval".equals(type)) {
                    toast("Bu QR Admin təsdiq kodu deyil.");
                    return;
                }
                challenge = obj.optString("challenge", "").trim();
                qrServer = normalizeServerBase(obj.optString("server", "").trim());
            }
        } catch (Exception ex) {
            toast("QR Admin təsdiq formatına uyğun deyil.");
            return;
        }
        if (challenge.isEmpty()) {
            toast("QR təsdiq kodu boşdur.");
            return;
        }
        if (serverBase == null || serverBase.trim().isEmpty() || sessionToken == null || sessionToken.trim().isEmpty()) {
            toast("Əvvəlcə PC serverinə daxil olun.");
            return;
        }
        String currentServer = normalizeServerBase(serverBase);
        final String challengeToApprove = challenge;
        final String approvalServer = qrServer.isEmpty() ? currentServer : normalizeServerBase(qrServer);

        if (!approvalServer.isEmpty() && !approvalServer.equalsIgnoreCase(currentServer)) {
            approveAdminQrOnDifferentServer(raw, challengeToApprove, approvalServer);
            return;
        }

        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject payload = new JSONObject();
                payload.put("challenge", challengeToApprove);
                JSONObject result = request(approvalServer, "/api/mobile/admin/qr/approve", "POST", payload, sessionToken);
                if (!result.optBoolean("approved", false)) {
                    throw new RuntimeException("QR təsdiqi qəbul edilmədi.");
                }
                String approvedBy = result.optString("approved_by", "").trim();
                runOnUiThread(() -> toast(approvedBy.isEmpty()
                        ? "Admin QR təsdiqi göndərildi."
                        : "Admin QR təsdiqi göndərildi: " + approvedBy));
            } catch (Exception ex) {
                showError(ex);
            } finally {
                setBusy(false);
            }
        });
    }

    private void approveAdminQrOnDifferentServer(String rawApproval, String challenge, String targetServer) {
        final String target = normalizeServerBase(targetServer);
        final String oldServer = normalizeServerBase(serverBase);
        final String oldToken = sessionToken == null ? "" : sessionToken.trim();
        final String loginUser = username == null ? "" : username.trim();
        String password = sessionPassword == null ? "" : sessionPassword;
        if (password.isEmpty()) password = loadSavedPassword();
        final String loginPassword = password;

        if (target.isEmpty()) {
            toast("QR kodda filial serverinin ünvanı tapılmadı.");
            return;
        }

        setBusy(true);
        io.execute(() -> {
            try {
                // Əvvəlcə QR-dakı PC-nin həqiqətən Marakana Mobile serveri kimi
                // cavab verdiyini yoxla. Əlçatmaz IP-yə sessiyanı kor-koranə keçirmirik.
                request(target, "/api/mobile/ping", "GET", null, "");
            } catch (Exception pingError) {
                runOnUiThread(() -> toast("Bu filialın PC serverinə qoşulmaq mümkün olmadı: " + target));
                setBusy(false);
                return;
            }

            if (loginUser.isEmpty() || loginPassword.isEmpty()) {
                runOnUiThread(() -> moveToApprovalServerForManualLogin(target, rawApproval, oldServer, oldToken));
                setBusy(false);
                return;
            }

            JSONObject loginResult = null;
            String loggedRole = "";
            List<String> candidates = new ArrayList<>();
            String preferredRole = role == null ? "hall" : role.trim().toLowerCase(Locale.ROOT);
            if (!preferredRole.equals("hall") && !preferredRole.equals("kitchen") && !preferredRole.equals("admin")) {
                preferredRole = "hall";
            }
            candidates.add(preferredRole);
            for (String candidate : new String[]{"hall", "kitchen", "admin"}) {
                if (!candidates.contains(candidate)) candidates.add(candidate);
            }

            for (String candidate : candidates) {
                try {
                    JSONObject loginPayload = new JSONObject();
                    loginPayload.put("username", loginUser);
                    loginPayload.put("password", loginPassword);
                    loginPayload.put("role", candidate);
                    JSONObject candidateResult = request(target, "/api/mobile/login", "POST", loginPayload, "");
                    String candidateToken = candidateResult.optString("token", "").trim();
                    if (candidateToken.isEmpty()) throw new RuntimeException("Mobil sessiya yaradılmadı.");
                    loginResult = candidateResult;
                    loggedRole = candidate;
                    break;
                } catch (Exception ignored) {}
            }

            if (loginResult == null) {
                runOnUiThread(() -> moveToApprovalServerForManualLogin(target, rawApproval, oldServer, oldToken));
                setBusy(false);
                return;
            }

            String newToken = loginResult.optString("token", "").trim();
            String newUsername = loginResult.optString("username", loginUser).trim();
            String newRole = loginResult.optString("role", loggedRole).trim().toLowerCase(Locale.ROOT);
            if (newRole.isEmpty()) newRole = loggedRole;
            String newRoleLabel = loginResult.optString("role_label", newRole);

            // Yeni filial sessiyası uğurla yaranandan sonra cari bağlantını atomik dəyiş.
            activateLocalConnection(target);
            sessionToken = newToken;
            username = newUsername;
            role = newRole;
            roleLabel = newRoleLabel;
            sessionPassword = loginPassword;
            adminDebtOnly = "admin".equals(role) && adminDebtOnly;
            prefs.edit()
                    .putString(KEY_USERNAME, username)
                    .putString(KEY_ROLE, role)
                    .putBoolean(KEY_ADMIN_DEBT_ONLY, adminDebtOnly)
                    .apply();

            try {
                // Challenge qısaömürlüdür; əlavə rol probe-larından əvvəl təsdiqi dərhal göndər.
                JSONObject payload = new JSONObject();
                payload.put("challenge", challenge);
                JSONObject result = request(target, "/api/mobile/admin/qr/approve", "POST", payload, sessionToken);
                if (!result.optBoolean("approved", false)) {
                    throw new RuntimeException("QR təsdiqi qəbul edilmədi.");
                }
                String approvedBy = result.optString("approved_by", "").trim();

                // Təsdiqdən sonra yeni filialın menyu icazələrini yenilə.
                acceptMobileFeatures(request(target, "/api/mobile/permissions", "GET", null, sessionToken).optJSONObject("features"));

                if (!oldToken.isEmpty() && !oldServer.isEmpty() && !oldServer.equalsIgnoreCase(target)) {
                    try { request(oldServer, "/api/mobile/logout", "POST", new JSONObject(), oldToken); }
                    catch (Exception ignored) {}
                }

                runOnUiThread(() -> {
                    updateKitchenBackgroundServiceForRole(loginPassword);
                    reopenCurrentRoleHome();
                    toast(approvedBy.isEmpty()
                            ? "Filial avtomatik dəyişdirildi və Admin QR təsdiqləndi."
                            : "Filial avtomatik dəyişdirildi. Admin QR təsdiqləndi: " + approvedBy);
                });
            } catch (Exception approvalError) {
                // Server keçidi uğurludur; təsdiq rədd olunsa belə yeni filialın real
                // icazələrini yenilə ki menyu köhnə filialdan qalmasın.
                try {
                    JSONObject grants = request(target, "/api/mobile/permissions", "GET", null, sessionToken);
                    acceptMobileFeatures(grants.optJSONObject("features"));
                } catch (Exception permissionError) {
                    // Deny all modules if the new branch cannot verify permissions.
                    // Never fall back to rights cached from the previous branch.
                    acceptMobileFeatures(null);
                }
                if (!oldToken.isEmpty() && !oldServer.isEmpty() && !oldServer.equalsIgnoreCase(target)) {
                    try { request(oldServer, "/api/mobile/logout", "POST", new JSONObject(), oldToken); }
                    catch (Exception ignored) {}
                }
                runOnUiThread(() -> {
                    updateKitchenBackgroundServiceForRole(loginPassword);
                    reopenCurrentRoleHome();
                });
                showError(approvalError);
            } finally {
                setBusy(false);
            }
        });
    }

    private void moveToApprovalServerForManualLogin(String target, String rawApproval, String oldServer, String oldToken) {
        activateLocalConnection(target);
        pendingAdminApprovalDeepLink = rawApproval == null ? "" : rawApproval.trim();
        sessionToken = "";
        sessionPassword = "";
        canHall = false;
        canKitchen = false;
        canAdmin = false;
        stopKitchenBackgroundService(false);

        if (oldToken != null && !oldToken.trim().isEmpty()
                && oldServer != null && !oldServer.trim().isEmpty()
                && !normalizeServerBase(oldServer).equalsIgnoreCase(serverBase)) {
            io.execute(() -> {
                try { request(normalizeServerBase(oldServer), "/api/mobile/logout", "POST", new JSONObject(), oldToken); }
                catch (Exception ignored) {}
            });
        }

        showLogin();
        toast("Filial serveri QR-a uyğun dəyişdirildi. Bu filial üçün daxil olun; QR təsdiqi girişdən sonra davam edəcək.");
    }

    private void reopenCurrentRoleHome() {
        showDashboard();
    }

    private void connectToScannedServer(String scannedValue) {
        String value = extractServerBaseFromQr(scannedValue);
        if (value.isEmpty()) {
            toast("QR kodda server ünvanı tapılmadı.");
            return;
        }

        // QR oxunan kimi ünvanı server xanasında göstər.
        runOnUiThread(() -> {
            if (serverAddressInput != null) {
                serverAddressInput.setText(value);
                serverAddressInput.setSelection(value.length());
            }
            toast("QR koddan server ünvanı əlavə olundu.");
        });

        // Ünvan göründükdən sonra avtomatik qoşulmanı da yoxla.
        setBusy(true);
        io.execute(() -> {
            try {
                request(value, "/api/mobile/ping", "GET", null, "");
                activateLocalConnection(value);
                runOnUiThread(() -> {
                    toast("QR kodla serverə qoşuldu.");
                    showLogin();
                });
            } catch (Exception ex) {
                // Qoşulma alınmasa server ekranında qalır və oxunan ünvan xanada qalır.
                runOnUiThread(() -> toast("Ünvan əlavə olundu, amma serverə avtomatik qoşulmaq alınmadı."));
            } finally {
                setBusy(false);
            }
        });
    }

    private void showServerSetup() {
        ScrollView sv = screenWithBody("Marakana Mobile", false, null);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView nativeBadge = text("NATIVE ANDROID", 12, BLUE, true);
        nativeBadge.setGravity(Gravity.CENTER);
        nativeBadge.setBackground(bg(Color.rgb(232, 243, 255), 12, Color.rgb(183, 215, 250)));
        body.addView(nativeBadge, new LinearLayout.LayoutParams(dp(170), dp(38)));

        TextView title = text("Bağlantı növü", 27, TEXT, true);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(64));
        tlp.setMargins(0, dp(20), 0, 0);
        body.addView(title, tlp);

        TextView hint = text("Eyni tətbiqdən salon daxilində Local IP, kənardan isə marakana.az üzərindən Online filial bağlantısı istifadə edə bilərsiniz.", 14, MUTED, false);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(dp(8), 0, dp(8), dp(20));
        body.addView(hint);

        Button local = button("🏠  Local IP", isOnlineMode() ? CARD : BLUE, isOnlineMode() ? TEXT : Color.WHITE);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(58));
        lp.setMargins(0, dp(8), 0, 0);
        local.setLayoutParams(lp);
        body.addView(local);
        local.setOnClickListener(v -> showLocalServerSetup());

        Button online = button("🌐  Online filiallar", isOnlineMode() ? BLUE : CARD, isOnlineMode() ? Color.WHITE : TEXT);
        LinearLayout.LayoutParams op = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(58));
        op.setMargins(0, dp(12), 0, 0);
        online.setLayoutParams(op);
        body.addView(online);
        online.setOnClickListener(v -> showOnlineServerSetup());

        if (hasConfiguredConnection()) {
            TextView current = text("Cari: " + currentConnectionLabel(), 13, MUTED, true);
            current.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46));
            cp.setMargins(0, dp(18), 0, 0);
            body.addView(current, cp);
            Button back = button("Girişə qayıt", CARD, TEXT);
            back.setOnClickListener(v -> showLogin());
            body.addView(back, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        }
    }

    private List<String> localDiscoveryHostCandidates() throws Exception {
        ConnectivityManager cm = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (cm == null) throw new Exception("Şəbəkə məlumatı alınmadı.");

        // Əvvəl Wi-Fi/Ethernet interfeysini seçirik. Telefon mobil data ilə də online olsa,
        // discovery səhvən operatorun 10.x/100.64.x ünvanını scan etməsin.
        LinkAddress selectedLink = null;
        Network[] networks = cm.getAllNetworks();
        if (networks != null) {
            for (Network network : networks) {
                NetworkCapabilities caps = cm.getNetworkCapabilities(network);
                if (caps == null) continue;
                boolean localTransport = caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                        || caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET);
                if (!localTransport) continue;
                LinkProperties props = cm.getLinkProperties(network);
                if (props == null) continue;
                for (LinkAddress link : props.getLinkAddresses()) {
                    InetAddress addr = link == null ? null : link.getAddress();
                    if (addr instanceof Inet4Address && !addr.isLoopbackAddress() && isPrivateLanIpv4((Inet4Address) addr)) {
                        selectedLink = link;
                        break;
                    }
                }
                if (selectedLink != null) break;
            }
        }
        if (selectedLink == null) {
            Network active = cm.getActiveNetwork();
            LinkProperties props = active == null ? null : cm.getLinkProperties(active);
            if (props != null) {
                for (LinkAddress link : props.getLinkAddresses()) {
                    InetAddress addr = link == null ? null : link.getAddress();
                    if (addr instanceof Inet4Address && !addr.isLoopbackAddress() && isPrivateLanIpv4((Inet4Address) addr)) {
                        selectedLink = link;
                        break;
                    }
                }
            }
        }
        if (selectedLink == null || !(selectedLink.getAddress() instanceof Inet4Address)) {
            throw new Exception("Telefonun Wi-Fi lokal IPv4 ünvanı tapılmadı.");
        }

        Inet4Address local = (Inet4Address) selectedLink.getAddress();
        int prefixLength = selectedLink.getPrefixLength();
        byte[] raw = local.getAddress();
        long ip = ((raw[0] & 0xffL) << 24) | ((raw[1] & 0xffL) << 16) | ((raw[2] & 0xffL) << 8) | (raw[3] & 0xffL);
        // Çox geniş korporativ subnetlərdə minlərlə IP scan etməmək üçün maksimum /23,
        // daha geniş şəbəkədə isə telefonun olduğu /24 hissəsini yoxlayırıq.
        int effectivePrefix = prefixLength;
        if (effectivePrefix < 23 || effectivePrefix > 30) effectivePrefix = 24;
        long mask = (0xffffffffL << (32 - effectivePrefix)) & 0xffffffffL;
        long network = ip & mask;
        long broadcast = network | (~mask & 0xffffffffL);
        long first = network + 1L;
        long last = broadcast - 1L;
        if (last < first || (last - first + 1L) > 510L) {
            mask = 0xffffff00L;
            network = ip & mask;
            broadcast = network | 0xffL;
            first = network + 1L;
            last = broadcast - 1L;
        }

        List<String> hosts = new ArrayList<>();
        long maxDelta = Math.max(ip - first, last - ip);
        for (long delta = 1; delta <= maxDelta; delta++) {
            long lower = ip - delta;
            if (lower >= first) hosts.add(ipv4FromLong(lower));
            long upper = ip + delta;
            if (upper <= last) hosts.add(ipv4FromLong(upper));
        }
        return hosts;
    }

    private boolean isPrivateLanIpv4(Inet4Address address) {
        if (address == null) return false;
        byte[] b = address.getAddress();
        int a = b[0] & 0xff;
        int c = b[1] & 0xff;
        if (a == 10) return true;
        if (a == 172 && c >= 16 && c <= 31) return true;
        return a == 192 && c == 168;
    }

    private String ipv4FromLong(long value) {
        return ((value >> 24) & 0xffL) + "." + ((value >> 16) & 0xffL) + "." + ((value >> 8) & 0xffL) + "." + (value & 0xffL);
    }

    private String probeMarakanaPc(String host, int port, int connectTimeoutMs, int readTimeoutMs) throws Exception {
        String candidate = "http://" + host + ":" + port;
        JSONObject ping = directHttpRequest(candidate, "/api/mobile/ping", "GET", null, "", connectTimeoutMs, readTimeoutMs);
        if (!ping.optBoolean("ok", false)) throw new Exception("Marakana ping deyil.");
        String status = ping.optString("status", "").trim();
        if (!status.isEmpty() && !"mobile_panel_reachable".equalsIgnoreCase(status)) throw new Exception("Marakana mobil server deyil.");
        String advertised = normalizeServerBase(ping.optString("server_url", ""));
        return advertised.isEmpty() ? candidate : advertised;
    }

    private List<String> discoverLocalMarakanaPcs() throws Exception {
        List<String> hosts = localDiscoveryHostCandidates();
        if (hosts.isEmpty()) throw new Exception("Yoxlanacaq lokal IP tapılmadı.");

        List<String> found = new ArrayList<>();

        // Birinci mərhələ: bütün hostlarda default 8765 portunu yoxla.
        // v137-də invokeAny ilk PC-ni tapanda qalan scan-i dayandırırdı; v138 bütün uyğun PC-ləri toplayır.
        mergeUniqueServers(found, discoverLocalMarakanaPcsOnPorts(hosts, new int[]{8765}, 350, 650, 5500));

        // İkinci mərhələ: eyni LAN-da başqa PC fallback 8766-8784 portlarından birində işləyə bilər.
        // Default portda PC tapılsa belə bu mərhələ işləyir ki ikinci/üçüncü PC siyahıdan itməsin.
        int[] fallbackPorts = new int[19];
        for (int i = 0; i < fallbackPorts.length; i++) fallbackPorts[i] = 8766 + i;
        mergeUniqueServers(found, discoverLocalMarakanaPcsOnPorts(hosts, fallbackPorts, 180, 450, 12000));

        if (found.isEmpty()) throw new Exception("Marakana PC lokal şəbəkədə tapılmadı.");
        return found;
    }

    private void mergeUniqueServers(List<String> target, List<String> source) {
        if (target == null || source == null) return;
        for (String raw : source) {
            String value = normalizeServerBase(raw);
            if (value.isEmpty()) continue;
            boolean exists = false;
            for (String current : target) {
                if (value.equalsIgnoreCase(normalizeServerBase(current))) {
                    exists = true;
                    break;
                }
            }
            if (!exists) target.add(value);
        }
    }

    private List<String> discoverLocalMarakanaPcsOnPorts(List<String> hosts, int[] ports, int connectTimeoutMs, int readTimeoutMs, long overallTimeoutMs) {
        List<String> found = new ArrayList<>();
        if (hosts == null || hosts.isEmpty() || ports == null || ports.length == 0) return found;

        int workers = Math.max(8, Math.min(48, hosts.size()));
        ExecutorService discoveryPool = Executors.newFixedThreadPool(workers);
        List<Callable<String>> tasks = new ArrayList<>();
        for (String host : hosts) {
            tasks.add(() -> {
                for (int port : ports) {
                    if (Thread.currentThread().isInterrupted()) throw new InterruptedException("Discovery dayandırıldı.");
                    try {
                        // Hər host üçün ilk həqiqi Marakana serverini qaytarırıq. Bir PC eyni anda bir local port istifadə edir.
                        return probeMarakanaPc(host, port, connectTimeoutMs, readTimeoutMs);
                    } catch (Exception ignored) {}
                }
                return "";
            });
        }
        try {
            List<Future<String>> futures = discoveryPool.invokeAll(tasks, overallTimeoutMs, TimeUnit.MILLISECONDS);
            for (Future<String> future : futures) {
                if (future == null || future.isCancelled()) continue;
                try {
                    String value = normalizeServerBase(future.get());
                    if (!value.isEmpty()) mergeUniqueServers(found, java.util.Collections.singletonList(value));
                } catch (Exception ignored) {}
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        } finally {
            discoveryPool.shutdownNow();
        }
        return found;
    }

    private String localDiscoveryLabel(String server) {
        String value = normalizeServerBase(server);
        if (value.toLowerCase(Locale.ROOT).startsWith("http://")) value = value.substring(7);
        else if (value.toLowerCase(Locale.ROOT).startsWith("https://")) value = value.substring(8);
        return "Marakana PC — " + value;
    }

    private void connectToDiscoveredLocalServer(String found) {
        final String selected = normalizeServerBase(found);
        if (selected.isEmpty()) {
            toast("Seçilmiş PC ünvanı düzgün deyil.");
            return;
        }
        setBusy(true);
        io.execute(() -> {
            try {
                // Siyahıdan seçiləndə də son dəfə ayrıca ping et; scan nəticəsini kor-koranə qəbul etmirik.
                JSONObject ping = directHttpRequest(selected, "/api/mobile/ping", "GET", null, "", 2000, 4000);
                if (!ping.optBoolean("ok", false)) throw new Exception("Seçilmiş server Marakana cavabı vermədi.");
                String status = ping.optString("status", "").trim();
                if (!status.isEmpty() && !"mobile_panel_reachable".equalsIgnoreCase(status)) throw new Exception("Seçilmiş server Marakana mobil server deyil.");

                String advertised = normalizeServerBase(ping.optString("server_url", ""));
                String finalServer = advertised.isEmpty() ? selected : advertised;
                activateLocalConnection(finalServer);
                runOnUiThread(() -> {
                    if (serverAddressInput != null) {
                        serverAddressInput.setText(finalServer);
                        serverAddressInput.setSelection(finalServer.length());
                    }
                    toast("PC-yə qoşuldu: " + localDiscoveryLabel(finalServer).replace("Marakana PC — ", ""));
                    showLogin();
                });
            } catch (Exception ex) {
                runOnUiThread(() -> toast("Seçilmiş PC-yə qoşulmaq alınmadı. Şəbəkə/Firewall bağlantısını yoxlayın."));
            } finally {
                setBusy(false);
            }
        });
    }

    private void showDiscoveredLocalPcChooser(List<String> found) {
        if (found == null || found.isEmpty()) {
            toast("Marakana PC lokal şəbəkədə tapılmadı.");
            return;
        }

        String[] labels = new String[found.size()];
        for (int i = 0; i < found.size(); i++) labels[i] = localDiscoveryLabel(found.get(i));
        // Tək PC tapılanda onu hazır seçirik, amma heç vaxt avtomatik qoşulmuruq:
        // operator yenə də "Qoşul" düyməsini basmalıdır. Birdən çox PC-də operator özü seçir.
        final int initialSelection = found.size() == 1 ? 0 : -1;
        final int[] selectedIndex = {initialSelection};

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Tapılan Marakana PC-lər")
                .setSingleChoiceItems(labels, initialSelection, (d, which) -> selectedIndex[0] = which)
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Qoşul", null)
                .create();

        dialog.setOnShowListener(ignored -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            int index = selectedIndex[0];
            if (index < 0 || index >= found.size()) {
                toast("Qoşulmaq üçün PC seçin.");
                return;
            }
            String selected = found.get(index);
            dialog.dismiss();
            connectToDiscoveredLocalServer(selected);
        }));
        dialog.show();
    }

    private void showLocalServerSetup() {
        ScrollView sv = screenWithBody("Local IP bağlantısı", true, this::showServerSetup);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView hint = text("Telefon və PC eyni şəbəkədədirsə indiki Local IP sistemi əvvəlki kimi işləyir.", 14, MUTED, false);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(dp(8), dp(8), dp(8), dp(18));
        body.addView(hint);

        serverAddressInput = input("192.168.1.20:8765 və ya server domeni");
        String localStored = normalizeServerBase(prefs.getString(KEY_LOCAL_SERVER, prefs.getString(KEY_SERVER, "")));
        if (REMOTE_GATEWAY_BASE.equalsIgnoreCase(localStored)) localStored = "";
        serverAddressInput.setText(localStored);
        body.addView(serverAddressInput);

        Button connect = button("Local serverə qoşul", BLUE, Color.WHITE);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        cp.setMargins(0, dp(12), 0, 0);
        connect.setLayoutParams(cp);
        body.addView(connect);

        Button autoFind = button("🔎  PC-ni avtomatik tap", CARD, TEXT);
        LinearLayout.LayoutParams afp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        afp.setMargins(0, dp(10), 0, 0);
        autoFind.setLayoutParams(afp);
        body.addView(autoFind);

        Button qrConnect = button("▦  QR kodla qoşul", CARD, TEXT);
        LinearLayout.LayoutParams qrp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        qrp.setMargins(0, dp(10), 0, 0);
        qrConnect.setLayoutParams(qrp);
        body.addView(qrConnect);
        qrConnect.setOnClickListener(v -> startQrServerScanner());

        autoFind.setOnClickListener(v -> {
            autoFind.setEnabled(false);
            connect.setEnabled(false);
            qrConnect.setEnabled(false);
            serverAddressInput.setEnabled(false);
            autoFind.setText("PC-lər axtarılır…");
            setBusy(true);
            io.execute(() -> {
                try {
                    List<String> found = discoverLocalMarakanaPcs();
                    runOnUiThread(() -> {
                        autoFind.setText("🔎  PC-ni avtomatik tap");
                        autoFind.setEnabled(true);
                        connect.setEnabled(true);
                        qrConnect.setEnabled(true);
                        if (serverAddressInput != null) serverAddressInput.setEnabled(true);
                        showDiscoveredLocalPcChooser(found);
                    });
                } catch (Exception ex) {
                    runOnUiThread(() -> {
                        autoFind.setText("🔎  PC-ni avtomatik tap");
                        autoFind.setEnabled(true);
                        connect.setEnabled(true);
                        qrConnect.setEnabled(true);
                        if (serverAddressInput != null) serverAddressInput.setEnabled(true);
                        toast("PC avtomatik tapılmadı. Telefon və PC eyni lokal şəbəkədə olmalı və cihazlar arası əlaqə açıq olmalıdır.");
                    });
                } finally {
                    setBusy(false);
                }
            });
        });

        connect.setOnClickListener(v -> {
            String value = normalizeServerBase(serverAddressInput.getText().toString());
            if (value.isEmpty()) { toast("Server ünvanını yazın."); return; }
            setBusy(true);
            io.execute(() -> {
                try {
                    JSONObject ping = directHttpRequest(value, "/api/mobile/ping", "GET", null, "", 7000, 12000);
                    if (ping.has("ok") && !ping.optBoolean("ok", true)) throw new RuntimeException(ping.optString("message", "Server cavab vermədi."));
                    activateLocalConnection(value);
                    runOnUiThread(this::showLogin);
                } catch (Exception ex) { showError(ex); }
                finally { setBusy(false); }
            });
        });
    }

    private void showOnlineServerSetup() {
        ScrollView sv = screenWithBody("Online filiallar", true, this::showServerSetup);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView hint = text("Online rejim marakana.az Remote Gateway vasitəsilə işləyir. Routerdə port açmaq və statik public IP lazım deyil.", 14, MUTED, false);
        hint.setGravity(Gravity.CENTER);
        hint.setPadding(dp(8), dp(8), dp(8), dp(18));
        body.addView(hint);

        EditText tokenInput = input("Master Token");
        tokenInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        String savedToken = loadRemoteTokenSecurely();
        if (!savedToken.isEmpty()) tokenInput.setText(savedToken);
        body.addView(tokenInput);

        Button loadBranches = button("Filialları yüklə", BLUE, Color.WHITE);
        LinearLayout.LayoutParams lbp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        lbp.setMargins(0, dp(10), 0, 0);
        loadBranches.setLayoutParams(lbp);
        body.addView(loadBranches);

        Spinner branchSpin = new Spinner(this);
        branchSpin.setBackground(bg(CARD, 14, BORDER));
        List<Integer> branchIds = new ArrayList<>();
        List<String> branchNames = new ArrayList<>();
        List<Boolean> branchOnline = new ArrayList<>();
        List<String> branchLabels = new ArrayList<>();
        branchLabels.add("Filialları yükləyin…");
        ArrayAdapter<String> branchAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, branchLabels);
        branchSpin.setAdapter(branchAdapter);
        LinearLayout.LayoutParams bsp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56));
        bsp.setMargins(0, dp(12), 0, 0);
        branchSpin.setLayoutParams(bsp);
        body.addView(branchSpin);

        TextView branchHint = text("PC proqramı online olduqda filialın yanında ● Online görünəcək.", 12, MUTED, false);
        LinearLayout.LayoutParams bhp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46));
        bhp.setMargins(dp(4), dp(4), 0, 0);
        body.addView(branchHint, bhp);

        Button connect = button("Seçilmiş filiala qoşul", GREEN, Color.WHITE);
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56));
        cp.setMargins(0, dp(10), 0, 0);
        connect.setLayoutParams(cp);
        body.addView(connect);

        Runnable loader = () -> {
            String token = tokenInput.getText().toString().trim();
            if (token.isEmpty()) { toast("Master Token yazın."); return; }
            setBusy(true);
            io.execute(() -> {
                try {
                    JSONObject result = remoteGatewayCall("GET", REMOTE_GATEWAY_API + "/branches", null, token, 12000);
                    JSONArray branches = result.optJSONArray("branches");
                    if (branches != null) saveRemoteBranchesCache(branches);
                    List<Integer> ids = new ArrayList<>();
                    List<String> names = new ArrayList<>();
                    List<Boolean> states = new ArrayList<>();
                    List<String> labels = new ArrayList<>();
                    if (branches != null) {
                        for (int i = 0; i < branches.length(); i++) {
                            JSONObject item = branches.optJSONObject(i);
                            if (item == null) continue;
                            int id = item.optInt("id", 0);
                            if (id <= 0) continue;
                            String name = item.optString("name", item.optString("branch_name", "Filial #" + id)).trim();
                            String address = item.optString("address", "").trim();
                            boolean onlineState = item.optBoolean("online", false);
                            ids.add(id);
                            names.add(name);
                            states.add(onlineState);
                            String label = (onlineState ? "● Online  •  " : "○ Offline  •  ") + name;
                            if (!address.isEmpty()) label += " (" + address + ")";
                            labels.add(label);
                        }
                    }
                    runOnUiThread(() -> {
                        branchIds.clear(); branchIds.addAll(ids);
                        branchNames.clear(); branchNames.addAll(names);
                        branchOnline.clear(); branchOnline.addAll(states);
                        branchLabels.clear();
                        if (labels.isEmpty()) branchLabels.add("Filial tapılmadı"); else branchLabels.addAll(labels);
                        branchAdapter.notifyDataSetChanged();
                        int savedId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
                        for (int i = 0; i < branchIds.size(); i++) if (branchIds.get(i) == savedId) { branchSpin.setSelection(i); break; }
                        branchHint.setText(labels.isEmpty() ? "Filial siyahısı boşdur." : "Filial seçin. Offline filial saxlanıla bilər, amma PC online olmadan sorğular işləməyəcək.");
                    });
                } catch (Exception ex) { showError(ex); }
                finally { setBusy(false); }
            });
        };

        loadBranches.setOnClickListener(v -> loader.run());
        connect.setOnClickListener(v -> {
            String token = tokenInput.getText().toString().trim();
            int pos = branchSpin.getSelectedItemPosition();
            if (token.isEmpty()) { toast("Master Token yazın."); return; }
            if (pos < 0 || pos >= branchIds.size()) { toast("Filialı seçin."); return; }
            int branchId = branchIds.get(pos);
            String branchName = branchNames.get(pos);
            boolean onlineState = pos < branchOnline.size() && branchOnline.get(pos);
            activateOnlineConnection(token, branchId, branchName);
            sessionToken = "";
            if (!onlineState) toast("Filial hazırda Offline görünür. PC online olduqda avtomatik işləyəcək.");
            showLogin();
        });

        if (!savedToken.isEmpty()) loader.run();
    }

    private void showLogin() {
        MarakanaPush.disable(this);
        sessionToken = "";
        sessionPassword = "";
        canHall = false;
        canKitchen = false;
        canAdmin = false;
        ScrollView sv = screenWithBody("Marakana Mobile", false, null);
        LinearLayout body = scrollBody(sv);
        body.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView badge = text("NATIVE", 12, GREEN, true);
        badge.setGravity(Gravity.CENTER);
        badge.setBackground(bg(Color.rgb(232, 248, 240), 12, Color.rgb(185, 226, 207)));
        body.addView(badge, new LinearLayout.LayoutParams(dp(110), dp(36)));

        TextView connection = text(currentConnectionLabel(), 13, isOnlineMode() ? BLUE : GREEN, true);
        connection.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(34));
        clp.setMargins(0, dp(6), 0, 0);
        body.addView(connection, clp);

        TextView t = text("Giriş", 28, TEXT, true);
        t.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(66));
        tp.setMargins(0, dp(12), 0, 0);
        body.addView(t, tp);

        Spinner userSpin = new Spinner(this);
        userSpin.setBackground(bg(CARD, 14, BORDER));
        List<String> loginUsernames = new ArrayList<>();
        List<String> loginUserLabels = new ArrayList<>();
        loginUserLabels.add("İstifadəçilər yüklənir…");
        ArrayAdapter<String> userAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, loginUserLabels);
        userSpin.setAdapter(userAdapter);
        LinearLayout.LayoutParams usp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        body.addView(userSpin, usp);

        TextView userHint = text("PC proqramındakı mobil icazəli istifadəçilər avtomatik yüklənir.", 12, MUTED, false);
        LinearLayout.LayoutParams uhp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(34));
        uhp.setMargins(dp(4), dp(2), 0, 0);
        body.addView(userHint, uhp);

        io.execute(() -> {
            try {
                JSONObject usersResult = request(serverBase, "/api/mobile/users", "GET", null, "");
                JSONArray usersArray = usersResult.optJSONArray("users");
                cacheAllowedRolesFromUsers(usersArray);
                List<String> loadedUsernames = new ArrayList<>();
                List<String> loadedLabels = new ArrayList<>();
                if (usersArray != null) {
                    for (int i = 0; i < usersArray.length(); i++) {
                        JSONObject item = usersArray.optJSONObject(i);
                        if (item == null) continue;
                        String itemUsername = item.optString("username", "").trim();
                        if (itemUsername.isEmpty()) continue;
                        loadedUsernames.add(itemUsername);
                        loadedLabels.add(itemUsername);
                    }
                }
                runOnUiThread(() -> {
                    loginUsernames.clear();
                    loginUsernames.addAll(loadedUsernames);
                    loginUserLabels.clear();
                    if (loadedLabels.isEmpty()) {
                        loginUserLabels.add("Mobil giriş icazəli istifadəçi tapılmadı");
                        userHint.setText("PC proqramında istifadəçiyə Mobil Panel icazəsi verilməlidir.");
                    } else {
                        loginUserLabels.addAll(loadedLabels);
                        userHint.setText("İstifadəçini siyahıdan seçin.");
                    }
                    userAdapter.notifyDataSetChanged();

                    if (!username.isEmpty() && !loginUsernames.isEmpty()) {
                        for (int i = 0; i < loginUsernames.size(); i++) {
                            if (username.equalsIgnoreCase(loginUsernames.get(i))) {
                                userSpin.setSelection(i);
                                break;
                            }
                        }
                    }
                });
            } catch (Exception ex) {
                runOnUiThread(() -> {
                    loginUsernames.clear();
                    loginUserLabels.clear();
                    loginUserLabels.add("İstifadəçilər yüklənmədi");
                    userAdapter.notifyDataSetChanged();
                    userHint.setText("Desktop proqramı v1250+ olmalıdır və serverə əlçatan olmalıdır.");
                    toast("PC istifadəçi siyahısı alınmadı.");
                });
            }
        });

        EditText pass = input("Şifrə");
        pass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        String rememberedPassword = prefs.getBoolean(KEY_AUTO_LOGIN, false) ? loadSavedPassword() : "";
        if (!rememberedPassword.isEmpty()) pass.setText(rememberedPassword);
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        pp.setMargins(0, dp(10), 0, 0);
        pass.setLayoutParams(pp);
        body.addView(pass);

        CheckBox remember = new CheckBox(this);
        remember.setText("Şifrəni yadda saxla və avtomatik daxil ol");
        remember.setTextColor(TEXT);
        remember.setTextSize(14);
        remember.setChecked(prefs.getBoolean(KEY_AUTO_LOGIN, false));
        LinearLayout.LayoutParams remp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48));
        remp.setMargins(dp(4), dp(6), 0, 0);
        body.addView(remember, remp);

        Button login = button("Daxil ol", BLUE, Color.WHITE);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56));
        lp.setMargins(0, dp(14), 0, 0);
        login.setLayoutParams(lp);
        body.addView(login);

        Button server = button("Bağlantı ayarı", CARD, TEXT);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52));
        sp.setMargins(0, dp(10), 0, 0);
        server.setLayoutParams(sp);
        body.addView(server);
        server.setOnClickListener(v -> showServerSetup());

        login.setOnClickListener(v -> {
            int userPosition = userSpin.getSelectedItemPosition();
            if (userPosition < 0 || userPosition >= loginUsernames.size()) {
                toast("İstifadəçini siyahıdan seçin.");
                return;
            }
            String u = loginUsernames.get(userPosition);
            String p = pass.getText().toString();
            if (p.isEmpty()) { toast("Şifrəni yazın."); return; }
            performLogin(u, p, role, false, remember.isChecked(), true);
        });
    }


    private Button smallButton(String label, boolean active) {
        Button b = button(label, active ? BLUE : CARD, active ? Color.WHITE : TEXT);
        b.setLayoutParams(new LinearLayout.LayoutParams(dp(Math.max(105, label.length() * 10 + 40)), dp(46)));
        LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams)b.getLayoutParams(); lp.setMargins(0, 0, dp(8), 0); b.setLayoutParams(lp);
        return b;
    }

    // v154: Yeganə əsas naviqasiya rol əsaslı ikonlu dashboard və alt Əsas düyməsidir.
    // İstifadəçi adı heç vaxt hard-code edilmir, /api/mobile/login cavabında username istifadə olunur.
    private void syncMarakanaPush() {
        if (prefs == null || sessionToken == null || sessionToken.trim().isEmpty()) return;
        String master = loadRemoteTokenSecurely();
        boolean debt = allowedMobileFeature("debt");
        boolean rental = allowedMobileFeature("rental");
        boolean approval = canUseCentralAdminApproval();
        String blocked = !isOnlineMode() ? "Online rejim tələb olunur"
                : !master.startsWith("MFM-") ? "Master Token tələb olunur"
                : !"admin".equals(role) ? "Admin rolu tələb olunur"
                : !(debt || rental || approval) ? "Serverdən bildiriş səlahiyyəti alınmayıb" : "";
        if (!blocked.isEmpty()) {
            MarakanaPush.disable(this); MarakanaPush.status(this, blocked); return;
        }
        MarakanaPush.enable(this, debt, rental, approval);
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                != android.content.pm.PackageManager.PERMISSION_GRANTED
                && !prefs.getBoolean("push_permission_asked_v190", false)) {
            prefs.edit().putBoolean("push_permission_asked_v190", true).apply();
            requestPermissions(new String[]{android.Manifest.permission.POST_NOTIFICATIONS}, 190);
        }
    }

    private TextView notificationBadge;
    private boolean notificationCountBusy;
    private final Handler notificationBadgeHandler = new Handler(Looper.getMainLooper());
    private final Runnable notificationBadgeTask = new Runnable() {
        public void run() {
            if (!activityVisible || !dashboardVisible || notificationBadge == null) return;
            refreshNotificationBadge();
            notificationBadgeHandler.postDelayed(this, 15000L);
        }
    };
    private void scheduleNotificationBadge() {
        notificationBadgeHandler.removeCallbacks(notificationBadgeTask);
        if (activityVisible && dashboardVisible && notificationBadge != null) notificationBadgeHandler.post(notificationBadgeTask);
    }
    private void refreshNotificationBadge() {
        if (notificationCountBusy || !MarakanaInbox.authorized(this)) return;
        final String scope=MarakanaPush.hash(MarakanaPush.master(this));
        notificationCountBusy=true;
        MarakanaInbox.IO.execute(() -> {
            int count=-1;
            try { count=MarakanaInbox.request(this,"count",null).optInt("unread",0); } catch(Exception ignored) {}
            final int value=count;
            runOnUiThread(() -> {
                notificationCountBusy=false;
                if (!dashboardVisible || notificationBadge==null || !MarakanaInbox.authorized(this) || !scope.equals(MarakanaPush.hash(MarakanaPush.master(this)))) return;
                if(value>=0) {
                    notificationBadge.setText(value>99?"99+":String.valueOf(value));
                    notificationBadge.setVisibility(value>0?View.VISIBLE:View.GONE);
                    ((View)notificationBadge.getParent()).setContentDescription("Bildirişlər, oxunmamış: "+value);
                }
            });
        });
    }
    private final SharedPreferences.OnSharedPreferenceChangeListener inboxChangeListener = (p,key) -> {
        if ("push_inbox_changed".equals(key)) runOnUiThread(this::scheduleNotificationBadge);
    };

    private void showDashboard() {
        if (sessionToken == null || sessionToken.trim().isEmpty()) {
            showLogin();
            return;
        }
        currentBackAction = null;
        clear();
        dashboardVisible = true;
        syncMarakanaPush();
        refreshMobilePermissionsAsync();
        scheduleTerminalRefresh(0L);
        // Dashboard-un öz alt paneli var; v153 universal panel burada ikinci dəfə göstərilmir.
        persistentBottomNavigationHost.setVisibility(View.GONE);

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setBackgroundColor(Color.WHITE);
        content.addView(shell, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(false);
        scroll.setVerticalScrollBarEnabled(false);
        shell.addView(scroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));
        LinearLayout body = new LinearLayout(this);
        body.setOrientation(LinearLayout.VERTICAL);
        body.setPadding(dp(16), dp(18) + getStatusBarInset(), dp(16), dp(28));
        scroll.addView(body, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout profile = new LinearLayout(this);
        profile.setOrientation(LinearLayout.HORIZONTAL);
        profile.setGravity(Gravity.CENTER_VERTICAL);
        profile.setPadding(0, dp(3), 0, dp(12));
        body.addView(profile, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(83)));

        TextView avatar = text("●", 26, Color.WHITE, true);
        avatar.setText("👤");
        avatar.setGravity(Gravity.CENTER);
        avatar.setBackground(bg(Color.rgb(22, 126, 100), 44, Color.TRANSPARENT));
        profile.addView(avatar, new LinearLayout.LayoutParams(dp(60), dp(60)));
        avatar.setContentDescription("İstifadəçi profili");
        avatar.setOnClickListener(v -> showDashboardProfile());

        LinearLayout names = new LinearLayout(this);
        names.setOrientation(LinearLayout.VERTICAL);
        names.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams namesLp = new LinearLayout.LayoutParams(0, dp(65), 1f);
        namesLp.setMargins(dp(14), 0, dp(8), 0);
        profile.addView(names, namesLp);
        TextView hello = text("Salam 👋", 22, TEXT, true);
        names.addView(hello);
        String activeUsername = username == null ? "" : username.trim();
        if (activeUsername.isEmpty()) activeUsername = "İstifadəçi";
        TextView activeName = text(activeUsername, 15, MUTED, true);
        activeName.setSingleLine(true);
        activeName.setEllipsize(TextUtils.TruncateAt.END);
        names.addView(activeName);

        if (MarakanaInbox.authorized(this)) {
            FrameLayout bellBox = new FrameLayout(this);
            ImageView bell = new ImageView(this);
            bell.setImageResource(R.drawable.ic_push_bell);
            bell.setColorFilter(TEXT);
            FrameLayout.LayoutParams bellLp=new FrameLayout.LayoutParams(dp(25),dp(25),Gravity.CENTER);
            bellBox.addView(bell,bellLp);
            notificationBadge=text("",10,Color.WHITE,true);
            notificationBadge.setGravity(Gravity.CENTER);
            notificationBadge.setMinWidth(dp(19));
            notificationBadge.setPadding(dp(3),0,dp(3),0);
            notificationBadge.setBackground(bg(Color.rgb(220,38,38),12,Color.TRANSPARENT));
            notificationBadge.setVisibility(View.GONE);
            FrameLayout.LayoutParams badgeLp=new FrameLayout.LayoutParams(-2,dp(19),Gravity.TOP|Gravity.RIGHT);
            badgeLp.topMargin=dp(1);badgeLp.rightMargin=dp(1);
            bellBox.addView(notificationBadge,badgeLp);
            bellBox.setContentDescription("Bildirişlər");
            bellBox.setOnClickListener(v -> startActivity(new Intent(this,PushInboxActivity.class)));
            profile.addView(bellBox,new LinearLayout.LayoutParams(dp(46),dp(50)));
            scheduleNotificationBadge();
        }
        TextView profileControl = text("⚙", 25, TEXT, true);
        profileControl.setGravity(Gravity.CENTER);
        profileControl.setContentDescription("Profil və çıxış");
        profileControl.setOnClickListener(v -> showDashboardProfile());
        profile.addView(profileControl, new LinearLayout.LayoutParams(dp(46), dp(50)));
        // v154: Profil ikonundan başqa salam/istifadəçi sətrinin özünə də klik mümkündür.
        profile.setClickable(true);
        profile.setFocusable(true);
        profile.setContentDescription("İstifadəçi profili və çıxış");
        profile.setOnClickListener(v -> showDashboardProfile());

        LinearLayout banner = new LinearLayout(this);
        banner.setOrientation(LinearLayout.VERTICAL);
        banner.setGravity(Gravity.CENTER_VERTICAL);
        banner.setPadding(dp(18), dp(15), dp(18), dp(15));
        GradientDrawable bannerBackground = new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{Color.rgb(25, 119, 104), Color.rgb(32, 90, 139)});
        bannerBackground.setCornerRadius(dp(22));
        banner.setBackground(bannerBackground);
        LinearLayout.LayoutParams bannerLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(119));
        bannerLp.setMargins(0, dp(10), 0, dp(25));
        body.addView(banner, bannerLp);
        banner.addView(text("MARAKANA MOBILE", 19, Color.WHITE, true));
        TextView bannerSub = text("Xidmətlərini bir ekrandan idarə et", 13,
                Color.rgb(224, 243, 242), false);
        bannerSub.setPadding(0, dp(7), 0, 0);
        banner.addView(bannerSub);
        TextView connection = text(currentConnectionLabel(), 11, Color.rgb(220, 243, 242), true);
        connection.setSingleLine(true);
        connection.setEllipsize(TextUtils.TruncateAt.END);
        connection.setPadding(0, dp(7), 0, 0);
        banner.addView(connection);

        TextView sections = text("Əsas xidmətlər", 20, TEXT, true);
        LinearLayout.LayoutParams sectionsLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(43));
        body.addView(sections, sectionsLp);

        List<View> tiles = new ArrayList<>();
        if (allowedMobileFeature("terminals")) tiles.add(dashboardTile("🎮", "Terminallar", "Zal və sifarişlər",
                () -> switchMobileRole("hall", false, this::showTerminals)));
        if (allowedMobileFeature("kitchen")) tiles.add(dashboardTile("🍳", "Mətbəx", "Sifarişlər",
                () -> switchMobileRole("kitchen", false, this::showKitchen)));
        if (allowedMobileFeature("debt")) {
            tiles.add(dashboardTile("📒", "Borc Dəftəri", "Borclar",
                    () -> openAdminPluginModule(true, () -> showDebt("İşçi"))));
        }
        if (allowedMobileFeature("rental")) {
            tiles.add(dashboardTile("🗓", "İcarə Paneli", "İcarələr",
                    () -> openAdminPluginModule(false, () -> showRental("active"))));
        }
        if (canOpenReservations()) {
            tiles.add(dashboardTile("📅", "Rezervasiya", "Yeni rezerv və siyahı", this::showReservations));
        }
        if (allowedMobileFeature("account_sales")) {
            tiles.add(dashboardTile("🎫", "Hesab Satışı", "Hesablar",
                    () -> openAdminPluginModule(false, () -> showAccountSales("accounts"))));
        }
        if (allowedMobileFeature("messages")) {
            tiles.add(dashboardTile("✉", "Mesaj qutusu", "Filial mesajları",
                    () -> openAdminPluginModule(false, this::showBranchMessages)));
        }
        if (allowedMobileFeature("admin_qr")) {
            tiles.add(dashboardTile("▦", "Admin QR", "Təsdiq",
                    () -> {
                        if ("admin".equals(role)) showAdminApprovalOptions();
                        else switchMobileRole("admin", false, this::showAdminApprovalOptions);
                    }));
        }
        if (!cashierOrLocalRestricted() && "kitchen".equals(role)) {
            tiles.add(dashboardTile("♫", "Bildiriş səsi", "Səs seçimi",
                    this::chooseKitchenNotificationSound));
        }
        final int colCount = getResources().getDisplayMetrics().widthPixels / getResources().getDisplayMetrics().density >= 365f ? 3 : 2;
        for (int i = 0; i < tiles.size(); i += colCount) {
            LinearLayout gridRow = new LinearLayout(this);
            gridRow.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(146));
            rowLp.bottomMargin = dp(10);
            body.addView(gridRow, rowLp);
            for (int j = 0; j < colCount; j++) {
                int at = i + j;
                View item = at < tiles.size() ? tiles.get(at) : new View(this);
                LinearLayout.LayoutParams itemLp = new LinearLayout.LayoutParams(0,
                        ViewGroup.LayoutParams.MATCH_PARENT, 1f);
                if (j > 0) itemLp.leftMargin = dp(9);
                gridRow.addView(item, itemLp);
            }
        }
        if (tiles.isEmpty()) {
            body.addView(empty("Bu istifadəçi üçün mobil modul icazəsi tapılmadı."));
        }

        LinearLayout nav = new LinearLayout(this);
        nav.setGravity(Gravity.CENTER_VERTICAL);
        nav.setBackground(bg(Color.rgb(248, 250, 251), 24, BORDER));
        nav.setPadding(dp(6), dp(3), dp(6), dp(3));
        LinearLayout.LayoutParams navLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(70));
        navLp.setMargins(dp(12), 0, dp(12), dp(9));
        shell.addView(nav, navLp);
        addDashboardNav(nav, "⌂", "Əsas", true, this::showDashboard);
        if (allowedMobileFeature("terminals")) addDashboardNav(nav, "🎮", "Zal", false,
                () -> switchMobileRole("hall", false, this::showTerminals));
        if (allowedMobileFeature("kitchen")) addDashboardNav(nav, "🍳", "Mətbəx", false,
                () -> switchMobileRole("kitchen", false, this::showKitchen));
        addDashboardNav(nav, "👤", "Profil", false, this::showDashboardProfile);
        // Dashboard hazır olduqda yeniləməni səssiz arxa planda yoxla (video gözlənilmir).
        shell.post(this::maybeCheckMobileUpdates);
    }

    private View dashboardTile(String symbol, String title, String caption, Runnable onClick) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.VERTICAL);
        tile.setGravity(Gravity.CENTER);
        tile.setPadding(dp(5), dp(12), dp(5), dp(8));
        tile.setBackground(bg(Color.rgb(244, 246, 247), 18, Color.TRANSPARENT));
        tile.setClickable(true);
        tile.setFocusable(true);
        tile.setContentDescription(title);
        TextView glyph = text(symbol, 33, TEXT, true);
        glyph.setGravity(Gravity.CENTER);
        tile.addView(glyph, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(53)));
        TextView name = text(title, 14, Color.rgb(37, 45, 52), true);
        name.setGravity(Gravity.CENTER);
        name.setMaxLines(2);
        tile.addView(name, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(39)));
        TextView note = text(caption, 11, MUTED, false);
        note.setGravity(Gravity.CENTER);
        note.setMaxLines(2);
        tile.addView(note, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(32)));
        tile.setOnClickListener(v -> onClick.run());
        return tile;
    }

    private void addDashboardNav(LinearLayout parent, String symbol, String label, boolean selected, Runnable action) {
        LinearLayout item = new LinearLayout(this);
        item.setOrientation(LinearLayout.VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setBackground(bg(selected ? Color.rgb(230, 240, 236) : Color.TRANSPARENT, 20, Color.TRANSPARENT));
        TextView symbolView = text(symbol, 24, selected ? GREEN : TEXT, true);
        symbolView.setGravity(Gravity.CENTER);
        item.addView(symbolView);
        TextView textView = text(label, 11, selected ? GREEN : TEXT, selected);
        textView.setGravity(Gravity.CENTER);
        item.addView(textView);
        parent.addView(item, new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.MATCH_PARENT, 1f));
        item.setContentDescription(label);
        item.setClickable(true);
        item.setFocusable(true);
        item.setOnClickListener(v -> action.run());
    }

    // v154: Avatar, ad və alt Profil düyməsi eyni hesab pəncərəsini açır.
    // Profil məlumatları + ayrıca Çıxış action düyməsi (artıq siyahıda gizlənmir).
    private void showDashboardProfile() {
        String account = username == null || username.trim().isEmpty() ? "İstifadəçi" : username.trim();
        LinearLayout profileBody = new LinearLayout(this);
        profileBody.setOrientation(LinearLayout.VERTICAL);
        profileBody.setPadding(dp(22), dp(8), dp(22), dp(8));

        TextView summary = text("İstifadəçi: " + account + "\nRol: " + roleLabel
                + "\nBağlantı: " + currentConnectionLabel(), 15, TEXT, false);
        summary.setPadding(0, 0, 0, dp(10));
        profileBody.addView(summary);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Profil")
                .setView(profileBody)
                .setNegativeButton("Bağla", null)
                .setPositiveButton("Çıxış", (closedDialog, which) -> showLogoutConfirmation())
                .create();

        if (isOnlineMode() && !loadRemoteTokenSecurely().isEmpty()) {
            Button branches = button("Filiallar", CARD, TEXT);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
            lp.bottomMargin = dp(8);
            profileBody.addView(branches, lp);
            branches.setOnClickListener(v -> { dialog.dismiss(); showDashboardBranches(); });
        }
        {
            TextView pushStatus = text("Bildirişlər: " + prefs.getString("push_registration_status", "Qeydiyyat yoxlanılır")
                    + (MarakanaPush.mayNotify(this) ? "" : " • Android icazəsi bağlıdır"), 12, MUTED, false);
            profileBody.addView(pushStatus);
            Handler pushStatusHandler = new Handler(Looper.getMainLooper());
            Runnable refreshStatus = new Runnable(){public void run(){
                if(!dialog.isShowing())return;
                pushStatus.setText("Bildirişlər: " + prefs.getString("push_registration_status", "Qeydiyyat yoxlanılır")
                    + (MarakanaPush.mayNotify(MainActivity.this) ? "" : " • Android icazəsi bağlıdır"));
                pushStatusHandler.postDelayed(this, 700);
            }};
            dialog.setOnShowListener(d -> pushStatusHandler.post(refreshStatus));
            dialog.setOnDismissListener(d -> pushStatusHandler.removeCallbacks(refreshStatus));
            Button pushRetry = button("Bildiriş qeydiyyatını yoxla", CARD, TEXT);
            LinearLayout.LayoutParams retryLp = new LinearLayout.LayoutParams(-1, dp(50));
            retryLp.bottomMargin = dp(8);
            profileBody.addView(pushRetry, retryLp);
            pushRetry.setOnClickListener(v -> {syncMarakanaPush(); MarakanaPush.refresh(this);});
            Button pushSettings = button("🔔 Bildiriş ayarları", CARD, TEXT);
            LinearLayout.LayoutParams pushLp = new LinearLayout.LayoutParams(-1, dp(50));
            pushLp.bottomMargin = dp(8);
            profileBody.addView(pushSettings, pushLp);
            pushSettings.setOnClickListener(v -> {
                syncMarakanaPush();
                Intent settings = new Intent(android.provider.Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                        .putExtra(android.provider.Settings.EXTRA_APP_PACKAGE, getPackageName());
                try { startActivity(settings); } catch (Exception ignored) {}
            });
        }
        Button updates = button("⬇ Yeniləməni yoxla", CARD, TEXT);
        LinearLayout.LayoutParams updatesLayout = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        updatesLayout.bottomMargin = dp(8);
        profileBody.addView(updates, updatesLayout);
        updates.setOnClickListener(v -> {
            dialog.dismiss();
            if (mobileUpdateManager != null) mobileUpdateManager.checkManually();
        });
        if ("kitchen".equals(role)) {
            Button sound = button("Bildiriş səsi", CARD, TEXT);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
            lp.bottomMargin = dp(8);
            profileBody.addView(sound, lp);
            sound.setOnClickListener(v -> { dialog.dismiss(); chooseKitchenNotificationSound(); });
        }
        dialog.show();
        dialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(Color.rgb(176, 54, 54));
    }

    private void showLogoutConfirmation() {
        new AlertDialog.Builder(this)
                .setTitle("Hesabdan çıxış")
                .setMessage("Cari hesabdan çıxmaq istəyirsiniz?")
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Çıxış", (dialog, which) -> logout())
                .show();
    }

    private void showDashboardBranches() {
        if (!isOnlineMode() || loadRemoteTokenSecurely().isEmpty()) return;
        if (dashboardBranchesDialog != null && dashboardBranchesDialog.isShowing()) return;
        LinearLayout branchList = new LinearLayout(this);
        branchList.setOrientation(LinearLayout.VERTICAL);
        branchList.setPadding(dp(16), dp(4), dp(16), dp(4));
        addOnlineBranchSelectionSection(branchList);
        dashboardBranchesDialog = new AlertDialog.Builder(this)
                .setTitle("Filial seçimi")
                .setView(branchList)
                .setNegativeButton("Bağla", null)
                .create();
        dashboardBranchesDialog.setOnDismissListener(dialog -> dashboardBranchesDialog = null);
        dashboardBranchesDialog.show();
    }

    // v189: memory-only terminal snapshot, scoped to the authenticated session and branch.
    // All snapshot/UI state is owned by the main thread; operations still use live endpoints.
    private final Handler terminalRefreshHandler = new Handler(Looper.getMainLooper());
    private String terminalCacheScope = "";
    private String terminalRequestScope = "";
    private JSONArray terminalSnapshot;
    private long terminalSnapshotAt;
    private long terminalLastAttempt;
    private LinearLayout terminalListHost;
    private TextView terminalListStatus;
    private final Runnable terminalRefreshTask = this::refreshTerminalSnapshot;

    private String terminalScope() {
        if (!allowedMobileFeature("terminals") || !"hall".equals(role)) return "";
        return serverBase + "\n" + isOnlineMode() + "\n" + prefs.getInt(KEY_REMOTE_BRANCH_ID, 0)
                + "\n" + username + "\n" + sessionToken;
    }

    private void scheduleTerminalRefresh(long delay) {
        terminalRefreshHandler.removeCallbacks(terminalRefreshTask);
        if (activityVisible && (dashboardVisible || terminalListHost != null))
            terminalRefreshHandler.postDelayed(terminalRefreshTask, delay);
    }

    private void renderTerminalSnapshot(String message) {
        if (terminalListHost == null || terminalListStatus == null) return;
        String scope = terminalScope();
        terminalListStatus.setText(message);
        terminalListHost.removeAllViews();
        if (scope.isEmpty() || !scope.equals(terminalCacheScope) || terminalSnapshot == null) return;
        if (terminalSnapshot.length() == 0) {
            terminalListHost.addView(empty("Terminal tapılmadı."));
            return;
        }
        for (int i = 0; i < terminalSnapshot.length(); i++) {
            JSONObject station = terminalSnapshot.optJSONObject(i);
            if (station != null) terminalListHost.addView(stationCard(station));
        }
    }

    private void refreshTerminalSnapshot() {
        if (!activityVisible || (!dashboardVisible && terminalListHost == null)) return;
        final String scope = terminalScope();
        if (scope.isEmpty()) {
            terminalSnapshot = null;
            terminalCacheScope = "";
            if (terminalListHost != null) renderTerminalSnapshot("Səlahiyyət və ya sessiya yoxdur.");
            return;
        }
        if (!scope.equals(terminalCacheScope)) {
            terminalSnapshot = null;
            terminalSnapshotAt = 0L;
            terminalLastAttempt = 0L;
            terminalCacheScope = scope;
        }
        if (!terminalRequestScope.isEmpty()) { scheduleTerminalRefresh(1000L); return; }
        long now = android.os.SystemClock.elapsedRealtime();
        if (terminalLastAttempt > 0 && now - terminalLastAttempt < 1500L) {
            scheduleTerminalRefresh(1500L);
            return;
        }
        terminalLastAttempt = now;
        terminalRequestScope = scope;
        final String base = serverBase;
        final String token = sessionToken;
        final boolean remote = shouldUseRemoteRelay(base, "/api/mobile/terminals");
        final int branch = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
        if (terminalListStatus != null) terminalListStatus.setText(terminalSnapshot == null
                ? "Yüklənir…" : "Son məlumat • yenilənir…");
        io.execute(() -> {
            JSONArray result = null;
            Exception error = null;
            try {
                JSONObject response = remote
                        ? remoteMobileRequestForBranch(branch, "/api/mobile/terminals", "GET", null, token)
                        : directHttpRequest(base, "/api/mobile/terminals", "GET", null, token, 7000, 25000);
                result = response.optJSONArray("terminals");
                if (result == null) throw new Exception("Terminal məlumatı alınmadı.");
            } catch (Exception ex) { error = ex; }
            final JSONArray rows = result;
            final Exception failure = error;
            runOnUiThread(() -> {
                terminalRequestScope = "";
                if (isFinishing() || isDestroyed()) return;
                if (!scope.equals(terminalScope())) { scheduleTerminalRefresh(0L); return; }
                if (failure == null) {
                    terminalSnapshot = rows;
                    terminalSnapshotAt = android.os.SystemClock.elapsedRealtime();
                    renderTerminalSnapshot("Son yenilənmə: indi");
                } else {
                    String reason = String.valueOf(failure.getMessage()).toLowerCase(Locale.ROOT);
                    if (reason.contains("401") || reason.contains("403") || reason.contains("sessiya")
                            || reason.contains("səlahiyyət")) {
                        terminalSnapshot = null;
                        renderTerminalSnapshot("Sessiya və ya icazə yoxlanmalıdır.");
                        if (terminalListHost != null) handleApiError(failure);
                        return;
                    }
                    renderTerminalSnapshot(terminalSnapshot == null ? "Bağlantı xətası • yenidən yoxlanılır…"
                            : "Bağlantı xətası • köhnə məlumat göstərilir");
                }
                scheduleTerminalRefresh(failure == null ? (dashboardVisible ? 20000L : 10000L) : 20000L);
            });
        });
    }

    private void showTerminals() {
        if (!requireMobileFeature("terminals")) return;
        ScrollView sv = screenWithBody("Terminallar", false, null, this::showTerminals);
        LinearLayout body = scrollBody(sv);
        terminalListStatus = text("Yüklənir…", 13, MUTED, false);
        body.addView(terminalListStatus, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
        terminalListHost = new LinearLayout(this);
        terminalListHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(terminalListHost, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        String scope = terminalScope();
        if (!scope.isEmpty() && scope.equals(terminalCacheScope) && terminalSnapshot != null) {
            long age = Math.max(0L, (android.os.SystemClock.elapsedRealtime() - terminalSnapshotAt) / 1000L);
            renderTerminalSnapshot("Son məlumat: " + age + " san. əvvəl • yenilənir…");
        } else {
            renderTerminalSnapshot("Yüklənir…");
        }
        scheduleTerminalRefresh(0L);
    }

    private View stationCard(JSONObject s) {
        LinearLayout c = card();

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);

        String name = s.optString("name", "Terminal");
        boolean active = s.optBoolean("active", false);
        String stateText = active
                ? s.optString("elapsed_label", "Aktiv")
                : (s.optString("kind", "terminal").equals("table") ? "Masa bağlıdır" : "Açılmayıb");

        TextView n = text(name, 18, active ? BLUE : TEXT, true);
        top.addView(n, new LinearLayout.LayoutParams(0, dp(48), 1f));

        TextView elapsed = text(stateText, 13, MUTED, true);
        elapsed.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams elapsedLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                dp(48)
        );
        elapsedLp.setMargins(dp(10), 0, dp(12), 0);
        top.addView(elapsed, elapsedLp);

        TextView amount = text(
                String.format(Locale.US, "%.2f AZN", s.optDouble("current_total", 0)),
                17,
                active ? GREEN : MUTED,
                true
        );
        amount.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
        top.addView(amount, new LinearLayout.LayoutParams(dp(135), dp(48)));

        c.addView(top);
        c.setClickable(true);
        final String cardScope = terminalScope();
        c.setOnClickListener(v -> {
            if (!cardScope.isEmpty() && cardScope.equals(terminalScope())) showStation(name);
            else toast("Sessiya dəyişib. Terminalları yenidən açın.");
        });
        return c;
    }

    private void showStation(String name) {
        if (!requireMobileFeature("terminals")) return;
        ScrollView sv = screenWithBody(name, true, this::showTerminals, () -> showStation(name));
        LinearLayout body = scrollBody(sv);
        loadJson("/api/mobile/station?name=" + urlEncode(name), result -> {
            JSONObject s = result.optJSONObject("station"); if (s == null) return;
            LinearLayout summary = card();
            summary.addView(text(s.optString("elapsed_label", ""), 18, TEXT, true));
            summary.addView(text("Yekun: " + money(s.optDouble("current_total", 0)) + "  •  Sifariş: " + money(s.optDouble("order_total", 0)), 14, MUTED, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
            body.addView(summary);

            if (!s.optBoolean("active", false) && s.optString("kind", "terminal").equals("terminal")) {
                Button open = button("Vaxt aç", GREEN, Color.WHITE); body.addView(open); open.setOnClickListener(v -> showOpenTimeDialog(name));
                spacer(body, 10);
            }
            Button products = button("Sifariş əlavə et", BLUE, Color.WHITE); body.addView(products); products.setOnClickListener(v -> showProducts(name));
            spacer(body, 12);

            JSONArray orders = s.optJSONArray("orders");
            TextView oh = text("Cari sifarişlər", 17, TEXT, true); body.addView(oh, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44)));
            if (orders == null || orders.length() == 0) { body.addView(empty("Sifariş yoxdur.")); return; }
            for (int i=0; i<orders.length(); i++) {
                JSONObject o = orders.optJSONObject(i); if (o == null) continue;
                LinearLayout oc = card();
                LinearLayout row = new LinearLayout(this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);

                final String itemName = o.optString("name", "");
                final double unit = o.optDouble("unit_price", 0);

                row.addView(
                        text(itemName, 15, TEXT, true),
                        new LinearLayout.LayoutParams(0, dp(44), 1f)
                );

                TextView orderAmount = text(
                        "x" + o.optInt("qty", 0) + "  " + money(o.optDouble("total", 0)),
                        14,
                        GREEN,
                        true
                );
                orderAmount.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
                LinearLayout.LayoutParams amountLp = new LinearLayout.LayoutParams(dp(128), dp(44));
                row.addView(orderAmount, amountLp);

                if (canAdmin) {
                    Button remove = button("Azalt", Color.rgb(255, 245, 239), ORANGE);
                    LinearLayout.LayoutParams removeLp = new LinearLayout.LayoutParams(dp(78), dp(40));
                    removeLp.setMargins(dp(6), dp(2), 0, dp(2));
                    row.addView(remove, removeLp);
                    remove.setOnClickListener(v -> confirmRemoveOrder(name, itemName, unit));
                }

                oc.addView(row);
                body.addView(oc);
            }
        });
    }

    private void showOpenTimeDialog(String station) {
        LinearLayout box = new LinearLayout(this); box.setOrientation(LinearLayout.VERTICAL); box.setPadding(dp(18), dp(8), dp(18), 0);
        Spinner mode = new Spinner(this); String[] modes = {"60 dəqiqə", "120 dəqiqə", "180 dəqiqə", "Vaxtsız"}; mode.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, modes)); box.addView(mode);
        Spinner pads = new Spinner(this); String[] p = {"1 pult", "2 pult", "3 pult", "4 pult"}; pads.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, p)); box.addView(pads);
        new AlertDialog.Builder(this).setTitle("Vaxt aç • " + station).setView(box).setNegativeButton("Ləğv", null).setPositiveButton("Aç", (d,w) -> {
            JSONObject payload = new JSONObject();
            try {
                payload.put("station_name", station); payload.put("pad_count", pads.getSelectedItemPosition()+1);
                if (mode.getSelectedItemPosition() == 3) payload.put("mode", "untimed");
                else { payload.put("mode", "timed"); payload.put("pick_mode", "time"); payload.put("value", (mode.getSelectedItemPosition()+1)*60); }
            } catch(Exception ignored) {}
            postJson("/api/mobile/station/open_time", payload, r -> showStation(station));
        }).show();
    }

    private void confirmRemoveOrder(String station, String item, double unitPrice) {
        if (!canAdmin) {
            toast("Sifarişi azaltmaq üçün Admin icazəsi tələb olunur.");
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Sifarişi azalt")
                .setMessage(item + " məhsulundan 1 ədəd azaltmaq istəyirsiniz?")
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Təsdiqlə", (dialog, which) -> removeOrder(station, item, unitPrice))
                .show();
    }

    private void removeOrder(String station, String item, double unitPrice) {
        if (!canAdmin) {
            toast("Sifarişi azaltmaq üçün Admin icazəsi tələb olunur.");
            return;
        }
        JSONObject p = new JSONObject();
        try {
            p.put("station_name", station);
            p.put("name", item);
            p.put("unit_price", unitPrice);
            p.put("qty", 1);
        } catch(Exception ignored) {}
        postJson("/api/mobile/order/remove", p, r -> showStation(station));
    }

    private LinkedHashMap<String, OrderCartItem> cartForStation(String station) {
        LinkedHashMap<String, OrderCartItem> cart = orderCarts.get(station);
        if (cart == null) {
            cart = new LinkedHashMap<>();
            orderCarts.put(station, cart);
        }
        return cart;
    }

    private int cartTotalQty(String station) {
        int total = 0;
        for (OrderCartItem item : cartForStation(station).values()) total += item.qty;
        return total;
    }

    private double cartTotalAmount(String station) {
        double total = 0;
        for (OrderCartItem item : cartForStation(station).values()) total += item.price * item.qty;
        return total;
    }

    private String cartButtonLabel(String station) {
        int qty = cartTotalQty(station);
        if (qty <= 0) return "🛒 Səbət";
        return "🛒 Səbət • " + qty + " ədəd • " + money(cartTotalAmount(station));
    }

    private void showProducts(String station) {
        ScrollView sv = screenWithOrderCartHeader(
                "Sifariş • " + station,
                station,
                () -> showStation(station),
                () -> showProducts(station)
        );
        LinearLayout body = scrollBody(sv);

        EditText search = input("Məhsul axtar");
        body.addView(search);
        spacer(body, 10);

        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        body.addView(list);
        final JSONArray[] allProducts = {new JSONArray()};

        loadJson("/api/mobile/products", result -> {
            JSONArray products = result.optJSONArray("products");
            allProducts[0] = products == null ? new JSONArray() : products;

            final Runnable[] productRender = new Runnable[1];
            productRender[0] = () -> {
                list.removeAllViews();
                updateOrderCartHeaderBadge(station);
                String q = search.getText().toString().trim().toLowerCase(Locale.ROOT);
                for (int i = 0; i < allProducts[0].length(); i++) {
                    JSONObject product = allProducts[0].optJSONObject(i);
                    if (product == null) continue;
                    final String productName = product.optString("name", "");
                    if (!q.isEmpty() && !productName.toLowerCase(Locale.ROOT).contains(q)) continue;
                    final String barcode = product.optString("barcode", "");
                    final double price = product.optDouble("price", 0);

                    LinearLayout c = card();
                    LinearLayout top = new LinearLayout(this);
                    top.setOrientation(LinearLayout.HORIZONTAL);
                    top.setGravity(Gravity.CENTER_VERTICAL);
                    top.addView(text(productName, 15, TEXT, true), new LinearLayout.LayoutParams(0, dp(48), 1f));
                    top.addView(text(money(price), 14, GREEN, true), new LinearLayout.LayoutParams(dp(110), dp(48)));
                    c.addView(top);

                    OrderCartItem current = cartForStation(station).get(barcode);
                    String hintText = current == null
                            ? "Miqdar seçib səbətə əlavə etmək üçün toxun"
                            : "Səbətdə: " + current.qty + " ədəd • Miqdarı dəyişmək üçün toxun";
                    TextView hint = text(hintText, 12, current == null ? MUTED : GREEN, true);
                    c.addView(hint, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(30)));
                    c.setClickable(true);
                    c.setFocusable(true);
                    c.setOnClickListener(v -> showProductQuantityPicker(
                            station, barcode, productName, price,
                            () -> {
                                updateOrderCartHeaderBadge(station);
                                if (productRender[0] != null) productRender[0].run();
                            }
                    ));
                    list.addView(c);
                }
            };
            search.addTextChangedListener(new SimpleTextWatcher(() -> {
                if (productRender[0] != null) productRender[0].run();
            }));
            productRender[0].run();
        });
    }

    private void showProductQuantityPicker(
            String station,
            String barcode,
            String productName,
            double price,
            Runnable onChanged
    ) {
        String[] choices = new String[10];
        for (int i = 0; i < choices.length; i++) choices[i] = (i + 1) + " ədəd";

        OrderCartItem existing = cartForStation(station).get(barcode);
        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle(productName + " • Miqdar")
                .setItems(choices, (dialog, which) -> {
                    putProductInCart(station, barcode, productName, price, which + 1);
                    toast((which + 1) + " ədəd səbətə əlavə edildi.");
                    if (onChanged != null) onChanged.run();
                })
                .setNegativeButton("Ləğv", null);

        if (existing != null) {
            builder.setNeutralButton("Səbətdən sil", (dialog, which) -> {
                cartForStation(station).remove(barcode);
                toast(productName + " səbətdən silindi.");
                if (onChanged != null) onChanged.run();
            });
        }
        builder.show();
    }

    private void putProductInCart(String station, String barcode, String name, double price, int qty) {
        if (qty < 1 || qty > 10) return;
        LinkedHashMap<String, OrderCartItem> cart = cartForStation(station);
        OrderCartItem existing = cart.get(barcode);
        if (existing == null) {
            cart.put(barcode, new OrderCartItem(barcode, name, price, qty));
        } else {
            existing.name = name;
            existing.price = price;
            existing.qty = qty;
        }
    }

    private void showOrderCart(String station) {
        ScrollView sv = screenWithBody("Səbət • " + station, true, () -> showProducts(station), () -> showOrderCart(station));
        LinearLayout body = scrollBody(sv);
        LinkedHashMap<String, OrderCartItem> cart = cartForStation(station);

        if (cart.isEmpty()) {
            body.addView(empty("Səbət boşdur."));
            spacer(body, 12);
            Button products = button("Məhsullara bax", BLUE, Color.WHITE);
            body.addView(products);
            products.setOnClickListener(v -> showProducts(station));
            return;
        }

        LinearLayout summary = card();
        summary.addView(text("Sifariş xülasəsi", 18, TEXT, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
        summary.addView(
                text(cartTotalQty(station) + " ədəd • Yekun: " + money(cartTotalAmount(station)), 15, GREEN, true),
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(36))
        );
        body.addView(summary);

        for (OrderCartItem item : new ArrayList<>(cart.values())) {
            LinearLayout c = card();

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.addView(text(item.name, 15, TEXT, true), new LinearLayout.LayoutParams(0, dp(42), 1f));
            TextView qtyTotal = text("x" + item.qty + "  " + money(item.price * item.qty), 14, GREEN, true);
            qtyTotal.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
            row.addView(qtyTotal, new LinearLayout.LayoutParams(dp(150), dp(42)));
            c.addView(row);

            TextView unit = text("1 ədəd: " + money(item.price), 12, MUTED, false);
            c.addView(unit, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(28)));

            LinearLayout actions = new LinearLayout(this);
            actions.setOrientation(LinearLayout.HORIZONTAL);

            Button edit = button("Miqdarı dəyiş", Color.rgb(238, 246, 255), BLUE);
            Button remove = button("Sil", Color.rgb(255, 245, 239), ORANGE);
            actions.addView(edit, new LinearLayout.LayoutParams(0, dp(44), 1f));
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(dp(92), dp(44));
            rlp.setMargins(dp(8), 0, 0, 0);
            actions.addView(remove, rlp);
            c.addView(actions);

            edit.setOnClickListener(v -> showProductQuantityPicker(
                    station, item.barcode, item.name, item.price,
                    () -> showOrderCart(station)
            ));
            remove.setOnClickListener(v -> {
                cartForStation(station).remove(item.barcode);
                showOrderCart(station);
            });

            body.addView(c);
        }

        spacer(body, 6);
        Button send = button(
                "Sifarişi göndər • " + money(cartTotalAmount(station)),
                GREEN,
                Color.WHITE
        );
        body.addView(send);
        send.setOnClickListener(v -> confirmSendOrderCart(station));

        spacer(body, 10);
        Button continueShopping = button("Məhsul əlavə etməyə davam et", CARD, TEXT);
        body.addView(continueShopping);
        continueShopping.setOnClickListener(v -> showProducts(station));

        spacer(body, 10);
        Button clearCart = button("Səbəti təmizlə", Color.rgb(255, 245, 239), ORANGE);
        body.addView(clearCart);
        clearCart.setOnClickListener(v -> new AlertDialog.Builder(this)
                .setTitle("Səbəti təmizlə")
                .setMessage("Səbətdəki bütün məhsulları silmək istəyirsiniz?")
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Təmizlə", (d, w) -> {
                    cartForStation(station).clear();
                    showOrderCart(station);
                })
                .show());
    }

    private void confirmSendOrderCart(String station) {
        if (cartForStation(station).isEmpty()) {
            toast("Səbət boşdur.");
            return;
        }
        new AlertDialog.Builder(this)
                .setTitle("Sifarişi göndər")
                .setMessage(
                        station + "\n\n" +
                        "Miqdar: " + cartTotalQty(station) + " ədəd\n" +
                        "Yekun: " + money(cartTotalAmount(station)) +
                        "\n\nSifarişi terminala göndərmək istəyirsiniz?"
                )
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Göndər", (dialog, which) -> sendOrderCart(station))
                .show();
    }

    private void sendOrderCart(String station) {
        LinkedHashMap<String, OrderCartItem> cart = cartForStation(station);
        if (cart.isEmpty()) {
            toast("Səbət boşdur.");
            return;
        }

        JSONArray items = new JSONArray();
        JSONObject payload = new JSONObject();
        try {
            for (OrderCartItem cartItem : cart.values()) {
                JSONObject item = new JSONObject();
                item.put("barcode", cartItem.barcode);
                item.put("qty", cartItem.qty);
                items.put(item);
            }
            payload.put("station_name", station);
            payload.put("items", items);
        } catch (Exception ignored) {}

        postJson("/api/mobile/order/batch_add", payload, result -> {
            cart.clear();
            toast("Sifariş göndərildi.");
            showStation(station);
        });
    }

    private static final String[] RENTAL_TABS = {"active", "customers", "history"};

    private void showRental(String section) {
        if (!requireMobileFeature("rental")) return;
        String activeSection = normalizeRentalSection(section);
        currentBackAction = null;
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(8), dp(10), dp(8), 0);
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        shell.addView(buildMainHeader("İcarə Paneli", false, null));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        addPullToRefreshContent(shell, scroll, () -> showRental(activeSection));

        LinearLayout body = scrollBody(scroll);
        body.setPadding(0, dp(4), 0, dp(92));

        LinearLayout summaryHost = new LinearLayout(this);
        summaryHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(summaryHost);

        if ("active".equals(activeSection)) {
            Button newRental = button("＋ Yeni icarə yarat", GREEN, Color.WHITE);
            LinearLayout.LayoutParams newRentalLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52));
            newRentalLp.setMargins(0, 0, 0, dp(10));
            body.addView(newRental, newRentalLp);
            newRental.setOnClickListener(v -> openRentalCreateForm());
        }

        EditText search = input(rentalSearchHint(activeSection));
        body.addView(search);
        spacer(body, 10);

        LinearLayout recordsHost = new LinearLayout(this);
        recordsHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(recordsHost);
        final AlertDialog rentalLoadingDialog;
        if ("customers".equals(activeSection)) {
            rentalLoadingDialog = showRentalCenteredLoading("Müştəri məlumatları yüklənir...");
        } else {
            rentalLoadingDialog = null;
            recordsHost.addView(empty("İcarə məlumatları yüklənir..."));
        }

        installRentalGestures(scroll, activeSection);
        installRentalGestures(body, activeSection);

        LinearLayout footer = buildRentalFooter(activeSection);
        showPersistentBottomNavigation(footer);

        loadRentalJson("/api/mobile/rental/list?section=" + urlEncode(activeSection), 2, result -> {
            if (rentalLoadingDialog != null && rentalLoadingDialog.isShowing()) rentalLoadingDialog.dismiss();
            JSONArray items = result.optJSONArray("items");
            if (items == null) items = new JSONArray();
            JSONObject counts = result.optJSONObject("counts");
            String warning = result.optString("warning", "").trim();
            String branch = result.optString("branch_id", "").trim();
            renderRentalSummary(summaryHost, activeSection, counts, branch, warning);
            final JSONArray finalItems = items;
            Runnable render = () -> renderRentalRecords(recordsHost, activeSection, finalItems, search.getText().toString());
            search.addTextChangedListener(new SimpleTextWatcher(render));
            render.run();
        }, message -> {
            if (rentalLoadingDialog != null && rentalLoadingDialog.isShowing()) rentalLoadingDialog.dismiss();
            summaryHost.removeAllViews();
            recordsHost.removeAllViews();
            LinearLayout errorCard = card();
            errorCard.addView(text("İcarə məlumatları yüklənmədi", 15, Color.rgb(180, 55, 55), true));
            TextView detail = text(message, 12, MUTED, false);
            detail.setPadding(0, dp(6), 0, dp(10));
            errorCard.addView(detail);
            Button retry = button("Yenidən yoxla", BLUE, Color.WHITE);
            retry.setOnClickListener(v -> showRental(activeSection));
            errorCard.addView(retry, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));
            recordsHost.addView(errorCard);
        });
    }

    private AlertDialog showRentalCenteredLoading(String message) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        box.setPadding(dp(28), dp(22), dp(28), dp(22));

        ProgressBar spinner = new ProgressBar(this);
        LinearLayout.LayoutParams spinnerLp = new LinearLayout.LayoutParams(dp(42), dp(42));
        spinnerLp.gravity = Gravity.CENTER_HORIZONTAL;
        box.addView(spinner, spinnerLp);

        TextView label = text(message == null || message.trim().isEmpty() ? "Yüklənir..." : message, 15, TEXT, true);
        label.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        labelLp.gravity = Gravity.CENTER_HORIZONTAL;
        labelLp.topMargin = dp(12);
        box.addView(label, labelLp);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(box)
                .setCancelable(false)
                .create();
        dialog.setCanceledOnTouchOutside(false);
        dialog.show();
        Window window = dialog.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(bg(Color.WHITE, 18, Color.TRANSPARENT));
            window.setLayout(dp(270), ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        return dialog;
    }

    private String normalizeRentalSection(String section) {
        String value = section == null ? "active" : section.trim().toLowerCase(Locale.ROOT);
        for (String candidate : RENTAL_TABS) if (candidate.equals(value)) return value;
        return "active";
    }

    private String rentalSearchHint(String section) {
        if ("customers".equals(section)) return "Müştəri adı, telefon və ya status ilə axtar";
        if ("history".equals(section)) return "Müştəri, konsol və ya status ilə axtar";
        return "Müştəri, telefon və ya konsol ilə axtar";
    }

    private void renderRentalSummary(LinearLayout host, String section, JSONObject counts, String branch, String warning) {
        host.removeAllViews();
        LinearLayout card = card();
        String title;
        String value;
        if ("customers".equals(section)) {
            int total = counts == null ? 0 : counts.optInt("total", 0);
            int approved = counts == null ? 0 : counts.optInt("approved", 0);
            int pending = counts == null ? 0 : counts.optInt("pending", 0);
            title = "Müştərilər";
            value = "Cəmi: " + total + "  •  Təsdiqli: " + approved + "  •  Gözləyən: " + pending;
        } else if ("history".equals(section)) {
            int total = counts == null ? 0 : counts.optInt("total", 0);
            int returned = counts == null ? 0 : counts.optInt("returned", 0);
            int cancelled = counts == null ? 0 : counts.optInt("cancelled", 0);
            title = "İcarə tarixçəsi";
            value = "Cəmi: " + total + "  •  Qaytarılıb: " + returned + "  •  Ləğv: " + cancelled;
        } else {
            int total = counts == null ? 0 : counts.optInt("total", 0);
            int overdue = counts == null ? 0 : counts.optInt("overdue", 0);
            title = "Aktiv icarələr";
            value = "Cəmi: " + total + (overdue > 0 ? "  •  Gecikib: " + overdue : "");
        }
        card.addView(text(title, 14, MUTED, true));
        card.addView(text(value, 18, TEXT, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));
        if (!branch.isEmpty()) card.addView(text("Filial: " + branch, 12, MUTED, false));
        host.addView(card);
        if (!warning.isEmpty()) {
            TextView warn = text(warning, 12, ORANGE, true);
            warn.setPadding(dp(10), dp(9), dp(10), dp(9));
            warn.setBackground(bg(Color.rgb(255, 248, 232), 12, Color.rgb(232, 202, 135)));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(0, 0, 0, dp(10));
            host.addView(warn, lp);
        }
    }

    private void renderRentalRecords(LinearLayout host, String section, JSONArray items, String query) {
        host.removeAllViews();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int visible = 0;
        for (int i = 0; i < items.length(); i++) {
            JSONObject row = items.optJSONObject(i);
            if (row == null) continue;
            String haystack;
            if ("customers".equals(section)) {
                haystack = row.optString("full_name", "") + " " + row.optString("phone", "") + " " +
                        row.optString("relative_phone", "") + " " + rentalCustomerStatus(row);
            } else {
                haystack = row.optString("customer_name", "") + " " + row.optString("customer_phone", "") + " " +
                        row.optString("console_name", "") + " " + rentalStatusLabel(row.optString("status", ""));
            }
            if (!q.isEmpty() && !haystack.toLowerCase(Locale.ROOT).contains(q)) continue;
            visible++;
            if ("customers".equals(section)) host.addView(buildRentalCustomerCard(row));
            else if ("history".equals(section)) host.addView(buildRentalHistoryCard(row));
            else host.addView(buildRentalActiveCard(row));
        }
        if (visible == 0) host.addView(empty(q.isEmpty() ? "Məlumat yoxdur." : "Axtarışa uyğun nəticə tapılmadı."));
    }

    private LinearLayout buildRentalActiveCard(JSONObject row) {
        LinearLayout c = card();
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        String name = row.optString("customer_name", "Müştəri").trim();
        TextView n = text(name.isEmpty() ? "Müştəri" : name, 17, TEXT, true);
        top.addView(n, new LinearLayout.LayoutParams(0, dp(34), 1f));
        String status = row.optString("status", "active");
        int statusColor = "overdue".equals(status) ? Color.rgb(192, 54, 54) : GREEN;
        TextView chip = text(rentalStatusLabel(status), 12, statusColor, true);
        chip.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        top.addView(chip, new LinearLayout.LayoutParams(dp(92), dp(34)));
        c.addView(top);

        String phone = row.optString("customer_phone", "").trim();
        if (!phone.isEmpty()) c.addView(text("📱 " + phone, 13, MUTED, true));
        String console = row.optString("console_name", "").trim();
        int pads = Math.max(1, row.optInt("controller_count", 1));
        c.addView(text("🎮 " + (console.isEmpty() ? "Konsol qeyd edilməyib" : console) + "  •  " + pads + " pult", 14, TEXT, true));
        c.addView(text("Başlama: " + rentalDateTime(row.optString("start_at", "")), 12, MUTED, false));
        c.addView(text("Təhvil: " + rentalDateTime(row.optString("due_at", "")) + "  •  " + rentalRemaining(row.optString("due_at", "")), 12, "overdue".equals(status) ? Color.rgb(192,54,54) : MUTED, true));
        c.addView(text("İcarə: " + money(row.optDouble("rental_price", 0)) + "  •  Ödənib: " + money(row.optDouble("paid_amount", 0)), 13, TEXT, true));
        double outstanding = row.optDouble("outstanding_amount", 0);
        double deposit = row.optDouble("deposit_amount", 0);
        c.addView(text("Qalıq borc: " + money(outstanding) + "  •  Depozit: " + money(deposit), 13, outstanding > 0.001 ? ORANGE : MUTED, true));
        // v178: İcarə V2 aktiv kartından birbaşa təhvil alma.
        // Status və filial serverdə yenidən yoxlanır; bu düymə lokal statusu dəyişmir.
        if (isRentalReturnCandidate(row)) {
            Button returnButton = button("✓ Təhvil al", GREEN, Color.WHITE);
            LinearLayout.LayoutParams returnLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(44));
            returnLp.setMargins(0, dp(10), 0, 0);
            c.addView(returnButton, returnLp);
            returnButton.setOnClickListener(v -> confirmRentalReturn(row));
        }
        c.setClickable(true);
        c.setOnClickListener(v -> showRentalActiveDetails(row));
        return c;
    }

    private LinearLayout buildRentalCustomerCard(JSONObject row) {
        LinearLayout c = card();
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        String name = row.optString("full_name", "Müştəri").trim();
        boolean verified = row.optInt("is_verified", 0) == 1 || row.optInt("completed_rentals", 0) >= 10;
        TextView n = text((verified ? "✓ " : "") + (name.isEmpty() ? "Müştəri" : name), 17, TEXT, true);
        top.addView(n, new LinearLayout.LayoutParams(0, dp(34), 1f));
        String status = rentalCustomerStatus(row);
        int statusColor = status.equals("Təsdiqləndi") ? GREEN : (status.equals("Gözləyir") ? ORANGE : MUTED);
        TextView chip = text(status, 12, statusColor, true);
        chip.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        top.addView(chip, new LinearLayout.LayoutParams(dp(105), dp(34)));
        c.addView(top);
        String phone = row.optString("phone", "").trim();
        c.addView(text("📱 " + (phone.isEmpty() ? "Telefon yoxdur" : phone), 14, TEXT, true));
        String registered = rentalDateTime(row.optString("registered_at", ""));
        if (!registered.isEmpty()) c.addView(text("Qeydiyyat: " + registered, 12, MUTED, false));
        int completed = row.optInt("completed_rentals", 0);
        c.addView(text("Tamamlanan icarə: " + completed, 12, MUTED, true));
        if (isRentalCustomerPending(row)) {
            Button approve = button("Təsdiqlə", GREEN, Color.WHITE);
            LinearLayout.LayoutParams approveLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46));
            approveLp.setMargins(0, dp(10), 0, 0);
            c.addView(approve, approveLp);
            approve.setOnClickListener(v -> confirmRentalCustomerApproval(row));
        }
        c.setClickable(true);
        c.setOnClickListener(v -> showRentalCustomerDetails(row));
        return c;
    }

    private boolean isRentalCustomerPending(JSONObject row) {
        if (row == null || row.optInt("is_active", 0) != 1) return false;
        return "pending".equals(row.optString("approval_status", "").trim().toLowerCase(Locale.ROOT));
    }

    private void confirmRentalCustomerApproval(JSONObject row) {
        if (row == null) return;
        String customerUuid = row.optString("customer_uuid", "").trim();
        if (customerUuid.isEmpty()) {
            toast("Müştəri UUID məlumatı yoxdur.");
            return;
        }
        String name = row.optString("full_name", "Müştəri").trim();
        if (name.isEmpty()) name = "Müştəri";
        final String customerName = name;
        new AlertDialog.Builder(this)
                .setTitle("Müştərini təsdiqlə")
                .setMessage(customerName + " təsdiqlənsin? Təsdiqdən sonra Yeni icarə yarat bölməsində seçilə biləcək.")
                .setPositiveButton("Təsdiqlə", (d, w) -> approveRentalCustomer(row))
                .setNegativeButton("Ləğv et", null)
                .show();
    }

    private void approveRentalCustomer(JSONObject row) {
        String customerUuid = row == null ? "" : row.optString("customer_uuid", "").trim();
        if (customerUuid.isEmpty()) {
            toast("Müştəri UUID məlumatı yoxdur.");
            return;
        }
        JSONObject payload = new JSONObject();
        try {
            payload.put("action", "customer_approve");
            payload.put("operation_id", "mobile-customer-approve-" + java.util.UUID.randomUUID());
            payload.put("customer_uuid", customerUuid);
        } catch (Exception ignored) {}

        final AlertDialog progress = showRentalCenteredLoading("Müştəri təsdiqlənir...");
        postJson("/api/mobile/rental/customer_approve", payload, result -> {
            if (progress.isShowing()) progress.dismiss();
            if (result.has("ok") && !result.optBoolean("ok", true)) {
                toast(result.optString("message", "Müştəri təsdiqlənmədi."));
                return;
            }
            toast(result.optString("message", "Müştəri təsdiqləndi."));
            showRental("customers");
        }, ex -> {
            if (progress.isShowing()) progress.dismiss();
            String message = ex == null || ex.getMessage() == null ? "Müştəri təsdiqlənmədi." : ex.getMessage();
            toast(message);
        });
    }

    private LinearLayout buildRentalHistoryCard(JSONObject row) {
        LinearLayout c = card();
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.CENTER_VERTICAL);
        String name = row.optString("customer_name", "Müştəri").trim();
        top.addView(text(name.isEmpty() ? "Müştəri" : name, 17, TEXT, true), new LinearLayout.LayoutParams(0, dp(34), 1f));
        String status = rentalStatusLabel(row.optString("status", ""));
        TextView chip = text(status, 12, status.startsWith("Qaytar") ? GREEN : ORANGE, true);
        chip.setGravity(Gravity.END | Gravity.CENTER_VERTICAL);
        top.addView(chip, new LinearLayout.LayoutParams(dp(105), dp(34)));
        c.addView(top);
        String console = row.optString("console_name", "").trim();
        if (!console.isEmpty()) c.addView(text("🎮 " + console, 13, TEXT, true));
        c.addView(text("Başlama: " + rentalDateTime(row.optString("start_at", "")), 12, MUTED, false));
        c.addView(text("Qaytarılma: " + rentalDateTime(row.optString("returned_at", "")), 12, MUTED, false));
        c.addView(text("Filial: " + rentalHistoryBranch(row), 12, MUTED, false));
        c.addView(text("İcarə: " + money(row.optDouble("rental_price", 0)) + "  •  Ödənib: " + money(row.optDouble("paid_amount", 0)), 13, TEXT, true));
        c.setClickable(true);
        c.setOnClickListener(v -> showRentalHistoryDetails(row));
        return c;
    }

    private void openRentalCreateForm() {
        // v42: Yeni icarə düyməsinə toxunan kimi ortada loading popupı göstərilir.
        // Forma məlumat tam yükləndikdən sonra açılır və açıldıqdan sonra avtomatik refresh edilmir.
        final AlertDialog createLoadingDialog = showRentalCenteredLoading("Yeni icarə məlumatları yüklənir...");
        loadRentalJsonOnce("/api/mobile/rental/options",
                result -> {
                    if (createLoadingDialog.isShowing()) createLoadingDialog.dismiss();
                    renderRentalCreateForm(result);
                },
                message -> {
                    if (createLoadingDialog.isShowing()) createLoadingDialog.dismiss();
                    toast("Yeni icarə açıla bilmədi: " + message);
                });
    }

    private void renderRentalCreateForm(JSONObject options) {
        JSONArray customersJson = options.optJSONArray("customers");
        JSONArray consolesJson = options.optJSONArray("consoles");
        if (customersJson == null) customersJson = new JSONArray();
        if (consolesJson == null) consolesJson = new JSONArray();

        final List<JSONObject> allCustomerRows = new ArrayList<>();
        for (int i = 0; i < customersJson.length(); i++) {
            JSONObject row = customersJson.optJSONObject(i);
            if (row == null) continue;
            allCustomerRows.add(row);
        }

        final List<JSONObject> consoleRows = new ArrayList<>();
        final List<String> consoleLabels = new ArrayList<>();
        consoleLabels.add("Konsol seçin");
        for (int i = 0; i < consolesJson.length(); i++) {
            JSONObject row = consolesJson.optJSONObject(i);
            if (row == null) continue;
            consoleRows.add(row);
            consoleLabels.add(row.optString("display_name", row.optString("code", "Konsol")));
        }
        consoleLabels.add("KONSOLSUZ");

        ScrollView sv = screenWithBody("Yeni icarə yarat", true, () -> showRental("active"));
        LinearLayout body = scrollBody(sv);
        body.setPadding(0, dp(4), 0, dp(28));

        TextView branch = text("Filial: " + options.optString("branch_id", "-"), 12, MUTED, true);
        body.addView(branch);
        String optionsWarning = options.optString("warning", "").trim();
        if (!optionsWarning.isEmpty()) {
            TextView warning = text("⚠ " + optionsWarning + "\nSon uğurlu məlumatla forma açıldı.", 12, Color.rgb(155, 92, 20), true);
            warning.setPadding(dp(10), dp(8), dp(10), dp(8));
            warning.setBackground(bg(Color.rgb(255, 248, 224), 10, Color.rgb(235, 202, 120)));
            body.addView(warning);
        }
        spacer(body, 8);

        body.addView(rentalFormLabel("Müştəri"));
        EditText customerSearch = input("Müştərini ad və ya telefonla axtar");
        customerSearch.setSingleLine(true);
        body.addView(customerSearch);
        spacer(body, 6);

        // v42: yazdıqca uyğun müştərilər dərhal aşağıda görünür və istənilən nəticə seçilir.
        // Axtarış lokal yüklənmiş siyahıda ad, telefon və qohum telefonu üzrə contains məntiqi ilə işləyir.
        final JSONObject[] selectedCustomer = new JSONObject[]{null};
        final boolean[] suppressCustomerSearchWatcher = new boolean[]{false};

        LinearLayout customerMatches = new LinearLayout(this);
        customerMatches.setOrientation(LinearLayout.VERTICAL);
        customerMatches.setPadding(dp(6), dp(6), dp(6), dp(6));
        customerMatches.setBackground(bg(CARD, 12, BORDER));
        customerMatches.setVisibility(View.GONE);
        body.addView(customerMatches, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView selectedCustomerView = text("Müştəri seçilməyib", 12, MUTED, true);
        selectedCustomerView.setPadding(dp(4), dp(6), dp(4), 0);
        body.addView(selectedCustomerView);

        Runnable refreshCustomerMatches = () -> {
            if (suppressCustomerSearchWatcher[0]) return;
            selectedCustomer[0] = null;
            selectedCustomerView.setText("Müştəri seçilməyib");
            selectedCustomerView.setTextColor(MUTED);
            customerMatches.removeAllViews();

            String q = customerSearch.getText().toString().trim().toLowerCase(Locale.ROOT);
            if (q.isEmpty()) {
                customerMatches.setVisibility(View.GONE);
                return;
            }

            int shown = 0;
            int totalMatches = 0;
            for (JSONObject row : allCustomerRows) {
                String name = row.optString("full_name", "Müştəri").trim();
                String phone = row.optString("phone", "").trim();
                String relativePhone = row.optString("relative_phone", "").trim();
                String haystack = (name + " " + phone + " " + relativePhone).toLowerCase(Locale.ROOT);
                if (!haystack.contains(q)) continue;
                totalMatches++;
                if (shown >= 12) continue;

                String label = name + (phone.isEmpty() ? "" : " • " + phone);
                TextView option = text(label, 14, TEXT, true);
                option.setPadding(dp(12), dp(11), dp(12), dp(11));
                option.setBackground(bg(Color.rgb(248, 251, 255), 9, BORDER));
                LinearLayout.LayoutParams optionLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                optionLp.setMargins(0, 0, 0, dp(5));
                customerMatches.addView(option, optionLp);
                option.setClickable(true);
                option.setOnClickListener(v -> {
                    selectedCustomer[0] = row;
                    suppressCustomerSearchWatcher[0] = true;
                    customerSearch.setText(label);
                    customerSearch.setSelection(customerSearch.getText().length());
                    suppressCustomerSearchWatcher[0] = false;
                    selectedCustomerView.setText("Seçildi: " + label);
                    selectedCustomerView.setTextColor(GREEN);
                    customerMatches.removeAllViews();
                    customerMatches.setVisibility(View.GONE);
                });
                shown++;
            }

            if (totalMatches == 0) {
                TextView empty = text("Uyğun müştəri tapılmadı", 13, MUTED, true);
                empty.setPadding(dp(12), dp(12), dp(12), dp(12));
                customerMatches.addView(empty);
            } else if (totalMatches > shown) {
                TextView more = text("Daha " + (totalMatches - shown) + " uyğun nəticə var — axtarışı dəqiqləşdirin", 11, MUTED, false);
                more.setPadding(dp(8), dp(5), dp(8), dp(5));
                customerMatches.addView(more);
            }
            customerMatches.setVisibility(View.VISIBLE);
        };

        customerSearch.addTextChangedListener(new SimpleTextWatcher(refreshCustomerMatches));
        customerSearch.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus && !customerSearch.getText().toString().trim().isEmpty() && selectedCustomer[0] == null) {
                refreshCustomerMatches.run();
            }
        });
        spacer(body, 9);

        body.addView(rentalFormLabel("Konsol"));
        Spinner consoleSpin = new Spinner(this);
        consoleSpin.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, consoleLabels));
        consoleSpin.setBackground(bg(CARD, 12, BORDER));
        body.addView(consoleSpin, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        spacer(body, 9);

        body.addView(rentalFormLabel("Pult tipi • yalnız KONSOLSUZ üçün"));
        List<String> pultLabels = new ArrayList<>();
        pultLabels.add("Pult tipini seçin");
        for (JSONObject row : consoleRows) pultLabels.add(row.optString("display_name", row.optString("code", "Pult tipi")));
        Spinner pultSpin = new Spinner(this);
        pultSpin.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, pultLabels));
        pultSpin.setBackground(bg(CARD, 12, BORDER));
        pultSpin.setEnabled(false);
        pultSpin.setAlpha(0.45f);
        body.addView(pultSpin, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        spacer(body, 9);

        body.addView(rentalFormLabel("Pult sayı"));
        Spinner controllerSpin = new Spinner(this);
        String[] controllers = {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
        controllerSpin.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, controllers));
        controllerSpin.setSelection(1);
        controllerSpin.setBackground(bg(CARD, 12, BORDER));
        body.addView(controllerSpin, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        spacer(body, 9);

        body.addView(rentalFormLabel("Gün sayı"));
        EditText days = input("1–365");
        days.setInputType(InputType.TYPE_CLASS_NUMBER);
        body.addView(days);
        spacer(body, 9);

        body.addView(rentalFormLabel("Kupon kodu"));
        EditText coupon = input("İstəyə görə");
        body.addView(coupon);
        spacer(body, 9);

        body.addView(rentalFormLabel("Ödəniş növü"));
        Spinner paymentSpin = new Spinner(this);
        String[] paymentLabels = {"Nağd", "Kart", "Nisyə"};
        paymentSpin.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, paymentLabels));
        paymentSpin.setBackground(bg(CARD, 12, BORDER));
        body.addView(paymentSpin, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        spacer(body, 9);

        body.addView(rentalFormLabel("Depozit"));
        EditText deposit = input("0.00");
        deposit.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        body.addView(deposit);
        spacer(body, 12);

        TextView quoteView = text("Qiymət: hesablanmayıb", 16, TEXT, true);
        quoteView.setPadding(dp(12), dp(10), dp(12), dp(10));
        quoteView.setBackground(bg(Color.rgb(247, 250, 253), 12, BORDER));
        body.addView(quoteView);
        spacer(body, 10);

        consoleSpin.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                boolean consoleless = position == consoleLabels.size() - 1;
                pultSpin.setEnabled(consoleless);
                pultSpin.setAlpha(consoleless ? 1.0f : 0.45f);
                controllerSpin.setSelection(consoleless ? 0 : 1);
            }
            @Override public void onNothingSelected(android.widget.AdapterView<?> parent) {}
        });

        java.util.concurrent.Callable<JSONObject> payloadBuilder = () -> {
            if (selectedCustomer[0] == null) throw new Exception("Axtarış nəticəsindən müştəri seçin.");
            int consoleIndex = consoleSpin.getSelectedItemPosition();
            if (consoleIndex <= 0) throw new Exception("Konsol seçin.");
            boolean consoleless = consoleIndex == consoleLabels.size() - 1;
            JSONObject selectedConsole;
            if (consoleless) {
                int pultIndex = pultSpin.getSelectedItemPosition();
                if (pultIndex <= 0 || pultIndex - 1 >= consoleRows.size()) throw new Exception("KONSOLSUZ üçün pult tipini seçin.");
                selectedConsole = consoleRows.get(pultIndex - 1);
            } else {
                if (consoleIndex - 1 >= consoleRows.size()) throw new Exception("Konsol seçimi düzgün deyil.");
                selectedConsole = consoleRows.get(consoleIndex - 1);
            }
            int rentalDays;
            try { rentalDays = Integer.parseInt(days.getText().toString().trim()); }
            catch (Exception e) { throw new Exception("Gün sayı yazın."); }
            if (rentalDays < 1 || rentalDays > 365) throw new Exception("Gün sayı 1–365 aralığında olmalıdır.");
            String[] paymentValues = {"cash", "card", "credit"};
            JSONObject payload = new JSONObject();
            payload.put("customer_uuid", selectedCustomer[0].optString("customer_uuid", ""));
            payload.put("console_uuid", selectedConsole.optString("console_uuid", ""));
            payload.put("consoleless", consoleless);
            payload.put("controller_count", controllerSpin.getSelectedItemPosition() + 1);
            payload.put("days", rentalDays);
            payload.put("coupon_code", coupon.getText().toString().trim().toUpperCase(Locale.ROOT));
            payload.put("payment_type", paymentValues[Math.max(0, Math.min(paymentValues.length - 1, paymentSpin.getSelectedItemPosition()))]);
            payload.put("deposit", deposit.getText().toString().trim().isEmpty() ? "0" : deposit.getText().toString().trim());
            return payload;
        };

        Button quoteButton = button("Qiyməti hesabla", Color.rgb(238, 246, 255), BLUE);
        body.addView(quoteButton);
        spacer(body, 8);
        quoteButton.setOnClickListener(v -> {
            try {
                JSONObject payload = payloadBuilder.call();
                postJson("/api/mobile/rental/quote", payload, quote -> {
                    if (!quote.optBoolean("ok", false)) {
                        toast(quote.optString("message", "Qiymət hesablana bilmədi."));
                        return;
                    }
                    quoteView.setText(rentalQuoteText(quote));
                });
            } catch (Exception ex) {
                toast(ex.getMessage() == null ? "Məlumatları yoxlayın." : ex.getMessage());
            }
        });

        Button createButton = button("İcarəni yarat", GREEN, Color.WHITE);
        body.addView(createButton);
        createButton.setOnClickListener(v -> {
            try {
                JSONObject payload = payloadBuilder.call();
                postJson("/api/mobile/rental/quote", payload, quote -> {
                    if (!quote.optBoolean("ok", false)) {
                        toast(quote.optString("message", "Qiymət hesablana bilmədi."));
                        return;
                    }
                    quoteView.setText(rentalQuoteText(quote));
                    String customerName = selectedCustomer[0] != null ? selectedCustomer[0].optString("full_name", "Müştəri") : "Müştəri";
                    String confirm = customerName + "\n" + quote.optString("console_name", "") + "\n" + quote.optInt("days", 0) + " gün • " + quote.optInt("controller_count", 1) + " pult\n\nYekun: " + money(quote.optDouble("total_amount", 0));
                    new AlertDialog.Builder(this)
                            .setTitle("Yeni icarəni təsdiqlə")
                            .setMessage(confirm)
                            .setNegativeButton("Ləğv", null)
                            .setPositiveButton("Yarat", (d, w) -> {
                                final AlertDialog createRentalProgress = showRentalCenteredLoading("İcarə yaradılır, gözləyin...");
                                postJson("/api/mobile/rental/create", payload, created -> {
                                    if (createRentalProgress.isShowing()) createRentalProgress.dismiss();
                                    if (!created.optBoolean("ok", false)) {
                                        toast(created.optString("message", "İcarə yaradılmadı."));
                                        return;
                                    }
                                    toast(created.optString("message", "İcarə yaradıldı."));
                                    showRental("active");
                                }, ex -> {
                                    if (createRentalProgress.isShowing()) createRentalProgress.dismiss();
                                    handleApiError(ex);
                                });
                            })
                            .show();
                });
            } catch (Exception ex) {
                toast(ex.getMessage() == null ? "Məlumatları yoxlayın." : ex.getMessage());
            }
        });
    }

    private TextView rentalFormLabel(String label) {
        TextView t = text(label, 12, MUTED, true);
        t.setPadding(dp(4), 0, dp(4), dp(4));
        return t;
    }

    private String rentalQuoteText(JSONObject quote) {
        StringBuilder s = new StringBuilder();
        s.append("Qiymət: ").append(money(quote.optDouble("total_amount", 0)));
        s.append("\n").append("Hesablanan gün: ").append(quote.optInt("billable_days", quote.optInt("days", 0)));
        JSONArray applied = quote.optJSONArray("applied");
        if (applied != null) {
            for (int i = 0; i < applied.length(); i++) {
                String line = applied.optString(i, "").trim();
                if (!line.isEmpty()) s.append("\n• ").append(line);
            }
        }
        String couponMessage = quote.optString("coupon_message", "").trim();
        if (!couponMessage.isEmpty()) s.append("\n").append(couponMessage);
        return s.toString();
    }

    private void showRentalActiveDetails(JSONObject row) {
        StringBuilder msg = new StringBuilder();
        msg.append("Telefon: ").append(row.optString("customer_phone", "-")).append("\n");
        msg.append("Konsol: ").append(row.optString("console_name", "-")).append("\n");
        msg.append("Pult: ").append(Math.max(1, row.optInt("controller_count", 1))).append("\n");
        msg.append("Gün: ").append(Math.max(1, row.optInt("days", 1))).append("\n");
        msg.append("Başlama: ").append(rentalDateTime(row.optString("start_at", ""))).append("\n");
        msg.append("Təhvil: ").append(rentalDateTime(row.optString("due_at", ""))).append("\n");
        msg.append("Qalan vaxt: ").append(rentalRemaining(row.optString("due_at", ""))).append("\n");
        msg.append("Ödəniş: ").append(rentalPaymentLabel(row.optString("payment_type", ""))).append("\n");
        msg.append("İcarə: ").append(money(row.optDouble("rental_price", 0))).append("\n");
        msg.append("Ödənib: ").append(money(row.optDouble("paid_amount", 0))).append("\n");
        msg.append("Qalıq borc: ").append(money(row.optDouble("outstanding_amount", 0))).append("\n");
        msg.append("Depozit: ").append(money(row.optDouble("deposit_amount", 0)));
        AlertDialog.Builder dialog = new AlertDialog.Builder(this)
                .setTitle(row.optString("customer_name", "Aktiv icarə"))
                .setMessage(msg.toString())
                .setPositiveButton("Bağla", null);
        if (isRentalReturnCandidate(row)) {
            dialog.setNeutralButton("Təhvil al", (d, w) -> confirmRentalReturn(row));
        }
        dialog.show();
    }

    // v178: PC İcarə V2 ilə eyni, server-authoritative rental_return action.
    // Təsdiqsiz göndərilmir, UUID boşdursa əməliyyat mümkün deyil.
    private boolean isRentalReturnCandidate(JSONObject row) {
        if (row == null || row.optString("rental_uuid", "").trim().isEmpty()) return false;
        String status = row.optString("status", "active").trim().toLowerCase(Locale.ROOT);
        return "active".equals(status) || "overdue".equals(status);
    }

    private final Map<String, String> rentalReturnPendingOperationIds = new HashMap<>();
    private final Set<String> rentalReturnsInFlight = new HashSet<>();
    private final Map<String, String> rentalReturnPendingReceiverNames = new HashMap<>();

    private void confirmRentalReturn(JSONObject row) {
        if (!requireMobileFeature("rental")) return;
        if (!isRentalReturnCandidate(row)) {
            toast("Bu icarə artıq aktiv deyil. Siyahını yeniləyin.");
            return;
        }
        String rentalUuid = row.optString("rental_uuid", "").trim();
        if (rentalReturnsInFlight.contains(rentalUuid)) return;
        String customer = row.optString("customer_name", "Müştəri").trim();
        if (customer.isEmpty()) customer = "Müştəri";
        double outstanding = Math.max(0, row.optDouble("outstanding_amount", 0));
        String message = outstanding > 0.001
                ? customer + " üçün " + money(outstanding) + " qalıq borc var.\n\n"
                  + "İcarə təhvil alınsa da borc Borc Dəftərində qalacaq. Davam edilsin?"
                : customer + " üçün aktiv icarə təhvil alınıb Tarixçəyə keçirilsin?";
        new AlertDialog.Builder(this)
                .setTitle("İcarə Paneli • Təhvil al")
                .setMessage(message)
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Təhvil al", (d, w) -> askRentalReceiverName(row))
                .show();
    }

    // v187: a clear, responsive receiver dialog with live Azerbaijani uppercase.
    private void askRentalReceiverName(JSONObject row) {
        if (!isRentalReturnCandidate(row)) return;
        String rentalUuid = row.optString("rental_uuid", "").trim();
        if (rentalReturnsInFlight.contains(rentalUuid)) return;
        final Locale azLocale = new Locale("az", "AZ");

        LinearLayout content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(22), dp(20), dp(22), dp(10));

        TextView header = new TextView(this);
        header.setText("TƏHVİL ALANIN ADI");
        header.setTextSize(20);
        header.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        header.setTextColor(TEXT);
        header.setSingleLine(false);
        header.setMaxLines(3);
        content.addView(header, new LinearLayout.LayoutParams(-1, -2));

        TextView subtitle = new TextView(this);
        subtitle.setText("İcarəni qəbul edən şəxsin adı tarixçədə saxlanılacaq.");
        subtitle.setTextSize(13);
        subtitle.setTextColor(Color.rgb(98, 112, 131));
        subtitle.setPadding(0, dp(8), 0, dp(18));
        content.addView(subtitle, new LinearLayout.LayoutParams(-1, -2));

        TextView fieldLabel = new TextView(this);
        fieldLabel.setText("Ad və soyad *");
        fieldLabel.setTextSize(14);
        fieldLabel.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        fieldLabel.setTextColor(TEXT);
        fieldLabel.setPadding(0, 0, 0, dp(9));
        content.addView(fieldLabel, new LinearLayout.LayoutParams(-1, -2));

        EditText nameEdit = input("Məsələn: ƏLİ MİRZƏYEV");
        nameEdit.setSingleLine(true);
        nameEdit.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        nameEdit.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
        content.addView(nameEdit, new LinearLayout.LayoutParams(-1, dp(54)));

        final boolean[] changingCase = {false};
        nameEdit.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) { }
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { }
            @Override public void afterTextChanged(Editable value) {
                if (changingCase[0]) return;
                String typed = value.toString();
                String uppercase = typed.toUpperCase(azLocale);
                if (typed.equals(uppercase)) return;
                int pos = Math.max(0, nameEdit.getSelectionStart());
                int uppercasePos = typed.substring(0, Math.min(pos, typed.length())).toUpperCase(azLocale).length();
                changingCase[0] = true;
                try {
                    nameEdit.setText(uppercase);
                    nameEdit.setSelection(Math.min(uppercasePos, nameEdit.length()));
                } finally {
                    changingCase[0] = false;
                }
            }
        });
        String pending = rentalReturnPendingReceiverNames.get(rentalUuid);
        if (pending != null) nameEdit.setText(pending.toUpperCase(azLocale));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setView(content)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Təhvil al", null)
                .create();
        dialog.setOnShowListener(ignored -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = nameEdit.getText().toString().toUpperCase(azLocale).trim().replaceAll("\\s+", " ");
            if (name.isEmpty()) {
                nameEdit.setError("Təhvil alanın adı boş ola bilməz.");
                return;
            }
            if (pending != null && !pending.toUpperCase(azLocale).equals(name)) {
                nameEdit.setError("Öncəki sorğu qeyri-müəyyəndir. Yenidən eyni adı istifadə edin.");
                return;
            }
            dialog.dismiss();
            returnActiveRental(row, name);
        }));
        dialog.show();
    }

    private void returnActiveRental(JSONObject row, String receivedByName) {
        if (!isRentalReturnCandidate(row) || receivedByName == null || receivedByName.trim().isEmpty()) return;
        String rentalUuid = row.optString("rental_uuid", "").trim();
        if (!rentalReturnsInFlight.add(rentalUuid)) return;
        rentalReturnPendingReceiverNames.put(rentalUuid, receivedByName);
        String operationId = rentalReturnPendingOperationIds.get(rentalUuid);
        if (operationId == null || operationId.isEmpty()) {
            operationId = "mobile-rental-return-" + java.util.UUID.randomUUID();
            rentalReturnPendingOperationIds.put(rentalUuid, operationId);
        }
        JSONObject payload = new JSONObject();
        try {
            payload.put("action", "rental_return");
            payload.put("received_by_name", receivedByName);
            payload.put("operation_id", operationId);
            payload.put("rental_uuid", rentalUuid);
        } catch (Exception ex) {
            rentalReturnsInFlight.remove(rentalUuid);
            toast("İcarə məlumatları hazırlanmadı.");
            return;
        }
        AlertDialog progress = showRentalCenteredLoading("İcarə təhvil alınır...");
        postJson("/api/mobile/rental/return", payload, result -> {
            if (progress.isShowing()) progress.dismiss();
            rentalReturnsInFlight.remove(rentalUuid);
            if (!result.optBoolean("ok", false)) {
                // Cavabda ok yoxdur və ya false-dursa uğur kimi qəbul edilmir.
                toast(result.optString("message", "İcarə təhvil alınmadı."));
                showRental("active");
                return;
            }
            rentalReturnPendingOperationIds.remove(rentalUuid);
            rentalReturnPendingReceiverNames.remove(rentalUuid);
            toast(result.optString("message", "İcarə təhvil alındı və Tarixçəyə keçirildi."));
            showRental("active");
        }, ex -> {
            if (progress.isShowing()) progress.dismiss();
            rentalReturnsInFlight.remove(rentalUuid);
            // Şəbəkə xətası statusun qeyri-müəyyən olması deməkdir: eyni operation_id saxlanılır.
            // Server yenidən eyni id ilə çağırıldıqda əlavə təhvil yaratmır.
            String error = ex == null || ex.getMessage() == null ? "Bağlantı xətası" : ex.getMessage();
            toast("Təhvil nəticəsi yoxlanmadı: " + error);
            showRental("active");
        });
    }

    private void showRentalCustomerDetails(JSONObject row) {
        String customerUuid = row.optString("customer_uuid", "").trim();
        if (customerUuid.isEmpty()) {
            toast("Müştəri UUID məlumatı yoxdur.");
            return;
        }

        // v40: müştəri kartına toxunan kimi ortada yüklənmə popupı görünür.
        // Detal pəncərəsi yalnız məlumat tam gəldikdən sonra açılır və avtomatik refresh edilmir.
        final AlertDialog customerLoadingDialog = showRentalCenteredLoading("Müştəri məlumatları yüklənir...");
        loadRentalJsonOnce("/api/mobile/rental/customer_detail?customer_uuid=" + urlEncode(customerUuid),
                result -> {
                    if (customerLoadingDialog.isShowing()) customerLoadingDialog.dismiss();
                    showRentalCustomerDetailDialog(result);
                },
                message -> {
                    if (customerLoadingDialog.isShowing()) customerLoadingDialog.dismiss();
                    toast("Müştəri məlumatı açıla bilmədi: " + message);
                });
    }

    private void showRentalCustomerDetailDialog(JSONObject result) {
        JSONObject customer = result.optJSONObject("customer");
        if (customer == null) customer = new JSONObject();
        JSONObject registration = result.optJSONObject("registration");
        if (registration == null) registration = new JSONObject();

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(14), dp(8), dp(14), dp(14));
        scroll.addView(box);

        String fullName = customer.optString("full_name", "Müştəri").trim();
        String detailWarning = result.optString("warning", "").trim();
        if (!detailWarning.isEmpty()) {
            TextView warning = text("⚠ " + detailWarning, 12, Color.rgb(155, 92, 20), true);
            warning.setPadding(dp(10), dp(8), dp(10), dp(8));
            warning.setBackground(bg(Color.rgb(255, 248, 224), 10, Color.rgb(235, 202, 120)));
            box.addView(warning);
            spacer(box, 8);
        }
        addRentalCustomerDetailField(box, "Ad Soyad", fullName);
        addRentalCustomerDetailField(box, "Telefon", customer.optString("phone", ""));
        addRentalCustomerDetailField(box, "Qohum telefonu", customer.optString("relative_phone", registration.optString("relative_phone", "")));
        addRentalCustomerDetailField(box, "E-mail", customer.optString("email", registration.optString("email", "")));
        addRentalCustomerDetailField(box, "Status", rentalCustomerStatus(customer));
        addRentalCustomerDetailField(box, "Təsdiqli müştəri", customer.optInt("is_verified", 0) == 1 ? "Bəli" : "Xeyr");
        addRentalCustomerDetailField(box, "Tamamlanan icarə", String.valueOf(customer.optInt("completed_rentals", 0)));
        addRentalCustomerDetailField(box, "V2 tamamlanan", String.valueOf(customer.optInt("v2_completed_rentals", 0)));
        addRentalCustomerDetailField(box, "Köhnə sistem tamamlanan", String.valueOf(customer.optInt("legacy_completed_rentals", 0)));
        addRentalCustomerDetailField(box, "Mənbə", rentalCustomerSourceLabel(customer.optString("source", "")));
        addRentalCustomerDetailField(box, "Filial", customer.optString("branch_id", result.optString("branch_id", "")));
        addRentalCustomerDetailField(box, "Qeydiyyat tarixi", rentalDateTime(customer.optString("created_at", registration.optString("created_at", ""))));
        addRentalCustomerDetailField(box, "Son dəyişiklik", rentalDateTime(customer.optString("updated_at", "")));
        addRentalCustomerDetailField(box, "FIN", customer.optString("fin_code", ""));
        addRentalCustomerDetailField(box, "Şəxsiyyət qeydi", customer.optString("identity_note", ""));
        addRentalCustomerDetailField(box, "Qeyd", customer.optString("note", ""));
        addRentalCustomerDetailField(box, "Müştəri UUID", customer.optString("customer_uuid", ""));
        addRentalCustomerDetailField(box, "Qeydiyyat UUID", registration.optString("registration_uuid", ""));
        addRentalCustomerDetailField(box, "Sayt qeydiyyat statusu", registration.optString("status", ""));
        addRentalCustomerDetailField(box, "Sayt qeydiyyat tarixi", rentalDateTime(registration.optString("created_at", "")));
        addRentalCustomerDetailField(box, "Sayt qeydiyyat yenilənməsi", rentalDateTime(registration.optString("updated_at", "")));

        spacer(box, 8);
        addRentalCustomerImageCard(box, "Şəxsiyyət vəsiqəsi", registration.optString("id_card_blob", ""), registration.optString("id_card_filename", ""));
        addRentalCustomerImageCard(box, "Selfi", registration.optString("selfie_blob", ""), registration.optString("selfie_filename", ""));

        final boolean pendingApproval = isRentalCustomerPending(customer);
        AlertDialog.Builder detailBuilder = new AlertDialog.Builder(this)
                .setTitle(fullName.isEmpty() ? "Müştəri" : fullName)
                .setView(scroll);
        if (pendingApproval) {
            detailBuilder.setPositiveButton("Təsdiqlə", null);
            detailBuilder.setNegativeButton("Bağla", null);
        } else {
            detailBuilder.setPositiveButton("Bağla", null);
        }
        AlertDialog dialog = detailBuilder.create();
        final JSONObject approvalCustomer = customer;
        dialog.setOnShowListener(d -> {
            Window w = dialog.getWindow();
            if (w != null) w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, (int) (getResources().getDisplayMetrics().heightPixels * 0.90f));
            if (pendingApproval) {
                Button approveButton = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
                if (approveButton != null) {
                    approveButton.setTextColor(GREEN);
                    approveButton.setOnClickListener(v -> {
                        dialog.dismiss();
                        confirmRentalCustomerApproval(approvalCustomer);
                    });
                }
            }
        });
        dialog.show();
    }

    private void addRentalCustomerDetailField(LinearLayout box, String label, String value) {
        String clean = value == null ? "" : value.trim();
        if (clean.isEmpty()) clean = "-";
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.VERTICAL);
        row.setPadding(dp(12), dp(8), dp(12), dp(8));
        row.setBackground(bg(Color.WHITE, 12, BORDER));
        TextView key = text(label, 11, MUTED, true);
        TextView val = text(clean, 14, TEXT, false);
        val.setTextIsSelectable(true);
        val.setPadding(0, dp(3), 0, 0);
        row.addView(key);
        row.addView(val);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, dp(7));
        box.addView(row, lp);
    }

    private String rentalCustomerSourceLabel(String source) {
        String s = source == null ? "" : source.trim().toLowerCase(Locale.ROOT);
        if ("website".equals(s)) return "Sayt qeydiyyatı";
        if ("legacy_icare".equals(s)) return "Keçmiş sistem";
        if ("desktop".equals(s)) return "PC proqramı";
        return s.isEmpty() ? "-" : source;
    }

    private Bitmap decodeRentalCustomerImage(String blob) {
        try {
            String clean = blob == null ? "" : blob.trim();
            int comma = clean.indexOf(',');
            if (clean.startsWith("data:") && comma >= 0) clean = clean.substring(comma + 1);
            if (clean.isEmpty()) return null;
            byte[] data = Base64.decode(clean, Base64.DEFAULT);
            BitmapFactory.Options bounds = new BitmapFactory.Options();
            bounds.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(data, 0, data.length, bounds);
            int sample = 1;
            int maxSide = Math.max(bounds.outWidth, bounds.outHeight);
            while (maxSide / sample > 1800) sample *= 2;
            BitmapFactory.Options opts = new BitmapFactory.Options();
            opts.inSampleSize = Math.max(1, sample);
            return BitmapFactory.decodeByteArray(data, 0, data.length, opts);
        } catch (Exception ignored) {
            return null;
        }
    }

    private void addRentalCustomerImageCard(LinearLayout box, String title, String blob, String filename) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(12), dp(10), dp(12), dp(12));
        card.setBackground(bg(Color.WHITE, 14, BORDER));
        card.addView(text(title, 14, TEXT, true));
        Bitmap bitmap = decodeRentalCustomerImage(blob);
        if (bitmap == null) {
            TextView noImage = text("Şəkil yoxdur", 13, MUTED, true);
            noImage.setGravity(Gravity.CENTER);
            card.addView(noImage, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(120)));
        } else {
            ImageView image = new ImageView(this);
            image.setImageBitmap(bitmap);
            image.setAdjustViewBounds(true);
            image.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            image.setBackground(bg(Color.rgb(248, 250, 252), 10, BORDER));
            image.setPadding(dp(5), dp(5), dp(5), dp(5));
            card.addView(image, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(240)));
            image.setOnClickListener(v -> showRentalCustomerImagePreview(title, bitmap));
        }
        String file = filename == null ? "" : filename.trim();
        if (!file.isEmpty()) {
            TextView fn = text(file, 11, MUTED, false);
            fn.setGravity(Gravity.CENTER);
            fn.setPadding(0, dp(5), 0, 0);
            card.addView(fn);
        }
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, dp(10));
        box.addView(card, lp);
    }

    private void showRentalCustomerImagePreview(String title, Bitmap bitmap) {
        ImageView image = new ImageView(this);
        image.setImageBitmap(bitmap);
        image.setAdjustViewBounds(true);
        image.setScaleType(ImageView.ScaleType.FIT_CENTER);
        image.setPadding(dp(8), dp(8), dp(8), dp(8));
        new AlertDialog.Builder(this).setTitle(title).setView(image).setPositiveButton("Bağla", null).show();
    }

    private String rentalHistoryBranch(JSONObject row) {
        String name = row.optString("branch_name", "").trim();
        if (name.isEmpty()) name = row.optString("branch_id", "").trim();
        return name.isEmpty() ? "—" : name;
    }

    private void showRentalHistoryDetails(JSONObject row) {
        StringBuilder msg = new StringBuilder();
        msg.append("Status: ").append(rentalStatusLabel(row.optString("status", ""))).append("\n");
        String console = row.optString("console_name", "").trim();
        if (!console.isEmpty()) msg.append("Konsol: ").append(console).append("\n");
        msg.append("Başlama: ").append(rentalDateTime(row.optString("start_at", ""))).append("\n");
        msg.append("Təhvil vaxtı: ").append(rentalDateTime(row.optString("due_at", ""))).append("\n");
        msg.append("Qaytarılma: ").append(rentalDateTime(row.optString("returned_at", ""))).append("\n");
        msg.append("Filial: ").append(rentalHistoryBranch(row)).append("\n");
        msg.append("İcarə: ").append(money(row.optDouble("rental_price", 0))).append("\n");
        msg.append("Ödənib: ").append(money(row.optDouble("paid_amount", 0))).append("\n");
        msg.append("Qalıq: ").append(money(row.optDouble("outstanding_amount", 0)));
        new AlertDialog.Builder(this).setTitle(row.optString("customer_name", "İcarə tarixçəsi")).setMessage(msg.toString()).setPositiveButton("Bağla", null).show();
    }

    private String rentalCustomerStatus(JSONObject row) {
        if (row.optInt("is_active", 0) != 1) return "Deaktiv";
        String approval = row.optString("approval_status", "approved").trim().toLowerCase(Locale.ROOT);
        if ("pending".equals(approval)) return "Gözləyir";
        if ("approved".equals(approval)) return "Təsdiqləndi";
        return approval.isEmpty() ? "Təsdiqləndi" : approval;
    }

    private String rentalStatusLabel(String status) {
        String s = status == null ? "" : status.trim().toLowerCase(Locale.ROOT);
        if ("active".equals(s)) return "Aktiv";
        if ("overdue".equals(s)) return "Gecikib";
        if ("returned".equals(s)) return "Qaytarılıb";
        if ("cancelled".equals(s) || "canceled".equals(s)) return "Ləğv edilib";
        if ("archived".equals(s)) return "Arxiv";
        return status == null || status.trim().isEmpty() ? "-" : status;
    }

    private String rentalPaymentLabel(String payment) {
        String p = payment == null ? "" : payment.trim().toLowerCase(Locale.ROOT);
        if ("cash".equals(p) || "nağd".equals(p) || "nagd".equals(p)) return "Nağd";
        if ("card".equals(p) || "kart".equals(p)) return "Kart";
        if ("credit".equals(p) || "nisyə".equals(p) || "nisye".equals(p)) return "Nisyə";
        return payment == null || payment.trim().isEmpty() ? "-" : payment;
    }

    private java.time.LocalDateTime rentalParseDateTime(String raw) {
        if (raw == null || raw.trim().isEmpty()) return null;
        String value = raw.trim().replace(' ', 'T');
        try { return java.time.OffsetDateTime.parse(value).atZoneSameInstant(java.time.ZoneId.systemDefault()).toLocalDateTime(); }
        catch (Exception ignored) {}
        try { return java.time.LocalDateTime.parse(value); }
        catch (Exception ignored) {}
        try { return java.time.LocalDate.parse(value).atStartOfDay(); }
        catch (Exception ignored) {}
        return null;
    }

    private String rentalDateTime(String raw) {
        java.time.LocalDateTime dt = rentalParseDateTime(raw);
        if (dt == null) return raw == null ? "" : raw.trim();
        return dt.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    private String rentalRemaining(String raw) {
        java.time.LocalDateTime due = rentalParseDateTime(raw);
        if (due == null) return "-";
        long seconds = java.time.Duration.between(java.time.LocalDateTime.now(), due).getSeconds();
        boolean overdue = seconds < 0;
        long value = Math.abs(seconds);
        long days = value / 86400;
        long hours = (value % 86400) / 3600;
        long minutes = (value % 3600) / 60;
        String text;
        if (days > 0) text = days + " gün " + hours + " saat";
        else if (hours > 0) text = hours + " saat " + minutes + " dəq";
        else text = Math.max(0, minutes) + " dəq";
        return overdue ? "Gecikib: " + text : "Qalıb: " + text;
    }

    private void installRentalGestures(View target, String section) {
        final int swipeThreshold = dp(64);
        GestureDetector detector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override public boolean onDown(MotionEvent e) { return true; }
            @Override public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                if (e1 == null || e2 == null) return false;
                float dx = e2.getX() - e1.getX();
                float dy = e2.getY() - e1.getY();
                if (Math.abs(dx) < swipeThreshold || Math.abs(dx) <= Math.abs(dy) * 1.60f) return false;
                int index = 0;
                for (int i = 0; i < RENTAL_TABS.length; i++) if (RENTAL_TABS[i].equals(section)) { index = i; break; }
                if (dx > 0) {
                    if (index > 0) showRental(RENTAL_TABS[index - 1]);
                    else showDashboard();
                } else if (index < RENTAL_TABS.length - 1) {
                    showRental(RENTAL_TABS[index + 1]);
                }
                return true;
            }
        });
        target.setOnTouchListener((v, event) -> { detector.onTouchEvent(event); return false; });
    }

    private LinearLayout buildRentalFooter(String activeSection) {
        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(6), dp(8), dp(6), dp(8));
        footer.setBackground(bg(Color.WHITE, 22, BORDER));
        footer.setElevation(dp(12));
        String[] icons = {"🎮", "👥", "🕘"};
        String[] labels = {"Aktiv icarələr", "Müştərilər", "Tarixçə"};
        for (int i = 0; i < RENTAL_TABS.length; i++) {
            String section = RENTAL_TABS[i];
            LinearLayout tab = buildRentalFooterTab(icons[i], labels[i], section.equals(activeSection));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            if (i > 0) lp.setMargins(dp(6), 0, 0, 0);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(v -> showRental(section));
            footer.addView(tab);
        }
        return footer;
    }

    private LinearLayout buildRentalFooterTab(String iconText, String label, boolean active) {
        LinearLayout tab = new LinearLayout(this);
        tab.setOrientation(LinearLayout.VERTICAL);
        tab.setGravity(Gravity.CENTER);
        tab.setPadding(dp(6), dp(4), dp(6), dp(4));
        tab.setBackground(bg(active ? Color.rgb(238, 241, 245) : Color.WHITE, 18, active ? Color.rgb(210, 218, 226) : Color.TRANSPARENT));
        TextView icon = text(iconText, 18, active ? TEXT : MUTED, false);
        icon.setGravity(Gravity.CENTER);
        tab.addView(icon, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(24)));
        TextView title = text(label, 12, active ? TEXT : MUTED, true);
        title.setGravity(Gravity.CENTER);
        title.setMaxLines(2);
        tab.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(34)));
        return tab;
    }

    // v51: WordPress "Marakana Playstation Hesab Satışı" plugininin native mobil paneli.
    // Məlumatlar WordPress REST API-dən gəlir; mobil API açarı Android Keystore ilə şifrəli saxlanılır.
    private String normalizeWordPressBase(String raw) {
        String value = raw == null ? "" : raw.trim();
        if (value.isEmpty()) return "";
        if (!value.toLowerCase(Locale.ROOT).startsWith("http://") && !value.toLowerCase(Locale.ROOT).startsWith("https://")) {
            value = "https://" + value;
        }
        while (value.endsWith("/")) value = value.substring(0, value.length() - 1);
        String lower = value.toLowerCase(Locale.ROOT);
        int wpJson = lower.indexOf("/wp-json/");
        if (wpJson > 0) value = value.substring(0, wpJson);
        lower = value.toLowerCase(Locale.ROOT);
        if (lower.endsWith("/wp-admin")) value = value.substring(0, value.length() - 9);
        while (value.endsWith("/")) value = value.substring(0, value.length() - 1);
        return value;
    }

    private void saveAccountSalesApiKey(String apiKey) {
        try {
            String value = apiKey == null ? "" : apiKey.trim();
            if (value.isEmpty()) {
                clearAccountSalesApiKey();
                return;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(Cipher.ENCRYPT_MODE, getOrCreateLoginKey());
            byte[] encrypted = cipher.doFinal(value.getBytes(StandardCharsets.UTF_8));
            prefs.edit()
                    .putString(KEY_ACCOUNT_SALES_API_KEY_ENC, Base64.encodeToString(encrypted, Base64.NO_WRAP))
                    .putString(KEY_ACCOUNT_SALES_API_KEY_IV, Base64.encodeToString(cipher.getIV(), Base64.NO_WRAP))
                    .apply();
        } catch (Exception ex) {
            clearAccountSalesApiKey();
        }
    }

    private String loadAccountSalesApiKey() {
        String enc = prefs.getString(KEY_ACCOUNT_SALES_API_KEY_ENC, "");
        String iv = prefs.getString(KEY_ACCOUNT_SALES_API_KEY_IV, "");
        if (enc.isEmpty() || iv.isEmpty()) return "";
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            GCMParameterSpec spec = new GCMParameterSpec(128, Base64.decode(iv, Base64.NO_WRAP));
            cipher.init(Cipher.DECRYPT_MODE, getOrCreateLoginKey(), spec);
            byte[] raw = cipher.doFinal(Base64.decode(enc, Base64.NO_WRAP));
            return new String(raw, StandardCharsets.UTF_8);
        } catch (Exception ex) {
            clearAccountSalesApiKey();
            return "";
        }
    }

    private void clearAccountSalesApiKey() {
        prefs.edit().remove(KEY_ACCOUNT_SALES_API_KEY_ENC).remove(KEY_ACCOUNT_SALES_API_KEY_IV).apply();
    }

    private String getAccountSalesSite() {
        // v135: Online filial rejimində Hesab Satışı da seçilmiş filial konteksti ilə
        // birbaşa marakana.az WordPress REST API-sinə gedir. Local rejimdə köhnə
        // ayrıca sayt/API-key ayarı olduğu kimi qalır.
        if (isOnlineMode()) return REMOTE_GATEWAY_BASE;
        String site = normalizeWordPressBase(prefs.getString(KEY_ACCOUNT_SALES_SITE, ACCOUNT_SALES_DEFAULT_SITE));
        return site.isEmpty() ? ACCOUNT_SALES_DEFAULT_SITE : site;
    }

    private boolean hasAccountSalesConnection() {
        if (isOnlineMode()) {
            return !loadRemoteTokenSecurely().isEmpty() && prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) > 0;
        }
        return !getAccountSalesSite().isEmpty() && !loadAccountSalesApiKey().isEmpty();
    }

    private String normalizeAccountSalesSection(String section) {
        String value = section == null ? "accounts" : section.trim().toLowerCase(Locale.ROOT);
        for (String candidate : ACCOUNT_SALES_SECTIONS) if (candidate.equals(value)) return value;
        return "accounts";
    }

    // v123: Form/əməliyyat callback-lərində sourceSection itərsə belə istifadəçini
    // Hesablar səhifəsinə məcburi atma; son aktiv Hesab Satışı bölməsini saxla.
    private String accountSalesReturnSection(String sourceSection) {
        String source = sourceSection == null ? "" : sourceSection.trim().toLowerCase(Locale.ROOT);
        for (String candidate : ACCOUNT_SALES_SECTIONS) {
            if (candidate.equals(source) && !"settings".equals(candidate)) return candidate;
        }
        String active = normalizeAccountSalesSection(accountSalesActiveSection);
        return "settings".equals(active) ? "accounts" : active;
    }

    // v111: Müştəri detalından açılan hesab əməliyyatı bitəndə əsas Hesablar səhifəsinə deyil,
    // istifadəçinin olduğu həmin müştəri detalına qayıt.
    private void returnToAccountSalesSource(String sourceSection) {
        String source = sourceSection == null ? "" : sourceSection.trim().toLowerCase(Locale.ROOT);
        if ("customer".equals(source) && accountSalesCustomerDetailContext != null) {
            showAccountSalesCustomerDetail(accountSalesCustomerDetailContext);
            return;
        }
        showAccountSales(accountSalesReturnSection(sourceSection));
    }

    private void showAccountSalesConnection() {
        if (!requireMobileFeature("account_sales")) return;
        ScrollView sv = screenWithBody("Hesab Satışı • Bağlantı", false, null);
        LinearLayout body = scrollBody(sv);

        LinearLayout info = card();
        info.addView(text("WordPress bağlantısı", 18, TEXT, true));
        TextView help = text("WordPress-də Hesab Satışı → Ayarlar → Mobil APK bağlantısı bölməsindəki API açarını buraya yaz. Bu açar telefonda şifrəli saxlanılır.", 13, MUTED, false);
        help.setPadding(0, dp(6), 0, dp(4));
        info.addView(help);
        body.addView(info);

        TextView siteLabel = text("WordPress ünvanı", 13, MUTED, true);
        body.addView(siteLabel);
        EditText site = input("https://marakana.az");
        site.setText(getAccountSalesSite());
        site.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        body.addView(site);
        spacer(body, 10);

        TextView keyLabel = text("Mobil API açarı", 13, MUTED, true);
        body.addView(keyLabel);
        EditText key = input("Plugin ayarlarındakı API açarı");
        key.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        String existing = loadAccountSalesApiKey();
        if (!existing.isEmpty()) key.setText(existing);
        body.addView(key);
        spacer(body, 14);

        Button save = button("Bağlantını yoxla və yadda saxla", BLUE, Color.WHITE);
        body.addView(save);
        save.setOnClickListener(v -> {
            String candidateSite = normalizeWordPressBase(site.getText().toString());
            String candidateKey = key.getText().toString().trim();
            if (candidateSite.isEmpty() || candidateKey.isEmpty()) {
                toast("WordPress ünvanı və API açarı boş qala bilməz.");
                return;
            }
            setBusy(true);
            io.execute(() -> {
                try {
                    JSONObject result = accountSalesRequest(candidateSite, "/ping", "GET", null, candidateKey);
                    if (!result.optBoolean("ok", false)) throw new Exception("Plugin cavabı düzgün deyil.");
                    prefs.edit().putString(KEY_ACCOUNT_SALES_SITE, candidateSite).apply();
                    saveAccountSalesApiKey(candidateKey);
                    runOnUiThread(() -> {
                        setBusy(false);
                        toast("Hesab Satışı bağlantısı hazırdır.");
                        showAccountSales("accounts");
                    });
                } catch (Exception ex) {
                    runOnUiThread(() -> {
                        setBusy(false);
                        toast(accountSalesErrorMessage(ex));
                    });
                }
            });
        });

        if (hasAccountSalesConnection()) {
            spacer(body, 10);
            Button cancel = button("Geri qayıt", CARD, TEXT);
            body.addView(cancel);
            cancel.setOnClickListener(v -> showAccountSales("accounts"));
        }
    }

    // v194: Native Reservation V2. Existing master/branch REST scope; no public form bypass.
    private static final int REQUEST_RESERVATION_CONTACT = 7303;
    private static final String RESERVATION_API = "/wp-json/marakana-reservation-v2/v1/reservations";

    // v196: form-local selection; never change the dashboard session or remote preferences.
    private static final class ReservationBranch {
        final int id;
        final String name;
        ReservationBranch(int id, String name) {
            this.id = id;
            String clean = name == null ? "" : name.trim();
            this.name = clean.isEmpty() ? (id > 0 ? "Filial #" + id : "Local PC") : clean;
        }
        String storageId() { return "mfb:" + id; }
    }

    private ArrayList<ReservationBranch> reservationBranches(String token) throws Exception {
        // The same authenticated gateway used by the application's existing branch selector.
        JSONObject result = remoteGatewayCall("GET", REMOTE_GATEWAY_API + "/branches", null, token, 12000);
        JSONArray rows = result.optJSONArray("branches");
        if (rows == null) throw new Exception("Filial siyahısı alınmadı.");
        ArrayList<ReservationBranch> branches = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        for (int i = 0; i < rows.length(); i++) {
            JSONObject row = rows.optJSONObject(i);
            if (row == null) continue;
            int id = row.optInt("id", 0);
            if (id <= 0 || !seen.add(id)) continue;
            branches.add(new ReservationBranch(id, row.optString("name", row.optString("branch_name", ""))));
        }
        if (branches.isEmpty()) throw new Exception("Filial siyahısı boşdur.");
        return branches;
    }

    private static ReservationBranch findReservationBranch(List<ReservationBranch> choices, int id) {
        for (ReservationBranch choice : choices) if (choice.id == id) return choice;
        return null;
    }
    private static final String KEY_RESERVATION_CONTACT_APP = "reservation_contact_app";
    private AlertDialog reservationFormDialog, reservationContactPickerDialog;
    private String reservationPickerSession = "", reservationPickerMaster = "";
    private int reservationPickerOriginBranch = 0;
    private EditText reservationContactName, reservationContactPhone;

    private boolean canOpenReservations() {
        // Existing admin permission is the conservative gate until a dedicated PC grant exists.
        return allowedMobileFeature("admin_qr") && (isOnlineMode()
                ? prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) > 0 && !loadRemoteTokenSecurely().isEmpty()
                : serverBase != null && !serverBase.trim().isEmpty());
    }

    private boolean reservationScopeMatches(String session, String master, int branch) {
        return canOpenReservations() && session.equals(sessionToken) && (branch > 0
                ? isOnlineMode() && branch == prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) && master.equals(loadRemoteTokenSecurely())
                : !isOnlineMode() && master.equals(serverBase));
    }

    private JSONObject reservationRequest(String method, JSONObject payload, String master, int branch, String session) throws Exception {
        if (branch == 0) {
            String path = "GET".equals(method) ? "/api/mobile/reservation/list" : "/api/mobile/reservation/create";
            if (payload != null && "POST".equals(method)) {
                String operation = payload.optString("operation", "create");
                if ("edit".equals(operation)) path = "/api/mobile/reservation/update";
                else if ("arrive".equals(operation)) path = "/api/mobile/reservation/arrive";
            }
            JSONObject result = directHttpRequest(master, path, method, payload, session, 7000, 25000);
            if (payload != null && !"/api/mobile/reservation/create".equals(path)) {
                if (!payload.optString("expected_branch_id", "").equals(result.optString("branch_id", "")))
                    throw new Exception("PC seçilmiş filialı təsdiqləmədi.");
            }
            return result;
        }
        // Bind the request to the branch selected when the form opened, not mutable UI state.
        HttpURLConnection c = (HttpURLConnection) new URL(REMOTE_GATEWAY_BASE + RESERVATION_API
                + ("GET".equals(method) ? "?limit=1000&tombstone_limit=1" : "")).openConnection();
        try {
            c.setConnectTimeout(7000); c.setReadTimeout(20000); c.setInstanceFollowRedirects(false);
            c.setRequestMethod(method);
            c.setRequestProperty("Accept", "application/json");
            c.setRequestProperty("Cache-Control", "no-cache");
            c.setRequestProperty("Authorization", "Bearer " + master);
            c.setRequestProperty("X-Marakana-Branch-Token", master);
            c.setRequestProperty("X-Marakana-Master-Token", master);
            c.setRequestProperty("X-Marakana-Branch-Id", String.valueOf(branch));
            if (payload != null) {
                c.setDoOutput(true);
                c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                try (OutputStream os = c.getOutputStream()) { os.write(payload.toString().getBytes(StandardCharsets.UTF_8)); }
            }
            int code = c.getResponseCode();
            InputStream stream = code >= 200 && code < 300 ? c.getInputStream() : c.getErrorStream();
            StringBuilder raw = new StringBuilder();
            if (stream != null) try (BufferedReader br = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
                String line; while ((line = br.readLine()) != null) raw.append(line);
            }
            JSONObject result;
            try { result = new JSONObject(raw.toString()); }
            catch (Exception e) { throw new Exception("Rezervasiya serverindən düzgün cavab alınmadı (HTTP " + code + ")."); }
            if (code < 200 || code >= 300 || !result.optBoolean("ok", false))
                throw new Exception(result.optString("message", "Rezervasiya serveri xətası (HTTP " + code + ")."));
            String expected = "mfb:" + branch;
            JSONObject responseBranch = result.optJSONObject("branch");
            String actual = "GET".equals(method)
                    ? (responseBranch == null ? "" : responseBranch.optString("id", ""))
                    : result.optString("branch_id", "");
            if (!expected.equals(actual)) throw new Exception("Server seçilmiş filialı təsdiqləmədi.");
            return result;
        } finally { c.disconnect(); }
    }

    private void showReservations() {
        showReservationsFor(0, "");
    }

    // v198: choose the branch for this reservation screen only. The main
    // dashboard branch, user session and connection preferences stay untouched.
    private void showReservationBranchPicker(int displayBranch, int originBranch, String session,
                                             String master, View anchor) {
        if (!anchor.isAttachedToWindow() || !reservationScopeMatches(session, master, originBranch)) return;
        if (originBranch <= 0) {
            toast("Digər filialları görmək üçün Online rejimdən istifadə edin.");
            return;
        }
        final AlertDialog loading = new AlertDialog.Builder(this)
                .setTitle("Filial seçin")
                .setMessage("Filiallar yüklənir…")
                .setNegativeButton("Bağla", null)
                .create();
        loading.show();
        io.execute(() -> {
            try {
                if (!reservationScopeMatches(session, master, originBranch)) {
                    runOnUiThread(() -> { if (loading.isShowing()) loading.dismiss(); });
                    return;
                }
                // Live, authorized branch list. Offline PCs can also have
                // server-side reservations, so don't filter by PC online status.
                final ArrayList<ReservationBranch> choices = reservationBranches(master);
                runOnUiThread(() -> {
                    if (!loading.isShowing()) return;
                    loading.dismiss();
                    if (!anchor.isAttachedToWindow() || !reservationScopeMatches(session, master, originBranch)) return;
                    String[] labels = new String[choices.size()];
                    int checked = -1;
                    for (int i = 0; i < choices.size(); i++) {
                        ReservationBranch choice = choices.get(i);
                        labels[i] = choice.name;
                        if (choice.id == displayBranch) checked = i;
                    }
                    new AlertDialog.Builder(this)
                            .setTitle("Filial seçin")
                            .setSingleChoiceItems(labels, checked, (picker, which) -> {
                                picker.dismiss();
                                if (!anchor.isAttachedToWindow()
                                        || !reservationScopeMatches(session, master, originBranch)
                                        || which < 0 || which >= choices.size()) return;
                                ReservationBranch choice = choices.get(which);
                                showReservationsFor(choice.id, choice.name);
                            })
                            .setNegativeButton("Bağla", null).show();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (!loading.isShowing()) return;
                    loading.dismiss();
                    if (!anchor.isAttachedToWindow() || !reservationScopeMatches(session, master, originBranch)) return;
                    new AlertDialog.Builder(this).setTitle("Filial siyahısı")
                            .setMessage(e.getMessage() == null ? "Filial siyahısı yüklənmədi." : e.getMessage())
                            .setNegativeButton("Bağla", null)
                            .setPositiveButton("Yenilə", (dialog, which) ->
                                    showReservationBranchPicker(displayBranch, originBranch, session, master, anchor))
                            .show();
                });
            }
        });
    }

    private void showReservationsFor(int requestedBranch, String requestedName) {
        if (!canOpenReservations()) { toast("Rezervasiya üçün admin səlahiyyəti tələb olunur."); return; }
        final String session = sessionToken, master = isOnlineMode() ? loadRemoteTokenSecurely() : serverBase;
        final int branch = isOnlineMode() ? prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) : 0;
        final int displayBranch = branch > 0 && requestedBranch > 0 ? requestedBranch : branch;
        final String displayName = displayBranch > 0
                ? new ReservationBranch(displayBranch, displayBranch == branch
                    ? prefs.getString(KEY_REMOTE_BRANCH_NAME, "") : requestedName).name
                : "Local PC";
        final Runnable refresh = () -> {
            if (reservationScopeMatches(session, master, branch)) showReservationsFor(displayBranch, displayName);
            else showReservations();
        };
        ScrollView scroll = screenWithBody("Rezervasiya", true, this::showDashboard, refresh);
        LinearLayout body = scrollBody(scroll);
        TextView branchLabel = text("Filial: " + displayName, 15, MUTED, true);
        body.addView(branchLabel);
        spacer(body, 10);
        LinearLayout reservationActions = new LinearLayout(this);
        reservationActions.setOrientation(LinearLayout.HORIZONTAL);
        Button create = button("＋ Yeni rezervasiya", BLUE, Color.WHITE);
        Button changeBranch = button("Filial dəyiş ▾", CARD, BLUE);
        create.setTextSize(14);
        changeBranch.setTextSize(14);
        // Keep both buttons in one row, with a little more width for creation.
        create.setPadding(dp(7), 0, dp(7), 0);
        changeBranch.setPadding(dp(7), 0, dp(7), 0);
        LinearLayout.LayoutParams createLp = new LinearLayout.LayoutParams(0, dp(52), 1.25f);
        createLp.setMargins(0, 0, dp(8), 0);
        reservationActions.addView(create, createLp);
        reservationActions.addView(changeBranch, new LinearLayout.LayoutParams(0, dp(52), 1f));
        body.addView(reservationActions, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        changeBranch.setOnClickListener(v -> showReservationBranchPicker(displayBranch, branch, session, master, changeBranch));
        create.setEnabled(branch > 0);
        if (branch > 0) create.setOnClickListener(v -> {
            if (reservationScopeMatches(session, master, branch)) showReservationForm("", displayBranch, displayName);
        });
        spacer(body, 16);
        body.addView(text("Aktiv rezervasiyalar", 17, TEXT, true));
        spacer(body, 8);
        LinearLayout list = new LinearLayout(this); list.setOrientation(LinearLayout.VERTICAL); body.addView(list);
        list.addView(empty("Rezervasiyalar yüklənir…"));
        io.execute(() -> {
            try {
                if (!reservationScopeMatches(session, master, branch)) return;
                JSONObject result = reservationRequest("GET", null, master, displayBranch, session);
                runOnUiThread(() -> {
                    if (!list.isAttachedToWindow() || !reservationScopeMatches(session, master, branch)) return;
                    list.removeAllViews();
                    if (branch == 0) {
                        String localBranch = result.optString("branch_id", "");
                        String localName = result.optString("branch_name", "");
                        branchLabel.setText("Filial: " + localName);
                        create.setEnabled(!localBranch.isEmpty());
                        create.setOnClickListener(v -> {
                            if (reservationScopeMatches(session, master, branch)) showReservationForm(localBranch, 0, localName);
                        });
                    } else {
                        JSONObject serverBranch = result.optJSONObject("branch");
                        if (serverBranch != null) branchLabel.setText("Filial: " + serverBranch.optString("name", displayName));
                    }
                    JSONArray items = result.optJSONArray("reservations");
                    if (items == null) { list.addView(empty("Server rezervasiya siyahısını qaytarmadı.")); return; }
                    String expectedRowBranch = displayBranch > 0 ? "mfb:" + displayBranch : result.optString("branch_id", "");
                    ArrayList<JSONObject> active = activeReservationsForBranch(items, expectedRowBranch);
                    active.sort((a,b) -> a.optString("reserved_for").compareTo(b.optString("reserved_for")));
                    if (active.isEmpty()) list.addView(empty("Aktiv rezervasiya yoxdur."));
                    for (JSONObject item : active) {
                        LinearLayout c = card();
                        c.addView(text(item.optString("customer_name"), 17, TEXT, true));
                        c.addView(text(item.optString("phone"), 14, MUTED, false));
                        String when = item.optString("reserved_for");
                        try { when = java.time.LocalDateTime.parse(when.replace(' ', 'T')).format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy • HH:mm")); } catch (Exception ignored) {}
                        c.addView(text(when + "  •  " + item.optInt("party_size", 1) + " nəfər", 14, TEXT, true));
                        String note = item.optString("note", "");
                        if (!note.isEmpty()) c.addView(text("Qeyd: " + note, 13, MUTED, false));
                        c.addView(text("Gözləyir", 13, GREEN, true));
                        String rowBranch = item.optString("branch_id", "");
                        String rowId = item.optString("reservation_uuid", "");
                        boolean correctBranch = displayBranch > 0 ? ("mfb:" + displayBranch).equals(rowBranch)
                                : rowBranch.equals(result.optString("branch_id", ""));
                        if (!rowId.isEmpty() && !rowBranch.isEmpty() && correctBranch) {
                            spacer(c, 8);
                            LinearLayout actions = new LinearLayout(this);
                            actions.setOrientation(LinearLayout.HORIZONTAL);
                            Button edit = button("Düzənlə", CARD, BLUE);
                            Button arrived = button("Gəldi", GREEN, Color.WHITE);
                            LinearLayout.LayoutParams editLp = new LinearLayout.LayoutParams(0, dp(44), 1f);
                            editLp.setMargins(0, 0, dp(8), 0);
                            actions.addView(edit, editLp);
                            actions.addView(arrived, new LinearLayout.LayoutParams(0, dp(44), 1f));
                            c.addView(actions);
                            String rowName = item.optString("branch_name", displayName);
                            edit.setOnClickListener(v -> {
                                if (!reservationScopeMatches(session, master, branch)) return;
                                showReservationForm(rowBranch, displayBranch, rowName, item);
                            });
                            arrived.setOnClickListener(v -> {
                                if (!reservationScopeMatches(session, master, branch)) return;
                                confirmReservationArrival(item, displayBranch, rowName, branch, session, master, edit, arrived);
                            });
                        }
                        list.addView(c);
                    }
                    if (items.length() >= 1000) list.addView(empty("Serverin ilk 1000 qeydi göstərilir."));
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    if (!list.isAttachedToWindow() || !reservationScopeMatches(session, master, branch)) return;
                    list.removeAllViews(); list.addView(empty(e.getMessage() == null ? "Siyahı yüklənmədi." : e.getMessage()));
                    Button retry = button("Yenilə", BLUE, Color.WHITE); list.addView(retry); retry.setOnClickListener(v -> refresh.run());
                });
            }
        });
    }

    private static ArrayList<JSONObject> activeReservationsForBranch(JSONArray items, String expectedBranchId) {
        ArrayList<JSONObject> active = new ArrayList<>();
        if (items == null || expectedBranchId == null || expectedBranchId.isEmpty()) return active;
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            if (item != null && "waiting".equalsIgnoreCase(item.optString("status"))
                    && expectedBranchId.equals(item.optString("branch_id", ""))) active.add(item);
        }
        return active;
    }

    private void showReservationForm(String localBranch, int defaultBranch, String branchName) {
        showReservationForm(localBranch, defaultBranch, branchName, null);
    }

    private void showReservationForm(String localBranch, int defaultBranch, String branchName, JSONObject existing) {
        final boolean editing = existing != null;
        if (!canOpenReservations()) { toast("Rezervasiya səlahiyyəti yoxdur."); return; }
        final String session = sessionToken, master = isOnlineMode() ? loadRemoteTokenSecurely() : serverBase;
        final int branch = isOnlineMode() ? prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) : 0;
        final String uuid = editing ? existing.optString("reservation_uuid", "") : java.util.UUID.randomUUID().toString();
        if (editing && (uuid.isEmpty() || !"waiting".equalsIgnoreCase(existing.optString("status"))
                || !localBranch.equals(existing.optString("branch_id", ""))
                || (branch > 0 && (defaultBranch <= 0 || !("mfb:" + defaultBranch).equals(localBranch))))) {
            toast("Rezervasiya başqa filiala aiddir və ya artıq aktiv deyil."); return;
        }
        final java.time.ZoneId baku = java.time.ZoneId.of("Asia/Baku");
        final java.time.LocalDateTime[] chosen = {java.time.LocalDateTime.now(baku).plusMinutes(15).withSecond(0).withNano(0)};
        if (editing) {
            try { chosen[0] = java.time.LocalDateTime.parse(existing.optString("reserved_for").replace(' ', 'T')); }
            catch (Exception e) { toast("Rezervasiya tarixi oxunmadı. Siyahını yeniləyin."); return; }
        }
        final java.time.LocalDateTime initialTime = chosen[0];
        ScrollView scroll = new ScrollView(this); scroll.setFillViewport(false);
        LinearLayout form = new LinearLayout(this); form.setOrientation(LinearLayout.VERTICAL); form.setPadding(dp(18), dp(10), dp(18), dp(12));
        scroll.addView(form);
        // A branch is chosen independently of the currently logged-in PC.
        // Local IP keeps the connected PC's authoritative branch (no remote-token bypass).
        final ReservationBranch[] selectedBranch = {new ReservationBranch(branch > 0
                ? (defaultBranch > 0 ? defaultBranch : branch) : 0, branchName)};
        final ArrayList<ReservationBranch> branchChoices = new ArrayList<>();
        branchChoices.add(selectedBranch[0]);
        final boolean[] branchLoading = {false}, branchLocked = {false};
        final Runnable[] fetchBranches = new Runnable[1];
        form.addView(text("Filial *", 13, MUTED, true));
        Button branchSelect = button(selectedBranch[0].name + (branch > 0 && !editing ? "  ▾" : ""), CARD, TEXT);
        branchSelect.setGravity(Gravity.START | Gravity.CENTER_VERTICAL);
        branchSelect.setEnabled(branch > 0 && !editing);
        form.addView(branchSelect, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        TextView branchHint = text("", 12, MUTED, false);
        branchHint.setVisibility(View.GONE);
        form.addView(branchHint);
        spacer(form, 10);
        form.addView(text("Ad Soyad *", 13, MUTED, true));
        LinearLayout nameRow = new LinearLayout(this);
        nameRow.setOrientation(LinearLayout.HORIZONTAL);
        EditText name = input("Müştərinin adı və soyadı");
        name.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_WORDS);
        name.setFilters(new InputFilter[]{new InputFilter.LengthFilter(190)});
        if (editing) name.setText(existing.optString("customer_name", ""));
        nameRow.addView(name, new LinearLayout.LayoutParams(0, dp(54), 1f));
        Button contacts = button("Seç", CARD, BLUE);
        LinearLayout.LayoutParams contactLp = new LinearLayout.LayoutParams(dp(78), dp(54));
        contactLp.setMargins(dp(8), 0, 0, 0);
        nameRow.addView(contacts, contactLp);
        form.addView(nameRow); spacer(form, 10);
        // Do not use the generic Azerbaijan-only text watcher while a foreign
        // number is still being typed; ReservationPhone validates on save.
        form.addView(text("Telefon *", 13, MUTED, true));
        EditText phone = input("050 123 45 67 / +90 555 123 45 67");
        phone.setInputType(InputType.TYPE_CLASS_PHONE);
        if (editing) phone.setText(existing.optString("phone", ""));
        form.addView(phone); spacer(form, 10);
        contacts.setOnClickListener(v -> {
            if (!reservationScopeMatches(session, master, branch)) { toast("Sessiya dəyişib."); return; }
            chooseReservationContactApp(false);
        });
        contacts.setOnLongClickListener(v -> {
            if (!reservationScopeMatches(session, master, branch)) return true;
            chooseReservationContactApp(true);
            return true;
        });
        form.addView(text("Rezervasiya tarixi və saatı (Bakı vaxtı) *", 13, MUTED, true));
        Button date = button("", CARD, TEXT), time = button("", CARD, TEXT);
        Runnable update = () -> { date.setText(chosen[0].format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"))); time.setText(chosen[0].format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"))); };
        update.run(); form.addView(date); spacer(form, 6); form.addView(time); spacer(form, 10);
        date.setOnClickListener(v -> {
            java.time.LocalDate d = chosen[0].toLocalDate();
            android.app.DatePickerDialog picker = new android.app.DatePickerDialog(this, (view,y,m,day) -> {
                chosen[0] = java.time.LocalDateTime.of(java.time.LocalDate.of(y,m+1,day), chosen[0].toLocalTime()); update.run();
            }, d.getYear(),d.getMonthValue()-1,d.getDayOfMonth());
            // DatePicker uses device-local midnight; preserve the Baku calendar date.
            java.time.LocalDate today = java.time.LocalDate.now(baku);
            java.time.LocalDate earliest = editing && initialTime.toLocalDate().isBefore(today) ? initialTime.toLocalDate() : today;
            picker.getDatePicker().setMinDate(earliest.atStartOfDay(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()); picker.show();
        });
        time.setOnClickListener(v -> new TimePickerDialog(this,(view,h,m)->{ chosen[0]=chosen[0].withHour(h).withMinute(m); update.run(); },chosen[0].getHour(),chosen[0].getMinute(),true).show());
        EditText party = accountField(form, "Nəfər sayı *", "1–50", editing ? String.valueOf(existing.optInt("party_size", 1)) : "1", InputType.TYPE_CLASS_NUMBER);
        EditText note = accountField(form, "Qeyd (istəyə bağlı)", "Əlavə məlumat", editing ? existing.optString("note", "") : "", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        note.setSingleLine(false); note.setMinLines(2); note.setMaxLines(4);
        TextView status = text("", 13, MUTED, false); form.addView(status);
        AlertDialog dialog = new AlertDialog.Builder(this).setTitle(editing ? "Rezervasiya düzəlişi" : "Yeni rezervasiya").setView(scroll)
                .setNegativeButton("Ləğv", null).setPositiveButton(editing ? "Yadda saxla" : "Rezervasiya yarat", null).create();
        reservationFormDialog=dialog; reservationContactName=name; reservationContactPhone=phone;
        // Fetch live authorized filial names, not global cache from a different token.
        // If the list is unavailable, the existing connected branch remains usable.
        fetchBranches[0] = () -> {
            if (editing || branch <= 0 || branchLoading[0] || branchLocked[0] || !dialog.isShowing()
                    || !reservationScopeMatches(session, master, branch)) return;
            branchLoading[0] = true;
            branchSelect.setEnabled(false);
            branchHint.setText("Filiallar yüklənir…");
            branchHint.setVisibility(View.VISIBLE);
            io.execute(() -> {
                try {
                    if (!reservationScopeMatches(session, master, branch)) return;
                    ArrayList<ReservationBranch> fresh = reservationBranches(master);
                    runOnUiThread(() -> {
                        branchLoading[0] = false;
                        if (!dialog.isShowing() || branchLocked[0] || !reservationScopeMatches(session, master, branch)) return;
                        ReservationBranch keep = selectedBranch[0] == null ? null
                                : findReservationBranch(fresh, selectedBranch[0].id);
                        branchChoices.clear();
                        branchChoices.addAll(fresh);
                        // A server that no longer lists the old branch must not silently
                        // send the booking to another filial. Require explicit selection.
                        selectedBranch[0] = keep;
                        branchSelect.setText(keep == null ? "Filial seçin  ▾" : keep.name + "  ▾");
                        branchHint.setVisibility(View.GONE);
                        branchSelect.setEnabled(true);
                    });
                } catch (Exception err) {
                    runOnUiThread(() -> {
                        branchLoading[0] = false;
                        if (!dialog.isShowing() || branchLocked[0] || !reservationScopeMatches(session, master, branch)) return;
                        branchHint.setText("Filial siyahısı alınmadı. Yenidən yoxlamaq üçün filial düyməsinə basın.");
                        branchHint.setVisibility(View.VISIBLE);
                        branchSelect.setEnabled(true);
                    });
                }
            });
        };
        branchSelect.setOnClickListener(v -> {
            if (editing || branchLoading[0] || branchLocked[0] || !reservationScopeMatches(session, master, branch)) return;
            if (branchHint.getVisibility() == View.VISIBLE) { fetchBranches[0].run(); return; }
            final ArrayList<ReservationBranch> choices = new ArrayList<>(branchChoices);
            String[] labels = new String[choices.size()];
            int checked = -1;
            for (int i = 0; i < choices.size(); i++) {
                ReservationBranch choice = choices.get(i);
                labels[i] = choice.name;
                if (selectedBranch[0] != null && choice.id == selectedBranch[0].id) checked = i;
            }
            new AlertDialog.Builder(this).setTitle("Filial seçin")
                .setSingleChoiceItems(labels, checked, (picker, which) -> {
                    picker.dismiss();
                    if (!dialog.isShowing() || branchLocked[0] || !reservationScopeMatches(session, master, branch)) return;
                    selectedBranch[0] = choices.get(which);
                    branchSelect.setText(selectedBranch[0].name + "  ▾");
                    status.setText("");
                }).setNegativeButton("Bağla", null).show();
        });
        dialog.setOnDismissListener(d -> {
            if (reservationContactPickerDialog == dialog) reservationContactPickerDialog = null;
            if (reservationFormDialog == dialog) { reservationFormDialog=null; reservationContactName=null; reservationContactPhone=null; }
        });
        dialog.setOnShowListener(d -> {
            dialog.getWindow().setSoftInputMode(android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
            Button save = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            save.setOnClickListener(v -> {
                if (!reservationScopeMatches(session, master, branch)) { dialog.dismiss(); toast("Sessiya və ya filial dəyişib. Yenidən açın."); return; }
                final ReservationBranch target = selectedBranch[0];
                if (target == null || (branch > 0 && (target.id <= 0 || branchLoading[0]))) {
                    status.setText(branchLoading[0] ? "Filial siyahısının yüklənməsini gözləyin." : "Filial seçin.");
                    return;
                }
                String fullName = name.getText().toString().trim();
                String number = ReservationPhone.normalize(phone.getText().toString());
                int count; try { count=Integer.parseInt(party.getText().toString().trim()); } catch(Exception e){count=0;}
                if (fullName.isEmpty()) { name.setError("Ad və soyad daxil edin"); return; }
                if (number.isEmpty()) { phone.setError("Telefonu ölkə kodu ilə daxil edin (məs. +90 555 123 45 67)"); return; }
                if (count<1 || count>50) { party.setError("1–50 nəfər daxil edin"); return; }
                if (chosen[0].isBefore(java.time.LocalDateTime.now(baku).withSecond(0).withNano(0))
                        && (!editing || !chosen[0].equals(initialTime))) {
                    status.setText("Keçmiş tarixə rezervasiya etmək olmaz."); return;
                }
                JSONObject payload = new JSONObject();
                try { payload.put("reservation_uuid", uuid).put("customer_name",fullName).put("phone",number)
                    .put("reserved_for",chosen[0].format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss")))
                    .put("party_size",count).put("status","waiting").put("note",note.getText().toString().trim())
                    .put("operation", editing ? "edit" : "create");
                    if (branch > 0) payload.put("branch_id", target.storageId());
                    else payload.put("expected_branch_id", localBranch);
                }
                catch (Exception e) { status.setText("Məlumat hazırlanmadı."); return; }
                // Keep UUID and target branch fixed once a write may have reached the server.
                // On timeout the same form retries the same branch, not another branch.
                branchLocked[0] = true;
                branchSelect.setEnabled(false);
                save.setEnabled(false); dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(false);
                dialog.setCancelable(false); dialog.setCanceledOnTouchOutside(false);
                for (View field : new View[]{name,phone,contacts,date,time,party,note}) field.setEnabled(false);
                status.setText("GÖZLƏYİN…");
                io.execute(() -> {
                    try {
                        if (!reservationScopeMatches(session, master, branch)) throw new Exception("Sessiya və ya filial dəyişib.");
                        // Existing V2 API updates the same UUID. Verify it is still active
                        // first, so an old form cannot silently insert a missing booking.
                        if (editing && branch > 0) {
                            JSONObject latest = reservationRequest("GET", null, master, target.id, session);
                            JSONObject active = findActiveReservation(latest, uuid, target.storageId());
                            if (active == null) throw new Exception("Rezervasiya artıq aktiv deyil. Siyahını yeniləyin.");
                            if (!sameReservationFields(existing, active) && !sameReservationFields(payload, active))
                                throw new Exception("Rezervasiya başqa cihazda dəyişib. Siyahını yeniləyib yenidən açın.");
                        }
                        if (!reservationScopeMatches(session, master, branch)) throw new Exception("Sessiya dəyişib.");
                        JSONObject result=reservationRequest("POST",payload,master,target.id,session);
                        if (!uuid.equals(result.optString("reservation_uuid")) || !"waiting".equals(result.optString("status"))) throw new Exception("Server rezervasiyanı təsdiqləmədi.");
                        runOnUiThread(() -> {
                            if (!dialog.isShowing()) return;
                            dialog.dismiss();
                            if (reservationScopeMatches(session,master,branch)) {
                                toast((editing ? "Düzəliş yadda saxlanıldı: " : "Rezervasiya yaradıldı: ") + target.name);
                                showReservationsFor(target.id, target.name);
                            }
                        });
                    } catch (Exception e) { runOnUiThread(() -> {
                        if (!dialog.isShowing()) return;
                        if (!reservationScopeMatches(session,master,branch)) { dialog.dismiss(); return; }
                        status.setText(e.getMessage()==null?"Rezervasiya təsdiqlənmədi. Yenidən yoxlayın.":e.getMessage());
                        if (branch > 0 && !editing) {
                            branchHint.setText("Eyni filialda yenidən cəhd edə bilərsiniz. Filialı dəyişmək üçün formanı yenidən açın.");
                            branchHint.setVisibility(View.VISIBLE);
                        }
                        save.setEnabled(true); dialog.getButton(AlertDialog.BUTTON_NEGATIVE).setEnabled(true); dialog.setCancelable(true); dialog.setCanceledOnTouchOutside(true);
                        for (View field : new View[]{name,phone,contacts,date,time,party,note}) field.setEnabled(true);
                    }); }
                });
            });
        });
        dialog.show();
        if (branch > 0 && !editing) fetchBranches[0].run();
    }

    private static JSONObject findActiveReservation(JSONObject list, String uuid, String branchId) {
        JSONArray rows = list.optJSONArray("reservations");
        if (rows == null) return null;
        for (int i = 0; i < rows.length(); i++) {
            JSONObject row = rows.optJSONObject(i);
            if (row != null && uuid.equals(row.optString("reservation_uuid"))
                    && branchId.equals(row.optString("branch_id"))
                    && "waiting".equalsIgnoreCase(row.optString("status"))) return row;
        }
        return null;
    }

    private static boolean sameReservationFields(JSONObject a, JSONObject b) {
        if (a == null || b == null) return false;
        String ap = ReservationPhone.normalize(a.optString("phone", ""));
        String bp = ReservationPhone.normalize(b.optString("phone", ""));
        String ad = a.optString("reserved_for", "").replace(' ', 'T');
        String bd = b.optString("reserved_for", "").replace(' ', 'T');
        return a.optString("customer_name", "").trim().equals(b.optString("customer_name", "").trim())
                && (ap.isEmpty() || bp.isEmpty() ? a.optString("phone", "").equals(b.optString("phone", "")) : ap.equals(bp))
                && ad.equals(bd) && a.optInt("party_size", 1) == b.optInt("party_size", 1)
                && a.optString("note", "").trim().equals(b.optString("note", "").trim());
    }

    private void confirmReservationArrival(JSONObject item, int targetBranch, String branchName, int originBranch,
                                           String session, String master, Button edit, Button arrived) {
        final String uuid = item.optString("reservation_uuid", ""), rowBranch = item.optString("branch_id", "");
        if (uuid.isEmpty() || rowBranch.isEmpty() || !"waiting".equalsIgnoreCase(item.optString("status"))
                || (targetBranch > 0 && !("mfb:" + targetBranch).equals(rowBranch))) {
            toast("Rezervasiya artıq aktiv deyil."); return;
        }
        new AlertDialog.Builder(this).setTitle("Gəldi")
            .setMessage(item.optString("customer_name", "") + " üçün rezervasiyanı gəldi kimi bağlayaq?")
            .setNegativeButton("Ləğv", null).setPositiveButton("Gəldi", (d, w) -> {
                if (!reservationScopeMatches(session, master, originBranch)) return;
                edit.setEnabled(false); arrived.setEnabled(false); arrived.setText("Gözləyin…");
                io.execute(() -> {
                    try {
                        if (!reservationScopeMatches(session, master, originBranch)) throw new Exception("Sessiya dəyişib.");
                        JSONObject payload = new JSONObject()
                            .put("operation", "arrive").put("reservation_uuid", uuid).put("status", "arrived")
                            .put("customer_name", item.optString("customer_name", "")).put("phone", item.optString("phone", ""))
                            .put("reserved_for", item.optString("reserved_for", "")).put("party_size", item.optInt("party_size", 1))
                            .put("note", item.optString("note", ""));
                        if (targetBranch > 0) payload.put("branch_id", rowBranch);
                        else payload.put("expected_branch_id", rowBranch);
                        JSONObject result = reservationRequest("POST", payload, master, targetBranch, session);
                        if (!uuid.equals(result.optString("reservation_uuid")) || !"arrived".equals(result.optString("status"))
                                || (targetBranch > 0 && (!result.optBoolean("arrival_receipt") || !result.optBoolean("reservation_tombstone"))))
                            throw new Exception("Server Gəldi əməliyyatını təsdiqləmədi. Yenidən yoxlayın.");
                        runOnUiThread(() -> {
                            if (reservationScopeMatches(session, master, originBranch) && arrived.isAttachedToWindow()) {
                                toast("Rezervasiya gəldi kimi bağlandı.");
                                showReservationsFor(targetBranch, branchName);
                            }
                        });
                    } catch (Exception e) {
                        runOnUiThread(() -> {
                            if (!reservationScopeMatches(session, master, originBranch) || !arrived.isAttachedToWindow()) return;
                            edit.setEnabled(true); arrived.setEnabled(true); arrived.setText("Gəldi");
                            new AlertDialog.Builder(this).setTitle("Gəldi")
                                .setMessage(e.getMessage() == null ? "Əməliyyat təsdiqlənmədi." : e.getMessage())
                                .setPositiveButton("Bağla", null).show();
                        });
                    }
                });
            }).show();
    }

    private Intent reservationContactIntent(String packageName) {
        Intent pick = new Intent(Intent.ACTION_PICK, android.provider.ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
        pick.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        if (packageName != null && !packageName.isEmpty()) pick.setPackage(packageName);
        return pick;
    }

    private void chooseReservationContactApp(boolean forceChoice) {
        final AlertDialog formDialog = reservationFormDialog;
        if (formDialog == null || !formDialog.isShowing()) return;
        // Query only compatible installed apps. No READ_CONTACTS/QUERY_ALL_PACKAGES permission.
        final LinkedHashMap<String, String> apps = new LinkedHashMap<>();
        String[] known = {"com.samsung.android.app.contacts", "com.google.android.contacts", "com.android.contacts"};
        for (String pkg : known) {
            if (reservationContactIntent(pkg).resolveActivity(getPackageManager()) != null) {
                String label;
                if (pkg.equals(known[0])) label = "Samsung Kişilər";
                else if (pkg.equals(known[1])) label = "Google Kişilər";
                else label = "Telefonun Kişilər tətbiqi";
                apps.put(pkg, label);
            }
        }
        for (android.content.pm.ResolveInfo info : getPackageManager().queryIntentActivities(
                reservationContactIntent(""), PackageManager.MATCH_DEFAULT_ONLY)) {
            if (info.activityInfo == null || !info.activityInfo.exported) continue;
            String pkg = info.activityInfo.packageName;
            if (pkg == null || pkg.equals(getPackageName()) || apps.containsKey(pkg)) continue;
            apps.put(pkg, String.valueOf(info.loadLabel(getPackageManager())));
        }
        String saved = prefs.getString(KEY_RESERVATION_CONTACT_APP, "");
        if (!forceChoice && apps.containsKey(saved)) {
            launchReservationContactPicker(formDialog, saved);
            return;
        }
        if (apps.isEmpty()) {
            launchReservationContactPicker(formDialog, "");
            return;
        }
        if (apps.size() == 1 && !forceChoice) {
            launchReservationContactPicker(formDialog, apps.keySet().iterator().next());
            return;
        }
        final String[] packages = apps.keySet().toArray(new String[0]);
        String[] labels = apps.values().toArray(new String[0]);
        int selected = -1;
        for (int i = 0; i < packages.length; i++) if (packages[i].equals(saved)) selected = i;
        final int[] choice = {selected};
        LinearLayout options = new LinearLayout(this);
        options.setOrientation(LinearLayout.VERTICAL);
        options.setPadding(dp(18), dp(4), dp(18), dp(8));
        android.widget.RadioGroup group = new android.widget.RadioGroup(this);
        group.setOrientation(LinearLayout.VERTICAL);
        for (int i = 0; i < labels.length; i++) {
            android.widget.RadioButton option = new android.widget.RadioButton(this);
            option.setId(View.generateViewId());
            option.setText(labels[i]); option.setTag(i);
            group.addView(option);
            if (i == selected) group.check(option.getId());
        }
        group.setOnCheckedChangeListener((g, id) -> {
            View picked = g.findViewById(id);
            choice[0] = picked == null ? -1 : (Integer)picked.getTag();
        });
        options.addView(group);
        CheckBox remember = new CheckBox(this);
        remember.setText("Standart olaraq yadda saxla");
        remember.setChecked(!saved.isEmpty());
        options.addView(remember);
        AlertDialog picker = new AlertDialog.Builder(this).setTitle("Kişilər tətbiqini seçin").setView(options)
                .setNegativeButton("Ləğv", null).setPositiveButton("Aç", null).create();
        picker.setOnShowListener(d -> picker.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            if (choice[0] < 0 || choice[0] >= packages.length) { toast("Tətbiqi seçin."); return; }
            if (reservationFormDialog != formDialog || !formDialog.isShowing()) { picker.dismiss(); return; }
            String selectedPackage = packages[choice[0]];
            if (remember.isChecked()) prefs.edit().putString(KEY_RESERVATION_CONTACT_APP, selectedPackage).apply();
            else prefs.edit().remove(KEY_RESERVATION_CONTACT_APP).apply();
            picker.dismiss();
            launchReservationContactPicker(formDialog, selectedPackage);
        }));
        picker.show();
    }

    private void launchReservationContactPicker(AlertDialog formDialog, String packageName) {
        if (reservationFormDialog != formDialog || !formDialog.isShowing()) return;
        reservationContactPickerDialog = formDialog;
        reservationPickerSession = sessionToken;
        reservationPickerMaster = isOnlineMode() ? loadRemoteTokenSecurely() : serverBase;
        reservationPickerOriginBranch = isOnlineMode() ? prefs.getInt(KEY_REMOTE_BRANCH_ID, 0) : 0;
        try { startActivityForResult(reservationContactIntent(packageName), REQUEST_RESERVATION_CONTACT); }
        catch (Exception e) {
            reservationContactPickerDialog = null;
            if (!packageName.isEmpty()) {
                prefs.edit().remove(KEY_RESERVATION_CONTACT_APP).apply();
                try {
                    reservationContactPickerDialog = formDialog;
                    startActivityForResult(reservationContactIntent(""), REQUEST_RESERVATION_CONTACT);
                    return;
                } catch (Exception ignored) { reservationContactPickerDialog = null; }
            }
            toast("Telefonun kontakt seçicisi açılmadı. Nömrəni əl ilə yazın.");
        }
    }

    private void fillReservationContact(Intent data) {
        if (data == null || data.getData() == null || reservationFormDialog == null || !reservationFormDialog.isShowing()
                || reservationContactPickerDialog != reservationFormDialog
                || !reservationScopeMatches(reservationPickerSession, reservationPickerMaster, reservationPickerOriginBranch)
                || reservationContactName == null || reservationContactPhone == null) return;
        // Only query the one URI explicitly selected by the operator. No READ_CONTACTS permission.
        String[] columns={android.provider.ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME,
                android.provider.ContactsContract.CommonDataKinds.Phone.NUMBER};
        try (android.database.Cursor cursor=getContentResolver().query(data.getData(),columns,null,null,null)) {
            if (cursor==null || !cursor.moveToFirst()) { toast("Kontakt məlumatı tapılmadı."); return; }
            String displayName=cursor.getString(0), number=cursor.getString(1);
            reservationContactName.setText(displayName == null ? "" : displayName.trim());
            if (number!=null) {
                String normalized=ReservationPhone.normalize(number);
                reservationContactPhone.setText(normalized.isEmpty() ? number : normalized);
            }
        } catch (Exception e) { toast("Kontakt oxunmadı. Ad və nömrəni əl ilə daxil edin."); }
    }

    private void showBranchMessages() {
        if (!requireMobileFeature("messages")) return;
        currentBackAction = null;
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(8), dp(10), dp(8), 0);
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        shell.addView(buildMainHeader("Mesaj qutusu", false, null));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        // v154: köhnə sol menyu jesti tam çıxarılıb.
        addPullToRefreshContent(shell, scroll, this::showBranchMessages);
        LinearLayout body = scrollBody(scroll);
        body.setPadding(0, dp(4), 0, dp(92));
        body.addView(text("Mesajlar yüklənir...", 14, MUTED, true));

        loadJson("/api/mobile/messages", result -> renderBranchMessages(body, result));
    }

    // v180: Fixed-height inner scroll area keeps long messages readable without expanding cards.
    private ScrollView branchMessageScrollableText(String value, String richHtml, int heightDp) {
        ScrollView inner = new ScrollView(this);
        inner.setFillViewport(false);
        inner.setVerticalScrollBarEnabled(true);
        inner.setSmoothScrollingEnabled(true);
        inner.setNestedScrollingEnabled(true);
        TextView contentText = text(value == null ? "" : value, 15, TEXT, false);
        // Server-sanitized rich HTML: bold, italic, size/color and paragraphs.
        // Plain fallback remains for older messages; no WebView/JavaScript.
        if (richHtml != null && !richHtml.isEmpty()) {
            contentText.setText(Html.fromHtml(richHtml, Html.FROM_HTML_MODE_COMPACT));
        }
        contentText.setGravity(Gravity.TOP | Gravity.START);
        contentText.setPadding(0, dp(5), dp(9), dp(7));
        inner.addView(contentText, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        // This ScrollView is nested in the inbox scrolling page: gestures inside it scroll the message.
        inner.setOnTouchListener((v, event) -> {
            if (v.getParent() != null) {
                int action = event.getActionMasked();
                if (action == MotionEvent.ACTION_DOWN || action == MotionEvent.ACTION_MOVE) {
                    v.getParent().requestDisallowInterceptTouchEvent(true);
                } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                    v.getParent().requestDisallowInterceptTouchEvent(false);
                }
            }
            return false;
        });
        inner.setLayoutParams(new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(heightDp)));
        return inner;
    }

    private void renderBranchMessages(LinearLayout body, JSONObject result) {
        body.removeAllViews();
        boolean canSend = result.optBoolean("can_send", result.optBoolean("is_master", false));
        JSONObject capabilities = result.optJSONObject("capabilities");
        boolean targetBranchSupported = capabilities != null && capabilities.optBoolean("target_branch_messages", false);
        boolean recurringSupported = capabilities != null && capabilities.optBoolean("recurring_messages", false);
        JSONArray branches = result.optJSONArray("branches");

        Button send = button("＋ Yeni mesaj göndər", canSend ? BLUE : Color.rgb(230, 235, 240), canSend ? Color.WHITE : MUTED);
        body.addView(send, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));
        send.setOnClickListener(v -> {
            if (!canSend) {
                toast("Yeni mesaj göndərmək üçün Master Token bağlı PC-yə qoşulun.");
                return;
            }
            composeBranchMessage(branches, targetBranchSupported, recurringSupported);
        });
        spacer(body, 12);

        if (canSend && recurringSupported) {
            JSONArray plans = result.optJSONArray("schedules");
            body.addView(text("Təkrarlanan mesaj planları", 16, TEXT, true));
            spacer(body, 8);
            if (plans == null || plans.length() == 0) {
                body.addView(text("Aktiv mesaj planı yoxdur.", 12, MUTED, false));
            } else {
                String[] repeatNames = {"", "Hər gün", "Hər həftə", "Ayda 1 dəfə"};
                for (int j = 0; j < plans.length(); j++) {
                    JSONObject plan = plans.optJSONObject(j);
                    if (plan == null) continue;
                    int scheduleId = plan.optInt("id", 0);
                    String repeatKey = plan.optString("repeat", "");
                    String label = "daily".equals(repeatKey) ? repeatNames[1] : ("weekly".equals(repeatKey) ? repeatNames[2] : repeatNames[3]);
                    String target = plan.optInt("target_branch_id", 0) == 0 ? "Bütün filiallar" : plan.optString("target_branch_name", "Filial");
                    LinearLayout planCard = new LinearLayout(this);
                    planCard.setOrientation(LinearLayout.VERTICAL);
                    planCard.setPadding(dp(12), dp(10), dp(12), dp(10));
                    planCard.setBackground(bg(CARD, 14, BORDER));
                    planCard.addView(text(label + " • " + target, 13, TEXT, true));
                    planCard.addView(text("Növbəti: " + plan.optString("next_run_at", "") + " (Bakı)", 12, MUTED, false));
                    planCard.addView(branchMessageScrollableText(plan.optString("message", ""), plan.optString("message_html", ""), 96));
                    Button stop = button("Dayandır", Color.rgb(250, 229, 229), Color.rgb(145, 45, 45));
                    planCard.addView(stop);
                    stop.setOnClickListener(v -> new AlertDialog.Builder(this)
                            .setTitle("Planı dayandır")
                            .setMessage("Bu mesajın gələcək göndərişləri dayandırılsın?")
                            .setNegativeButton("Xeyr", null)
                            .setPositiveButton("Dayandır", (d, which) -> {
                                JSONObject payload = new JSONObject();
                                try { payload.put("schedule_id", scheduleId); } catch (Exception ignored) {}
                                postJson("/api/mobile/messages/schedule/cancel", payload, response -> {
                                    if (!response.optBoolean("ok", false)) {
                                        toast(response.optString("message", "Plan dayandırılmadı."));
                                        return;
                                    }
                                    toast("Mesaj planı dayandırıldı.");
                                    showBranchMessages();
                                });
                            }).show());
                    LinearLayout.LayoutParams pl = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    pl.setMargins(0, 0, 0, dp(8));
                    body.addView(planCard, pl);
                }
            }
            spacer(body, 16);
        }

        JSONArray messages = result.optJSONArray("messages");
        if (messages == null || messages.length() == 0) {
            body.addView(empty("Mesaj yoxdur."));
            return;
        }

        boolean masterView = result.optBoolean("is_master", false);
        for (int i = 0; i < messages.length(); i++) {
            JSONObject row = messages.optJSONObject(i);
            if (row == null) continue;

            LinearLayout card = new LinearLayout(this);
            card.setOrientation(LinearLayout.VERTICAL);
            card.setPadding(dp(14), dp(13), dp(14), dp(13));
            card.setBackground(bg(CARD, 16, BORDER));

            String created = row.optString("created_at", "").trim();
            if (!created.isEmpty()) card.addView(text(created, 12, MUTED, true));
            TextView sender = text("Göndərən: Rəhbərlik", 13, MUTED, true);
            card.addView(sender);
            if (masterView) {
                int targetBranchId = row.optInt("target_branch_id", 0);
                String targetBranchName = row.optString("target_branch_name", "").trim();
                if (targetBranchId <= 0) targetBranchName = "Bütün filiallar";
                else if (targetBranchName.isEmpty()) targetBranchName = "Filial #" + targetBranchId;
                card.addView(text("Hədəf: " + targetBranchName, 12, MUTED, true));
            }
            spacer(card, 7);

            // Keep the message area at a standard height; scroll inside to read long content.
            card.addView(branchMessageScrollableText(row.optString("message", ""), row.optString("message_html", ""), 150));

            if (masterView) {
                JSONArray acks = row.optJSONArray("acks");
                Set<Integer> acceptedIds = new HashSet<>();
                ArrayList<String> acceptedNames = new ArrayList<>();
                if (acks != null) {
                    for (int a = 0; a < acks.length(); a++) {
                        JSONObject ack = acks.optJSONObject(a);
                        if (ack == null) continue;
                        int branchId = ack.optInt("branch_id", 0);
                        if (branchId > 0) acceptedIds.add(branchId);
                        String name = ack.optString("branch_name", "").trim();
                        if (!name.isEmpty()) acceptedNames.add(name);
                    }
                }
                ArrayList<String> waitingNames = new ArrayList<>();
                int targetBranchId = row.optInt("target_branch_id", 0);
                String targetBranchName = row.optString("target_branch_name", "").trim();
                if (targetBranchId > 0) {
                    if (!acceptedIds.contains(targetBranchId)) {
                        if (targetBranchName.isEmpty()) targetBranchName = "Filial #" + targetBranchId;
                        waitingNames.add(targetBranchName);
                    }
                } else if (branches != null) {
                    for (int b = 0; b < branches.length(); b++) {
                        JSONObject branch = branches.optJSONObject(b);
                        if (branch == null) continue;
                        int branchId = branch.optInt("id", 0);
                        String name = branch.optString("name", "").trim();
                        if (branchId > 0 && !acceptedIds.contains(branchId) && !name.isEmpty()) waitingNames.add(name);
                    }
                }
                spacer(card, 8);
                card.addView(text("Qəbul edən: " + (acceptedNames.isEmpty() ? "—" : String.join(", ", acceptedNames)), 12, GREEN, true));
                card.addView(text("Gözləyən: " + (waitingNames.isEmpty() ? "—" : String.join(", ", waitingNames)), 12, MUTED, true));
            } else {
                spacer(card, 8);
                boolean acknowledged = row.optBoolean("acknowledged", false);
                card.addView(text(acknowledged ? "Status: Qəbul edildi" : "Status: Gözləyir", 12, acknowledged ? GREEN : Color.rgb(185, 121, 0), true));
            }

            LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            cardLp.setMargins(0, 0, 0, dp(10));
            body.addView(card, cardLp);
        }
    }

    private void composeBranchMessage(JSONArray branches, boolean targetBranchSupported, boolean recurringSupported) {
        if (!canAdmin && !"admin".equals(role)) {
            toast("Mesaj göndərmək yalnız Admin üçün açıqdır.");
            return;
        }

        ArrayList<Integer> targetIds = new ArrayList<>();
        ArrayList<String> targetLabels = new ArrayList<>();
        targetIds.add(0);
        targetLabels.add("Bütün filiallar");
        if (targetBranchSupported && branches != null) {
            for (int i = 0; i < branches.length(); i++) {
                JSONObject branch = branches.optJSONObject(i);
                if (branch == null) continue;
                int branchId = branch.optInt("id", 0);
                String branchName = branch.optString("name", "").trim();
                if (branchId <= 0) continue;
                if (branchName.isEmpty()) branchName = "Filial #" + branchId;
                targetIds.add(branchId);
                targetLabels.add(branchName);
            }
        }

        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(18), dp(8), dp(18), 0);

        TextView targetTitle = text("Hədəf filial", 13, MUTED, true);
        form.addView(targetTitle);
        spacer(form, 6);

        Spinner targetSpinner = new Spinner(this);
        ArrayAdapter<String> targetAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, targetLabels);
        targetAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        targetSpinner.setAdapter(targetAdapter);
        targetSpinner.setEnabled(targetBranchSupported && targetIds.size() > 1);
        targetSpinner.setBackground(bg(CARD, 14, BORDER));
        targetSpinner.setPadding(dp(10), 0, dp(10), 0);
        form.addView(targetSpinner, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));

        if (!targetBranchSupported) {
            spacer(form, 5);
            form.addView(text("Konkret filial seçimi üçün Filial Mesajları plugin v1.0.3 və ya daha yenisi tələb olunur. Bu serverdə yalnız bütün filiallara göndərmək mümkündür.", 11, Color.rgb(185, 121, 0), false));
        }

        spacer(form, 10);
        EditText field = new EditText(this);
        field.setHint("Mesaj mətnini yazın");
        field.setTextColor(TEXT);
        field.setHintTextColor(Color.rgb(145, 159, 174));
        field.setTextSize(16);
        field.setMinLines(4);
        field.setMaxLines(10);
        field.setGravity(Gravity.TOP | Gravity.START);
        field.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        field.setPadding(dp(14), dp(12), dp(14), dp(12));
        field.setBackground(bg(CARD, 14, BORDER));
        form.addView(field, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(150)));

        spacer(form, 12);
        form.addView(text("Təkrarlanma", 13, MUTED, true));
        String[] repeatLabels = {"1 dəfə", "Hər gün", "Hər həftə", "Ayda 1 dəfə"};
        String[] repeatValues = {"once", "daily", "weekly", "monthly"};
        Spinner repeatSpinner = new Spinner(this);
        ArrayAdapter<String> repeatAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, repeatLabels);
        repeatAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        repeatSpinner.setAdapter(repeatAdapter);
        repeatSpinner.setBackground(bg(CARD, 14, BORDER));
        form.addView(repeatSpinner, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(52)));

        Calendar bakuNow = Calendar.getInstance(TimeZone.getTimeZone("Asia/Baku"));
        final int[] sendHour = {bakuNow.get(Calendar.HOUR_OF_DAY)};
        final int[] sendMinute = {bakuNow.get(Calendar.MINUTE)};
        spacer(form, 7);
        TextView clockHint = text("Hər həftə bugünkü həftə günü; ayda 1 dəfə bugünkü tarix. Saat Bakı vaxtı ilədir.", 12, MUTED, false);
        Button clockButton = button(String.format(Locale.ROOT, "Saat seç: %02d:%02d (Bakı)", sendHour[0], sendMinute[0]), CARD, TEXT);
        clockButton.setOnClickListener(v -> new TimePickerDialog(this, (picker, hour, minute) -> {
            sendHour[0] = hour;
            sendMinute[0] = minute;
            clockButton.setText(String.format(Locale.ROOT, "Saat seç: %02d:%02d (Bakı)", hour, minute));
        }, sendHour[0], sendMinute[0], true).show());
        form.addView(clockHint);
        form.addView(clockButton);
        repeatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                boolean scheduled = position > 0;
                clockHint.setVisibility(scheduled ? View.VISIBLE : View.GONE);
                clockButton.setVisibility(scheduled ? View.VISIBLE : View.GONE);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });
        clockHint.setVisibility(View.GONE);
        clockButton.setVisibility(View.GONE);

        ScrollView formScroll = new ScrollView(this);
        formScroll.setFillViewport(false);
        formScroll.addView(form);
        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Yeni mesaj")
                .setView(formScroll)
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Göndər", null)
                .create();
        dialog.setOnShowListener(ignored -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String message = field.getText().toString();
            if (message.trim().isEmpty()) {
                toast("Mesaj mətnini yazın.");
                return;
            }
            int selectedPos = targetSpinner.getSelectedItemPosition();
            if (selectedPos < 0 || selectedPos >= targetIds.size()) selectedPos = 0;
            int targetBranchId = targetIds.get(selectedPos);
            String targetLabel = targetLabels.get(selectedPos);
            int repeatPos = repeatSpinner.getSelectedItemPosition();
            if (repeatPos < 0 || repeatPos >= repeatValues.length) repeatPos = 0;
            String repeat = repeatValues[repeatPos];
            if (!"once".equals(repeat) && !recurringSupported) {
                toast("Təkrarlanma üçün Filial Mesajları v1.0.4 pluginini quraşdırın.");
                return;
            }
            if (targetBranchId > 0 && !targetBranchSupported) {
                toast("Konkret filial seçimi server tərəfindən dəstəklənmir. Plugin-i yeniləyin.");
                return;
            }

            JSONObject payload = new JSONObject();
            try {
                payload.put("message", message);
                payload.put("target_branch_id", targetBranchId);
                payload.put("repeat", repeat);
                if (!"once".equals(repeat)) {
                    payload.put("send_time", String.format(Locale.ROOT, "%02d:%02d", sendHour[0], sendMinute[0]));
                }
            } catch (Exception ignoredEx) {}
            dialog.dismiss();
            final int sentTargetBranchId = targetBranchId;
            final String sentTargetLabel = targetLabel;
            postJson("/api/mobile/messages", payload, result -> {
                if (!result.optBoolean("ok", true)) {
                    toast(result.optString("message", "Mesaj göndərilmədi."));
                    return;
                }
                if (result.optBoolean("scheduled", false)) {
                    toast("Mesaj planı saxlanıldı. Növbəti: " + result.optString("next_run_at", "") + " Bakı vaxtı");
                } else if (sentTargetBranchId > 0) toast("Mesaj " + sentTargetLabel + " filialına göndərildi.");
                else toast("Mesaj bütün filiallara göndərildi.");
                showBranchMessages();
            });
        }));
        dialog.show();
    }

    private void showAccountSales(String requestedSection) {
        if (!requireMobileFeature("account_sales")) return;
        if (!hasAccountSalesConnection()) {
            showAccountSalesConnection();
            return;
        }
        final String section = normalizeAccountSalesSection(requestedSection);
        if (!section.equals(normalizeAccountSalesSection(accountSalesActiveSection))) {
            clearAccountSalesFilters();
        }
        if (!"settings".equals(section)) accountSalesActiveSection = section;
        currentBackAction = null;
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(8), dp(10), dp(8), 0);
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        LinearLayout accountSalesHeader = buildMainHeader("Hesab Satışı", false, null);
        Button headerTrash = button("🗑", CARD, Color.rgb(190, 55, 55));
        headerTrash.setTextSize(17);
        headerTrash.setOnClickListener(v -> showAccountSalesTrash());
        accountSalesHeader.addView(headerTrash, new LinearLayout.LayoutParams(dp(52), dp(48)));
        shell.addView(accountSalesHeader);

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        // v154: köhnə sol menyu jesti tam çıxarılıb.
        LinearLayout body = scrollBody(scroll);
        body.setPadding(0, dp(4), 0, dp(92));

        // v144: Başlıqdan axtarış sətrinə qədər bütün idarələr scroll sahəsindən kənardadır.
        // Beləliklə yalnız aşağıdakı hesab/müştəri kartları yuxarı-aşağı hərəkət edir.
        LinearLayout fixedControls = new LinearLayout(this);
        fixedControls.setOrientation(LinearLayout.VERTICAL);
        fixedControls.setPadding(0, dp(4), 0, 0);
        shell.addView(fixedControls, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        LinearLayout createActions = new LinearLayout(this);
        createActions.setOrientation(LinearLayout.HORIZONTAL);
        if ("customers".equals(section)) {
            TextView customerHeading = text("Müştərilər", 18, TEXT, true);
            fixedControls.addView(customerHeading, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, dp(37)));
        }
        Button add = button("＋ Yeni hesab", GREEN, Color.WHITE);
        add.setTextSize(13);
        // Müştərilər siyahısında əsas yuxarı əməliyyat yeni müştəri yaratmaqdır.
        if (!"customers".equals(section)) {
            createActions.addView(add, new LinearLayout.LayoutParams(0, dp(50), 1.05f));
        }
        Button addCustomer = button("customers".equals(section)
                ? "＋ Yeni müştəri yarat" : "＋ Yeni müştəri", BLUE, Color.WHITE);
        addCustomer.setTextSize(13);
        LinearLayout.LayoutParams addCustomerLp = new LinearLayout.LayoutParams(
                0, dp(50), "customers".equals(section) ? 2.1f : 1.05f);
        addCustomerLp.setMargins(dp(8), 0, 0, 0);
        createActions.addView(addCustomer, addCustomerLp);
        Button settingsButton = button("⚙ Ayarlar", CARD, TEXT);
        settingsButton.setTextSize(13);
        settingsButton.setOnClickListener(v -> showAccountSales("settings"));
        LinearLayout.LayoutParams settingsLp = new LinearLayout.LayoutParams(0, dp(50), 0.82f);
        settingsLp.setMargins(dp(8), 0, 0, 0);
        createActions.addView(settingsButton, settingsLp);
        if (!"settings".equals(section)) {
            // v147: Yeni hesab / Yeni müştəri düymələri qısaldıldı və Ayarlar eyni sıraya, sağ tərəfə keçirildi.
            fixedControls.addView(createActions);
            spacer(fixedControls, 10);
        }
        add.setEnabled(false);
        addCustomer.setEnabled(false);

        EditText search = input("customers".equals(section)
                ? "Ad soyad və ya telefonla axtar"
                : "Oyun, e-mail, müştəri, telefon və ya məxfi kodla axtar");
        // v150: Hesab Sat / Düzənlə / İcarə ver ekranlarında qiymət və satış tarixi kiçik popup-dan daxil edilir; Satılmayan yeni hesabı Sat/İcarə ver açanda qiymət və satış tarixi boş başlayır.
// v149: Hesab Sat / Düzənlə / İcarə ver formalarında klaviatura açılarkən fokusdakı xana avtomatik görünən sahəyə scroll edilir; adjustResize aktivdir.
    // v148: Hesab Satışı tarix sahələri həm əl ilə yazılır, həm də sağdakı kalender ikonundan seçilir; 15042026 / 15 04 2026 avtomatik 15.04.2026 formatına çevrilir.
// v147: Hesab Satışı üst hissəsi yenidən düzəldildi: Yeni hesab / Yeni müştəri qısaldıldı, Ayarlar həmin sıraya keçdi, Yenilə silindi, zibil qutusu başlıq sətrinin sağına daşındı.
// v146: loadAccountSalesJson callback-dən də istifadə olunduğu üçün dəyişən
        // outer scope-da final olaraq bütün branch-lərdə bir dəfə təyin edilir.
        final Button filterButton;
        if (!"settings".equals(section)) {
            // v123: Axtarış istifadəçi özü silməyənədək Hesablar / Satılanlar /
            // Satılmayanlar / İcarə / Müştəri bölmələri arasında eyni qalır.
            search.setText(accountSalesSearchQuery == null ? "" : accountSalesSearchQuery);
            try { search.setSelection(search.getText().length()); } catch (Exception ignored) {}
            search.addTextChangedListener(new SimpleTextWatcher(() ->
                    accountSalesSearchQuery = search.getText().toString()));

            // v145: Hesab Satışı axtarış sahəsi 44dp edildi; sortable bölmələrdə sağda həm Sırala, həm Filtr düyməsi görünür.
            search.setMinHeight(0);
            search.setMinimumHeight(0);

            if (isAccountSalesSortableSection(section)) {
                LinearLayout searchRow = new LinearLayout(this);
                searchRow.setOrientation(LinearLayout.HORIZONTAL);
                searchRow.setGravity(Gravity.CENTER_VERTICAL);
                searchRow.addView(search, new LinearLayout.LayoutParams(0, dp(44), 1f));

                Button sortButton = button("⇅ Sırala", CARD, TEXT);
                sortButton.setTextSize(12);
                LinearLayout.LayoutParams sortLp = new LinearLayout.LayoutParams(dp(92), dp(44));
                sortLp.setMargins(dp(8), 0, 0, 0);
                searchRow.addView(sortButton, sortLp);
                sortButton.setOnClickListener(v -> showAccountSalesSortDialog(section));

                filterButton = button("⚲ Filtr", CARD, TEXT);
                filterButton.setTextSize(12);
                filterButton.setEnabled(false);
                LinearLayout.LayoutParams filterLp = new LinearLayout.LayoutParams(dp(92), dp(44));
                filterLp.setMargins(dp(8), 0, 0, 0);
                searchRow.addView(filterButton, filterLp);
                fixedControls.addView(searchRow);
            } else {
                filterButton = null;
                fixedControls.addView(search, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        dp(44)
                ));
            }
            spacer(fixedControls, 10);
        } else {
            filterButton = null;
        }

        // v144: Pull-to-refresh və scroll yalnız axtarış sətrinin altındakı məlumat sahəsinə tətbiq olunur.
        addPullToRefreshContent(shell, scroll, () -> showAccountSales(section));

        LinearLayout summaryHost = new LinearLayout(this);
        summaryHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(summaryHost);
        LinearLayout recordsHost = new LinearLayout(this);
        recordsHost.setOrientation(LinearLayout.VERTICAL);
        recordsHost.addView(empty("Hesab məlumatları yüklənir..."));
        body.addView(recordsHost);

        LinearLayout footer = buildAccountSalesFooter(section);
        showPersistentBottomNavigation(footer);

        loadAccountSalesJson("/overview?section=" + urlEncode(section), result -> {
            JSONObject settings = result.optJSONObject("settings");
            if (settings == null) settings = new JSONObject();
            JSONArray gameChoices = result.optJSONArray("game_names");
            JSONArray customerChoices = result.optJSONArray("customers");
            accountSalesGameChoices = gameChoices == null ? new JSONArray() : gameChoices;
            accountSalesCustomerChoices = customerChoices == null ? new JSONArray() : customerChoices;
            JSONArray onlineEmails = result.optJSONArray("online_emails");
            accountSalesOnlineEmails = onlineEmails == null ? new JSONArray() : onlineEmails;
            JSONArray onlineAccounts = result.optJSONArray("online_accounts");
            accountSalesOnlineAccounts = onlineAccounts == null ? new JSONArray() : onlineAccounts;
            JSONObject finalSettings = settings;
            add.setEnabled(!"customers".equals(section));
            add.setOnClickListener(v -> {
                String prefillEmail = "";
                if ("accounts".equals(section)) {
                    String searchedValue = search.getText().toString().trim();
                    if (searchedValue.contains("@")) {
                        prefillEmail = searchedValue;
                    }
                }
                showAccountSalesForm(null, finalSettings, section, prefillEmail);
            });
            addCustomer.setEnabled(true);
            addCustomer.setOnClickListener(v -> {
                if ("customers".equals(section)) {
                    // Müştərilər səhifəsinin yuxarısındakı yeni müştəri yarat düyməsi.
                    showAccountSalesNewCustomer("customers");
                } else {
                    // Başqa səhifədəki Yeni müştəri əvvəlcə mövcud müştərilər siyahısını açır.
                    accountSalesSearchQuery = "";
                    showAccountSales("customers");
                }
            });

            if ("settings".equals(section)) {
                renderAccountSalesSummary(summaryHost, result.optJSONObject("stats"));
            } else {
                summaryHost.removeAllViews();
            }
            if ("customers".equals(section)) {
                JSONArray customers = result.optJSONArray("customers");
                if (customers == null) customers = new JSONArray();
                customers = sortAccountSalesCustomersNewestCreatedFirst(customers);
                final JSONArray finalCustomers = customers;
                Runnable render = () -> renderAccountSalesCustomers(recordsHost, finalCustomers, search.getText().toString());
                search.addTextChangedListener(new SimpleTextWatcher(render));
                render.run();
            } else if ("settings".equals(section)) {
                renderAccountSalesSettings(recordsHost, finalSettings);
            } else {
                JSONArray records = result.optJSONArray("records");
                if (records == null) records = new JSONArray();
                // v184: Hesablar siyahısı serverdən artıq tam gəlib. Eyni e-poçta
                // bağlı növləri popupda ayrıca sorğunu gözləmədən göstər.
                if ("accounts".equals(section)) accountSalesEmailAccounts = records;
                if (isAccountSalesSortableSection(section)) {
                    records = sortAccountSalesRecordsForSection(records, section);
                }
                final JSONArray finalRecords = records;
                Runnable render = () -> renderAccountSalesRecords(recordsHost, finalRecords, search.getText().toString(), finalSettings, section);
                if (filterButton != null) {
                    filterButton.setEnabled(true);
                    filterButton.setOnClickListener(v -> showAccountSalesFilterDialog(section, finalRecords, render));
                }
                search.addTextChangedListener(new SimpleTextWatcher(render));
                render.run();
            }
        }, message -> {
            summaryHost.removeAllViews();
            recordsHost.removeAllViews();
            LinearLayout c = card();
            c.addView(text("Hesab Satışı məlumatları yüklənmədi", 16, Color.rgb(180, 55, 55), true));
            TextView detail = text(message, 12, MUTED, false);
            detail.setPadding(0, dp(6), 0, dp(10));
            c.addView(detail);
            Button setup = button("Bağlantını düzəlt", BLUE, Color.WHITE);
            setup.setOnClickListener(v -> showAccountSalesConnection());
            c.addView(setup);
            recordsHost.addView(c);
        });
    }

    private LinearLayout buildAccountSalesFooter(String activeSection) {
        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(4), dp(8), dp(4), dp(8));
        footer.setBackground(bg(Color.WHITE, 22, BORDER));
        footer.setElevation(dp(12));
        // v153: Müştərilər alt tabdan çıxarıldı; yuxarıdakı Yeni müştəri ilə açılır.
        String[] labels = {"Hesablar", "Satılanlar", "Satılmayanlar", "İcarə"};
        String[] icons = {"🎮", "✓", "✓", "⏳"};
        String[] targets = {"accounts", "sold", "unsold", "rental"};
        for (int i = 0; i < targets.length; i++) {
            final String target = targets[i];
            LinearLayout tab = buildRentalFooterTab(icons[i], labels[i], target.equals(activeSection));
            if (tab.getChildCount() > 0 && tab.getChildAt(0) instanceof TextView) {
                TextView footerIcon = (TextView) tab.getChildAt(0);
                if ("sold".equals(target)) {
                    footerIcon.setTextColor(Color.rgb(198, 40, 40));
                    footerIcon.setTextSize(22);
                } else if ("unsold".equals(target)) {
                    footerIcon.setTextColor(GREEN);
                    footerIcon.setTextSize(22);
                }
            }
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            if (i > 0) lp.setMargins(dp(3), 0, 0, 0);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(v -> showAccountSales(target));
            footer.addView(tab);
        }
        return footer;
    }

    private void renderAccountSalesSummary(LinearLayout host, JSONObject stats) {
        host.removeAllViews();
        if (stats == null) return;
        LinearLayout c = card();
        c.addView(text("Göstəricilər", 13, MUTED, true));
        String line1 = "Hesab: " + stats.optInt("total", 0) + "  •  Satılanlar: " + stats.optInt("sold", 0) + "  •  Satılmayanlar: " + stats.optInt("unsold", 0) + "  •  İcarə: " + stats.optInt("rental", 0);
        String line2 = "Bitməyə yaxın: " + stats.optInt("rental_expiring", 0) + "  •  Müddəti bitən: " + stats.optInt("rental_expired", 0) + "  •  Cəmi satış: " + money(stats.optDouble("total_amount", 0));
        c.addView(text(line1, 15, TEXT, true));
        TextView totals = text(line2, 12, MUTED, false);
        totals.setPadding(0, dp(4), 0, 0);
        c.addView(totals);
        host.addView(c);
    }

    private String money(double value) {
        return String.format(Locale.US, "%.2f AZN", value);
    }

    private boolean isAccountSalesSortableSection(String section) {
        String value = normalizeAccountSalesSection(section);
        return "accounts".equals(value) || "sold".equals(value) || "unsold".equals(value) || "rental".equals(value);
    }

    private String getAccountSalesSortMode(String section) {
        String value = normalizeAccountSalesSection(section);
        String fallback = "accounts".equals(value) ? ACCOUNT_SALES_SORT_DATE : ACCOUNT_SALES_SORT_UPDATED;
        String stored = prefs.getString(KEY_ACCOUNT_SALES_SORT_PREFIX + value, fallback);
        return ACCOUNT_SALES_SORT_DATE.equals(stored) ? ACCOUNT_SALES_SORT_DATE : ACCOUNT_SALES_SORT_UPDATED;
    }

    private void setAccountSalesSortMode(String section, String mode) {
        String value = normalizeAccountSalesSection(section);
        String normalized = ACCOUNT_SALES_SORT_DATE.equals(mode) ? ACCOUNT_SALES_SORT_DATE : ACCOUNT_SALES_SORT_UPDATED;
        prefs.edit().putString(KEY_ACCOUNT_SALES_SORT_PREFIX + value, normalized).apply();
    }

    private void showAccountSalesSortDialog(String section) {
        if (!isAccountSalesSortableSection(section)) return;
        String current = getAccountSalesSortMode(section);
        String[] choices = {"Tarixə görə", "Son dəyişikliyə görə"};
        int checked = ACCOUNT_SALES_SORT_DATE.equals(current) ? 0 : 1;
        new AlertDialog.Builder(this)
                .setTitle("Sıralama")
                .setSingleChoiceItems(choices, checked, (dialog, which) -> {
                    setAccountSalesSortMode(section, which == 0 ? ACCOUNT_SALES_SORT_DATE : ACCOUNT_SALES_SORT_UPDATED);
                    dialog.dismiss();
                    showAccountSales(section);
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private String accountSalesRecordDateSortValue(JSONObject row, String section) {
        if (row == null) return "";
        String value = normalizeAccountSalesSection(section);
        if ("rental".equals(value)) {
            String rentalStarted = row.optString("rental_started_at", "").trim();
            if (!rentalStarted.isEmpty()) return rentalStarted;
        }
        if ("sold".equals(value) || "rental".equals(value) || "accounts".equals(value)) {
            String saleDate = row.optString("sale_date", "").trim();
            if (!saleDate.isEmpty()) return saleDate;
        }
        return row.optString("created_at", "").trim();
    }

    private JSONArray sortAccountSalesRecordsForSection(JSONArray records, String section) {
        ArrayList<JSONObject> rows = new ArrayList<>();
        if (records != null) {
            for (int i = 0; i < records.length(); i++) {
                JSONObject row = records.optJSONObject(i);
                if (row != null) rows.add(row);
            }
        }
        final String normalizedSection = normalizeAccountSalesSection(section);
        final String mode = getAccountSalesSortMode(normalizedSection);
        java.util.Collections.sort(rows, (a, b) -> {
            // Hesablar bölməsində əvvəlki Sabitlə davranışı həmişə qorunur.
            if ("accounts".equals(normalizedSection)) {
                boolean aPinned = isAccountSalesRecordPinned(a);
                boolean bPinned = isAccountSalesRecordPinned(b);
                if (aPinned != bPinned) return aPinned ? -1 : 1;
            }
            String aValue;
            String bValue;
            if (ACCOUNT_SALES_SORT_DATE.equals(mode)) {
                aValue = accountSalesRecordDateSortValue(a, normalizedSection);
                bValue = accountSalesRecordDateSortValue(b, normalizedSection);
            } else {
                aValue = a.optString("updated_at", a.optString("created_at", ""));
                bValue = b.optString("updated_at", b.optString("created_at", ""));
            }
            int cmp = compareNewestTimestamp(aValue, bValue);
            if (cmp != 0) return cmp;
            cmp = compareNewestTimestamp(a.optString("created_at", ""), b.optString("created_at", ""));
            if (cmp != 0) return cmp;
            return Integer.compare(b.optInt("id", 0), a.optInt("id", 0));
        });
        JSONArray sorted = new JSONArray();
        for (JSONObject row : rows) sorted.put(row);
        return sorted;
    }

    private int compareNewestTimestamp(String a, String b) {
        String left = a == null ? "" : a.trim();
        String right = b == null ? "" : b.trim();
        if (left.equals(right)) return 0;
        if (left.isEmpty()) return 1;
        if (right.isEmpty()) return -1;
        return right.compareTo(left);
    }

    private JSONArray sortAccountSalesRecordsLatestActivityFirst(JSONArray records) {
        ArrayList<JSONObject> rows = new ArrayList<>();
        if (records != null) {
            for (int i = 0; i < records.length(); i++) {
                JSONObject row = records.optJSONObject(i);
                if (row != null) rows.add(row);
            }
        }
        java.util.Collections.sort(rows, (a, b) -> {
            int cmp = compareNewestTimestamp(a.optString("updated_at", ""), b.optString("updated_at", ""));
            if (cmp != 0) return cmp;
            cmp = compareNewestTimestamp(a.optString("created_at", ""), b.optString("created_at", ""));
            if (cmp != 0) return cmp;
            return Integer.compare(b.optInt("id", 0), a.optInt("id", 0));
        });
        JSONArray sorted = new JSONArray();
        for (JSONObject row : rows) sorted.put(row);
        return sorted;
    }

    // v116: Sabitləmə yalnız Hesablar bölməsinin görünüş sırasına təsir edir.
    // Açar sayt + hesab ID-si ilə saxlanılır ki, başqa WordPress bağlantısındakı eyni ID qarışmasın.
    private String accountSalesPinnedRecordKey(JSONObject row) {
        if (row == null) return "";
        String id = row.optString("id", "").trim();
        if (id.isEmpty() || "0".equals(id)) return "";
        String scope = isOnlineMode() ? ("branch-" + prefs.getInt(KEY_REMOTE_BRANCH_ID, 0)) : "local";
        return getAccountSalesSite().trim().toLowerCase(Locale.ROOT) + "|" + scope + "|" + id;
    }

    private Set<String> getAccountSalesPinnedRecordKeys() {
        Set<String> stored = prefs.getStringSet(KEY_ACCOUNT_SALES_PINNED_RECORDS, null);
        return stored == null ? new HashSet<>() : new HashSet<>(stored);
    }

    private boolean isAccountSalesRecordPinned(JSONObject row) {
        String key = accountSalesPinnedRecordKey(row);
        return !key.isEmpty() && getAccountSalesPinnedRecordKeys().contains(key);
    }

    private void setAccountSalesRecordPinned(JSONObject row, boolean pinned) {
        String key = accountSalesPinnedRecordKey(row);
        if (key.isEmpty()) return;
        Set<String> keys = getAccountSalesPinnedRecordKeys();
        if (pinned) keys.add(key);
        else keys.remove(key);
        prefs.edit().putStringSet(KEY_ACCOUNT_SALES_PINNED_RECORDS, keys).apply();
    }

    // Sabit hesablar yuxarıda qalır. Sabitləmə ləğv ediləndə hesab yenidən
    // created_at vaxtına uyğun öz təbii yerinə qayıdır.
    private JSONArray sortAccountSalesAccountsPinnedThenCreated(JSONArray records) {
        ArrayList<JSONObject> rows = new ArrayList<>();
        if (records != null) {
            for (int i = 0; i < records.length(); i++) {
                JSONObject row = records.optJSONObject(i);
                if (row != null) rows.add(row);
            }
        }
        java.util.Collections.sort(rows, (a, b) -> {
            boolean aPinned = isAccountSalesRecordPinned(a);
            boolean bPinned = isAccountSalesRecordPinned(b);
            if (aPinned != bPinned) return aPinned ? -1 : 1;
            int cmp = compareNewestTimestamp(a.optString("created_at", ""), b.optString("created_at", ""));
            if (cmp != 0) return cmp;
            return Integer.compare(b.optInt("id", 0), a.optInt("id", 0));
        });
        JSONArray sorted = new JSONArray();
        for (JSONObject row : rows) sorted.put(row);
        return sorted;
    }

    private JSONArray sortAccountSalesCustomersNewestCreatedFirst(JSONArray customers) {
        ArrayList<JSONObject> rows = new ArrayList<>();
        if (customers != null) {
            for (int i = 0; i < customers.length(); i++) {
                JSONObject row = customers.optJSONObject(i);
                if (row != null) rows.add(row);
            }
        }
        java.util.Collections.sort(rows, (a, b) -> {
            int cmp = compareNewestTimestamp(a.optString("customer_created_at", ""), b.optString("customer_created_at", ""));
            if (cmp != 0) return cmp;
            cmp = compareNewestTimestamp(a.optString("last_sale_date", ""), b.optString("last_sale_date", ""));
            if (cmp != 0) return cmp;
            return a.optString("customer_name", "").compareToIgnoreCase(b.optString("customer_name", ""));
        });
        JSONArray sorted = new JSONArray();
        for (JSONObject row : rows) sorted.put(row);
        return sorted;
    }

    private void clearAccountSalesFilters() {
        accountSalesSelectedTypeFilters.clear();
        accountSalesSelectedConsoleFilters.clear();
    }

    private boolean accountSalesHasActiveFilters() {
        return !accountSalesSelectedTypeFilters.isEmpty() || !accountSalesSelectedConsoleFilters.isEmpty();
    }

    private boolean accountSalesRecordMatchesFilters(JSONObject row) {
        if (row == null) return false;
        if (!accountSalesSelectedTypeFilters.isEmpty()) {
            String type = row.optString("account_type", "").trim();
            if (!accountSalesSelectedTypeFilters.contains(type)) return false;
        }
        if (!accountSalesSelectedConsoleFilters.isEmpty()) {
            String console = row.optString("console", "").trim();
            if (!accountSalesSelectedConsoleFilters.contains(console)) return false;
        }
        return true;
    }

    private ArrayList<String> collectAccountSalesFilterOptions(JSONArray records, String key) {
        LinkedHashSet<String> values = new LinkedHashSet<>();
        if (records != null) {
            for (int i = 0; i < records.length(); i++) {
                JSONObject row = records.optJSONObject(i);
                if (row == null) continue;
                String value = row.optString(key, "").trim();
                if (!value.isEmpty()) values.add(value);
            }
        }
        return new ArrayList<>(values);
    }

    private void showAccountSalesFilterDialog(String section, JSONArray records, Runnable onApplied) {
        if (!isAccountSalesSortableSection(section)) return;
        ArrayList<String> typeOptions = collectAccountSalesFilterOptions(records, "account_type");
        ArrayList<String> consoleOptions = collectAccountSalesFilterOptions(records, "console");
        if (typeOptions.isEmpty() && consoleOptions.isEmpty()) {
            toast("Filtr üçün məlumat tapılmadı.");
            return;
        }

        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(14), dp(10), dp(14), dp(10));
        scroll.addView(box, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        ));

        ArrayList<CheckBox> typeChecks = new ArrayList<>();
        ArrayList<CheckBox> consoleChecks = new ArrayList<>();

        if (!typeOptions.isEmpty()) {
            TextView typeTitle = text("Növ", 14, TEXT, true);
            typeTitle.setPadding(0, 0, 0, dp(6));
            box.addView(typeTitle);
            for (String value : typeOptions) {
                CheckBox cb = new CheckBox(this);
                cb.setText(value);
                cb.setTextColor(TEXT);
                cb.setTextSize(14);
                cb.setChecked(accountSalesSelectedTypeFilters.contains(value));
                box.addView(cb);
                typeChecks.add(cb);
            }
        }

        if (!consoleOptions.isEmpty()) {
            if (!typeOptions.isEmpty()) spacer(box, 10);
            TextView consoleTitle = text("Konsol", 14, TEXT, true);
            consoleTitle.setPadding(0, 0, 0, dp(6));
            box.addView(consoleTitle);
            for (String value : consoleOptions) {
                CheckBox cb = new CheckBox(this);
                cb.setText(value);
                cb.setTextColor(TEXT);
                cb.setTextSize(14);
                cb.setChecked(accountSalesSelectedConsoleFilters.contains(value));
                box.addView(cb);
                consoleChecks.add(cb);
            }
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Filtrlər")
                .setView(scroll)
                .setPositiveButton("Tətbiq et", null)
                .setNeutralButton("Sıfırla", null)
                .setNegativeButton("Bağla", null)
                .create();
        dialog.setOnShowListener(d -> {
            Button apply = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            Button clear = dialog.getButton(AlertDialog.BUTTON_NEUTRAL);
            if (apply != null) {
                apply.setOnClickListener(v -> {
                    accountSalesSelectedTypeFilters.clear();
                    for (CheckBox cb : typeChecks) {
                        if (cb.isChecked()) accountSalesSelectedTypeFilters.add(String.valueOf(cb.getText()).trim());
                    }
                    accountSalesSelectedConsoleFilters.clear();
                    for (CheckBox cb : consoleChecks) {
                        if (cb.isChecked()) accountSalesSelectedConsoleFilters.add(String.valueOf(cb.getText()).trim());
                    }
                    dialog.dismiss();
                    if (onApplied != null) onApplied.run();
                });
            }
            if (clear != null) {
                clear.setOnClickListener(v -> {
                    clearAccountSalesFilters();
                    dialog.dismiss();
                    if (onApplied != null) onApplied.run();
                });
            }
        });
        dialog.show();
    }

    private void renderAccountSalesRecords(LinearLayout host, JSONArray records, String query, JSONObject settings, String section) {
        host.removeAllViews();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int visible = 0;
        for (int i = 0; i < records.length(); i++) {
            JSONObject row = records.optJSONObject(i);
            if (row == null) continue;
            String haystack = row.optString("game_name", "") + " " + row.optString("email", "") + " " +
                    row.optString("customer_name", "") + " " + row.optString("phone", "") + " " +
                    row.optString("secret_code", "") + " " + row.optString("console", "") + " " +
                    row.optString("account_type", "") + " " + row.optString("stock_status", "") + " " +
                    row.optString("rental_remaining_text", "");
            if (!q.isEmpty() && !haystack.toLowerCase(Locale.ROOT).contains(q)) continue;
            if (!accountSalesRecordMatchesFilters(row)) continue;
            visible++;
            host.addView(buildAccountSalesRecordCard(row, settings, section));
        }
        if (visible == 0) {
            host.addView(empty((q.isEmpty() && !accountSalesHasActiveFilters())
                    ? "Hesab yoxdur."
                    : "Axtarışa / filtrə uyğun hesab tapılmadı."));
        }
    }

    private LinearLayout buildAccountSalesRecordCard(JSONObject row, JSONObject settings, String section) {
        LinearLayout c = card();
        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);
        top.setGravity(Gravity.TOP);

        ArrayList<String> cardGames = parseAccountSalesGameSelection(row.optString("game_name", ""));
        LinearLayout gameColumn = new LinearLayout(this);
        gameColumn.setOrientation(LinearLayout.VERTICAL);
        boolean bundleAccount = cardGames.size() > 1;
        boolean mainAccountSection = "accounts".equals(section) || "sold".equals(section) ||
                "unsold".equals(section) || "rental".equals(section) || "customer".equals(section);

        String firstGameName = cardGames.isEmpty() ? row.optString("game_name", "Hesab") : cardGames.get(0);
        LinearLayout firstGameRow = new LinearLayout(this);
        firstGameRow.setOrientation(LinearLayout.HORIZONTAL);
        firstGameRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView firstGameTitle = text(firstGameName, bundleAccount ? 15 : 16, TEXT, true);
        firstGameRow.addView(firstGameTitle, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        // v116: Sabitlənən hesabın kartında pin ikonu həmişə görünsün.
        if ("accounts".equals(section) && isAccountSalesRecordPinned(row)) {
            ImageView pinnedIcon = new ImageView(this);
            pinnedIcon.setImageResource(R.drawable.ic_pin);
            pinnedIcon.setColorFilter(BLUE);
            pinnedIcon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            pinnedIcon.setContentDescription("Sabitlənib");
            LinearLayout.LayoutParams pinLp = new LinearLayout.LayoutParams(dp(21), dp(21));
            pinLp.setMargins(dp(6), 0, 0, 0);
            firstGameRow.addView(pinnedIcon, pinLp);
        }
        gameColumn.addView(firstGameRow, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        if (bundleAccount) {
            spacer(gameColumn, 2);
            for (int gameIndex = 1; gameIndex < cardGames.size(); gameIndex++) {
                TextView gameLine = text(cardGames.get(gameIndex), 15, TEXT, true);
                gameColumn.addView(gameLine, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                if (gameIndex < cardGames.size() - 1) spacer(gameColumn, 2);
            }
        }
        String email = row.optString("email", "").trim();
        String customer = row.optString("customer_name", "").trim();
        String phone = row.optString("phone", "").trim();
        String saleDate = row.optString("sale_date", "").trim();
        String saleDateDisplay = accountSalesDateForDisplay(saleDate);
        String secretCode = row.optString("secret_code", "").trim();
        String stockStatus = row.optString("stock_status", "").trim();
        boolean soldAccount = "Satılıb".equalsIgnoreCase(stockStatus);

        // v109: əsas hesab kartlarında sol sütunun məlumatlarını oyun adının dərhal altında saxla.
        // Beləliklə sağdakı 3-5 sətir sol tərəfdə lazımsız böyük boşluq yaratmır.
        if (mainAccountSection) {
            if (!email.isEmpty()) {
                spacer(gameColumn, 2);
                gameColumn.addView(text((bundleAccount ? "🎁 " : "") + email, 13, MUTED, true));
            }
            // v113: Hesablar və Satılanlar bölmələrində e-mail ilə müştəri sətrini
            // vizual olaraq ayırmaq üçün incə xətt göstərilir.
            if (("accounts".equals(section) || "sold".equals(section)) &&
                    !email.isEmpty() && (!customer.isEmpty() || !phone.isEmpty())) {
                View customerDivider = new View(this);
                customerDivider.setBackgroundColor(Color.parseColor("#D8DDE3"));
                LinearLayout.LayoutParams dividerLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, dp(1));
                dividerLp.setMargins(0, dp(4), 0, dp(4));
                gameColumn.addView(customerDivider, dividerLp);
            }
            if (!customer.isEmpty() || !phone.isEmpty()) {
                gameColumn.addView(text((customer.isEmpty() ? "—" : customer) +
                        (phone.isEmpty() ? "" : "  •  " + phone), 12, TEXT, true));
            }
            // Satılmış hesabın tarixi və Məxfi kodu sağ sütunda, Satılıb statusunun altında göstərilir.
            if (!soldAccount) {
                if (!saleDateDisplay.isEmpty()) {
                    gameColumn.addView(text(saleDateDisplay, 12, MUTED, true));
                }
                if (!secretCode.isEmpty()) {
                    gameColumn.addView(text("Məxfi kod: " + secretCode, 12, TEXT, true));
                }
            }
        }

        LinearLayout.LayoutParams gameLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        gameLp.setMargins(0, 0, dp(6), 0);
        top.addView(gameColumn, gameLp);

        if (mainAccountSection) {
            LinearLayout.LayoutParams metaLp = new LinearLayout.LayoutParams(dp(146), ViewGroup.LayoutParams.WRAP_CONTENT);
            // Sağ kənardan təxminən bir hərflik nəfəs yeri saxlanılır; “Satılmayıb” tam görünür.
            metaLp.setMargins(0, 0, dp(8), 0);
            top.addView(buildAccountSalesPriceMetaColumn(row), metaLp);
        } else {
            String price = row.optString("price_formatted", money(row.optDouble("price", 0)));
            TextView priceView = text(price, 14, GREEN, true);
            priceView.setGravity(Gravity.END | Gravity.TOP);
            top.addView(priceView, new LinearLayout.LayoutParams(dp(112), ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        c.addView(top);

        if (mainAccountSection) {
            // Məlumatlar artıq gameColumn daxilindədir.
        } else if ("customer".equals(section)) {
            StringBuilder customerInfo = new StringBuilder();
            if (bundleAccount) customerInfo.append("🎁 ");
            if (!email.isEmpty()) customerInfo.append(email);
            if (!customer.isEmpty()) {
                if (customerInfo.length() > 0) customerInfo.append("  •  ");
                customerInfo.append(customer);
            }
            if (!phone.isEmpty()) {
                if (customerInfo.length() > 0) customerInfo.append("  •  ");
                customerInfo.append(phone);
            }
            if (!saleDateDisplay.isEmpty()) {
                if (customerInfo.length() > 0) customerInfo.append("  •  ");
                customerInfo.append(saleDateDisplay);
            }
            if (customerInfo.length() > 0) {
                spacer(c, 4);
                c.addView(text(customerInfo.toString(), 12, MUTED, false));
            }
            c.addView(buildAccountSalesMetaLine(row));
        } else {
            c.addView(text((bundleAccount ? "🎁 " : "") + email, 13, MUTED, true));
            if (!customer.isEmpty() || !phone.isEmpty()) {
                c.addView(text((customer.isEmpty() ? "—" : customer) +
                        (phone.isEmpty() ? "" : "  •  " + phone), 12, TEXT, true));
            }
            if (!saleDateDisplay.isEmpty()) c.addView(text(saleDateDisplay, 12, MUTED, false));
            if (!secretCode.isEmpty()) c.addView(text("Məxfi kod: " + secretCode, 12, TEXT, true));
            c.addView(buildAccountSalesMetaLine(row));
        }

        if ("İcarə".equalsIgnoreCase(row.optString("stock_status", "").trim())) {
            String rentalState = row.optString("rental_state", "");
            String rentalText = row.optString("rental_remaining_text", "").trim();
            if (rentalText.isEmpty()) rentalText = "İcarə müddəti göstərilməyib";
            String prefix = "expired".equals(rentalState) ? "⛔ " : ("expiring".equals(rentalState) ? "⚠️ " : "⏳ ");
            int rentalColor = "expired".equals(rentalState) ? ORANGE : ("expiring".equals(rentalState) ? ORANGE : GREEN);
            c.addView(text(prefix + rentalText, 13, rentalColor, true));
            String rentalEnds = accountSalesDateTimeForDisplay(row.optString("rental_ends_at", ""));
            if (!rentalEnds.isEmpty()) c.addView(text("Bitmə: " + rentalEnds, 11, MUTED, false));
        }
        spacer(c, 8);
        installAccountSalesRecordCardActions(c, row, settings, section);
        return c;
    }

    private LinearLayout buildAccountSalesPriceMetaColumn(JSONObject row) {
        LinearLayout column = new LinearLayout(this);
        column.setOrientation(LinearLayout.VERTICAL);
        column.setGravity(Gravity.END | Gravity.TOP);

        String price = row.optString("price_formatted", money(row.optDouble("price", 0)));
        TextView priceView = text(price, 14, GREEN, true);
        priceView.setGravity(Gravity.END);
        column.addView(priceView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String type = row.optString("account_type", "").trim();
        String console = row.optString("console", "").trim();
        String status = row.optString("stock_status", "").trim();

        StringBuilder meta = new StringBuilder();
        if (!type.isEmpty()) meta.append(type);
        if (!console.isEmpty()) {
            if (meta.length() > 0) meta.append(" • ");
            meta.append(console);
        }
        if (meta.length() > 0) {
            TextView metaView = text(meta.toString(), 11, TEXT, true);
            metaView.setGravity(Gravity.END);
            column.addView(metaView, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        if (!status.isEmpty()) {
            TextView statusView = text(status, 13, accountSalesStatusColor(status), true); // v115: status yazıları bütün hesab görünüşlərində +2sp
            statusView.setGravity(Gravity.END);
            column.addView(statusView, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }

        // v109: Satılmış hesabda tarix Satılıb statusunun dərhal altında və qalın göstərilir.
        // Məxfi kod varsa əvvəlki qaydaya uyğun olaraq tarixin altında qalır.
        if ("Satılıb".equalsIgnoreCase(status)) {
            String saleDateDisplay = accountSalesDateForDisplay(row.optString("sale_date", "").trim());
            if (!saleDateDisplay.isEmpty()) {
                TextView dateView = text(saleDateDisplay, 11, TEXT, true);
                dateView.setGravity(Gravity.END);
                column.addView(dateView, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            String secretCode = row.optString("secret_code", "").trim();
            if (!secretCode.isEmpty()) {
                TextView secretView = text("Məxfi kod: " + secretCode, 11, TEXT, true);
                secretView.setGravity(Gravity.END);
                column.addView(secretView, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
        }
        return column;
    }

    private LinearLayout buildAccountSalesInlineMeta(JSONObject row) {
        LinearLayout line = new LinearLayout(this);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);

        String type = row.optString("account_type", "").trim();
        String console = row.optString("console", "").trim();
        String status = row.optString("stock_status", "").trim();

        StringBuilder prefix = new StringBuilder();
        if (!type.isEmpty()) prefix.append(type);
        if (!console.isEmpty()) {
            if (prefix.length() > 0) prefix.append(" • ");
            prefix.append(console);
        }
        if (prefix.length() > 0 && !status.isEmpty()) prefix.append(" • ");

        if (prefix.length() > 0) {
            line.addView(text(prefix.toString(), 11, MUTED, true));
        }
        if (!status.isEmpty()) {
            line.addView(text(status, 13, accountSalesStatusColor(status), true)); // v115: +2sp
        }
        return line;
    }

    private LinearLayout buildAccountSalesMetaLine(JSONObject row) {
        LinearLayout line = new LinearLayout(this);
        line.setOrientation(LinearLayout.HORIZONTAL);
        line.setGravity(Gravity.CENTER_VERTICAL);

        String type = row.optString("account_type", "").trim();
        String console = row.optString("console", "").trim();
        String status = row.optString("stock_status", "").trim();

        StringBuilder prefix = new StringBuilder();
        if (!type.isEmpty()) prefix.append(type);
        if (!console.isEmpty()) {
            if (prefix.length() > 0) prefix.append("  •  ");
            prefix.append(console);
        }
        if (prefix.length() > 0 && !status.isEmpty()) prefix.append("  •  ");

        if (prefix.length() > 0) line.addView(text(prefix.toString(), 12, TEXT, true));
        if (!status.isEmpty()) line.addView(text(status, 14, accountSalesStatusColor(status), true)); // v115: +2sp
        return line;
    }

    private int accountSalesStatusColor(String status) {
        if ("Satılıb".equalsIgnoreCase(status)) return Color.rgb(198, 40, 40);
        if ("Satılmayıb".equalsIgnoreCase(status)) return GREEN;
        if ("İcarə".equalsIgnoreCase(status)) return ORANGE;
        return TEXT;
    }

    private void installAccountSalesRecordCardActions(View card, JSONObject row, JSONObject settings, String section) {
        boolean tapToOpen = "accounts".equals(section) || "sold".equals(section) ||
                "unsold".equals(section) || "rental".equals(section);

        card.setClickable(true);
        card.setFocusable(true);
        card.setOnTouchListener(null);

        if (tapToOpen) {
            card.setOnClickListener(v -> showAccountSalesRecordActions(row, settings, section));
            return;
        }

        final boolean purchase = "customer".equals(section);
        final long delay = purchase ? 2000L : 1000L;
        final Handler holdHandler = new Handler(Looper.getMainLooper());
        final float[] down = new float[2];
        final int moveTolerance = dp(12);
        final Runnable openActions = () -> {
            if (!card.isShown() || !card.hasWindowFocus()) return;
            if (!purchase) {
                showAccountSalesRecordActions(row, settings, section);
                return;
            }
            if (row.optInt("id", 0) <= 0) {
                toast("Alış tapılmadı. Siyahını yeniləyin.");
                return;
            }
            new AlertDialog.Builder(this)
                    .setTitle(row.optString("game_name", "Oyun"))
                    .setItems(new String[]{"Düzənlə"}, (dialog, which) ->
                            showAccountSalesForm(row, settings, "customer"))
                    .setNegativeButton("Ləğv et", null)
                    .show();
        };
        card.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    down[0] = event.getX();
                    down[1] = event.getY();
                    holdHandler.removeCallbacks(openActions);
                    holdHandler.postDelayed(openActions, delay);
                    return true;
                case MotionEvent.ACTION_MOVE:
                    if (Math.abs(event.getX() - down[0]) > moveTolerance || Math.abs(event.getY() - down[1]) > moveTolerance) {
                        holdHandler.removeCallbacks(openActions);
                    }
                    return true;
                case MotionEvent.ACTION_POINTER_DOWN:
                case MotionEvent.ACTION_UP:
                case MotionEvent.ACTION_CANCEL:
                    holdHandler.removeCallbacks(openActions);
                    return true;
                default:
                    return true;
            }
        });
    }

    // v185: Hesab əməliyyatlarını dar telefon ekranında iki-sütunlu göstər.
    // İkinci izahedici mətn yalnız accessibility təsvirində qalır, ekranda yoxdur.
    private LinearLayout accountSalesActionRow(int iconRes, String label, String description, int iconColor, Runnable action) {
        LinearLayout tile = new LinearLayout(this);
        tile.setOrientation(LinearLayout.HORIZONTAL);
        tile.setGravity(Gravity.CENTER_VERTICAL);
        tile.setPadding(dp(7), dp(6), dp(5), dp(6));
        tile.setBackground(bg(Color.rgb(249, 251, 253), 12, BORDER));
        tile.setClickable(true);
        tile.setFocusable(true);
        tile.setContentDescription(label + (description == null || description.trim().isEmpty() ? "" : ". " + description));

        FrameLayout iconBox = new FrameLayout(this);
        iconBox.setBackground(bg(Color.rgb(238, 244, 250), 9, Color.TRANSPARENT));
        ImageView icon = new ImageView(this);
        icon.setImageResource(iconRes);
        icon.setColorFilter(iconColor);
        icon.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        iconBox.addView(icon, new FrameLayout.LayoutParams(dp(18), dp(18), Gravity.CENTER));
        tile.addView(iconBox, new LinearLayout.LayoutParams(dp(29), dp(29)));

        TextView title = text(label, 12, TEXT, true);
        title.setGravity(Gravity.CENTER_VERTICAL);
        title.setMaxLines(2);
        LinearLayout.LayoutParams labelLp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        labelLp.setMargins(dp(6), 0, 0, 0);
        tile.addView(title, labelLp);
        tile.setOnClickListener(v -> action.run());
        return tile;
    }

    // Hər iki əməliyyat bərabər enli bir sətir təşkil edir. Sonuncu təkdirsə
    // sol yarımda qalır; süni boş düymə yaradılmır.
    private void addAccountSalesActionTile(LinearLayout grid, LinearLayout tile) {
        LinearLayout pair = null;
        int rows = grid.getChildCount();
        if (rows > 0) {
            View previous = grid.getChildAt(rows - 1);
            if (previous instanceof LinearLayout && ((LinearLayout) previous).getChildCount() == 1) {
                pair = (LinearLayout) previous;
            }
        }
        if (pair == null) {
            pair = new LinearLayout(this);
            pair.setOrientation(LinearLayout.HORIZONTAL);
            pair.setGravity(Gravity.TOP);
            LinearLayout.LayoutParams pairLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            pairLp.setMargins(0, 0, 0, dp(6));
            grid.addView(pair, pairLp);
        }
        LinearLayout.LayoutParams tileLp = new LinearLayout.LayoutParams(0, dp(44), 1f);
        tileLp.setMargins(dp(3), 0, dp(3), 0);
        pair.addView(tile, tileLp);
    }

    private void showAccountSalesRecordActions(JSONObject row, JSONObject settings, String section) {
        String title = row.optString("game_name", "Hesab").trim();
        if (title.isEmpty()) title = "Hesab";
        boolean accountOrSoldSection = "accounts".equals(section) || "sold".equals(section) || "rental".equals(section);
        boolean unsoldStatus = "Satılmayıb".equalsIgnoreCase(row.optString("stock_status", "").trim());
        boolean detailActions = accountOrSoldSection && !unsoldStatus;

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(15), dp(12), dp(15), dp(10));
        box.setBackground(bg(CARD, 22, Color.TRANSPARENT));

        TextView heading = text(title, 18, TEXT, true);
        box.addView(heading);

        final AlertDialog[] dialogRef = new AlertDialog[1];
        Runnable dismiss = () -> { if (dialogRef[0] != null) dialogRef[0].dismiss(); };
        LinearLayout actionsGrid = new LinearLayout(this);
        actionsGrid.setOrientation(LinearLayout.VERTICAL);
        box.addView(actionsGrid);

        // v116: Hesablar bölməsində hesabı yuxarıda sabit saxlamaq / sabitləməni ləğv etmək.
        if ("accounts".equals(section)) {
            boolean pinned = isAccountSalesRecordPinned(row);
            LinearLayout pin = accountSalesActionRow(R.drawable.ic_pin,
                    pinned ? "Sabitləməni ləğv et" : "Sabitle",
                    pinned ? "Hesabı yaradılma vaxtına uyğun öz yerinə qaytar" : "Hesabı Hesablar siyahısının yuxarısında saxla",
                    pinned ? ORANGE : BLUE, () -> {
                        dismiss.run();
                        setAccountSalesRecordPinned(row, !pinned);
                        toast(pinned ? "Sabitləmə ləğv edildi." : "Hesab sabitləndi.");
                        showAccountSales("accounts");
                    });
            addAccountSalesActionTile(actionsGrid, pin);
        }

        boolean unsoldSection = ("unsold".equals(section) || "accounts".equals(section)) && unsoldStatus;
        if (unsoldSection) {
            LinearLayout sell = accountSalesActionRow(android.R.drawable.ic_menu_send,
                    "Sat", "Müştəri məlumatlarını daxil edib hesabı sat", GREEN, () -> {
                        dismiss.run();
                        showAccountSalesFormForStatus(row, settings, "Satılıb", section);
                    });
            addAccountSalesActionTile(actionsGrid, sell);

            LinearLayout rent = accountSalesActionRow(android.R.drawable.ic_menu_recent_history,
                    "İcarə ver", "Müddət seçib hesabı icarəyə ver", ORANGE, () -> {
                        dismiss.run();
                        showAccountSalesFormForStatus(row, settings, "İcarə", section);
                    });
            addAccountSalesActionTile(actionsGrid, rent);
        }

        boolean soldSection = "sold".equals(section) && "Satılıb".equalsIgnoreCase(row.optString("stock_status", "").trim());
        if (soldSection) {
            LinearLayout copy = accountSalesActionRow(android.R.drawable.ic_menu_add,
                    "Kopyala", "Eyni hesabı müştəri və satış tarixi boş Satılmayan kimi yarat", BLUE, () -> {
                        dismiss.run();
                        confirmCopyAccountSaleAsUnsold(row, section);
                    });
            addAccountSalesActionTile(actionsGrid, copy);
        }

        boolean rentalSectionAccount = "rental".equals(section)
                && "İcarə".equalsIgnoreCase(row.optString("stock_status", "").trim());
        if (rentalSectionAccount) {
            LinearLayout returned = accountSalesActionRow(android.R.drawable.ic_menu_revert,
                    "Təhvil aldım", "İcarəni bağla və hesabı Satılmayıb-a qaytar", GREEN, () -> {
                        dismiss.run();
                        confirmAccountSalesRentalReturned(row, section);
                    });
            addAccountSalesActionTile(actionsGrid, returned);
        }

        LinearLayout edit = accountSalesActionRow(android.R.drawable.ic_menu_edit,
                "Düzənlə", "Hesab məlumatlarını dəyiş", BLUE, () -> {
                    dismiss.run();
                    showAccountSalesForm(row, settings, section);
                });
        addAccountSalesActionTile(actionsGrid, edit);

        if (detailActions) {
            LinearLayout detail = accountSalesActionRow(android.R.drawable.ic_menu_info_details,
                    "Ətraflı məlumat", "Bütün hesab məlumatlarına bax", GREEN, () -> {
                        dismiss.run();
                        showAccountSalesRecordDetail(row);
                    });
            addAccountSalesActionTile(actionsGrid, detail);

            LinearLayout send = accountSalesActionRow(android.R.drawable.ic_menu_send,
                    "Məlumatı göndər", "WhatsApp ilə müştəriyə göndər", Color.rgb(31, 154, 92), () -> {
                        dismiss.run();
                        sendAccountSalesInfoWhatsApp(row);
                    });
            addAccountSalesActionTile(actionsGrid, send);
        }

        if (!"rental".equals(section)) {
            LinearLayout delete = accountSalesActionRow(android.R.drawable.ic_menu_delete,
                    "Sil", "Hesabı 30 günlük zibil qutusuna köçür", Color.rgb(190, 55, 55), () -> {
                        dismiss.run();
                        confirmDeleteAccountSale(row, section);
                    });
            addAccountSalesActionTile(actionsGrid, delete);
        }

        if ("accounts".equals(section)) {
            LinearLayout psApp = accountSalesActionRow(android.R.drawable.ic_menu_share,
                    "PS App giriş", "E-maili kopyala və PlayStation App-i aç", BLUE, () -> {
                        dismiss.run();
                        openPlayStationAppForAccount(row);
                    });
            addAccountSalesActionTile(actionsGrid, psApp);
        }

        boolean demoSection = "accounts".equals(section) || "sold".equals(section) || "unsold".equals(section);
        if (demoSection) {
            LinearLayout demo = accountSalesActionRow(android.R.drawable.ic_media_play,
                    "Demo izlə", "YouTube-da oyunun videosunu axtar", Color.rgb(229, 57, 53), () -> {
                        dismiss.run();
                        showAccountSalesDemoChooser(row);
                    });
            addAccountSalesActionTile(actionsGrid, demo);
        }

        // v185: e-poçta bağlı digər hesablar standart hesab kartları kimi
        // əməliyyat düymələrinin ALTINDA göstərilir və kliklə açılır.
        final String linkedEmail = row.optString("email", "").trim();
        final int selectedAccountId = row.optInt("id", 0);
        final boolean showLinkedVersions = !linkedEmail.isEmpty()
                && !normalizeAccountSalesCreateType(row.optString("account_type", "")).isEmpty();
        LinearLayout linkedVersionsHost = null;
        if (showLinkedVersions) {
            spacer(box, 8);
            box.addView(text("🔗 Bu e-poçta bağlı digər hesablar", 14, TEXT, true));
            TextView emailLabel = text(linkedEmail, 12, MUTED, false);
            emailLabel.setPadding(0, dp(2), 0, dp(5));
            box.addView(emailLabel);
            linkedVersionsHost = new LinearLayout(this);
            linkedVersionsHost.setOrientation(LinearLayout.VERTICAL);
            linkedVersionsHost.addView(text("Bağlı hesablar yoxlanılır...", 12, MUTED, false));
            box.addView(linkedVersionsHost);
        }

        TextView close = text("Bağla", 14, BLUE, true);
        close.setGravity(Gravity.CENTER);
        close.setPadding(0, dp(12), 0, dp(2));
        close.setClickable(true);
        close.setOnClickListener(v -> dismiss.run());
        box.addView(close);

        // v183: çoxlu əməliyyat və bağlı Universal statusları kiçik telefon ekranında
        // kəsilməsin deyə dialogun məzmunu aşağı-yuxarı sürüşdürülə bilir.
        ScrollView actionsScroll = new ScrollView(this);
        actionsScroll.setFillViewport(false);
        actionsScroll.addView(box, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        AlertDialog dialog = new AlertDialog.Builder(this).setView(actionsScroll).create();
        dialogRef[0] = dialog;
        dialog.setOnShowListener(d -> {
            Window window = dialog.getWindow();
            if (window != null) window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        });
        dialog.show();
        if (showLinkedVersions && linkedVersionsHost != null) {
            loadAccountSalesLinkedUniversalVersions(linkedEmail, selectedAccountId, linkedVersionsHost, dialog, settings);
        }
    }

    // v184: server cavabındakı bütün stock_status-lar toxunulmadan qalır.
    // Yalnız eyni e-poçt + uyğun növ əsas götürülür; seçilən ID təkrar göstərilmir.
    private JSONArray accountSalesLinkedUniversalRows(JSONArray records, String email, String type) {
        JSONArray matches = new JSONArray();
        String wantedEmail = email == null ? "" : email.trim();
        if (wantedEmail.isEmpty() || records == null) return matches;
        for (int i = 0; i < records.length(); i++) {
            JSONObject candidate = records.optJSONObject(i);
            if (candidate == null) continue;
            if (!wantedEmail.equalsIgnoreCase(candidate.optString("email", "").trim())) continue;
            if (!type.equals(normalizeAccountSalesCreateType(candidate.optString("account_type", "")))) continue;
            matches.put(candidate);
        }
        return matches;
    }

    private int countAccountSalesOtherLinkedRows(JSONArray records, String email, int selectedId) {
        int count = 0;
        for (String kind : new String[]{"Online", "Universal PS5", "Universal PS4"}) {
            JSONArray rows = accountSalesLinkedUniversalRows(records, email, kind);
            for (int i = 0; i < rows.length(); i++) {
                JSONObject row = rows.optJSONObject(i);
                if (row != null && (selectedId <= 0 || row.optInt("id", 0) != selectedId)) count++;
            }
        }
        return count;
    }

    private void renderAccountSalesLinkedUniversalVersions(LinearLayout host, JSONArray records,
            String email, int selectedId, boolean serverConfirmed, JSONObject settings, AlertDialog parentDialog) {
        host.removeAllViews();
        int rendered = 0;
        for (String kind : new String[]{"Online", "Universal PS5", "Universal PS4"}) {
            JSONArray matches = accountSalesLinkedUniversalRows(records, email, kind);
            int typeRendered = 0;
            for (int i = 0; i < matches.length(); i++) {
                JSONObject variant = matches.optJSONObject(i);
                if (variant == null || (selectedId > 0 && variant.optInt("id", 0) == selectedId)) continue;
                // Əsas Hesablar siyahısı ilə EYNİ kart; ayrıca mini-status dizaynı yoxdur.
                // Status hər variantın özündən alınır, satılan və icarədə olan gizlədilmir.
                LinearLayout cardView = buildAccountSalesRecordCard(variant, settings, "accounts");
                String variantStatus = variant.optString("stock_status", "").trim();
                String actionSection = "Satılıb".equalsIgnoreCase(variantStatus) ? "sold"
                        : ("İcarə".equalsIgnoreCase(variantStatus) ? "rental" : "accounts");
                cardView.setOnTouchListener(null);
                cardView.setOnClickListener(v -> {
                    if (parentDialog != null && parentDialog.isShowing()) parentDialog.dismiss();
                    // Satılmamış variant üçün həmin variantın öz ID-si ilə Sat / İcarə ver.
                    showAccountSalesRecordActions(variant, settings, actionSection);
                });
                host.addView(cardView);
                spacer(host, 4);
                rendered++;
                typeRendered++;
            }
            if (typeRendered == 0 && !"Online".equals(kind)) {
                host.addView(text("🕹️ " + kind + " — qeyd tapılmadı", 12, MUTED, false));
                spacer(host, 4);
            }
        }
        if (rendered == 0 && serverConfirmed) {
            host.addView(text("Bu e-poçta bağlı başqa hesab tapılmadı.", 12, MUTED, false));
        }
    }

    private void loadAccountSalesLinkedUniversalVersions(String email, int selectedId,
            LinearLayout host, AlertDialog dialog, JSONObject settings) {
        // v184: Əsas Hesablar ekranının təzə GET /overview cavabı artıq yaddaşdadır;
        // popupda nəticəni dərhal göstər, server yenilənməsini ayrıca et.
        JSONArray cached = accountSalesEmailAccounts;
        boolean hasCached = countAccountSalesOtherLinkedRows(cached, email, selectedId) > 0;
        if (hasCached) renderAccountSalesLinkedUniversalVersions(host, cached, email, selectedId, false, settings, dialog);
        io.execute(() -> {
            JSONArray records = null;
            String error = null;
            try {
                // Dəqiq e-poçt üzrə xüsusi "search" filteri köhnə serverlərdə
                // eyni-növlü bütün hesabları qaytarmaya bilər. Hesablar ekranı
                // ilə eyni tam overview-dan lokal e-poçt filtiri tətbiq edilir.
                JSONObject response = accountSalesRequest(getAccountSalesSite(),
                        "/overview?section=accounts", "GET", null, loadAccountSalesApiKey());
                records = response.optJSONArray("records");
                if (records == null) error = "Hesabların siyahısı serverdən alınmadı.";
            } catch (Exception ex) {
                error = accountSalesErrorMessage(ex);
            }
            final JSONArray loaded = records;
            final String message = error;
            runOnUiThread(() -> {
                if (isFinishing() || isDestroyed() || dialog == null || !dialog.isShowing()) return;
                if (message == null && loaded != null) {
                    accountSalesEmailAccounts = loaded;
                    renderAccountSalesLinkedUniversalVersions(host, loaded, email, selectedId, true, settings, dialog);
                } else if (!hasCached) {
                    host.removeAllViews();
                    host.addView(text("Bağlı hesablar yüklənmədi: " + message,
                            12, Color.rgb(181, 55, 55), false));
                } else {
                    host.addView(text("Yenilənmə alınmadı; əvvəl yüklənmiş siyahı göstərilir.",
                            11, MUTED, false));
                }
            });
        });
    }

    private void openPlayStationAppForAccount(JSONObject row) {
        String email = row == null ? "" : row.optString("email", "").trim();
        if (email.isEmpty()) {
            toast("Hesabın e-mail məlumatı yoxdur.");
            return;
        }

        try {
            android.content.ClipboardManager clipboard =
                    (android.content.ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            if (clipboard != null) {
                clipboard.setPrimaryClip(android.content.ClipData.newPlainText("PSN e-mail", email));
            }
        } catch (Exception ignored) {
        }

        try {
            Intent launch = getPackageManager().getLaunchIntentForPackage("com.scee.psxandroid");
            if (launch != null) {
                launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(launch);
                toast("E-mail kopyalandı. PS App giriş xanasına yapışdır.");
                return;
            }
        } catch (Exception ignored) {
        }

        toast("PlayStation App tapılmadı.");
        try {
            Intent market = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=com.scee.psxandroid"));
            startActivity(market);
            return;
        } catch (Exception ignored) {
        }

        try {
            Intent web = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://play.google.com/store/apps/details?id=com.scee.psxandroid"));
            startActivity(web);
        } catch (Exception e) {
            toast("PlayStation App açıla bilmədi.");
        }
    }

    private void showAccountSalesDemoChooser(JSONObject row) {
        ArrayList<String> games = parseAccountSalesGameSelection(row == null ? "" : row.optString("game_name", ""));
        if (games.isEmpty()) {
            toast("Oyun adı tapılmadı.");
            return;
        }

        if (games.size() == 1) {
            openAccountSalesYouTubeSearch(games.get(0));
            return;
        }

        String[] items = games.toArray(new String[0]);
        new AlertDialog.Builder(this)
                .setTitle("Demo izlə")
                .setItems(items, (dialog, which) -> {
                    if (which >= 0 && which < games.size()) {
                        openAccountSalesYouTubeSearch(games.get(which));
                    }
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private void openAccountSalesYouTubeSearch(String gameName) {
        String clean = gameName == null ? "" : gameName.trim();
        if (clean.isEmpty()) {
            toast("Oyun adı tapılmadı.");
            return;
        }

        String query = clean + " gameplay";
        try {
            Intent appIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("vnd.youtube://results?search_query=" + Uri.encode(query)));
            appIntent.setPackage("com.google.android.youtube");
            startActivity(appIntent);
            return;
        } catch (Exception ignored) {
        }

        try {
            Intent webIntent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.youtube.com/results?search_query=" + Uri.encode(query)));
            startActivity(webIntent);
        } catch (Exception e) {
            toast("YouTube açılmadı.");
        }
    }

    private void showAccountSalesRecordDetail(JSONObject row) {
        ScrollView scroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(10), dp(18), dp(12));
        scroll.addView(box, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        ArrayList<String> games = parseAccountSalesGameSelection(row.optString("game_name", ""));
        if (games.size() > 1) {
            StringBuilder bundle = new StringBuilder();
            for (int i = 0; i < games.size(); i++) {
                if (i > 0) bundle.append("\n");
                bundle.append("• ").append(games.get(i));
            }
            addAccountSalesDetailField(box, "🎁", "Bundle oyunları", bundle.toString());
        } else {
            String gameName = games.isEmpty() ? row.optString("game_name", "") : games.get(0);
            addAccountSalesDetailField(box, "🎮", "Oyun", gameName);
        }
        addAccountSalesDetailField(box, "📧", "E-mail", row.optString("email", ""));
        addAccountSalesDetailField(box, "🔐", "Məxfi kod", row.optString("secret_code", ""));
        addAccountSalesDetailField(box, "🏷️", "Növ", row.optString("account_type", ""));
        addAccountSalesDetailField(box, "🕹️", "Konsol", row.optString("console", ""));
        addAccountSalesDetailField(box, "💰", "Qiymət", row.optString("price_formatted", money(row.optDouble("price", 0))));
        addAccountSalesDetailField(box, "👤", "Müştəri", row.optString("customer_name", ""));
        addAccountSalesDetailField(box, "📱", "Telefon", row.optString("phone", ""));
        addAccountSalesDetailField(box, "📅", "Satış tarixi", accountSalesDateForDisplay(row.optString("sale_date", "")));
        addAccountSalesDetailField(box, "📦", "Status", row.optString("stock_status", ""));
        if ("İcarə".equalsIgnoreCase(row.optString("stock_status", "").trim())) {
            addAccountSalesDetailField(box, "⏱️", "İcarə müddəti", row.optString("rental_duration_label", ""));
            addAccountSalesDetailField(box, "▶️", "İcarə başlanıb", accountSalesDateTimeForDisplay(row.optString("rental_started_at", "")));
            addAccountSalesDetailField(box, "🏁", "İcarə bitir", accountSalesDateTimeForDisplay(row.optString("rental_ends_at", "")));
            addAccountSalesDetailField(box, "⏳", "Qalan müddət", row.optString("rental_remaining_text", ""));
        }
        addAccountSalesDetailField(box, "🆔", "Hesab ID", String.valueOf(row.optInt("id", 0)));
        addAccountSalesDetailField(box, "🕒", "Yaradılıb", accountSalesDateTimeForDisplay(row.optString("created_at", "")));
        addAccountSalesDetailField(box, "♻️", "Son dəyişiklik", accountSalesDateTimeForDisplay(row.optString("updated_at", "")));

        new AlertDialog.Builder(this)
                .setTitle("Ətraflı məlumat")
                .setView(scroll)
                .setPositiveButton("Bağla", null)
                .show();
    }

    private void addAccountSalesDetailField(LinearLayout box, String icon, String label, String value) {
        String clean = value == null ? "" : value.trim();
        if (clean.isEmpty()) clean = "—";
        TextView line = text(icon + "  " + label + ": " + clean, 14, TEXT, false);
        line.setPadding(0, dp(6), 0, dp(6));
        box.addView(line, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    private String accountSalesDateTimeForDisplay(String value) {
        String clean = value == null ? "" : value.trim();
        if (clean.length() >= 10 && clean.charAt(4) == '-' && clean.charAt(7) == '-') {
            String date = clean.substring(8, 10) + "-" + clean.substring(5, 7) + "-" + clean.substring(0, 4);
            return clean.length() > 10 ? date + clean.substring(10) : date;
        }
        return clean;
    }

    private static CharSequence filterAccountPhoneSpaces(CharSequence source, int start, int end) {
        String input = source.subSequence(start, end).toString();
        String compact = input.replaceAll("[\\s\\p{Z}\\u0085\\u200B\\uFEFF]+", "");
        return compact.equals(input) ? null : compact;
    }

    private void installAccountPhoneSpacing(EditText field) {
        android.text.InputFilter[] old = field.getFilters();
        android.text.InputFilter[] filters = new android.text.InputFilter[old.length + 1];
        filters[0] = (src, start, end, dest, from, to) -> filterAccountPhoneSpaces(src, start, end);
        System.arraycopy(old, 0, filters, 1, old.length);
        field.setFilters(filters);
    }

    // Normalize on submit, never while typing a partial country code or number.
    private String accountSalesPhone(String value) {
        String raw = value == null ? "" : value.trim();
        String clean = raw.replaceAll("[\\s().\\p{Zs}-]+", "");
        if (clean.startsWith("00")) clean = "+" + clean.substring(2);
        if (clean.startsWith("+")) return clean;
        return clean.matches("[0-9]+") ? normalizeAzerbaijanPhone(clean) : raw;
    }

    private void sendAccountSalesInfoWhatsApp(JSONObject row) {
        String phone = accountSalesPhone(row.optString("phone", "")).replaceAll("[^0-9]", "");
        if (phone.isEmpty()) {
            toast("Bu hesab üçün müştəri telefon nömrəsi yoxdur.");
            return;
        }

        String customer = row.optString("customer_name", "").trim();
        ArrayList<String> games = parseAccountSalesGameSelection(row.optString("game_name", ""));
        StringBuilder message = new StringBuilder();
        message.append("🎮 *OYUN HESABI MƏLUMATLARI*\n\n");
        message.append("👤 *Müştəri:* ").append(customer.isEmpty() ? "—" : customer).append("\n");
        message.append("📱 *Telefon:* ").append(row.optString("phone", "—")).append("\n");
        if (games.size() > 1) {
            message.append("🎁 *Bundle oyunları:*\n");
            for (String game : games) message.append("🎮 ").append(game).append("\n");
        } else {
            String gameName = games.isEmpty() ? row.optString("game_name", "—") : games.get(0);
            message.append("🎮 *Oyun:* ").append(gameName).append("\n");
        }
        message.append("📧 *E-mail:* ").append(row.optString("email", "—")).append("\n");
        String password = row.optString("account_password", "");
        if (!password.isEmpty()) message.append("🔑 *Şifrə:* ").append(password).append("\n");
        // v182: Məlumatı göndər — yalnız bu hesaba məxsus, doldurulmuş Məxfi kodu
        // müştəriyə WhatsApp mesajında göstər. Boş kod üçün heç bir sətir əlavə etmə.
        String secretCode = row.optString("secret_code", "").trim();
        if (!secretCode.isEmpty()) {
            message.append("🔐 *Məxfi kod:* ").append(secretCode).append("\n");
        }
        message.append("🏷️ *Növ:* ").append(row.optString("account_type", "—")).append("\n");
        message.append("🕹️ *Konsol:* ").append(row.optString("console", "—")).append("\n");
        message.append("💰 *Qiymət:* ").append(row.optString("price_formatted", money(row.optDouble("price", 0)))).append("\n");
        String saleDate = accountSalesDateForDisplay(row.optString("sale_date", ""));
        if (!saleDate.isEmpty()) message.append("📅 *Satış tarixi:* ").append(saleDate).append("\n");
        message.append("📦 *Status:* ").append(row.optString("stock_status", "—")).append("\n");
        if ("İcarə".equalsIgnoreCase(row.optString("stock_status", "").trim())) {
            message.append("⏱️ *İcarə müddəti:* ").append(row.optString("rental_duration_label", "—")).append("\n");
            message.append("🏁 *İcarə bitir:* ").append(accountSalesDateTimeForDisplay(row.optString("rental_ends_at", ""))).append("\n");
            message.append("⏳ *Qalan:* ").append(row.optString("rental_remaining_text", "—")).append("\n");
        }
        message.append("🆔 *Hesab ID:* ").append(row.optInt("id", 0)).append("\n");
        message.append("\n🎮 *Marakana Game Center*");

        openWhatsAppChooser(phone, message.toString(), !password.isEmpty());
    }

    private void confirmAccountSalesRentalReturned(JSONObject row, String sourceSection) {
        String title = row.optString("game_name", "Hesab").trim();
        if (title.isEmpty()) title = "Hesab";
        new AlertDialog.Builder(this)
                .setTitle("Təhvil aldım")
                .setMessage(title + " hesabının icarəsi bağlansın və Satılmayıb bölməsinə qaytarılsın?")
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Təhvil aldım", (d, w) -> returnAccountSalesRentalToUnsold(row, sourceSection))
                .show();
    }

    private void returnAccountSalesRentalToUnsold(JSONObject row, String sourceSection) {
        JSONObject payload = new JSONObject();
        try {
            payload.put("id", row.optInt("id", 0));
            payload.put("game_name", row.optString("game_name", ""));
            payload.put("game_ids", accountSalesGameIdsForSelection(row.optString("game_name", "")));
            payload.put("account_type", row.optString("account_type", "Online"));
            payload.put("email", row.optString("email", ""));
            payload.put("price", String.valueOf(row.optDouble("price", 0)));
            payload.put("console", row.optString("console", "PS5"));
            payload.put("customer_name", "");
            payload.put("phone", "");
            payload.put("sale_date", "");
            String paymentType = row.optString("payment_type", "Nağd").trim();
            payload.put("payment_type", paymentType.isEmpty() ? "Nağd" : paymentType);
            payload.put("stock_status", "Satılmayıb");
            payload.put("rental_duration_value", "0");
            payload.put("rental_duration_unit", "day");
        } catch (Exception ignored) {}

        postAccountSalesJson("/save", payload, result -> {
            toast("Hesab təhvil alındı və Satılmayanlara qaytarıldı.");
            showAccountSales(accountSalesReturnSection(sourceSection));
        });
    }

    private void confirmCopyAccountSaleAsUnsold(JSONObject row, String sourceSection) {
        String title = row.optString("game_name", "Hesab").trim();
        if (title.isEmpty()) title = "Hesab";
        new AlertDialog.Builder(this)
                .setTitle("Hesabı kopyala")
                .setMessage(title + " hesabının Satılmayan nüsxəsi yaradılsın?\n\nMüştəri məlumatları, satış tarixi və Məxfi kod boş qalacaq. Yeni nüsxənin Məxfi kodunu Sat və ya Düzənlə ekranından ayrıca təyin edə bilərsən.")
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Kopyala", (d, w) -> copyAccountSaleAsUnsold(row, sourceSection))
                .show();
    }

    private void copyAccountSaleAsUnsold(JSONObject row, String sourceSection) {
        try {
            JSONObject payload = new JSONObject();
            String gameName = row.optString("game_name", "");
            payload.put("game_name", gameName);
            payload.put("game_ids", accountSalesGameIdsForSelection(gameName));
            payload.put("email", row.optString("email", ""));
            payload.put("price", row.optDouble("price", 0));
            payload.put("console", row.optString("console", "PS5"));

            JSONArray accountTypes = new JSONArray();
            String copyType = row.optString("account_type", "Online");
            accountTypes.put(copyType);
            payload.put("account_types", accountTypes);
            JSONObject copySecretCodes = new JSONObject();
            copySecretCodes.put(copyType, "");
            payload.put("secret_codes", copySecretCodes);
            payload.put("secret_code", "");

            postAccountSalesJson("/create-accounts", payload, result -> {
                int created = result.optInt("created_count", 1);
                if (created > 0) {
                    toast("Hesabın Satılmayan nüsxəsi yaradıldı.");
                    showAccountSales(accountSalesReturnSection(sourceSection));
                } else {
                    toast("Hesab kopyalana bilmədi.");
                }
            });
        } catch (Exception ex) {
            toast("Hesab kopyalana bilmədi: " + ex.getMessage());
        }
    }

    private void confirmDeleteAccountSale(JSONObject row, String sourceSection) {
        String title = row.optString("game_name", "Hesab");
        new AlertDialog.Builder(this)
                .setTitle("Zibil qutusuna köçür")
                .setMessage(title + " zibil qutusuna köçürülsün?\n\nHesab 30 gün ərzində geri qaytarıla bilər.")
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Sil", (d, w) -> {
                    JSONObject payload = new JSONObject();
                    try { payload.put("id", row.optInt("id", 0)); } catch (Exception ignored) {}
                    postAccountSalesJson("/delete", payload, result -> {
                        toast("Hesab zibil qutusuna köçürüldü.");
                        returnToAccountSalesSource(sourceSection);
                    });
                }).show();
    }

    private void showAccountSalesTrash() {
        ScrollView sv = screenWithBody("Zibil qutusu", true, () -> showAccountSales("accounts"), this::showAccountSalesTrash);
        LinearLayout body = scrollBody(sv);

        LinearLayout info = card();
        info.addView(text("🗑 Zibil qutusu", 18, TEXT, true));
        TextView note = text("Silinən hesablar burada 30 gün saxlanılır. 30 gün tamam olduqda server onları avtomatik birdəfəlik silir.", 12, MUTED, false);
        note.setPadding(0, dp(5), 0, 0);
        info.addView(note);
        body.addView(info);

        EditText search = input("Silinən hesabları oyun, e-mail və ya məxfi kodla axtar");
        body.addView(search);
        spacer(body, 10);

        LinearLayout host = new LinearLayout(this);
        host.setOrientation(LinearLayout.VERTICAL);
        host.addView(empty("Zibil qutusu yüklənir..."));
        body.addView(host);

        loadAccountSalesJson("/trash", result -> {
            JSONArray records = result.optJSONArray("records");
            final JSONArray trashRecords = records == null ? new JSONArray() : records;
            Runnable render = () -> renderAccountSalesTrash(host, trashRecords, search.getText().toString());
            search.addTextChangedListener(new SimpleTextWatcher(render));
            render.run();
        }, message -> {
            host.removeAllViews();
            host.addView(empty(message));
        });
    }

    private void renderAccountSalesTrash(LinearLayout host, JSONArray records, String query) {
        host.removeAllViews();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int shown = 0;
        for (int i = 0; i < records.length(); i++) {
            JSONObject row = records.optJSONObject(i);
            if (row == null) continue;
            String haystack = (row.optString("game_name", "") + " " + row.optString("email", "") + " "
                    + row.optString("customer_name", "") + " " + row.optString("phone", "") + " "
                    + row.optString("secret_code", "")).toLowerCase(Locale.ROOT);
            if (!q.isEmpty() && !haystack.contains(q)) continue;
            shown++;

            LinearLayout c = card();
            LinearLayout top = new LinearLayout(this);
            top.setOrientation(LinearLayout.HORIZONTAL);
            TextView title = text(row.optString("game_name", "Hesab"), 15, TEXT, true);
            top.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            TextView price = text(row.optString("price_formatted", money(row.optDouble("price", 0))), 13, GREEN, true);
            top.addView(price);
            c.addView(top);

            String email = row.optString("email", "");
            if (!email.isEmpty()) c.addView(text(email, 12, MUTED, true));
            c.addView(text(row.optString("account_type", "") + "  •  " + row.optString("console", "") + "  •  " + row.optString("stock_status", ""), 12, TEXT, true));

            String deletedAt = accountSalesDateTimeForDisplay(row.optString("deleted_at", ""));
            int days = row.optInt("trash_days_remaining", 0);
            TextView deleted = text("Silinib: " + (deletedAt.isEmpty() ? "—" : deletedAt) + "  •  Qalan: " + days + " gün", 12, Color.rgb(190, 55, 55), true);
            deleted.setPadding(0, dp(4), 0, 0);
            c.addView(deleted);
            c.setClickable(true);
            c.setOnClickListener(v -> showAccountSalesTrashActions(row));
            host.addView(c);
        }
        if (shown == 0) host.addView(empty(q.isEmpty() ? "Zibil qutusu boşdur." : "Axtarışa uyğun silinmiş hesab tapılmadı."));
    }

    private void showAccountSalesTrashActions(JSONObject row) {
        String title = row.optString("game_name", "Hesab");
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setItems(new String[]{"↩ Geri yüklə", "🗑 Birdəfəlik sil"}, (dialog, which) -> {
                    if (which == 0) confirmAccountSalesTrashRestore(row);
                    else confirmAccountSalesTrashPermanentDelete(row);
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private void confirmAccountSalesTrashRestore(JSONObject row) {
        new AlertDialog.Builder(this)
                .setTitle("Hesabı geri yüklə")
                .setMessage(row.optString("game_name", "Hesab") + " əvvəlki məlumatları ilə geri qaytarılsın?")
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Geri yüklə", (d, w) -> {
                    JSONObject payload = new JSONObject();
                    try { payload.put("id", row.optInt("id", 0)); } catch (Exception ignored) {}
                    postAccountSalesJson("/trash/restore", payload, result -> {
                        toast("Hesab geri yükləndi.");
                        showAccountSalesTrash();
                    });
                }).show();
    }

    private void confirmAccountSalesTrashPermanentDelete(JSONObject row) {
        new AlertDialog.Builder(this)
                .setTitle("Birdəfəlik sil")
                .setMessage(row.optString("game_name", "Hesab") + " birdəfəlik silinsin? Bu əməliyyatı geri qaytarmaq mümkün deyil.")
                .setNegativeButton("Xeyr", null)
                .setPositiveButton("Birdəfəlik sil", (d, w) -> {
                    JSONObject payload = new JSONObject();
                    try { payload.put("id", row.optInt("id", 0)); } catch (Exception ignored) {}
                    postAccountSalesJson("/trash/delete", payload, result -> {
                        toast("Hesab birdəfəlik silindi.");
                        showAccountSalesTrash();
                    });
                }).show();
    }

    private void showAccountSalesFormForStatus(JSONObject record, JSONObject settings, String preferredStatus, String sourceSection) {
        JSONObject prepared = record;
        try {
            prepared = new JSONObject(record == null ? "{}" : record.toString());
            String previousStatus = prepared.optString("stock_status", "").trim();
            prepared.put("stock_status", preferredStatus == null ? "" : preferredStatus);

            // Satılmayan stokdan Sat / İcarə ver axını həmişə təmiz müştəri sahələri ilə başlayır.
            if ("Satılmayıb".equalsIgnoreCase(previousStatus)) {
                prepared.put("customer_name", "");
                prepared.put("phone", "");
                prepared.put("sale_date", "");
                prepared.put("rental_duration_value", 0);
                prepared.put("rental_duration_unit", "day");
                // v150: Satılmayan stokdan yeni Sat / İcarə ver əməliyyatı açılırsa
                // qiymət və satış tarixi operator tərəfindən sıfırdan daxil edilir.
                prepared.put("_fresh_transaction", true);
            }
        } catch (Exception ignored) {}
        showAccountSalesTransactionForm(prepared, settings, preferredStatus, sourceSection);
    }

    private void keepAccountSalesFieldVisible(ScrollView scroll, View field) {
        if (scroll == null || field == null) return;
        field.setOnFocusChangeListener((v, hasFocus) -> {
            if (!hasFocus) return;
            v.postDelayed(() -> {
                try {
                    android.graphics.Rect rect = new android.graphics.Rect();
                    v.getDrawingRect(rect);
                    rect.top = Math.max(0, rect.top - dp(24));
                    rect.bottom += dp(180);
                    v.requestRectangleOnScreen(rect, true);
                } catch (Exception ignored) {}
            }, 220);
        });
    }

    private void showAccountSalesTransactionForm(JSONObject record, JSONObject settings, String preferredStatus, String sourceSection) {
        final boolean rental = "İcarə".equals(preferredStatus);
        final boolean sold = "Satılıb".equals(preferredStatus);
        String screenTitle = rental ? "Hesabı icarəyə ver" : "Hesabı sat";
        final String returnSection = accountSalesReturnSection(sourceSection);
        ScrollView sv = screenWithBody(screenTitle, true, () -> showAccountSales(returnSection));
        LinearLayout body = scrollBody(sv);

        TextView infoTitle = text("Hesab məlumatları", 15, TEXT, true);
        body.addView(infoTitle);
        spacer(body, 6);

        // Satışda Məxfi kod istəyə bağlı redaktə olunur; qalan oyun-hesab məlumatları yalnız görünüşdür.
        LinearLayout info = card();
        ArrayList<String> games = parseAccountSalesGameSelection(record.optString("game_name", ""));
        if (games.size() > 1) {
            StringBuilder bundle = new StringBuilder();
            for (int i = 0; i < games.size(); i++) {
                if (i > 0) bundle.append("\n");
                bundle.append("• ").append(games.get(i));
            }
            addAccountSalesDetailField(info, "🎁", "Bundle oyunları", bundle.toString());
        } else {
            String gameName = games.isEmpty() ? record.optString("game_name", "") : games.get(0);
            addAccountSalesDetailField(info, "🎮", "Oyun", gameName);
        }
        addAccountSalesDetailField(info, "📧", "E-mail", record.optString("email", ""));
        EditText transactionSecretCode = null;
        if (sold) {
            transactionSecretCode = accountField(
                    info,
                    "Məxfi kod (istəyə bağlı)",
                    "Boş saxlamaq olar",
                    record.optString("secret_code", ""),
                    InputType.TYPE_CLASS_TEXT
            );
            keepAccountSalesFieldVisible(sv, transactionSecretCode);
        } else {
            addAccountSalesDetailField(info, "🔐", "Məxfi kod", record.optString("secret_code", ""));
        }
        addAccountSalesDetailField(info, "🏷️", "Növ", record.optString("account_type", ""));
        String transactionAccountType = record.optString("account_type", "Online").trim();
        if ("Offline".equalsIgnoreCase(transactionAccountType)) transactionAccountType = "Universal PS4";
        if ("Universal".equalsIgnoreCase(transactionAccountType)) transactionAccountType = "Universal PS5";
        String existingTransactionConsole = record.optString("console", "").trim();
        String transactionConsoleInitial;
        boolean fixedSaleConsole = false;
        if (sold && "Universal PS4".equalsIgnoreCase(transactionAccountType)) {
            transactionConsoleInitial = "PS4";
            fixedSaleConsole = true;
        } else if (sold && "Universal PS5".equalsIgnoreCase(transactionAccountType)) {
            transactionConsoleInitial = "PS5";
            fixedSaleConsole = true;
        } else {
            transactionConsoleInitial = ("PS4".equals(existingTransactionConsole) || "PS5".equals(existingTransactionConsole))
                    ? existingTransactionConsole : "Konsol seçin";
        }
        Spinner transactionConsole = accountSpinnerField(
                info,
                "Konsol *",
                new String[]{"Konsol seçin", "PS4", "PS5"},
                transactionConsoleInitial
        );
        // v124: Universal satışında konsol hesab növündən gəlir və səhv platforma seçilməsin deyə dəyişdirilmir.
        transactionConsole.setEnabled(!fixedSaleConsole);
        addAccountSalesDetailField(info, "💰", "Qiymət", record.optString("price_formatted", money(record.optDouble("price", 0))));
        addAccountSalesDetailField(info, "📦", "Status", preferredStatus);
        body.addView(info);

        TextView customerTitle = text(rental ? "İcarə məlumatları" : "Satış məlumatları", 15, TEXT, true);
        body.addView(customerTitle);
        spacer(body, 6);

        EditText customer = accountField(body, "Ad soyad *", "Kliklə müştəri seç və ya axtar", record.optString("customer_name", ""), InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        EditText phone = accountField(body, "Telefon *", "0501234567 və ya +7 912 345 67 89", record.optString("phone", ""), InputType.TYPE_CLASS_PHONE);
        keepAccountSalesFieldVisible(sv, phone);
        customer.setFocusable(false);
        customer.setClickable(true);
        customer.setOnClickListener(v -> showAccountSalesCustomerPicker(customer, phone, sold || rental));

        boolean freshTransaction = record.optBoolean("_fresh_transaction", false);
        String initialTransactionPrice = freshTransaction
                ? ""
                : (record.optDouble("price", 0) == 0
                        ? ""
                        : String.valueOf(record.optDouble("price", 0)));
        EditText transactionPrice = accountField(
                body,
                rental ? "İcarə qiyməti *" : "Satış qiyməti *",
                "Kliklə qiymət yaz",
                initialTransactionPrice,
                InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL
        );
        attachAccountSalesAmountPopup(transactionPrice, rental ? "İcarə qiyməti" : "Satış qiyməti");

        EditText date = null;
        if (sold) {
            String initialDate = freshTransaction
                    ? ""
                    : accountSalesDateForDisplay(record.optString("sale_date", ""));
            date = accountField(body, "Satış tarixi *", "Kliklə tarix yaz", initialDate, InputType.TYPE_CLASS_DATETIME);
            attachAccountSalesDatePopup(date);
        }

        EditText rentalDuration = null;
        Spinner rentalUnit = null;
        if (rental) {
            rentalDuration = accountField(
                    body,
                    "İcarə müddəti *",
                    "Məsələn: 3",
                    record.optInt("rental_duration_value", 0) > 0 ? String.valueOf(record.optInt("rental_duration_value", 0)) : "",
                    InputType.TYPE_CLASS_NUMBER
            );
            keepAccountSalesFieldVisible(sv, rentalDuration);
            String rentalUnitValue = "hour".equalsIgnoreCase(record.optString("rental_duration_unit", "day")) ? "Saat" : "Gün";
            rentalUnit = accountSpinnerField(body, "Müddət vahidi *", new String[]{"Saat", "Gün"}, rentalUnitValue);
        }

        TextView note = text(
                rental ? "Oyun məlumatları yalnız baxış üçündür. Müştəri və icarə müddətini daxil et."
                        : "Məxfi kodu istəsən dəyişə və ya boş saxlaya bilərsən. Müştəri və satış tarixini daxil et.",
                12, MUTED, false);
        note.setPadding(dp(4), dp(4), dp(4), dp(10));
        body.addView(note);

        Button save = button(rental ? "İcarəyə ver" : "Satışı yadda saxla", GREEN, Color.WHITE);
        body.addView(save);

        final EditText saleDateField = date;
        final EditText rentalDurationField = rentalDuration;
        final Spinner rentalUnitField = rentalUnit;
        final Spinner transactionConsoleField = transactionConsole;
        final EditText transactionPriceField = transactionPrice;
        final EditText transactionSecretCodeField = transactionSecretCode;
        save.setOnClickListener(v -> {
            String customerValue = customer.getText().toString().trim();
            String phoneValue = accountSalesPhone(phone.getText().toString().trim());
            phone.setText(phoneValue);
            if (customerValue.isEmpty() || phoneValue.isEmpty()) {
                toast((rental ? "İcarə" : "Satış") + " üçün müştəri adı və telefon məcburidir.");
                return;
            }

            String transactionPriceValue = transactionPriceField == null ? "" : transactionPriceField.getText().toString().trim().replace(',', '.');
            double parsedTransactionPrice;
            try {
                parsedTransactionPrice = Double.parseDouble(transactionPriceValue);
            } catch (Exception ex) {
                toast((rental ? "İcarə" : "Satış") + " qiymətini düzgün daxil et.");
                return;
            }
            if (parsedTransactionPrice < 0) {
                toast((rental ? "İcarə" : "Satış") + " qiyməti mənfi ola bilməz.");
                return;
            }

            String selectedConsole = transactionConsoleField == null ? "" : String.valueOf(transactionConsoleField.getSelectedItem()).trim();
            if (!("PS4".equals(selectedConsole) || "PS5".equals(selectedConsole))) {
                toast("Konsol seçin.");
                return;
            }

            if (sold && (saleDateField == null || saleDateField.getText().toString().trim().isEmpty())) {
                toast("Satış tarixini daxil et.");
                return;
            }

            int durationValue = 0;
            if (rental) {
                String durationText = rentalDurationField == null ? "" : rentalDurationField.getText().toString().trim();
                try { durationValue = Integer.parseInt(durationText); } catch (Exception ignored) {}
                if (durationValue <= 0) {
                    toast("İcarə müddətini düzgün daxil et.");
                    return;
                }
            }

            JSONObject payload = new JSONObject();
            try {
                payload.put("id", record.optInt("id", 0));
                payload.put("game_name", record.optString("game_name", ""));
                payload.put("game_ids", accountSalesGameIdsForSelection(record.optString("game_name", "")));
                payload.put("account_type", record.optString("account_type", "Online"));
                payload.put("email", record.optString("email", ""));
                payload.put("secret_code", sold && transactionSecretCodeField != null
                        ? transactionSecretCodeField.getText().toString()
                        : record.optString("secret_code", ""));
                payload.put("price", transactionPriceValue);
                payload.put("console", selectedConsole);
                payload.put("customer_name", customerValue);
                payload.put("phone", phoneValue);
                payload.put("sale_date", sold && saleDateField != null ? accountSalesDateForApi(saleDateField.getText().toString()) : "");
                String paymentType = record.optString("payment_type", "Nağd").trim();
                payload.put("payment_type", paymentType.isEmpty() ? "Nağd" : paymentType);
                payload.put("stock_status", preferredStatus);
                if (rental) {
                    payload.put("rental_duration_value", String.valueOf(durationValue));
                    payload.put("rental_duration_unit", rentalUnitField != null && "Saat".equals(String.valueOf(rentalUnitField.getSelectedItem())) ? "hour" : "day");
                }
            } catch (Exception ignored) {}

            postAccountSalesJson("/save", payload, result -> {
                toast(rental ? "Hesab icarəyə verildi." : "Hesab satıldı.");
                showAccountSales(returnSection);
            });
        });
    }

    private void showAccountSalesForm(JSONObject record, JSONObject settings) {
        showAccountSalesForm(record, settings, "accounts", "");
    }

    private void showAccountSalesForm(JSONObject record, JSONObject settings, String sourceSection) {
        showAccountSalesForm(record, settings, sourceSection, "");
    }

    // v117: Hesablar bölməsində e-mail ilə axtarış edib "Yeni hesab yarat" seçiləndə
    // axtarışdakı e-mail yeni hesab formasının E-mail xanasına avtomatik ötürülür.
    private void showAccountSalesForm(JSONObject record, JSONObject settings, String sourceSection, String prefillEmail) {
        final boolean editing = record != null && record.optInt("id", 0) > 0;
        final String returnSection = accountSalesReturnSection(sourceSection);
        final String returnSource = (sourceSection == null || sourceSection.trim().isEmpty()) ? returnSection : sourceSection;
        ScrollView sv = screenWithBody(editing ? "Hesabı düzəlt" : "Yeni hesab yarat", true, () -> returnToAccountSalesSource(returnSource));
        LinearLayout body = scrollBody(sv);

        EditText game = accountField(body, "Oyunun adı *", "Kliklə seç və ya axtar", editing ? record.optString("game_name", "") : "", InputType.TYPE_CLASS_TEXT);
        // v126: Oyun xanası klaviatura ilə redaktə olunmur; oyun yalnız picker-dən seçilir.
        // Eyni e-mail üzrə Online hesab tapılıb kilid aktivləşəndə isə field tam deaktiv edilir.
        game.setKeyListener(null);
        game.setLongClickable(false);
        game.setTextIsSelectable(false);
        game.setCursorVisible(false);
        game.setFocusable(false);
        game.setFocusableInTouchMode(false);
        game.setClickable(true);
        game.setOnClickListener(v -> showAccountSalesGamePicker(game, true));
        String initialEmail = editing
                ? record.optString("email", "")
                : (prefillEmail == null ? "" : prefillEmail.trim());
        EditText email = accountField(body, "E-mail *", "example@mail.com", initialEmail, InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        final String originalPassword = editing ? record.optString("account_password", "") : "tm19901990";
        final EditText accountPassword = accountField(body, "Şifrə", "Hesab şifrəsi (istəyə bağlı)",
                originalPassword, InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        accountPassword.setSaveEnabled(false);
        EditText secretCodeField = null;
        if (editing) {
            // Məxfi kod bu konkret hesab sətrinə/ID-yə aiddir. Eyni e-maildəki başqa
            // Online / Universal PS4 / Universal PS5 və kopyalanmış hesabların koduna toxunmur.
            secretCodeField = accountField(body, "Məxfi kod", "Giriş kodu (istəyə bağlı)", record.optString("secret_code", ""), InputType.TYPE_CLASS_TEXT);
        }
        // Lambda daxilində istifadə olunduğu üçün final istinad saxlayırıq.
        // Bu yalnız Java compile xətasını aradan qaldırır, məntiqi dəyişmir.
        final EditText secretCode = secretCodeField;
        EditText price = accountField(body, "Qiymət *", editing ? "Kliklə qiymət yaz" : "", editing ? String.valueOf(record.optDouble("price", 0)) : "", InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        if (editing) {
            attachAccountSalesAmountPopup(price, "Qiymət");
        }

        // v125: Eyni e-mail üzrə Online artıq varsa yeni Universal PS4/PS5 variantlarının
        // oyun seçimi həmin Online hesabın oyun/Bundle siyahısına məcburi bağlanır.
        TextView onlineGameLockNote = text("", 12, MUTED, false);
        onlineGameLockNote.setPadding(dp(4), 0, dp(4), dp(8));
        onlineGameLockNote.setVisibility(View.GONE);
        if (!editing) body.addView(onlineGameLockNote);
        final boolean[] onlineGameLocked = {false};
        final String[] gameBeforeOnlineLock = {game.getText().toString()};
        Runnable syncOnlineGameLock = () -> {
            if (editing) return;
            JSONObject linkedAccount = accountSalesAccountForEmail(email.getText().toString());
            String linkedGame = linkedAccount == null ? "" : linkedAccount.optString("game_name", "").trim();
            if (!linkedGame.isEmpty()) {
                if (!onlineGameLocked[0]) gameBeforeOnlineLock[0] = game.getText().toString();
                onlineGameLocked[0] = true;
                if (!linkedGame.equals(game.getText().toString())) game.setText(linkedGame);
                // v126: Online oyunu tapıldıqda oyun sahəsi tam kilidlənir:
                // toxunmaq, silmək, paste etmək və picker açmaq mümkün deyil.
                game.setClickable(false);
                game.setEnabled(false);
                game.setLongClickable(false);
                game.setTextIsSelectable(false);
                game.setCursorVisible(false);
                game.setAlpha(0.68f);
                onlineGameLockNote.setText("Bu e-mailə bağlı oyun/Bundle artıq mövcuddur. Yeni hesab növü də eyni oyunla yaradılacaq və oyun dəyişdirilə bilməz: " + linkedGame);
                onlineGameLockNote.setVisibility(View.VISIBLE);
            } else {
                if (onlineGameLocked[0]) {
                    onlineGameLocked[0] = false;
                    game.setText(gameBeforeOnlineLock[0] == null ? "" : gameBeforeOnlineLock[0]);
                }
                game.setEnabled(true);
                game.setFocusable(false);
                game.setFocusableInTouchMode(false);
                game.setClickable(true);
                game.setLongClickable(false);
                game.setTextIsSelectable(false);
                game.setCursorVisible(false);
                game.setAlpha(1f);
                onlineGameLockNote.setVisibility(View.GONE);
            }
        };
        if (!editing) {
            email.addTextChangedListener(new SimpleTextWatcher(syncOnlineGameLock));
        }

        // v141: Server həmişə əsas mənbədir. Yeni hesab formasında bütün hesabları da alırıq ki
        // eyni e-mail üzrə oyun kilidi və mövcud Online / Universal PS4 / Universal PS5 növləri dəqiq yoxlanılsın.
        loadAccountSalesJson(editing ? "/overview?section=settings" : "/overview?section=accounts", result -> {
            if (!editing) {
                JSONArray emailAccounts = result.optJSONArray("records");
                accountSalesEmailAccounts = emailAccounts == null ? new JSONArray() : emailAccounts;
            }
            JSONArray loadedGames = result.optJSONArray("game_names");
            JSONArray loadedCustomers = result.optJSONArray("customers");
            accountSalesGameChoices = loadedGames == null ? new JSONArray() : loadedGames;
            accountSalesCustomerChoices = loadedCustomers == null ? new JSONArray() : loadedCustomers;
            JSONArray onlineEmails = result.optJSONArray("online_emails");
            accountSalesOnlineEmails = onlineEmails == null ? new JSONArray() : onlineEmails;
            JSONArray onlineAccounts = result.optJSONArray("online_accounts");
            accountSalesOnlineAccounts = onlineAccounts == null ? new JSONArray() : onlineAccounts;
            if (!editing) syncOnlineGameLock.run();
        });

        if (!editing) {
            TextView note = text("Hesab növlərini seçəndə hər Online / Universal PS4 / Universal PS5 üçün Məxfi kod ayrıca yazılır. Kodlar bir-birindən müstəqildir və boş qala bilər. Konsol Sat və ya İcarə ver zamanı seçilir.", 12, MUTED, false);
            note.setPadding(dp(4), dp(4), dp(4), dp(10));
            body.addView(note);

            Button save = button("Hesabı əlavə et", GREEN, Color.WHITE);
            body.addView(save);
            save.setOnClickListener(v -> {
                String requestedGame = game.getText().toString().trim();
                String mail = email.getText().toString().trim();
                String amount = price.getText().toString().trim();
                if (requestedGame.isEmpty()) {
                    toast("Oyunun adını daxil et.");
                    return;
                }
                if (mail.isEmpty()) {
                    toast("E-mail daxil et.");
                    return;
                }
                if (amount.isEmpty()) {
                    toast("Qiyməti daxil et.");
                    return;
                }

                // v141: Yarat düyməsində serverdən həmin e-maili yenidən yoxlayırıq.
                // Beləliklə form açıldıqdan sonra başqa cihazda hesab yaradılıbsa belə dublikat növ yaranmır.
                loadAccountSalesJson("/overview?section=accounts&search=" + urlEncode(mail), result -> {
                    JSONArray emailAccounts = result.optJSONArray("records");
                    accountSalesReplaceEmailAccounts(mail, emailAccounts == null ? new JSONArray() : emailAccounts);
                    JSONArray onlineEmails = result.optJSONArray("online_emails");
                    accountSalesOnlineEmails = onlineEmails == null ? new JSONArray() : onlineEmails;
                    JSONArray onlineAccounts = result.optJSONArray("online_accounts");
                    accountSalesOnlineAccounts = onlineAccounts == null ? new JSONArray() : onlineAccounts;
                    syncOnlineGameLock.run();
                    showAccountSalesCreateTypeDialog(
                            game.getText().toString(),
                            mail,
                            amount,
                            accountPassword.getText().toString(),
                            returnSection
                    );
                });
            });
            return;
        }

        String editingAccountType = record.optString("account_type", "Online");
        if ("Offline".equalsIgnoreCase(editingAccountType)) editingAccountType = "Universal PS4";
        if ("Universal".equalsIgnoreCase(editingAccountType)) editingAccountType = "Universal PS5";
        Spinner type = accountSpinnerField(body, "Növ *", new String[]{"Online", "Universal PS4", "Universal PS5"}, editingAccountType);
        EditText customer = accountField(body, "Ad soyad", "Kliklə müştəri seç və ya axtar", record.optString("customer_name", ""), InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        EditText phone = accountField(body, "Telefon", "0501234567 və ya +7 912 345 67 89", record.optString("phone", ""), InputType.TYPE_CLASS_PHONE);
        keepAccountSalesFieldVisible(sv, phone);
        customer.setFocusable(false);
        customer.setClickable(true);
        customer.setOnClickListener(v -> showAccountSalesCustomerPicker(customer, phone));
        String initialDate = accountSalesDateForDisplay(record.optString("sale_date", ""));
        EditText date = accountField(body, "Satış tarixi", "Kliklə tarix yaz", initialDate, InputType.TYPE_CLASS_DATETIME);
        attachAccountSalesDatePopup(date);

        String defaultStock = settings == null ? "Satılıb" : settings.optString("default_stock_status", "Satılıb");
        Spinner stock = accountSpinnerField(body, "Status *", new String[]{"Satılıb", "Satılmayıb", "İcarə"}, record.optString("stock_status", defaultStock));

        LinearLayout consoleBox = new LinearLayout(this);
        consoleBox.setOrientation(LinearLayout.VERTICAL);
        String existingEditConsole = record.optString("console", "").trim();
        String editConsoleInitial;
        if ("PS4".equals(existingEditConsole) || "PS5".equals(existingEditConsole)) {
            editConsoleInitial = existingEditConsole;
        } else if ("Universal PS4".equalsIgnoreCase(editingAccountType)) {
            editConsoleInitial = "PS4";
        } else if ("Universal PS5".equalsIgnoreCase(editingAccountType)) {
            editConsoleInitial = "PS5";
        } else {
            editConsoleInitial = "Konsol seçin";
        }
        Spinner console = accountSpinnerField(
                consoleBox,
                "Konsol *",
                new String[]{"Konsol seçin", "PS4", "PS5"},
                editConsoleInitial
        );
        body.addView(consoleBox);

        LinearLayout rentalBox = new LinearLayout(this);
        rentalBox.setOrientation(LinearLayout.VERTICAL);
        EditText rentalDuration = accountField(
                rentalBox,
                "İcarə müddəti *",
                "Məsələn: 3",
                record.optInt("rental_duration_value", 0) > 0 ? String.valueOf(record.optInt("rental_duration_value", 0)) : "",
                InputType.TYPE_CLASS_NUMBER
        );
        String rentalUnitValue = "hour".equalsIgnoreCase(record.optString("rental_duration_unit", "day")) ? "Saat" : "Gün";
        Spinner rentalUnit = accountSpinnerField(rentalBox, "Müddət vahidi *", new String[]{"Saat", "Gün"}, rentalUnitValue);
        body.addView(rentalBox);

        TextView note = text("Satılıb seçilərsə ad soyad, telefon və satış tarixi məcburidir.", 12, MUTED, false);
        note.setPadding(dp(4), dp(4), dp(4), dp(10));
        body.addView(note);

        Runnable syncRentalFields = () -> {
            String status = String.valueOf(stock.getSelectedItem());
            boolean rental = "İcarə".equals(status);
            boolean needsConsole = "Satılıb".equals(status) || rental;
            consoleBox.setVisibility(needsConsole ? View.VISIBLE : View.GONE);
            rentalBox.setVisibility(rental ? View.VISIBLE : View.GONE);
            if ("Satılıb".equals(status)) {
                note.setText("Satılıb seçilib: ad soyad, telefon və satış tarixi məcburidir.");
            } else if (rental) {
                note.setText("İcarə seçilib: ad soyad, telefon və icarə müddəti məcburidir.");
            } else {
                note.setText("Satılmayıb seçilib: müştəri məlumatları boş qala bilər.");
            }
        };
        stock.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) { syncRentalFields.run(); }
            @Override public void onNothingSelected(android.widget.AdapterView<?> parent) { syncRentalFields.run(); }
        });
        syncRentalFields.run();

        Button save = button("Dəyişiklikləri yadda saxla", GREEN, Color.WHITE);
        body.addView(save);
        save.setOnClickListener(v -> {
            String selectedStatus = String.valueOf(stock.getSelectedItem());
            String selectedEditConsole = String.valueOf(console.getSelectedItem()).trim();
            if (("Satılıb".equals(selectedStatus) || "İcarə".equals(selectedStatus)) &&
                    !("PS4".equals(selectedEditConsole) || "PS5".equals(selectedEditConsole))) {
                toast("Konsol seçin.");
                return;
            }
            if ("İcarə".equals(selectedStatus)) {
                String durationText = rentalDuration.getText().toString().trim();
                int durationValue = 0;
                try { durationValue = Integer.parseInt(durationText); } catch (Exception ignored) {}
                if (durationValue <= 0) {
                    toast("İcarə müddətini düzgün daxil et.");
                    return;
                }
                if (customer.getText().toString().trim().isEmpty() || phone.getText().toString().trim().isEmpty()) {
                    toast("İcarə üçün müştəri adı və telefon məcburidir.");
                    return;
                }
            }
            JSONObject payload = new JSONObject();
            try {
                payload.put("id", record.optInt("id", 0));
                payload.put("game_name", game.getText().toString());
                payload.put("game_ids", accountSalesGameIdsForSelection(game.getText().toString()));
                payload.put("account_type", String.valueOf(type.getSelectedItem()));
                payload.put("email", email.getText().toString());
                if (!originalPassword.equals(accountPassword.getText().toString())) {
                    payload.put("account_password", accountPassword.getText().toString());
                }
                payload.put("secret_code", secretCode == null ? "" : secretCode.getText().toString());
                payload.put("price", price.getText().toString());
                payload.put("console", "Satılmayıb".equals(selectedStatus) ? "" : selectedEditConsole);
                // Satılmış hesab Satılmayıb statusuna qaytarılanda əvvəlki satış/müştəri izi saxlanmır.
                // Beləliklə hesab Satılmayanlar bölməsinə tam təmiz stok kimi qayıdır.
                if ("Satılmayıb".equals(selectedStatus)) {
                    payload.put("customer_name", "");
                    payload.put("phone", "");
                    payload.put("sale_date", "");
                } else {
                    payload.put("customer_name", customer.getText().toString());
                    String normalizedPhone = accountSalesPhone(phone.getText().toString());
                    phone.setText(normalizedPhone);
                    payload.put("phone", normalizedPhone);
                    payload.put("sale_date", accountSalesDateForApi(date.getText().toString()));
                }
                // Ödəniş növü artıq UI-da yoxdur. Mövcud dəyəri yalnız köhnə WordPress
                // validasiyası ilə uyğunluq üçün səssiz saxlayırıq; istifadəçiyə göstərilmir/seçdirilmir.
                payload.put("payment_type", record.optString("payment_type", "Nağd"));
                payload.put("stock_status", selectedStatus);
                if ("İcarə".equals(selectedStatus)) {
                    payload.put("rental_duration_value", rentalDuration.getText().toString().trim());
                    payload.put("rental_duration_unit", "Saat".equals(String.valueOf(rentalUnit.getSelectedItem())) ? "hour" : "day");
                }
            } catch (Exception ignored) {}
            postAccountSalesJson("/save", payload, result -> {
                if ("İcarə".equals(selectedStatus)) {
                    toast("Hesab icarəyə verildi.");
                } else if ("Satılmayıb".equals(selectedStatus)) {
                    toast("Hesab Satılmayanlara qaytarıldı.");
                } else {
                    toast("Hesab yeniləndi.");
                }
                returnToAccountSalesSource(returnSource);
            });
        });
    }

    private boolean accountSalesEmailHasOnline(String email) {
        String target = email == null ? "" : email.trim();
        if (target.isEmpty()) return false;
        for (int i = 0; i < accountSalesOnlineEmails.length(); i++) {
            String existing = accountSalesOnlineEmails.optString(i, "").trim();
            if (!existing.isEmpty() && existing.equalsIgnoreCase(target)) return true;
        }
        return false;
    }

    // v125: Online hesabın dəqiq oyun/Bundle məlumatını e-mail üzrə tapır.
    private JSONObject accountSalesOnlineAccountForEmail(String email) {
        String target = email == null ? "" : email.trim();
        if (target.isEmpty()) return null;
        for (int i = 0; i < accountSalesOnlineAccounts.length(); i++) {
            JSONObject row = accountSalesOnlineAccounts.optJSONObject(i);
            if (row == null) continue;
            String existing = row.optString("email", "").trim();
            if (!existing.isEmpty() && existing.equalsIgnoreCase(target)) return row;
        }
        return null;
    }

    // v141: Köhnə adları da cari üç növə xəritələyirik ki mövcud bazada dublikat növ yaranmasın.
    private String normalizeAccountSalesCreateType(String value) {
        String type = value == null ? "" : value.trim();
        if ("Offline".equalsIgnoreCase(type)) return "Universal PS4";
        if ("Universal".equalsIgnoreCase(type)) return "Universal PS5";
        if ("Online".equalsIgnoreCase(type)) return "Online";
        if ("Universal PS4".equalsIgnoreCase(type)) return "Universal PS4";
        if ("Universal PS5".equalsIgnoreCase(type)) return "Universal PS5";
        return type;
    }

    // v141: Eyni e-mailə bağlı oyun üçün Online varsa onu əsas götürürük; yoxdursa digər mövcud növdən istifadə edirik.
    private JSONObject accountSalesAccountForEmail(String email) {
        String target = email == null ? "" : email.trim();
        if (target.isEmpty()) return null;
        JSONObject fallback = null;
        for (int i = 0; i < accountSalesEmailAccounts.length(); i++) {
            JSONObject row = accountSalesEmailAccounts.optJSONObject(i);
            if (row == null) continue;
            String existing = row.optString("email", "").trim();
            if (existing.isEmpty() || !existing.equalsIgnoreCase(target)) continue;
            if (fallback == null) fallback = row;
            if ("Online".equals(normalizeAccountSalesCreateType(row.optString("account_type", "")))) return row;
        }
        if (fallback != null) return fallback;
        return accountSalesOnlineAccountForEmail(target);
    }

    private boolean accountSalesEmailHasType(String email, String wantedType) {
        String target = email == null ? "" : email.trim();
        String wanted = normalizeAccountSalesCreateType(wantedType);
        if (target.isEmpty() || wanted.isEmpty()) return false;
        for (int i = 0; i < accountSalesEmailAccounts.length(); i++) {
            JSONObject row = accountSalesEmailAccounts.optJSONObject(i);
            if (row == null) continue;
            String existingEmail = row.optString("email", "").trim();
            if (existingEmail.isEmpty() || !existingEmail.equalsIgnoreCase(target)) continue;
            if (wanted.equals(normalizeAccountSalesCreateType(row.optString("account_type", "")))) return true;
        }
        // Geriyə uyğunluq: köhnə API yalnız Online metadata qaytarırsa Online yoxlamasını saxla.
        return "Online".equals(wanted) && accountSalesEmailHasOnline(target);
    }

    private boolean accountSalesEmailHasAllCreateTypes(String email) {
        return accountSalesEmailHasType(email, "Online")
                && accountSalesEmailHasType(email, "Universal PS4")
                && accountSalesEmailHasType(email, "Universal PS5");
    }

    // v141: Dəqiq e-mail üçün serverdən gələn təzə nəticəni cache-ə birləşdirir,
    // digər e-mail qeydlərini itirmir. Dialog ləğv ediləndən sonra da başqa e-mail yazanda kilid dərhal işləyir.
    private void accountSalesReplaceEmailAccounts(String email, JSONArray freshRows) {
        String target = email == null ? "" : email.trim();
        if (target.isEmpty()) return;
        JSONArray merged = new JSONArray();
        for (int i = 0; i < accountSalesEmailAccounts.length(); i++) {
            JSONObject row = accountSalesEmailAccounts.optJSONObject(i);
            if (row == null) continue;
            String existing = row.optString("email", "").trim();
            if (!existing.equalsIgnoreCase(target)) merged.put(row);
        }
        if (freshRows != null) {
            for (int i = 0; i < freshRows.length(); i++) {
                JSONObject row = freshRows.optJSONObject(i);
                if (row == null) continue;
                String existing = row.optString("email", "").trim();
                if (!existing.isEmpty() && existing.equalsIgnoreCase(target)) merged.put(row);
            }
        }
        accountSalesEmailAccounts = merged;
    }

    private String accountSalesExistingTypesText(String email) {
        ArrayList<String> existing = new ArrayList<>();
        if (accountSalesEmailHasType(email, "Online")) existing.add("Online");
        if (accountSalesEmailHasType(email, "Universal PS4")) existing.add("Universal PS4");
        if (accountSalesEmailHasType(email, "Universal PS5")) existing.add("Universal PS5");
        if (existing.isEmpty()) return "";
        return TextUtils.join(", ", existing);
    }

    private void showAccountSalesCreateTypeDialog(String gameName, String email, String price, String password, String sourceSection) {
        String requestedGame = gameName == null ? "" : gameName.trim();
        String mail = email == null ? "" : email.trim();
        String amount = price == null ? "" : price.trim();
        JSONObject linkedAccount = accountSalesAccountForEmail(mail);
        String lockedEmailGame = linkedAccount == null ? "" : linkedAccount.optString("game_name", "").trim();
        final String game = lockedEmailGame.isEmpty() ? requestedGame : lockedEmailGame;
        final JSONArray lockedEmailGameIds = linkedAccount == null ? null : linkedAccount.optJSONArray("game_ids");
        if (game.isEmpty()) {
            toast("Oyunun adını daxil et.");
            return;
        }
        if (mail.isEmpty()) {
            toast("E-mail daxil et.");
            return;
        }
        if (amount.isEmpty()) {
            toast("Qiyməti daxil et.");
            return;
        }

        final String[] types = {"Online", "Universal PS4", "Universal PS5"};
        final CheckBox[] checks = new CheckBox[types.length];
        final EditText[] secretFields = new EditText[types.length];
        final boolean onlineAlreadyExists = accountSalesEmailHasType(mail, "Online");
        final boolean universalPs4AlreadyExists = accountSalesEmailHasType(mail, "Universal PS4");
        final boolean universalPs5AlreadyExists = accountSalesEmailHasType(mail, "Universal PS5");
        if (accountSalesEmailHasAllCreateTypes(mail)) {
            toast("Bu e-mail üçün Online, Universal PS4 və Universal PS5 artıq yaradılıb. Bu e-mail ilə yenidən hesab yaratmaq olmaz.");
            return;
        }

        ScrollView dialogScroll = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(12), dp(18), dp(8));
        dialogScroll.addView(box, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        String existingTypesText = accountSalesExistingTypesText(mail);
        String infoText;
        if (!existingTypesText.isEmpty()) {
            infoText = "Bu e-mail üçün artıq yaradılan növlər: " + existingTypesText
                    + ". Yalnız çatışmayan növləri yarada bilərsən."
                    + (!lockedEmailGame.isEmpty() ? " Oyun/Bundle dəyişdirilə bilməz: " + game : "");
        } else {
            infoText = "Hər seçilən hesab növünün Məxfi kodu ayrıdır. İstəsən boş saxlaya bilərsən.";
        }
        TextView info = text(infoText, 13, MUTED, false);
        info.setPadding(0, 0, 0, dp(10));
        box.addView(info);

        for (int i = 0; i < types.length; i++) {
            final int index = i;
            boolean typeAlreadyExists = ("Online".equals(types[i]) && onlineAlreadyExists)
                    || ("Universal PS4".equals(types[i]) && universalPs4AlreadyExists)
                    || ("Universal PS5".equals(types[i]) && universalPs5AlreadyExists);
            if (typeAlreadyExists) {
                checks[i] = null;
                secretFields[i] = null;
                continue;
            }
            CheckBox check = new CheckBox(this);
            check.setText(types[i]);
            check.setTextSize(15);
            check.setTextColor(TEXT);
            check.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
            check.setPadding(0, dp(2), 0, dp(2));
            box.addView(check, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            checks[i] = check;

            EditText code = input(types[i] + " məxfi kod (istəyə bağlı)");
            code.setInputType(InputType.TYPE_CLASS_TEXT);
            code.setEnabled(false);
            code.setAlpha(0.55f);
            box.addView(code);
            secretFields[i] = code;
            spacer(box, 10);

            check.setOnCheckedChangeListener((buttonView, isChecked) -> {
                secretFields[index].setEnabled(isChecked);
                secretFields[index].setAlpha(isChecked ? 1f : 0.55f);
                if (isChecked) secretFields[index].requestFocus();
            });
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Hesab növü və məxfi kodlar")
                .setView(dialogScroll)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yarat", null)
                .create();

        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            JSONArray selectedTypes = new JSONArray();
            JSONObject secretCodes = new JSONObject();
            String firstSelectedSecret = "";
            boolean firstSecretSet = false;
            for (int i = 0; i < types.length; i++) {
                if (checks[i] == null || !checks[i].isChecked()) continue;
                String value = secretFields[i] == null ? "" : secretFields[i].getText().toString().trim();
                selectedTypes.put(types[i]);
                try { secretCodes.put(types[i], value); } catch (Exception ignored) {}
                if (!firstSecretSet) {
                    firstSelectedSecret = value;
                    firstSecretSet = true;
                }
            }
            if (selectedTypes.length() == 0) {
                toast("Ən azı bir hesab növü seç.");
                return;
            }

            JSONObject payload = new JSONObject();
            try {
                payload.put("game_name", game);
                payload.put("game_ids", (lockedEmailGameIds != null && lockedEmailGameIds.length() > 0)
                        ? lockedEmailGameIds
                        : accountSalesGameIdsForSelection(game));
                payload.put("email", mail);
                // v106 server hər növ üçün secret_codes xəritəsini istifadə edir.
                // secret_code yalnız geriyə uyğunluq üçündür; birdən çox növ seçiləndə
                // köhnə serverin eyni kodu bütün sətrlərə yaymaması üçün boş göndərilir.
                payload.put("account_password", password);
                payload.put("secret_codes", secretCodes);
                payload.put("secret_code", selectedTypes.length() == 1 ? firstSelectedSecret : "");
                payload.put("price", amount);
                payload.put("account_types", selectedTypes);
            } catch (Exception ignored) {}
            dialog.dismiss();
            postAccountSalesJson("/create-accounts", payload, result -> {
                int created = result.optInt("created_count", selectedTypes.length());
                toast(created + " hesab yaradıldı. Məxfi kodlar ayrı-ayrı saxlanıldı.");
                showAccountSales(accountSalesReturnSection(sourceSection));
            });
        }));
        dialog.show();
    }

    private void attachAccountSalesAmountPopup(EditText field, String title) {
        if (field == null) return;
        field.setFocusable(false);
        field.setFocusableInTouchMode(false);
        field.setCursorVisible(false);
        field.setLongClickable(false);
        field.setClickable(true);
        field.setOnClickListener(v -> showAccountSalesAmountPopup(field, title));
    }

    private void showAccountSalesAmountPopup(EditText target, String title) {
        if (target == null) return;
        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setText(target.getText().toString().trim());
        input.setHint("Məsələn: 30.00");
        input.setTextSize(18);
        input.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        input.setSelectAllOnFocus(true);
        input.setPadding(dp(14), dp(10), dp(14), dp(10));

        LinearLayout holder = new LinearLayout(this);
        holder.setOrientation(LinearLayout.VERTICAL);
        holder.setPadding(dp(18), dp(8), dp(18), 0);
        holder.addView(input, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(54)
        ));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(title == null ? "Qiymət" : title)
                .setView(holder)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yadda saxla", null)
                .create();
        dialog.setOnShowListener(d -> {
            Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            if (positive != null) {
                positive.setOnClickListener(v -> {
                    String value = input.getText().toString().trim().replace(',', '.');
                    if (value.isEmpty()) {
                        target.setText("");
                        dialog.dismiss();
                        return;
                    }
                    try {
                        double parsed = Double.parseDouble(value);
                        if (parsed < 0) {
                            toast("Qiymət mənfi ola bilməz.");
                            return;
                        }
                    } catch (Exception ex) {
                        toast("Qiyməti düzgün daxil et.");
                        return;
                    }
                    target.setText(value);
                    dialog.dismiss();
                });
            }
            input.requestFocus();
            dialog.getWindow().setSoftInputMode(
                    android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE |
                    android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            );
        });
        dialog.show();
    }

    private void attachAccountSalesDatePopup(EditText field) {
        if (field == null) return;
        field.setFocusable(false);
        field.setFocusableInTouchMode(false);
        field.setCursorVisible(false);
        field.setLongClickable(false);
        field.setClickable(true);
        field.setCompoundDrawablesWithIntrinsicBounds(0, 0, android.R.drawable.ic_menu_my_calendar, 0);
        field.setCompoundDrawablePadding(dp(10));
        field.setOnClickListener(v -> showAccountSalesDateInputPopup(field));
    }

    private void showAccountSalesDateInputPopup(EditText target) {
        if (target == null) return;

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(8), dp(18), 0);

        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setText(normalizeAccountSalesDisplayDate(target.getText().toString()));
        input.setHint("DD.MM.YYYY");
        input.setTextSize(18);
        input.setInputType(InputType.TYPE_CLASS_NUMBER);
        input.setSelectAllOnFocus(true);
        input.setPadding(dp(14), dp(10), dp(14), dp(10));
        box.addView(input, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(54)
        ));

        final boolean[] formatting = {false};
        input.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable editable) {
                if (formatting[0]) return;
                String raw = editable == null ? "" : editable.toString();
                String digits = raw.replaceAll("\\D", "");
                if (digits.length() > 8) digits = digits.substring(0, 8);
                StringBuilder formatted = new StringBuilder();
                for (int i = 0; i < digits.length(); i++) {
                    if (i == 2 || i == 4) formatted.append('.');
                    formatted.append(digits.charAt(i));
                }
                String value = formatted.toString();
                if (!value.equals(raw)) {
                    formatting[0] = true;
                    input.setText(value);
                    try { input.setSelection(value.length()); } catch (Exception ignored) {}
                    formatting[0] = false;
                }
            }
        });

        Button calendar = button("📅 Kalenderdən seç", CARD, TEXT);
        calendar.setTextSize(13);
        LinearLayout.LayoutParams calendarLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(46)
        );
        calendarLp.setMargins(0, dp(8), 0, 0);
        box.addView(calendar, calendarLp);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Satış tarixi")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yadda saxla", null)
                .create();

        calendar.setOnClickListener(v -> showAccountSalesDatePickerForInput(input));

        dialog.setOnShowListener(d -> {
            Button positive = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            if (positive != null) {
                positive.setOnClickListener(v -> {
                    String value = normalizeAccountSalesDisplayDate(input.getText().toString());
                    if (value.isEmpty()) {
                        target.setText("");
                        dialog.dismiss();
                        return;
                    }
                    if (!isValidAccountSalesDisplayDate(value)) {
                        toast("Tarixi düzgün daxil et. Məsələn: 15.04.2026");
                        return;
                    }
                    target.setText(value);
                    dialog.dismiss();
                });
            }
            input.requestFocus();
            dialog.getWindow().setSoftInputMode(
                    android.view.WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE |
                    android.view.WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
            );
        });
        dialog.show();
    }

    private void showAccountSalesDatePickerForInput(EditText input) {
        if (input == null) return;
        java.util.Calendar selected = java.util.Calendar.getInstance();
        String current = normalizeAccountSalesDisplayDate(input.getText().toString());
        if (isValidAccountSalesDisplayDate(current)) {
            try {
                java.text.SimpleDateFormat displayFormat = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.US);
                displayFormat.setLenient(false);
                java.util.Date parsed = displayFormat.parse(current);
                if (parsed != null) selected.setTime(parsed);
            } catch (Exception ignored) {}
        }

        android.app.DatePickerDialog picker = new android.app.DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> input.setText(String.format(
                        java.util.Locale.US, "%02d.%02d.%04d", dayOfMonth, month + 1, year)),
                selected.get(java.util.Calendar.YEAR),
                selected.get(java.util.Calendar.MONTH),
                selected.get(java.util.Calendar.DAY_OF_MONTH)
        );
        picker.setTitle("Tarixi seç");
        picker.setButton(android.content.DialogInterface.BUTTON_NEUTRAL, "Bu gün", (dialog, which) -> {
            java.util.Calendar today = java.util.Calendar.getInstance();
            input.setText(String.format(
                    java.util.Locale.US, "%02d.%02d.%04d",
                    today.get(java.util.Calendar.DAY_OF_MONTH),
                    today.get(java.util.Calendar.MONTH) + 1,
                    today.get(java.util.Calendar.YEAR)));
        });
        picker.show();
    }

    private boolean isValidAccountSalesDisplayDate(String value) {
        String s = value == null ? "" : value.trim();
        if (!s.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) return false;
        try {
            java.text.SimpleDateFormat displayFormat = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.US);
            displayFormat.setLenient(false);
            return displayFormat.parse(s) != null;
        } catch (Exception ignored) {
            return false;
        }
    }

    private String normalizeAccountSalesDisplayDate(String value) {
        String s = value == null ? "" : value.trim();
        if (s.isEmpty()) return "";
        if (s.matches("\\d{4}-\\d{2}-\\d{2}")) {
            return s.substring(8, 10) + "." + s.substring(5, 7) + "." + s.substring(0, 4);
        }
        String digits = s.replaceAll("\\D", "");
        if (digits.length() == 8) {
            return digits.substring(0, 2) + "." + digits.substring(2, 4) + "." + digits.substring(4, 8);
        }
        return s.replace('-', '.').replace('/', '.');
    }

    private String accountSalesDateForDisplay(String value) {
        return normalizeAccountSalesDisplayDate(value);
    }

    private String accountSalesDateForApi(String value) {
        String s = normalizeAccountSalesDisplayDate(value);
        if (s.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
            try {
                java.text.SimpleDateFormat displayFormat = new java.text.SimpleDateFormat("dd.MM.yyyy", java.util.Locale.US);
                displayFormat.setLenient(false);
                java.util.Date parsed = displayFormat.parse(s);
                if (parsed != null) {
                    return new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).format(parsed);
                }
            } catch (Exception ignored) {}
        }
        return s;
    }

    private ArrayList<String> parseAccountSalesGameSelection(String value) {
        ArrayList<String> selected = new ArrayList<>();
        String raw = value == null ? "" : value.trim();
        if (raw.isEmpty()) return selected;
        String[] parts = raw.split("\\s*(?:,|;|\\n|\\s+\\+\\s+|·)\\s*");
        for (String part : parts) {
            String name = part == null ? "" : part.trim();
            if (name.isEmpty()) continue;
            boolean exists = false;
            for (String current : selected) {
                if (current.equalsIgnoreCase(name)) {
                    exists = true;
                    break;
                }
            }
            if (!exists) selected.add(name);
        }
        return selected;
    }

    private boolean accountSalesGameSelectionContains(ArrayList<String> selected, String gameName) {
        if (selected == null || gameName == null) return false;
        for (String name : selected) {
            if (name != null && name.equalsIgnoreCase(gameName.trim())) return true;
        }
        return false;
    }

    private void toggleAccountSalesGameSelection(ArrayList<String> selected, String gameName) {
        if (selected == null || gameName == null) return;
        String wanted = gameName.trim();
        if (wanted.isEmpty()) return;
        for (int i = 0; i < selected.size(); i++) {
            if (selected.get(i).equalsIgnoreCase(wanted)) {
                selected.remove(i);
                return;
            }
        }
        selected.add(wanted);
    }

    private String joinAccountSalesGameSelection(ArrayList<String> selected) {
        if (selected == null || selected.isEmpty()) return "";
        StringBuilder out = new StringBuilder();
        for (String name : selected) {
            String clean = name == null ? "" : name.trim();
            if (clean.isEmpty()) continue;
            if (out.length() > 0) out.append(", ");
            out.append(clean);
        }
        return out.toString();
    }

    private JSONArray accountSalesGameIdsForSelection(String value) {
        JSONArray ids = new JSONArray();
        ArrayList<String> selectedNames = parseAccountSalesGameSelection(value);
        for (String selectedName : selectedNames) {
            if (selectedName == null || selectedName.trim().isEmpty()) continue;
            for (int i = 0; i < accountSalesGameChoices.length(); i++) {
                JSONObject row = accountSalesGameChoices.optJSONObject(i);
                if (row == null) continue;
                String name = row.optString("game_name", "").trim();
                int gameId = row.optInt("game_id", row.optInt("id", 0));
                if (gameId > 0 && name.equalsIgnoreCase(selectedName.trim())) {
                    ids.put(gameId);
                    break;
                }
            }
        }
        return ids;
    }

    private void showAccountSalesGamePicker(EditText target, boolean allowBundle) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(8), dp(18), 0);

        LinearLayout searchRow = new LinearLayout(this);
        searchRow.setOrientation(LinearLayout.HORIZONTAL);
        searchRow.setGravity(Gravity.CENTER_VERTICAL);
        Button bundle = button("🎁 Bundle", CARD, TEXT);
        bundle.setTextSize(13);
        bundle.setVisibility(allowBundle ? View.VISIBLE : View.GONE);
        if (allowBundle) {
            searchRow.addView(bundle, new LinearLayout.LayoutParams(dp(132), dp(48)));
        }
        EditText search = input("Oyunun adını yazıb axtar");
        LinearLayout.LayoutParams searchLp = new LinearLayout.LayoutParams(0, dp(48), 1f);
        if (allowBundle) searchLp.setMargins(dp(8), 0, 0, 0);
        searchRow.addView(search, searchLp);

        Button clearSearch = button("✕", CARD, MUTED);
        clearSearch.setTextSize(12);
        clearSearch.setVisibility(View.GONE);
        LinearLayout.LayoutParams clearLp = new LinearLayout.LayoutParams(dp(44), dp(48));
        clearLp.setMargins(dp(8), 0, 0, 0);
        searchRow.addView(clearSearch, clearLp);
        box.addView(searchRow);
        spacer(box, 8);

        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list);
        box.addView(scroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(330)));

        Button applyBundle = button("Seçilənləri təsdiqlə", GREEN, Color.WHITE);
        applyBundle.setTextSize(14);
        applyBundle.setVisibility(View.GONE);
        LinearLayout.LayoutParams applyLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        applyLp.setMargins(0, dp(8), 0, 0);
        box.addView(applyBundle, applyLp);

        final boolean[] bundleMode = {allowBundle && parseAccountSalesGameSelection(target.getText().toString()).size() > 1};
        final ArrayList<String> selectedGames = parseAccountSalesGameSelection(target.getText().toString());
        final AlertDialog[] dialogHolder = new AlertDialog[1];
        final Runnable[] renderHolder = new Runnable[1];

        Runnable updateBundleUi = () -> {
            bundle.setText(bundleMode[0] ? "✓ 🎁 Bundle" : "🎁 Bundle");
            bundle.setBackground(bg(bundleMode[0] ? GREEN : CARD, 12, bundleMode[0] ? GREEN : BORDER));
            bundle.setTextColor(bundleMode[0] ? Color.WHITE : TEXT);
            applyBundle.setVisibility(bundleMode[0] ? View.VISIBLE : View.GONE);
            applyBundle.setText("Seçilənləri təsdiqlə (" + selectedGames.size() + ")");
        };

        renderHolder[0] = () -> {
            list.removeAllViews();
            String typed = search.getText().toString().trim();
            clearSearch.setVisibility(typed.isEmpty() ? View.GONE : View.VISIBLE);
            String q = typed.toLowerCase(Locale.ROOT);
            int count = 0;
            boolean exactMatch = false;
            for (int i = 0; i < accountSalesGameChoices.length(); i++) {
                JSONObject row = accountSalesGameChoices.optJSONObject(i);
                String name = row == null ? accountSalesGameChoices.optString(i, "") : row.optString("game_name", "");
                name = name.trim();
                if (name.isEmpty() || (!q.isEmpty() && !name.toLowerCase(Locale.ROOT).contains(q))) continue;
                if (!typed.isEmpty() && name.equalsIgnoreCase(typed)) exactMatch = true;
                count++;
                boolean isSelected = bundleMode[0] && accountSalesGameSelectionContains(selectedGames, name);
                Button choose = button((isSelected ? "☑ " : "") + name, isSelected ? GREEN : CARD, isSelected ? Color.WHITE : TEXT);
                choose.setTextSize(14);
                final String selected = name;
                if (bundleMode[0]) {
                    installAccountSalesBundleGameHoldActions(choose, selected, target, search, dialogHolder, renderHolder, selectedGames, updateBundleUi);
                } else {
                    installAccountSalesGameHoldActions(choose, selected, target, search, dialogHolder, renderHolder);
                }
                list.addView(choose, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
                spacer(list, 4);
            }
            if (count == 0) {
                list.addView(empty(typed.isEmpty() ? "Oyun siyahısı boşdur." : "Uyğun oyun tapılmadı."));
            }
            if (!typed.isEmpty() && !exactMatch) {
                spacer(list, 6);
                Button createGame = button("＋ Yeni oyun yarat", GREEN, Color.WHITE);
                createGame.setTextSize(14);
                createGame.setOnClickListener(v -> {
                    if (bundleMode[0]) {
                        createAccountSalesGameForBundleFromPicker(typed, target, search, dialogHolder[0], selectedGames, renderHolder[0], updateBundleUi);
                    } else {
                        createAccountSalesGameFromPicker(typed, target, dialogHolder[0]);
                    }
                });
                list.addView(createGame, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50)));
            }
            updateBundleUi.run();
        };
        search.addTextChangedListener(new SimpleTextWatcher(renderHolder[0]));
        clearSearch.setOnClickListener(v -> {
            search.setText("");
            search.requestFocus();
        });

        if (allowBundle) {
            bundle.setOnClickListener(v -> {
                bundleMode[0] = !bundleMode[0];
                if (bundleMode[0] && selectedGames.isEmpty()) {
                    selectedGames.addAll(parseAccountSalesGameSelection(target.getText().toString()));
                }
                if (!bundleMode[0] && selectedGames.size() > 1) {
                    String first = selectedGames.get(0);
                    selectedGames.clear();
                    selectedGames.add(first);
                    target.setText(first);
                }
                renderHolder[0].run();
            });
            applyBundle.setOnClickListener(v -> {
                if (selectedGames.isEmpty()) {
                    toast("Bundle üçün ən azı bir oyun seç.");
                    return;
                }
                target.setText(joinAccountSalesGameSelection(selectedGames));
                if (dialogHolder[0] != null) dialogHolder[0].dismiss();
            });
        }

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Oyunun adı")
                .setView(box)
                .setNegativeButton("Bağla", null)
                .create();
        dialogHolder[0] = dialog;
        dialog.setOnShowListener(d -> {
            updateBundleUi.run();
            // Picker hər açılışda WordPress-dən təzə oyun siyahısını alır.
            // Beləliklə serverdə “Bazanı tam təmizlə” edildikdən sonra köhnə oyun adları RAM-dan geri görünmür.
            list.removeAllViews();
            list.addView(empty("Oyun siyahısı yenilənir..."));
            loadAccountSalesJson("/overview?section=settings", result -> {
                JSONArray loadedGames = result.optJSONArray("game_names");
                accountSalesGameChoices = loadedGames == null ? new JSONArray() : loadedGames;
                JSONArray onlineEmails = result.optJSONArray("online_emails");
                accountSalesOnlineEmails = onlineEmails == null ? new JSONArray() : onlineEmails;
                JSONArray onlineAccounts = result.optJSONArray("online_accounts");
                accountSalesOnlineAccounts = onlineAccounts == null ? new JSONArray() : onlineAccounts;
                renderHolder[0].run();
            });
        });
        dialog.show();
    }

    private void installAccountSalesBundleGameHoldActions(Button gameButton, String gameName, EditText target,
                                                           EditText search, AlertDialog[] pickerDialog,
                                                           Runnable[] rerender, ArrayList<String> selectedGames,
                                                           Runnable updateBundleUi) {
        final Handler holdHandler = new Handler(Looper.getMainLooper());
        final float[] down = new float[2];
        final boolean[] holdFired = {false};
        final int moveTolerance = dp(12);
        final Runnable openActions = () -> {
            holdFired[0] = true;
            showAccountSalesBundleGameActions(gameName, target, search,
                    pickerDialog != null && pickerDialog.length > 0 ? pickerDialog[0] : null,
                    rerender != null && rerender.length > 0 ? rerender[0] : null,
                    selectedGames, updateBundleUi);
        };

        gameButton.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    down[0] = event.getX();
                    down[1] = event.getY();
                    holdFired[0] = false;
                    holdHandler.removeCallbacks(openActions);
                    holdHandler.postDelayed(openActions, 1000L);
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (Math.abs(event.getX() - down[0]) > moveTolerance || Math.abs(event.getY() - down[1]) > moveTolerance) {
                        holdHandler.removeCallbacks(openActions);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    holdHandler.removeCallbacks(openActions);
                    break;
                case MotionEvent.ACTION_CANCEL:
                    holdHandler.removeCallbacks(openActions);
                    holdFired[0] = false;
                    break;
                default:
                    break;
            }
            return false;
        });
        gameButton.setOnClickListener(v -> {
            if (holdFired[0]) {
                holdFired[0] = false;
                return;
            }
            toggleAccountSalesGameSelection(selectedGames, gameName);
            if (updateBundleUi != null) updateBundleUi.run();
            if (rerender != null && rerender.length > 0 && rerender[0] != null) rerender[0].run();
        });
    }

    private void showAccountSalesBundleGameActions(String gameName, EditText target, EditText search,
                                                    AlertDialog pickerDialog, Runnable rerender,
                                                    ArrayList<String> selectedGames, Runnable updateBundleUi) {
        new AlertDialog.Builder(this)
                .setTitle(gameName)
                .setItems(new String[]{"Düzənlə"}, (dialog, which) -> {
                    if (which == 0) {
                        showAccountSalesRenameGameDialogForBundle(gameName, target, search, pickerDialog, rerender, selectedGames, updateBundleUi);
                    }
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private void createAccountSalesGameForBundleFromPicker(String initialName, EditText target, EditText search,
                                                           AlertDialog pickerDialog, ArrayList<String> selectedGames,
                                                           Runnable rerender, Runnable updateBundleUi) {
        String newName = initialName == null ? "" : initialName.trim();
        if (newName.isEmpty()) {
            toast("Oyun adını daxil et.");
            return;
        }
        JSONObject payload = new JSONObject();
        try { payload.put("game_name", newName); } catch (Exception ignored) {}
        postAccountSalesJson("/game/save", payload, result -> {
            JSONArray refreshed = result.optJSONArray("game_names");
            if (refreshed != null) accountSalesGameChoices = refreshed;
            String savedName = result.optString("game_name", newName).trim();
            if (savedName.isEmpty()) savedName = newName;
            if (!accountSalesGameSelectionContains(selectedGames, savedName)) selectedGames.add(savedName);
            if (search != null) {
                search.setText("");
                search.clearFocus();
            }
            if (updateBundleUi != null) updateBundleUi.run();
            if (rerender != null) rerender.run();
            toast("Yeni oyun yaradıldı və Bundle-a seçildi.");
        });
    }

    private void createAccountSalesGameFromPicker(String initialName, EditText target, AlertDialog pickerDialog) {
        String newName = initialName == null ? "" : initialName.trim();
        if (newName.isEmpty()) {
            toast("Oyun adını daxil et.");
            return;
        }
        JSONObject payload = new JSONObject();
        try { payload.put("game_name", newName); } catch (Exception ignored) {}
        postAccountSalesJson("/game/save", payload, result -> {
            JSONArray refreshed = result.optJSONArray("game_names");
            if (refreshed != null) accountSalesGameChoices = refreshed;
            String savedName = result.optString("game_name", newName).trim();
            target.setText(savedName.isEmpty() ? newName : savedName);
            toast("Yeni oyun yaradıldı və seçildi.");
            if (pickerDialog != null) pickerDialog.dismiss();
        });
    }

    private void showAccountSalesCreateGameDialogForBundle(String initialName, EditText target, EditText search,
                                                           AlertDialog pickerDialog, ArrayList<String> selectedGames,
                                                           Runnable rerender, Runnable updateBundleUi) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        EditText name = input("Yeni oyun adı");
        name.setText(initialName == null ? "" : initialName.trim());
        name.setSelection(name.getText().length());
        box.addView(name);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Yeni oyun yarat")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yarat və seç", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String newName = name.getText().toString().trim();
            if (newName.isEmpty()) {
                toast("Oyun adını daxil et.");
                return;
            }
            JSONObject payload = new JSONObject();
            try { payload.put("game_name", newName); } catch (Exception ignored) {}
            postAccountSalesJson("/game/save", payload, result -> {
                JSONArray refreshed = result.optJSONArray("game_names");
                if (refreshed != null) accountSalesGameChoices = refreshed;
                String savedName = result.optString("game_name", newName).trim();
                if (savedName.isEmpty()) savedName = newName;
                if (!accountSalesGameSelectionContains(selectedGames, savedName)) selectedGames.add(savedName);
                if (search != null) search.setText("");
                if (updateBundleUi != null) updateBundleUi.run();
                if (rerender != null) rerender.run();
                toast("Yeni oyun əlavə edildi və Bundle-a seçildi.");
                dialog.dismiss();
            });
        }));
        dialog.show();
    }

    private void showAccountSalesRenameGameDialogForBundle(String oldName, EditText target, EditText search,
                                                           AlertDialog pickerDialog, Runnable rerender,
                                                           ArrayList<String> selectedGames, Runnable updateBundleUi) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        EditText name = input("Düzgün oyun adı");
        name.setText(oldName == null ? "" : oldName);
        name.setSelection(name.getText().length());
        box.addView(name);
        TextView note = text("Bu dəyişiklik həmin oyun adı ilə olan əvvəlki Satılan və Satılmayan bütün hesablara tətbiq ediləcək.", 12, MUTED, false);
        note.setPadding(0, dp(8), 0, 0);
        box.addView(note);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Oyun adını düzəlt")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yadda saxla", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String newName = name.getText().toString().trim();
            if (newName.isEmpty()) {
                toast("Oyun adı boş ola bilməz.");
                return;
            }
            JSONObject payload = new JSONObject();
            try {
                payload.put("old_name", oldName == null ? "" : oldName);
                payload.put("new_name", newName);
            } catch (Exception ignored) {}
            postAccountSalesJson("/game/save", payload, result -> {
                JSONArray refreshed = result.optJSONArray("game_names");
                if (refreshed != null) accountSalesGameChoices = refreshed;
                String savedName = result.optString("game_name", newName).trim();
                if (savedName.isEmpty()) savedName = newName;
                for (int i = 0; i < selectedGames.size(); i++) {
                    if (selectedGames.get(i).equalsIgnoreCase(oldName == null ? "" : oldName)) {
                        selectedGames.set(i, savedName);
                    }
                }
                int changed = result.optInt("updated_records", 0);
                toast("Oyun adı düzəldildi. " + changed + " əvvəlki hesab yeniləndi.");
                dialog.dismiss();
                if (search != null) search.setText("");
                if (updateBundleUi != null) updateBundleUi.run();
                if (rerender != null) rerender.run();
            });
        }));
        dialog.show();
    }

    private void installAccountSalesGameHoldActions(Button gameButton, String gameName, EditText target,
                                                     EditText search, AlertDialog[] pickerDialog,
                                                     Runnable[] rerender) {
        final Handler holdHandler = new Handler(Looper.getMainLooper());
        final float[] down = new float[2];
        final boolean[] holdFired = {false};
        final int moveTolerance = dp(12);
        final Runnable openActions = () -> {
            holdFired[0] = true;
            showAccountSalesGameActions(gameName, target, search,
                    pickerDialog != null && pickerDialog.length > 0 ? pickerDialog[0] : null,
                    rerender != null && rerender.length > 0 ? rerender[0] : null);
        };

        gameButton.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    down[0] = event.getX();
                    down[1] = event.getY();
                    holdFired[0] = false;
                    holdHandler.removeCallbacks(openActions);
                    holdHandler.postDelayed(openActions, 1000L);
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (Math.abs(event.getX() - down[0]) > moveTolerance || Math.abs(event.getY() - down[1]) > moveTolerance) {
                        holdHandler.removeCallbacks(openActions);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    holdHandler.removeCallbacks(openActions);
                    break;
                case MotionEvent.ACTION_CANCEL:
                    holdHandler.removeCallbacks(openActions);
                    holdFired[0] = false;
                    break;
                default:
                    break;
            }
            return false;
        });
        gameButton.setOnClickListener(v -> {
            if (holdFired[0]) {
                holdFired[0] = false;
                return;
            }
            target.setText(gameName);
            if (pickerDialog != null && pickerDialog.length > 0 && pickerDialog[0] != null) {
                pickerDialog[0].dismiss();
            }
        });
    }

    private void showAccountSalesGameActions(String gameName, EditText target, EditText search,
                                             AlertDialog pickerDialog, Runnable rerender) {
        new AlertDialog.Builder(this)
                .setTitle(gameName)
                .setItems(new String[]{"Düzənlə"}, (dialog, which) -> {
                    if (which == 0) {
                        showAccountSalesRenameGameDialog(gameName, target, search, pickerDialog, rerender);
                    }
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private void showAccountSalesCreateGameDialog(String initialName, EditText target, AlertDialog pickerDialog) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        EditText name = input("Yeni oyun adı");
        name.setText(initialName == null ? "" : initialName.trim());
        name.setSelection(name.getText().length());
        box.addView(name);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Yeni oyun yarat")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yarat", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String newName = name.getText().toString().trim();
            if (newName.isEmpty()) {
                toast("Oyun adını daxil et.");
                return;
            }
            JSONObject payload = new JSONObject();
            try { payload.put("game_name", newName); } catch (Exception ignored) {}
            postAccountSalesJson("/game/save", payload, result -> {
                JSONArray refreshed = result.optJSONArray("game_names");
                if (refreshed != null) accountSalesGameChoices = refreshed;
                String savedName = result.optString("game_name", newName).trim();
                target.setText(savedName.isEmpty() ? newName : savedName);
                toast("Yeni oyun adı əlavə edildi.");
                dialog.dismiss();
                if (pickerDialog != null) pickerDialog.dismiss();
            });
        }));
        dialog.show();
    }

    private void showAccountSalesRenameGameDialog(String oldName, EditText target, EditText search,
                                                   AlertDialog pickerDialog, Runnable rerender) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(8), dp(20), 0);
        EditText name = input("Düzgün oyun adı");
        name.setText(oldName == null ? "" : oldName);
        name.setSelection(name.getText().length());
        box.addView(name);
        TextView note = text("Bu dəyişiklik həmin oyun adı ilə olan əvvəlki Satılan və Satılmayan bütün hesablara tətbiq ediləcək.", 12, MUTED, false);
        note.setPadding(0, dp(8), 0, 0);
        box.addView(note);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Oyun adını düzəlt")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yadda saxla", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String newName = name.getText().toString().trim();
            if (newName.isEmpty()) {
                toast("Oyun adı boş ola bilməz.");
                return;
            }
            JSONObject payload = new JSONObject();
            try {
                payload.put("old_name", oldName == null ? "" : oldName);
                payload.put("new_name", newName);
            } catch (Exception ignored) {}
            postAccountSalesJson("/game/save", payload, result -> {
                JSONArray refreshed = result.optJSONArray("game_names");
                if (refreshed != null) accountSalesGameChoices = refreshed;
                String savedName = result.optString("game_name", newName).trim();
                if (target.getText().toString().trim().equalsIgnoreCase(oldName == null ? "" : oldName)) {
                    target.setText(savedName.isEmpty() ? newName : savedName);
                }
                int changed = result.optInt("updated_records", 0);
                toast("Oyun adı düzəldildi. " + changed + " əvvəlki hesab yeniləndi.");
                dialog.dismiss();
                if (search != null) search.setText(savedName.isEmpty() ? newName : savedName);
                if (rerender != null) rerender.run();
            });
        }));
        dialog.show();
    }

    private void showAccountSalesCustomerPicker(EditText nameTarget, EditText phoneTarget) {
        showAccountSalesCustomerPicker(nameTarget, phoneTarget, false);
    }

    private void showAccountSalesCustomerPicker(EditText nameTarget, EditText phoneTarget, boolean allowCreateWhenMissing) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(8), dp(18), 0);
        EditText search = input("Ad soyad və ya telefonla axtar");
        box.addView(search);
        spacer(box, 8);
        ScrollView scroll = new ScrollView(this);
        LinearLayout list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(list);
        box.addView(scroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(330)));

        final AlertDialog[] dialogHolder = new AlertDialog[1];
        Runnable render = () -> {
            list.removeAllViews();
            String q = search.getText().toString().trim().toLowerCase(Locale.ROOT);
            int count = 0;
            for (int i = 0; i < accountSalesCustomerChoices.length(); i++) {
                JSONObject row = accountSalesCustomerChoices.optJSONObject(i);
                if (row == null) continue;
                String name = row.optString("customer_name", "").trim();
                String phone = row.optString("phone", "").trim();
                String haystack = (name + " " + phone).toLowerCase(Locale.ROOT);
                if (name.isEmpty() || (!q.isEmpty() && !haystack.contains(q))) continue;
                count++;
                String label = phone.isEmpty() ? name : name + "  •  " + phone;
                Button choose = button(label, CARD, TEXT);
                choose.setTextSize(14);
                final String selectedName = name;
                final String selectedPhone = phone;
                choose.setOnClickListener(v -> {
                    nameTarget.setText(selectedName);
                    phoneTarget.setText(selectedPhone);
                    if (dialogHolder[0] != null) dialogHolder[0].dismiss();
                });
                list.addView(choose, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
                spacer(list, 4);
            }
            if (count == 0) {
                list.addView(empty(q.isEmpty() ? "Müştəri siyahısı boşdur." : "Uyğun müştəri tapılmadı."));
                if (allowCreateWhenMissing && !q.isEmpty()) {
                    spacer(list, 8);
                    Button createCustomer = button("＋ Yeni müştəri yarat", BLUE, Color.WHITE);
                    createCustomer.setTextSize(13);
                    createCustomer.setOnClickListener(v -> showAccountSalesQuickCreateCustomerDialog(
                            search.getText().toString().trim(), nameTarget, phoneTarget, dialogHolder[0]));
                    list.addView(createCustomer, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));
                }
            }
        };
        search.addTextChangedListener(new SimpleTextWatcher(render));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Ad soyad")
                .setView(box)
                .setNegativeButton("Bağla", null)
                .setPositiveButton("Yazdığımı istifadə et", null)
                .create();
        dialogHolder[0] = dialog;
        dialog.setOnShowListener(d -> {
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                String typed = search.getText().toString().trim();
                if (typed.isEmpty()) {
                    toast("Ad soyad yaz və ya siyahıdan seç.");
                    return;
                }
                nameTarget.setText(typed);
                phoneTarget.setText("");
                dialog.dismiss();
            });
            render.run();
        });
        dialog.show();
    }

    private boolean accountSalesCustomerPhoneExists(String phoneValue, String excludePhone) {
        String normalized = accountSalesPhone(phoneValue == null ? "" : phoneValue);
        String excluded = accountSalesPhone(excludePhone == null ? "" : excludePhone);
        if (normalized.isEmpty()) return false;
        for (int i = 0; i < accountSalesCustomerChoices.length(); i++) {
            JSONObject row = accountSalesCustomerChoices.optJSONObject(i);
            if (row == null) continue;
            String existing = accountSalesPhone(row.optString("phone", ""));
            if (existing.isEmpty()) continue;
            if (!excluded.isEmpty() && existing.equals(excluded)) continue;
            if (existing.equals(normalized)) return true;
        }
        return false;
    }

    private void showAccountSalesQuickCreateCustomerDialog(String initialName, EditText nameTarget, EditText phoneTarget, AlertDialog parentDialog) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(10), dp(18), 0);

        TextView nameLabel = text("Ad soyad *", 13, MUTED, true);
        box.addView(nameLabel);
        EditText customerName = input("CAN EMRE");
        customerName.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        customerName.setText(initialName == null ? "" : initialName.trim());
        box.addView(customerName);
        spacer(box, 10);

        TextView phoneLabel = text("Telefon *", 13, MUTED, true);
        box.addView(phoneLabel);
        EditText customerPhone = input("0501234567 və ya +7 912 345 67 89");
        customerPhone.setInputType(InputType.TYPE_CLASS_PHONE);
        installAccountPhoneSpacing(customerPhone);
        box.addView(customerPhone);

        final AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle("Yeni müştəri yarat")
                .setView(box)
                .setNegativeButton("Ləğv et", null)
                .setPositiveButton("Yarat", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String nameValue = customerName.getText().toString().trim();
            String phoneValue = accountSalesPhone(customerPhone.getText().toString().trim());
            customerPhone.setText(phoneValue);
            if (nameValue.isEmpty()) {
                toast("Ad soyad boş ola bilməz.");
                customerName.requestFocus();
                return;
            }
            if (phoneValue.isEmpty()) {
                toast("Telefon boş ola bilməz.");
                customerPhone.requestFocus();
                return;
            }
            if (accountSalesCustomerPhoneExists(phoneValue, "")) {
                toast("Bu telefon nömrəsi ilə müştəri artıq qeydiyyatdadır.");
                customerPhone.requestFocus();
                return;
            }
            JSONObject payload = new JSONObject();
            try {
                payload.put("customer_name", nameValue);
                payload.put("phone", phoneValue);
            } catch (Exception ignored) {}
            postAccountSalesJson("/customer/save", payload, result -> {
                String savedName = result.optString("customer_name", nameValue).trim();
                String savedPhone = result.optString("phone", phoneValue).trim();
                loadAccountSalesJson("/overview?section=settings", refreshed -> {
                    JSONArray loadedCustomers = refreshed.optJSONArray("customers");
                    accountSalesCustomerChoices = loadedCustomers == null ? new JSONArray() : loadedCustomers;
                    nameTarget.setText(savedName.isEmpty() ? nameValue : savedName);
                    phoneTarget.setText(savedPhone.isEmpty() ? phoneValue : savedPhone);
                    if (parentDialog != null) parentDialog.dismiss();
                    dialog.dismiss();
                    toast("Yeni müştəri yaradıldı və seçildi.");
                }, message -> {
                    nameTarget.setText(savedName.isEmpty() ? nameValue : savedName);
                    phoneTarget.setText(savedPhone.isEmpty() ? phoneValue : savedPhone);
                    if (parentDialog != null) parentDialog.dismiss();
                    dialog.dismiss();
                    toast("Yeni müştəri yaradıldı və seçildi.");
                });
            });
        }));
        dialog.show();
    }

    private void showAccountSalesNewCustomer(String sourceSection) {
        final String returnSection = accountSalesReturnSection(sourceSection);
        ScrollView sv = screenWithBody("Yeni müştəri yarat", true, () -> showAccountSales(returnSection));
        LinearLayout body = scrollBody(sv);

        LinearLayout c = card();
        c.addView(text("Yeni müştəri", 18, TEXT, true));
        TextView info = text("Müştərini hesab satışı etmədən əvvəl yadda saxlaya bilərsən.", 12, MUTED, false);
        info.setPadding(0, dp(4), 0, dp(10));
        c.addView(info);

        EditText customerName = accountField(c, "Ad soyad *", "CAN EMRE", "", InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        EditText customerPhone = accountField(c, "Telefon *", "0501234567 və ya +7 912 345 67 89", "", InputType.TYPE_CLASS_PHONE);

        Button saveCustomer = button("Müştərini yarat", BLUE, Color.WHITE);
        c.addView(saveCustomer);
        body.addView(c);

        saveCustomer.setOnClickListener(v -> {
            String nameValue = customerName.getText().toString().trim();
            String phoneValue = accountSalesPhone(customerPhone.getText().toString().trim());
            customerPhone.setText(phoneValue);
            if (nameValue.isEmpty()) {
                toast("Ad soyad boş ola bilməz.");
                customerName.requestFocus();
                return;
            }
            if (phoneValue.isEmpty()) {
                toast("Telefon boş ola bilməz.");
                customerPhone.requestFocus();
                return;
            }
            if (accountSalesCustomerPhoneExists(phoneValue, "")) {
                toast("Bu telefon nömrəsi ilə müştəri artıq qeydiyyatdadır.");
                customerPhone.requestFocus();
                return;
            }
            JSONObject payload = new JSONObject();
            try {
                payload.put("customer_name", nameValue);
                payload.put("phone", phoneValue);
            } catch (Exception ignored) {}
            postAccountSalesJson("/customer/save", payload, result -> {
                toast("Müştəri yaradıldı.");
                if ("customers".equals(returnSection)) accountSalesSearchQuery = "";
                showAccountSales(returnSection);
            });
        });
    }

    private EditText accountField(LinearLayout body, String label, String hint, String value, int inputType) {
        TextView l = text(label, 13, MUTED, true);
        body.addView(l);
        EditText e = input(hint);
        e.setInputType(inputType);
        String initialValue = value == null ? "" : value;
        if (inputType == InputType.TYPE_CLASS_PHONE) {
            installAccountPhoneSpacing(e);
            initialValue = accountSalesPhone(initialValue);
        }
        e.setText(initialValue);
        body.addView(e);
        spacer(body, 10);
        return e;
    }

    private Spinner accountSpinnerField(LinearLayout body, String label, String[] options, String selected) {
        TextView l = text(label, 13, MUTED, true);
        body.addView(l);
        Spinner spinner = new Spinner(this);
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, options);
        spinner.setAdapter(adapter);
        spinner.setBackground(bg(CARD, 14, BORDER));
        spinner.setPadding(dp(10), 0, dp(10), 0);
        int index = 0;
        for (int i = 0; i < options.length; i++) if (options[i].equals(selected)) { index = i; break; }
        spinner.setSelection(index);
        body.addView(spinner, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54)));
        spacer(body, 10);
        return spinner;
    }

    private void renderAccountSalesCustomers(LinearLayout host, JSONArray customers, String query) {
        host.removeAllViews();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        int visible = 0;
        for (int i = 0; i < customers.length(); i++) {
            JSONObject customer = customers.optJSONObject(i);
            if (customer == null) continue;
            String haystack = customer.optString("customer_name", "") + " " + customer.optString("phone", "");
            if (!q.isEmpty() && !haystack.toLowerCase(Locale.ROOT).contains(q)) continue;
            visible++;
            LinearLayout c = card();
            String detail = customer.optString("customer_name", "Müştəri")
                    + "  •  " + customer.optString("phone", "")
                    + "  •  " + customer.optInt("game_count", 0) + " alış"
                    + "  •  " + customer.optString("total_amount_formatted", money(customer.optDouble("total_amount", 0)));
            TextView inline = text(detail, 14, TEXT, true);
            inline.setSingleLine(true);
            c.addView(inline);

            installAccountSalesCustomerCardActions(c, customer);
            host.addView(c);
        }
        if (visible == 0) host.addView(empty(q.isEmpty() ? "Müştəri yoxdur." : "Axtarışa uyğun müştəri tapılmadı."));
    }

    private void showAccountSalesCustomerDetail(JSONObject customer) {
        accountSalesCustomerDetailContext = customer;
        String phone = customer.optString("phone", "");
        ScrollView sv = screenWithBody("Müştəri • " + customer.optString("customer_name", ""), true, () -> showAccountSales("customers"));
        LinearLayout body = scrollBody(sv);
        LinearLayout summary = card();
        summary.addView(text(customer.optString("customer_name", "Müştəri"), 18, TEXT, true));
        summary.addView(text(phone, 13, MUTED, false));
        TextView purchaseTotal = text("", 13, TEXT, true);
        summary.addView(purchaseTotal);
        summary.addView(text("Düzəliş üçün oyunu 2 saniyə basılı saxlayın.", 12, MUTED, false));
        body.addView(summary);
        LinearLayout host = new LinearLayout(this);
        host.setOrientation(LinearLayout.VERTICAL);
        host.addView(empty("Alışlar yüklənir..."));
        body.addView(host);
        loadAccountSalesJson("/customer?phone=" + urlEncode(phone), result -> {
            host.removeAllViews();
            JSONArray records = result.optJSONArray("records");
            int soldCount = 0;
            long totalCents = 0;
            for (int i = 0; records != null && i < records.length(); i++) {
                JSONObject item = records.optJSONObject(i);
                if (item == null || !"Satılıb".equals(item.optString("stock_status", ""))) continue;
                soldCount++;
                totalCents += Math.round(item.optDouble("price", 0) * 100);
            }
            purchaseTotal.setText(soldCount + " alış  •  " + money(totalCents / 100.0));
            if (records == null || records.length() == 0) {
                host.addView(empty("Alış tarixçəsi yoxdur."));
                return;
            }
            JSONObject emptySettings = new JSONObject();
            for (int i = 0; i < records.length(); i++) {
                JSONObject row = records.optJSONObject(i);
                if (row == null) continue;
                host.addView(buildAccountSalesRecordCard(row, emptySettings, "customer"));
            }
        }, message -> {
            host.removeAllViews();
            host.addView(empty(message));
        });
    }

    private void installAccountSalesCustomerCardActions(View card, JSONObject customer) {
        card.setClickable(true);
        card.setFocusable(true);

        final Handler holdHandler = new Handler(Looper.getMainLooper());
        final float[] down = new float[2];
        final boolean[] holdFired = {false};
        final int moveTolerance = dp(12);
        final Runnable openActions = () -> {
            holdFired[0] = true;
            showAccountSalesCustomerActions(customer);
        };

        card.setOnTouchListener((v, event) -> {
            switch (event.getActionMasked()) {
                case MotionEvent.ACTION_DOWN:
                    down[0] = event.getX();
                    down[1] = event.getY();
                    holdFired[0] = false;
                    holdHandler.removeCallbacks(openActions);
                    holdHandler.postDelayed(openActions, 1000L);
                    break;
                case MotionEvent.ACTION_MOVE:
                    if (Math.abs(event.getX() - down[0]) > moveTolerance || Math.abs(event.getY() - down[1]) > moveTolerance) {
                        holdHandler.removeCallbacks(openActions);
                    }
                    break;
                case MotionEvent.ACTION_UP:
                    holdHandler.removeCallbacks(openActions);
                    if (!holdFired[0]) {
                        showAccountSalesCustomerDetail(customer);
                    }
                    holdFired[0] = false;
                    break;
                case MotionEvent.ACTION_CANCEL:
                    holdHandler.removeCallbacks(openActions);
                    holdFired[0] = false;
                    break;
                default:
                    break;
            }
            return true;
        });
    }

    private void showAccountSalesCustomerActions(JSONObject customer) {
        new AlertDialog.Builder(this)
                .setTitle(customer.optString("customer_name", "Müştəri"))
                .setItems(new String[]{"Düzənlə"}, (dialog, which) -> {
                    if (which == 0) showAccountSalesEditCustomer(customer);
                })
                .setNegativeButton("Bağla", null)
                .show();
    }

    private void showAccountSalesEditCustomer(JSONObject customer) {
        ScrollView sv = screenWithBody("Müştərini düzəlt", true, () -> showAccountSales("customers"));
        LinearLayout body = scrollBody(sv);

        LinearLayout card = card();
        card.addView(text("Müştəri məlumatları", 17, TEXT, true));
        spacer(card, 6);
        EditText customerName = accountField(card, "Ad soyad *", "CAN EMRE", customer.optString("customer_name", ""), InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS);
        EditText customerPhone = accountField(card, "Telefon *", "0501234567 və ya +7 912 345 67 89", customer.optString("phone", ""), InputType.TYPE_CLASS_PHONE);

        TextView note = text("Buradan müştərinin ad soyadını və ya telefon nömrəsini düzəldə bilərsən.", 12, MUTED, false);
        note.setPadding(dp(4), dp(4), dp(4), dp(10));
        card.addView(note);

        Button save = button("Dəyişiklikləri yadda saxla", BLUE, Color.WHITE);
        card.addView(save);
        body.addView(card);

        save.setOnClickListener(v -> {
            String nameValue = customerName.getText().toString().trim();
            String phoneValue = accountSalesPhone(customerPhone.getText().toString().trim());
            customerPhone.setText(phoneValue);

            if (nameValue.isEmpty()) {
                toast("Ad soyad boş ola bilməz.");
                customerName.requestFocus();
                return;
            }
            if (phoneValue.isEmpty()) {
                toast("Telefon boş ola bilməz.");
                customerPhone.requestFocus();
                return;
            }
            String oldPhoneValue = accountSalesPhone(customer.optString("phone", ""));
            if (accountSalesCustomerPhoneExists(phoneValue, oldPhoneValue)) {
                toast("Bu telefon nömrəsi başqa müştəridə artıq qeydiyyatdadır.");
                customerPhone.requestFocus();
                return;
            }

            JSONObject payload = new JSONObject();
            try {
                payload.put("id", customer.optInt("id", 0));
                payload.put("customer_name", nameValue);
                payload.put("phone", phoneValue);
                String oldPhone = customer.optString("phone", "").trim();
                if (!oldPhone.isEmpty()) payload.put("old_phone", oldPhone);
            } catch (Exception ignored) {}

            postAccountSalesJson("/customer/save", payload, result -> {
                JSONArray refreshed = result.optJSONArray("customers");
                if (refreshed != null) accountSalesCustomerChoices = refreshed;
                toast("Müştəri məlumatları yeniləndi.");
                showAccountSales("customers");
            });
        });
    }

    private void renderAccountSalesSettings(LinearLayout host, JSONObject settings) {
        host.removeAllViews();
        LinearLayout c = card();
        c.addView(text("Plugin ayarları", 17, TEXT, true));
        spacer(c, 6);
        EditText currency = accountField(c, "Pul vahidi", "AZN", settings.optString("currency", "AZN"), InputType.TYPE_CLASS_TEXT);
        Spinner stock = accountSpinnerField(c, "Default stok", new String[]{"Satılıb", "Satılmayıb"}, settings.optString("default_stock_status", "Satılıb"));
        CheckBox phoneFormat = new CheckBox(this);
        phoneFormat.setText("Telefon formatlama aktivdir");
        phoneFormat.setTextColor(TEXT);
        phoneFormat.setChecked("1".equals(settings.optString("phone_format_enabled", "1")) || settings.optBoolean("phone_format_enabled", false));
        c.addView(phoneFormat);
        spacer(c, 8);
        Button save = button("Ayarları saxla", BLUE, Color.WHITE);
        c.addView(save);
        save.setOnClickListener(v -> {
            JSONObject payload = new JSONObject();
            try {
                payload.put("currency", currency.getText().toString());
                payload.put("default_stock_status", String.valueOf(stock.getSelectedItem()));
                // Ödəniş seçimi UI-dan ləğv edilib; köhnə server ayarını dəyişmədən saxla.
                payload.put("default_payment_type", settings.optString("default_payment_type", "Nağd"));
                payload.put("phone_format_enabled", phoneFormat.isChecked());
            } catch (Exception ignored) {}
            postAccountSalesJson("/settings", payload, result -> {
                toast("Hesab Satışı ayarları yadda saxlandı.");
                showAccountSales("settings");
            });
        });
        host.addView(c);

        LinearLayout connection = card();
        connection.addView(text("Mobil bağlantı", 16, TEXT, true));
        connection.addView(text(getAccountSalesSite(), 12, MUTED, false));
        Button change = button("WordPress / API açarını dəyiş", CARD, TEXT);
        connection.addView(change);
        change.setOnClickListener(v -> showAccountSalesConnection());
        host.addView(connection);
    }

    private interface AccountSalesFailure { void accept(String message); }

    private void loadAccountSalesJson(String path, JsonConsumer success, AccountSalesFailure failure) {
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject result = accountSalesRequest(getAccountSalesSite(), path, "GET", null, loadAccountSalesApiKey());
                runOnUiThread(() -> {
                    setBusy(false);
                    success.accept(result);
                });
            } catch (Exception ex) {
                String message = accountSalesErrorMessage(ex);
                runOnUiThread(() -> {
                    setBusy(false);
                    if (failure != null) failure.accept(message);
                    else toast(message);
                });
            }
        });
    }

    private void loadAccountSalesJson(String path, JsonConsumer success) {
        loadAccountSalesJson(path, success, null);
    }

    private void postAccountSalesJson(String path, JSONObject payload, JsonConsumer success) {
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject result = accountSalesRequest(getAccountSalesSite(), path, "POST", payload, loadAccountSalesApiKey());
                runOnUiThread(() -> {
                    setBusy(false);
                    success.accept(result);
                });
            } catch (Exception ex) {
                runOnUiThread(() -> {
                    setBusy(false);
                    toast(accountSalesErrorMessage(ex));
                });
            }
        });
    }

    private String accountSalesErrorMessage(Exception ex) {
        String message = ex == null || ex.getMessage() == null ? "WordPress bağlantı xətası" : ex.getMessage();
        if (message.contains("401")) return isOnlineMode() ? "Master Token Hesab Satışı API-si tərəfindən qəbul edilmədi." : "Hesab Satışı API açarı yanlışdır və ya yenilənib.";
        if (message.contains("404")) return "WordPress-də Hesab Satışı mobil API-si tapılmadı. Pluginin mobil API versiyasını quraşdır.";
        return message;
    }

    private JSONObject accountSalesRequest(String site, String path, String method, JSONObject payload, String apiKey) throws Exception {
        String base = normalizeWordPressBase(site);
        String suffix = path == null ? "" : path.trim();
        if (!suffix.startsWith("/")) suffix = "/" + suffix;
        URL url = new URL(base + ACCOUNT_SALES_API_PATH + suffix);
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setConnectTimeout(7000);
        c.setReadTimeout(isOnlineMode() ? 15000 : 30000);
        c.setInstanceFollowRedirects(true);
        c.setRequestMethod(method);
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("Cache-Control", "no-cache");

        if (isOnlineMode()) {
            String master = loadRemoteTokenSecurely();
            int branchId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
            if (master.isEmpty() || branchId <= 0) throw new Exception("Online filial bağlantısı qurulmayıb.");
            c.setRequestProperty("Authorization", "Bearer " + master);
            c.setRequestProperty("X-Marakana-Branch-Token", master);
            c.setRequestProperty("X-Marakana-Master-Token", master);
            c.setRequestProperty("X-Marakana-Branch-Id", String.valueOf(branchId));
        } else {
            c.setRequestProperty("X-Marakana-Account-Key", apiKey == null ? "" : apiKey);
        }

        if (payload != null && "POST".equals(method)) {
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            byte[] bytes = payload.toString().getBytes(StandardCharsets.UTF_8);
            try (OutputStream os = c.getOutputStream()) { os.write(bytes); }
        }
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        StringBuilder sb = new StringBuilder();
        if (is != null) try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) sb.append(line);
        }
        String raw = sb.toString();
        JSONObject obj = raw.isEmpty() ? new JSONObject() : new JSONObject(raw);
        if (code < 200 || code >= 300 || (obj.has("ok") && !obj.optBoolean("ok", true))) {
            String error = obj.optString("message", obj.optString("error", "HTTP " + code));
            throw new Exception(code + ": " + error);
        }
        return obj;
    }

    private void showDebt(String category) {
        if (!requireMobileFeature("debt")) return;
        currentBackAction = null;
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(8), dp(10), dp(8), 0);
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        shell.addView(buildMainHeader("Borc Dəftəri", false, null));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        addPullToRefreshContent(shell, scroll, () -> showDebt(category));

        LinearLayout body = scrollBody(scroll);
        body.setPadding(0, dp(4), 0, dp(92));

        Button create = button("Yeni borclu yarat", BLUE, Color.WHITE);
        body.addView(create);
        create.setOnClickListener(v -> createDebtorDialog(category));
        spacer(body, 10);

        EditText search = input("Ad, telefon və ya ID ilə axtar");
        body.addView(search);
        spacer(body, 10);

        LinearLayout recordsHost = new LinearLayout(this);
        recordsHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(recordsHost);

        installDebtGestures(scroll, category);
        installDebtGestures(body, category);

        LinearLayout footer = buildDebtFooter(category);
        showPersistentBottomNavigation(footer);

        loadJson("/api/mobile/debt/list?category=" + urlEncode(category), result -> {
            JSONArray records = result.optJSONArray("records");
            if (records == null) records = new JSONArray();
            final JSONArray finalRecords = records;
            Runnable render = () -> renderDebtRecords(recordsHost, finalRecords, category, search.getText().toString());
            search.addTextChangedListener(new SimpleTextWatcher(render));
            render.run();
        });
    }

    private void installDebtGestures(View target, String category) {
        final int swipeThreshold = dp(64);
        GestureDetector detector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                if (e1 == null || e2 == null) return false;
                float dx = e2.getX() - e1.getX();
                float dy = e2.getY() - e1.getY();
                if (Math.abs(dx) < swipeThreshold || Math.abs(dx) <= Math.abs(dy) * 1.60f) return false;

                if (dx > 0) {
                    // Sağa swipe: əvvəlki kateqoriya. İlk kateqoriyada ana ekrana qayıt.
                    String previous = shiftDebtCategory(category, -1);
                    if (!previous.equals(category)) showDebt(previous);
                    else showDashboard();
                } else {
                    // Sola swipe: növbəti kateqoriya.
                    String next = shiftDebtCategory(category, 1);
                    if (!next.equals(category)) showDebt(next);
                }
                return true;
            }
        });
        target.setOnTouchListener((v, event) -> {
            detector.onTouchEvent(event);
            return false;
        });
    }

    private String shiftDebtCategory(String current, int direction) {
        int index = 0;
        for (int i = 0; i < DEBT_CATEGORIES.length; i++) {
            if (DEBT_CATEGORIES[i].equals(current)) {
                index = i;
                break;
            }
        }
        int next = index + direction;
        if (next < 0 || next >= DEBT_CATEGORIES.length) return current;
        return DEBT_CATEGORIES[next];
    }

    private LinearLayout buildDebtFooter(String activeCategory) {
        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(6), dp(8), dp(6), dp(8));
        footer.setBackground(bg(Color.WHITE, 22, BORDER));
        footer.setElevation(dp(12));

        String[] icons = {"👤", "👥", "🏢"};
        for (int i = 0; i < DEBT_CATEGORIES.length; i++) {
            String category = DEBT_CATEGORIES[i];
            boolean active = category.equals(activeCategory);
            LinearLayout tab = buildDebtFooterTab(icons[i], category, active);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            if (i > 0) lp.setMargins(dp(6), 0, 0, 0);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(v -> showDebt(category));
            footer.addView(tab);
        }
        return footer;
    }

    private LinearLayout buildDebtFooterTab(String iconText, String label, boolean active) {
        LinearLayout tab = new LinearLayout(this);
        tab.setOrientation(LinearLayout.VERTICAL);
        tab.setGravity(Gravity.CENTER);
        tab.setPadding(dp(8), dp(6), dp(8), dp(6));
        int bgColor = active ? Color.rgb(238, 241, 245) : Color.WHITE;
        int stroke = active ? Color.rgb(210, 218, 226) : Color.TRANSPARENT;
        tab.setBackground(bg(bgColor, 18, stroke));

        TextView icon = text(iconText, 18, active ? TEXT : MUTED, false);
        icon.setGravity(Gravity.CENTER);
        tab.addView(icon, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(24)));

        TextView title = text(label, 14, active ? TEXT : MUTED, true);
        title.setGravity(Gravity.CENTER);
        tab.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(24)));
        return tab;
    }

    // v130: PC həm AZN, həm də integer cents göndərir. İki sahə arasında uyğunsuzluq
    // yaranarsa müsbət olan real dəyəri itirməmək üçün hər ikisini oxuyub böyük olanı götürürük.
    // Normal cavabda bu iki dəyər eynidir; bu fallback köhnə/stale 0 sahəsinə qarşıdır.
    private double debtSalaryBalance(JSONObject record) {
        if (record == null) return 0;
        double azn = Math.max(0, record.optDouble("salary_balance", 0));
        double cents = 0;
        try {
            if (record.has("salary_balance_cents") && !record.isNull("salary_balance_cents")) {
                cents = Math.max(0, record.optLong("salary_balance_cents", 0) / 100.0);
            }
        } catch (Exception ignored) {}
        return Math.max(azn, cents);
    }

    private void renderDebtRecords(LinearLayout host, JSONArray records, String category, String query) {
        host.removeAllViews();
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        double total = 0;
        double totalSalary = 0;
        for (int i = 0; i < records.length(); i++) {
            JSONObject r = records.optJSONObject(i);
            if (r == null) continue;
            total += r.optDouble("total_debt", 0);
            if ("İşçi".equals(category)) totalSalary += debtSalaryBalance(r);
        }

        LinearLayout sum = card();
        sum.addView(text("Toplam borc", 13, MUTED, true));
        sum.addView(text(money(total), 22, TEXT, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40)));
        if ("İşçi".equals(category)) {
            TextView salaryTotal = text("Toplam qalıq əmək haqqı: " + money(totalSalary), 14, BLUE, true);
            sum.addView(salaryTotal, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(34)));
        }
        host.addView(sum);

        for (int i = 0; i < records.length(); i++) {
            JSONObject r = records.optJSONObject(i);
            if (r == null) continue;
            String hay = (r.optString("full_name", "") + " " + r.optString("phone", "") + " " + r.optString("id", "")).toLowerCase(Locale.ROOT);
            if (!q.isEmpty() && !hay.contains(q)) continue;

            LinearLayout c = card();
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.addView(text(r.optString("full_name", ""), 17, TEXT, true), new LinearLayout.LayoutParams(0, dp(38), 1f));
            TextView amt = text(money(r.optDouble("total_debt", 0)), 17, GREEN, true);
            amt.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
            row.addView(amt, new LinearLayout.LayoutParams(dp(145), dp(38)));
            c.addView(row);

            c.addView(text(r.optString("phone", "") + "  •  ID: " + r.optString("id", "") + "  •  " + r.optString("last_change", ""), 12, MUTED, true),
                    new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(36)));
            if ("İşçi".equals(category)) {
                double salaryBalance = debtSalaryBalance(r);
                TextView salaryLine = text("Qalıq əmək haqqı: " + money(salaryBalance), 13, salaryBalance > 0.001 ? BLUE : MUTED, true);
                c.addView(salaryLine, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(34)));
            }

            c.setClickable(true);
            c.setFocusable(true);
            c.setOnClickListener(v -> showDebtActions(category, r));
            host.addView(c);
        }
    }

    private void showDebtActions(String category, JSONObject record) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(14), dp(6), dp(14), dp(4));

        TextView balance = text("Cari borc: " + money(record.optDouble("total_debt", 0)), 15, GREEN, true);
        box.addView(balance, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42)));
        final boolean employeeCategory = "İşçi".equals(category);
        final double salaryBalance = debtSalaryBalance(record);
        if (employeeCategory) {
            TextView salary = text("Qalıq əmək haqqı: " + money(salaryBalance), 15, salaryBalance > 0.001 ? BLUE : MUTED, true);
            box.addView(salary, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42)));
        }

        Button increase = button("Borcu artır", Color.rgb(234, 247, 241), GREEN);
        box.addView(increase, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50)));

        Button decrease = button("Borcu azalt", Color.rgb(255, 245, 239), ORANGE);
        LinearLayout.LayoutParams decreaseLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        decreaseLp.setMargins(0, dp(8), 0, 0);
        box.addView(decrease, decreaseLp);

        Button monthlySalary = null;
        if (employeeCategory) {
            monthlySalary = button("Əmək haqqı ver", Color.rgb(238, 246, 255), BLUE);
            LinearLayout.LayoutParams salaryLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
            salaryLp.setMargins(0, dp(8), 0, 0);
            box.addView(monthlySalary, salaryLp);
            monthlySalary.setEnabled(salaryBalance > 0.001);
            monthlySalary.setAlpha(salaryBalance > 0.001 ? 1f : 0.45f);
        }

        Button history = button("Tarixçə", Color.rgb(238, 246, 255), BLUE);
        LinearLayout.LayoutParams historyLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        historyLp.setMargins(0, dp(8), 0, 0);
        box.addView(history, historyLp);

        Button notify = button("Bildiriş göndər", Color.rgb(232, 248, 240), GREEN);
        LinearLayout.LayoutParams notifyLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        notifyLp.setMargins(0, dp(8), 0, 0);
        box.addView(notify, notifyLp);

        Button call = button("Zəng et", Color.rgb(245, 247, 250), TEXT);
        LinearLayout.LayoutParams callLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(50));
        callLp.setMargins(0, dp(8), 0, 0);
        box.addView(call, callLp);

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(record.optString("full_name", "Borclu"))
                .setView(box)
                .setNegativeButton("Bağla", null)
                .create();

        increase.setOnClickListener(v -> {
            dialog.dismiss();
            debtChangeDialog(category, record, "increase");
        });
        decrease.setOnClickListener(v -> {
            dialog.dismiss();
            debtChangeDialog(category, record, "decrease");
        });
        if (monthlySalary != null) {
            final Button salaryButton = monthlySalary;
            salaryButton.setOnClickListener(v -> {
                dialog.dismiss();
                showDebtMonthlySalaryDialog(record);
            });
        }
        history.setOnClickListener(v -> {
            dialog.dismiss();
            showDebtHistory(record);
        });
        notify.setOnClickListener(v -> {
            dialog.dismiss();
            sendDebtNotificationWhatsApp(category, record);
        });
        call.setOnClickListener(v -> {
            dialog.dismiss();
            callDebtContact(record);
        });
        dialog.show();
    }

    private void showDebtMonthlySalaryDialog(JSONObject record) {
        final double salary = debtSalaryBalance(record);
        final double debt = Math.max(0, record.optDouble("total_debt", 0));
        if (salary <= 0.001) {
            toast("Bu işçinin qalıq əmək haqqı yoxdur.");
            return;
        }
        final double debtOffset = Math.min(salary, debt);
        final double availableAfterDebt = Math.max(0, salary - debtOffset);
        final double debtRemaining = Math.max(0, debt - debtOffset);
        final String employeeName = record.optString("full_name", "İşçi").trim();

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(18), dp(6), dp(18), dp(4));
        box.addView(text("Toplam qalıq əmək haqqı: " + money(salary), 15, TEXT, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(42)));
        box.addView(text("Borc Dəftərində borc: " + money(debt), 14, MUTED, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));
        box.addView(text("Borca silinəcək: " + money(debtOffset), 14, ORANGE, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));
        box.addView(text("Qalıq əmək haqqı: " + money(availableAfterDebt), 14, BLUE, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));

        EditText takeAmount = input("Götürüləcək əmək haqqı");
        takeAmount.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        LinearLayout.LayoutParams takeLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(54));
        takeLp.setMargins(0, dp(8), 0, 0);
        box.addView(takeAmount, takeLp);

        TextView remainingPreview = text("Yadda saxlandıqdan sonra qalıq əmək haqqı: " + money(availableAfterDebt), 13, BLUE, true);
        LinearLayout.LayoutParams remainingLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(40));
        remainingLp.setMargins(0, dp(4), 0, 0);
        box.addView(remainingPreview, remainingLp);

        Runnable updateRemaining = () -> {
            double amount = 0;
            try {
                String raw = takeAmount.getText() == null ? "" : takeAmount.getText().toString().trim().replace(',', '.');
                if (!raw.isEmpty()) amount = Math.max(0, Double.parseDouble(raw));
            } catch (Exception ignored) {}
            double remaining = Math.max(0, availableAfterDebt - Math.min(amount, availableAfterDebt));
            remainingPreview.setText("Yadda saxlandıqdan sonra qalıq əmək haqqı: " + money(remaining));
            if (amount > availableAfterDebt + 0.001) {
                takeAmount.setBackground(bg(Color.rgb(255, 247, 247), 14, Color.rgb(239, 68, 68)));
            } else {
                takeAmount.setBackground(bg(CARD, 14, BORDER));
            }
        };
        takeAmount.addTextChangedListener(new SimpleTextWatcher(updateRemaining));

        AlertDialog dialog = new AlertDialog.Builder(this)
                .setTitle(employeeName + " • Əmək haqqı ver")
                .setView(box)
                .setNegativeButton("Ləğv", null)
                .setPositiveButton("Yadda saxla", null)
                .create();
        dialog.setOnShowListener(d -> dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            double employeeAmount = 0;
            try {
                String raw = takeAmount.getText() == null ? "" : takeAmount.getText().toString().trim().replace(',', '.');
                if (!raw.isEmpty()) employeeAmount = Math.max(0, Double.parseDouble(raw));
            } catch (Exception ignored) {}

            if (employeeAmount > availableAfterDebt + 0.001) {
                toast("Götürüləcək əmək haqqı " + money(availableAfterDebt) + "-dən çox ola bilməz.");
                takeAmount.requestFocus();
                takeAmount.selectAll();
                return;
            }
            if (employeeAmount <= 0.001 && debtOffset <= 0.001) {
                toast("Götürüləcək əmək haqqını daxil edin.");
                takeAmount.requestFocus();
                return;
            }

            final double requestedEmployeeAmount = Math.round(employeeAmount * 100.0) / 100.0;
            final double salaryRemaining = Math.max(0, availableAfterDebt - requestedEmployeeAmount);
            dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(false);
            JSONObject payload = new JSONObject();
            try {
                payload.put("debt_id", record.optString("id", ""));
                payload.put("expected_salary", salary);
                payload.put("expected_debt", debt);
                payload.put("employee_amount", requestedEmployeeAmount);
                payload.put("note", "Mobil əmək haqqı hesablaşması • Toplam qalıq: " + money(salary)
                        + " • Borca avtomatik silindi: " + money(debtOffset)
                        + " • Götürüldü: " + money(requestedEmployeeAmount)
                        + " • Qalıq əmək haqqı: " + money(salaryRemaining)
                        + " • Qalan borc: " + money(debtRemaining));
            } catch (Exception ignored) {}
            postJson("/api/mobile/debt/salary/settle", payload, result -> {
                dialog.dismiss();
                JSONObject settlement = result.optJSONObject("settlement");
                double beforeSalary = settlement == null ? salary : settlement.optDouble("salary", salary);
                double paidDebt = settlement == null ? debtOffset : settlement.optDouble("debt_deduction", debtOffset);
                double paidEmployee = settlement == null ? requestedEmployeeAmount : settlement.optDouble("employee_amount", requestedEmployeeAmount);
                double leftSalary = settlement == null ? salaryRemaining : settlement.optDouble("salary_remaining", salaryRemaining);
                double leftDebt = settlement == null ? debtRemaining : settlement.optDouble("debt_remaining", debtRemaining);
                new AlertDialog.Builder(this)
                        .setTitle("Əmək haqqı yadda saxlanıldı")
                        .setMessage("Toplam qalıq əmək haqqı: " + money(beforeSalary)
                                + "\nBorca silindi: " + money(paidDebt)
                                + "\nGötürüldü: " + money(paidEmployee)
                                + "\nQalıq əmək haqqı: " + money(leftSalary)
                                + "\nQalan borc: " + money(leftDebt))
                        .setPositiveButton("Bağla", null)
                        .setOnDismissListener(x -> showDebt("İşçi"))
                        .show();
            }, ex -> {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setEnabled(true);
                handleApiError(ex);
            });
        }));
        dialog.show();
    }

    private void callDebtContact(JSONObject record) {
        String phone = record.optString("phone", "").trim();
        if (phone.isEmpty()) {
            toast("Bu qeyd üçün telefon nömrəsi yoxdur.");
            return;
        }
        try {
            String dialPhone = phone.replaceAll("[^0-9+]", "");
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + Uri.encode(dialPhone)));
            startActivity(intent);
        } catch (Exception ex) {
            toast("Telefon tətbiqi açıla bilmədi.");
        }
    }

    private void sendDebtNotificationWhatsApp(String category, JSONObject record) {
        String phone = normalizeWhatsAppPhone(record.optString("phone", ""));
        if (phone.isEmpty()) {
            toast("Bu borclunun telefon nömrəsi yoxdur.");
            return;
        }

        String name = record.optString("full_name", category.equals("Firma") ? "Firma" : "Müştəri").trim();
        double debt = record.optDouble("total_debt", 0);
        String lastChange = record.optString("last_change", "").trim();

        StringBuilder message = new StringBuilder();
        if (category.equals("Firma")) {
            message.append("📣 *ÖDƏNİŞ MƏLUMATI*\n\n");
            message.append("🏢 *Firma:* ").append(name.isEmpty() ? "Firma" : name).append("\n");
            message.append("💳 *Sizə olan cari borcumuz:* ").append(money(debt)).append("\n");
            if (!lastChange.isEmpty()) message.append("🕒 *Son dəyişiklik:* ").append(lastChange).append("\n");
            message.append("\n🤝 *Məlumat:* Borcumuzu mümkün qədər tez ödəməyə çalışacağıq.\n");
            message.append("🙏 Ödəniş etdikdə sizə məlumat veriləcək.\n\n");
            message.append("🎮 *Marakana Game Center*");
        } else {
            message.append("🔔 *BORC BİLDİRİŞİ*\n\n");
            message.append("👤 *Ad Soyad:* ").append(name.isEmpty() ? "Müştəri" : name).append("\n");
            message.append("💰 *Cari borc:* ").append(money(debt)).append("\n");
            if (!lastChange.isEmpty()) message.append("🕒 *Son dəyişiklik:* ").append(lastChange).append("\n");
            message.append("\n⚠️ *Xatırlatma:* Borcunuzu mümkün qədər tez ödəməyinizi xahiş edirik.\n");
            message.append("🙏 Ödəniş etdikdən sonra məlumat verməyiniz kifayətdir.\n\n");
            message.append("🎮 *Marakana Game Center*");
        }

        openWhatsAppChooser(phone, message.toString());
    }

    private void openWhatsAppChooser(String phone, String message) {
        openWhatsAppChooser(phone, message, false);
    }

    private void openWhatsAppChooser(String phone, String message, boolean privateAccount) {
        final String standardPackage = "com.whatsapp";
        final String businessPackage = "com.whatsapp.w4b";
        boolean hasStandard = isPackageInstalled(standardPackage);
        boolean hasBusiness = isPackageInstalled(businessPackage);

        String savedPackage = prefs.getString(KEY_WHATSAPP_PACKAGE, "");
        if (("com.whatsapp".equals(savedPackage) || "com.whatsapp.w4b".equals(savedPackage)) && isPackageInstalled(savedPackage)) {
            openWhatsAppPackage(savedPackage, phone, message, privateAccount);
            return;
        }

        if (hasStandard && hasBusiness) {
            LinearLayout box = new LinearLayout(this);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setPadding(dp(18), dp(4), dp(18), 0);

            CheckBox remember = new CheckBox(this);
            remember.setText("Seçimi default olaraq yadda saxla");
            remember.setTextColor(TEXT);
            remember.setTextSize(14);
            box.addView(remember, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(48)));

            AlertDialog dialog = new AlertDialog.Builder(this)
                    .setTitle("WhatsApp seç")
                    .setMessage("Bildirişi hansı WhatsApp ilə göndərmək istəyirsiniz?")
                    .setView(box)
                    .setNegativeButton("Ləğv", null)
                    .create();

            dialog.setButton(AlertDialog.BUTTON_POSITIVE, "WhatsApp", (d, which) -> { });
            dialog.setButton(AlertDialog.BUTTON_NEUTRAL, "WhatsApp Business", (d, which) -> { });
            dialog.setOnShowListener(d -> {
                dialog.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
                    if (remember.isChecked()) prefs.edit().putString(KEY_WHATSAPP_PACKAGE, standardPackage).apply();
                    dialog.dismiss();
                    openWhatsAppPackage(standardPackage, phone, message, privateAccount);
                });
                dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v -> {
                    if (remember.isChecked()) prefs.edit().putString(KEY_WHATSAPP_PACKAGE, businessPackage).apply();
                    dialog.dismiss();
                    openWhatsAppPackage(businessPackage, phone, message, privateAccount);
                });
            });
            dialog.show();
            return;
        }

        if (hasBusiness) {
            openWhatsAppPackage(businessPackage, phone, message, privateAccount);
            return;
        }
        if (hasStandard) {
            openWhatsAppPackage(standardPackage, phone, message, privateAccount);
            return;
        }

        if (privateAccount) {
            toast("Şifrə göndərmək üçün WhatsApp və ya WhatsApp Business quraşdırın.");
            return;
        }
        try {
            String url = "https://wa.me/" + phone + "?text=" + urlEncode(message);
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception ex) {
            toast("WhatsApp və WhatsApp Business tapılmadı.");
        }
    }

    private boolean isPackageInstalled(String packageName) {
        try {
            getPackageManager().getPackageInfo(packageName, 0);
            return true;
        } catch (Exception ex) {
            return false;
        }
    }

    private void openWhatsAppPackage(String packageName, String phone, String message, boolean privateAccount) {
        String url = privateAccount
                ? "whatsapp://send?phone=" + phone + "&text=" + Uri.encode(message)
                : "https://wa.me/" + phone + "?text=" + urlEncode(message);
        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
        intent.setPackage(packageName);
        try {
            startActivity(intent);
        } catch (Exception ex) {
            prefs.edit().remove(KEY_WHATSAPP_PACKAGE).apply();
            toast("Seçilmiş WhatsApp açıla bilmədi. Yenidən seçim edin.");
        }
    }

    private String normalizeWhatsAppPhone(String raw) {
        String digits = raw == null ? "" : raw.replaceAll("[^0-9]", "");
        if (digits.isEmpty()) return "";
        if (digits.startsWith("00994")) digits = digits.substring(2);
        if (digits.startsWith("994")) return digits;
        if (digits.startsWith("0") && digits.length() >= 10) return "994" + digits.substring(1);
        if (digits.length() == 9) return "994" + digits;
        return digits;
    }

    private void debtChangeDialog(String category, JSONObject record, String action) {
        LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(dp(18),dp(6),dp(18),0); EditText amount=input("Məbləğ");amount.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL);box.addView(amount); EditText note=input("Qeyd (istəyə bağlı)");LinearLayout.LayoutParams np=new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,dp(54));np.setMargins(0,dp(8),0,0);note.setLayoutParams(np);box.addView(note);
        String label=action.equals("decrease")?"Azalt":"Artır";
        new AlertDialog.Builder(this).setTitle(label+" • "+record.optString("full_name","")).setView(box).setNegativeButton("Ləğv",null).setPositiveButton(label,(d,w)->{ JSONObject p=new JSONObject();try{p.put("category",category);p.put("debt_id",record.optString("id",""));p.put("action",action);p.put("amount",amount.getText().toString());p.put("note",note.getText().toString());}catch(Exception ignored){} postJson("/api/mobile/debt/update",p,r->showDebt(category)); }).show();
    }

    private void createDebtorDialog(String category) {
        LinearLayout box=new LinearLayout(this);box.setOrientation(LinearLayout.VERTICAL);box.setPadding(dp(18),dp(6),dp(18),0); EditText name=input(category.equals("Firma")?"Firma adı":"Ad Soyad");box.addView(name); EditText phone=input("Telefon"); phone.setInputType(InputType.TYPE_CLASS_PHONE); installPhoneAutoFormat(phone); addDialogField(box,phone); EditText amount=input("İlkin borc (0 ola bilər)");amount.setInputType(InputType.TYPE_CLASS_NUMBER|InputType.TYPE_NUMBER_FLAG_DECIMAL);addDialogField(box,amount); EditText note=input("Qeyd");addDialogField(box,note);
        new AlertDialog.Builder(this).setTitle("Yeni borclu • "+category).setView(box).setNegativeButton("Ləğv",null).setPositiveButton("Yarat",(d,w)->{ JSONObject p=new JSONObject();try{p.put("category",category);p.put("full_name",name.getText().toString());String normalizedPhone=normalizeAzerbaijanPhone(phone.getText().toString());phone.setText(normalizedPhone);p.put("phone",normalizedPhone);p.put("amount",amount.getText().toString());p.put("note",note.getText().toString());}catch(Exception ignored){} postJson("/api/mobile/debt/create",p,r->showDebt(category)); }).show();
    }

    private void addDialogField(LinearLayout box, EditText e) { LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,dp(54));p.setMargins(0,dp(8),0,0);e.setLayoutParams(p);box.addView(e); }

    private void showDebtHistory(JSONObject record) {
        ScrollView sv = screenWithBody("Borc tarixçəsi", true,
                () -> showDebt(record.optString("category", "İşçi")));
        LinearLayout body = scrollBody(sv);
        LinearLayout head = card();
        head.addView(text(record.optString("full_name", ""), 19, TEXT, true));
        head.addView(text("Cari borc: " + money(record.optDouble("total_debt", 0)), 15, GREEN, true),
                new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(38)));
        body.addView(head);
        JSONArray history = record.optJSONArray("history");
        if (history == null || history.length() == 0) {
            body.addView(empty("Tarixçə yoxdur."));
            return;
        }
        for (int i = 0; i < history.length(); i++) {
            JSONObject entry = history.optJSONObject(i);
            if (entry == null) continue;
            DebtHistoryAction action = DebtHistoryAction.of(entry.optString("action", ""));
            int actionColor = action.direction > 0 ? Color.rgb(185, 45, 45)
                    : action.direction < 0 ? GREEN : TEXT;
            double amount = entry.optDouble("amount", 0);
            LinearLayout c = card();
            c.addView(text(action.label, 15, actionColor, true));
            if (action.direction != 0 || amount != 0) {
                double shownAmount = action.direction == 0 ? amount : Math.abs(amount);
                c.addView(text("Məbləğ: " + action.amountPrefix(shownAmount) + money(shownAmount),
                        17, actionColor, true));
            }
            c.addView(text("Əməliyyatdan sonra qalıq borc: " + money(entry.optDouble("balance_after", 0)),
                    14, TEXT, true));
            String timestamp = entry.optString("timestamp", "").trim();
            if (!timestamp.isEmpty()) c.addView(text(timestamp, 12, MUTED, false));
            String branch = entry.optString("branch", "").trim();
            if (!branch.isEmpty()) c.addView(text("Filial: " + branch, 12, MUTED, false));
            String note = entry.optString("note", "").trim();
            if (!note.isEmpty()) c.addView(text("Qeyd: " + note, 13, MUTED, false));
            body.addView(c);
        }
    }

    private String kitchenClearedTicketPrefsKey() {
        String serverKey = normalizeServerBase(serverBase);
        return KEY_KITCHEN_CLEARED_TICKET_IDS + "|" + serverKey;
    }

    private void loadKitchenClearedTicketIds() {
        kitchenClearedTicketIds.clear();
        if (prefs == null) return;
        try {
            Set<String> stored = prefs.getStringSet(kitchenClearedTicketPrefsKey(), null);
            if (stored == null) return;
            for (String raw : stored) {
                try {
                    int id = Integer.parseInt(String.valueOf(raw));
                    if (id > 0) kitchenClearedTicketIds.add(id);
                } catch (Exception ignored) {}
            }
        } catch (Exception ignored) {}
    }

    private void persistKitchenClearedTicketIds() {
        if (prefs == null) return;
        try {
            Set<String> stored = new HashSet<>();
            for (Integer id : kitchenClearedTicketIds) {
                if (id != null && id > 0) stored.add(String.valueOf(id));
            }
            prefs.edit().putStringSet(kitchenClearedTicketPrefsKey(), stored).apply();
        } catch (Exception ignored) {}
    }

    private boolean isKitchenTicketFullyRemoved(JSONObject ticket) {
        if (ticket == null) return false;
        JSONArray items = ticket.optJSONArray("items");
        if (items == null || items.length() == 0) return false;
        int activeTotal = 0;
        int removedTotal = 0;
        for (int i = 0; i < items.length(); i++) {
            JSONObject item = items.optJSONObject(i);
            if (item == null) continue;
            int orderedQty = Math.max(0, item.optInt("ordered_qty", item.optInt("qty", 0)));
            int removedQty = Math.max(0, item.optInt("removed_qty", 0));
            int activeQty = item.has("active_qty")
                    ? Math.max(0, item.optInt("active_qty", 0))
                    : Math.max(0, orderedQty - removedQty);
            activeTotal += activeQty;
            removedTotal += removedQty;
        }
        return activeTotal <= 0 && removedTotal > 0;
    }

    private void markKitchenTicketClearedLocally(int ticketId) {
        if (ticketId <= 0) return;
        kitchenClearedTicketIds.add(ticketId);
        persistKitchenClearedTicketIds();
    }

    private void showKitchen() { showKitchen("Hazırlanır"); }

    private void showKitchen(String category) {
        if (!requireMobileFeature("kitchen")) return;
        currentBackAction = null;
        loadKitchenClearedTicketIds();
        requestKitchenNotificationPermissionIfNeeded();
        ensureKitchenNotificationChannel();
        clear();

        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setPadding(dp(8), dp(10), dp(8), 0);
        content.addView(shell, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        shell.addView(buildMainHeader("Mətbəx", false, null));

        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        addPullToRefreshContent(shell, scroll, () -> showKitchen(category));

        LinearLayout body = scrollBody(scroll);
        body.setPadding(0, dp(4), 0, dp(92));

        LinearLayout recordsHost = new LinearLayout(this);
        recordsHost.setOrientation(LinearLayout.VERTICAL);
        body.addView(recordsHost);

        installKitchenGestures(scroll, category);
        installKitchenGestures(body, category);

        LinearLayout footer = buildKitchenFooter(category);
        showPersistentBottomNavigation(footer);

        recordsHost.addView(empty("Mətbəx sifarişləri gözlənilir..."));
        startKitchenAutoRefresh(recordsHost, category);
    }

    private void startKitchenAutoRefresh(LinearLayout recordsHost, String category) {
        stopKitchenAutoRefresh();
        kitchenAutoRefreshActive = true;
        KITCHEN_FOREGROUND_ACTIVE = true;
        kitchenLiveRecordsHost = recordsHost;
        kitchenLiveCategory = category;
        kitchenLastTicketsSignature = "";
        kitchenKnownTicketKeys.clear();
        kitchenNotificationSnapshotInitialized = false;
        final int generation = ++kitchenRefreshGeneration;

        kitchenRefreshRunnable = new Runnable() {
            @Override
            public void run() {
                if (!kitchenAutoRefreshActive || generation != kitchenRefreshGeneration || !activityVisible) return;
                if (kitchenLiveRecordsHost == null || kitchenLiveRecordsHost.getParent() == null || sessionToken.isEmpty()) return;

                final String tokenForRequest = sessionToken;
                io.execute(() -> {
                    try {
                        JSONObject result = request(serverBase, "/api/mobile/kitchen/tickets", "GET", null, tokenForRequest);
                        JSONArray tickets = result.optJSONArray("tickets");
                        if (tickets == null) tickets = new JSONArray();
                        final JSONArray finalTickets = tickets;
                        final String signature = finalTickets.toString();

                        runOnUiThread(() -> {
                            if (!kitchenAutoRefreshActive || generation != kitchenRefreshGeneration) return;
                            if (kitchenLiveRecordsHost == null || kitchenLiveRecordsHost.getParent() == null) return;
                            if (!signature.equals(kitchenLastTicketsSignature)) {
                                kitchenLastTicketsSignature = signature;
                                renderKitchenTickets(kitchenLiveRecordsHost, finalTickets, kitchenLiveCategory);
                            }
                            scheduleNextKitchenRefresh(generation);
                        });
                    } catch (Exception ex) {
                        runOnUiThread(() -> {
                            if (!kitchenAutoRefreshActive || generation != kitchenRefreshGeneration) return;
                            String message = ex.getMessage() == null ? "" : ex.getMessage();
                            if (message.contains("401") || message.toLowerCase(Locale.ROOT).contains("sessiya")) {
                                stopKitchenAutoRefresh();
                                handleApiError(ex);
                                return;
                            }
                            // Local şəbəkə qısa müddətlik kəsilsə ekranı popup-larla doldurmuruq;
                            // əlaqə bərpa olunan kimi növbəti səssiz yoxlama sifarişləri gətirəcək.
                            scheduleNextKitchenRefresh(generation);
                        });
                    }
                });
            }
        };

        if (activityVisible) kitchenRefreshHandler.post(kitchenRefreshRunnable);
    }

    private void scheduleNextKitchenRefresh(int generation) {
        if (!activityVisible || !kitchenAutoRefreshActive || generation != kitchenRefreshGeneration) return;
        if (kitchenRefreshRunnable == null) return;
        kitchenRefreshHandler.removeCallbacks(kitchenRefreshRunnable);
        long refreshDelay = isOnlineMode() ? ONLINE_KITCHEN_LIVE_REFRESH_MS : KITCHEN_LIVE_REFRESH_MS;
        kitchenRefreshHandler.postDelayed(kitchenRefreshRunnable, refreshDelay);
    }

    private void stopKitchenAutoRefresh() {
        kitchenAutoRefreshActive = false;
        KITCHEN_FOREGROUND_ACTIVE = false;
        kitchenRefreshGeneration++;
        if (kitchenRefreshRunnable != null) {
            kitchenRefreshHandler.removeCallbacks(kitchenRefreshRunnable);
        }
        kitchenRefreshRunnable = null;
        kitchenLiveRecordsHost = null;
        kitchenLastTicketsSignature = "";
        kitchenKnownTicketKeys.clear();
        kitchenNotificationSnapshotInitialized = false;
    }

    private void requestKitchenNotificationPermissionIfNeeded() {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, REQUEST_NOTIFICATION_PERMISSION);
        }
    }

    private Uri getKitchenNotificationSoundUri() {
        String stored = prefs.getString(KEY_KITCHEN_NOTIFICATION_SOUND, "");
        if (KITCHEN_NOTIFICATION_SILENT.equals(stored)) return null;
        if (stored != null && !stored.trim().isEmpty()) {
            try { return Uri.parse(stored); } catch (Exception ignored) {}
        }
        return RingtoneManager.getDefaultUri(RingtoneManager.TYPE_NOTIFICATION);
    }

    private String getKitchenNotificationSoundTitle() {
        String stored = prefs.getString(KEY_KITCHEN_NOTIFICATION_SOUND, "");
        if (KITCHEN_NOTIFICATION_SILENT.equals(stored)) return "Səssiz";
        Uri uri = getKitchenNotificationSoundUri();
        if (uri == null) return "Səssiz";
        try {
            android.media.Ringtone ringtone = RingtoneManager.getRingtone(this, uri);
            if (ringtone != null) {
                String title = ringtone.getTitle(this);
                if (title != null && !title.trim().isEmpty()) return title.trim();
            }
        } catch (Exception ignored) {}
        return (stored == null || stored.trim().isEmpty()) ? "Standart bildiriş səsi" : "Seçilmiş bildiriş səsi";
    }

    private String kitchenNotificationChannelId() {
        String stored = prefs.getString(KEY_KITCHEN_NOTIFICATION_SOUND, "");
        if (stored == null || stored.trim().isEmpty()) stored = "default";
        return KITCHEN_NOTIFICATION_CHANNEL_PREFIX + Integer.toHexString(stored.hashCode());
    }

    private String ensureKitchenNotificationChannel() {
        String channelId = kitchenNotificationChannelId();
        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) return channelId;
        if (manager.getNotificationChannel(channelId) == null) {
            NotificationChannel channel = new NotificationChannel(
                    channelId,
                    "Mətbəx sifarişləri",
                    NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("Yeni mətbəx sifarişi gələndə yuxarı bildiriş və səs göstərir.");
            channel.enableVibration(true);
            Uri sound = getKitchenNotificationSoundUri();
            if (sound == null) {
                channel.setSound(null, null);
            } else {
                AudioAttributes attributes = new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_NOTIFICATION)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build();
                channel.setSound(sound, attributes);
            }
            manager.createNotificationChannel(channel);
        }
        return channelId;
    }

    private void chooseKitchenNotificationSound() {
        requestKitchenNotificationPermissionIfNeeded();
        Intent picker = new Intent(RingtoneManager.ACTION_RINGTONE_PICKER);
        picker.putExtra(RingtoneManager.EXTRA_RINGTONE_TYPE, RingtoneManager.TYPE_NOTIFICATION);
        picker.putExtra(RingtoneManager.EXTRA_RINGTONE_TITLE, "Mətbəx bildiriş səsi");
        picker.putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_DEFAULT, true);
        picker.putExtra(RingtoneManager.EXTRA_RINGTONE_SHOW_SILENT, true);
        picker.putExtra(RingtoneManager.EXTRA_RINGTONE_EXISTING_URI, getKitchenNotificationSoundUri());
        startActivityForResult(picker, REQUEST_KITCHEN_SOUND);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_RESERVATION_CONTACT) {
            if (resultCode == RESULT_OK) fillReservationContact(data);
            reservationContactPickerDialog = null;
            reservationPickerSession = ""; reservationPickerMaster = ""; reservationPickerOriginBranch = 0;
            return;
        }
        if (requestCode == REQUEST_SCAN_SERVER_QR || requestCode == REQUEST_SCAN_ADMIN_QR) {
            if (resultCode == RESULT_OK && data != null) {
                String scanned = data.getStringExtra(EmbeddedQrScannerActivity.RESULT_QR);
                if (scanned != null && !scanned.trim().isEmpty()) {
                    if (requestCode == REQUEST_SCAN_ADMIN_QR) approveAdminQrChallenge(scanned);
                    else connectToScannedServer(scanned);
                } else {
                    toast("QR kodda məlumat tapılmadı.");
                }
            }
            return;
        }
        if (requestCode != REQUEST_KITCHEN_SOUND || resultCode != RESULT_OK || data == null) return;
        Uri picked = data.getParcelableExtra(RingtoneManager.EXTRA_RINGTONE_PICKED_URI);
        if (picked == null) {
            prefs.edit().putString(KEY_KITCHEN_NOTIFICATION_SOUND, KITCHEN_NOTIFICATION_SILENT).apply();
            toast("Mətbəx bildiriş səsi: Səssiz");
        } else {
            prefs.edit().putString(KEY_KITCHEN_NOTIFICATION_SOUND, picked.toString()).apply();
            String title = "Seçildi";
            try {
                android.media.Ringtone ringtone = RingtoneManager.getRingtone(this, picked);
                if (ringtone != null) title = ringtone.getTitle(this);
            } catch (Exception ignored) {}
            toast("Mətbəx bildiriş səsi: " + title);
        }
        ensureKitchenNotificationChannel();
    }

    private String kitchenTicketKey(JSONObject ticket) {
        int id = ticket.optInt("id", 0);
        if (id > 0) return "id:" + id;
        return ticket.optString("station_name", "") + "|"
                + ticket.optString("created_at_text", "") + "|"
                + ticket.optString("created_at", "") + "|"
                + String.valueOf(ticket.optJSONArray("items"));
    }

    private void handleKitchenTicketNotifications(JSONArray tickets) {
        List<JSONObject> newlyArrived = new ArrayList<>();
        Set<String> currentKeys = new HashSet<>();
        for (int i = 0; i < tickets.length(); i++) {
            JSONObject ticket = tickets.optJSONObject(i);
            if (ticket == null) continue;
            String key = kitchenTicketKey(ticket);
            currentKeys.add(key);
            boolean ready = "ready".equalsIgnoreCase(ticket.optString("status", ""));
            if (kitchenNotificationSnapshotInitialized && !kitchenKnownTicketKeys.contains(key) && !ready) {
                newlyArrived.add(ticket);
            }
        }

        if (!kitchenNotificationSnapshotInitialized) {
            kitchenKnownTicketKeys.clear();
            kitchenKnownTicketKeys.addAll(currentKeys);
            kitchenNotificationSnapshotInitialized = true;
            return;
        }

        kitchenKnownTicketKeys.addAll(currentKeys);
        for (JSONObject ticket : newlyArrived) showKitchenOrderNotification(ticket);
    }

    private void showKitchenOrderNotification(JSONObject ticket) {
        if (Build.VERSION.SDK_INT >= 33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            return;
        }

        String station = ticket.optString("station_name", "Mətbəx");
        int totalQty = ticket.optInt("total_qty", 0);
        String shortText = station + " • " + totalQty + " məhsul";
        StringBuilder details = new StringBuilder(shortText);
        JSONArray items = ticket.optJSONArray("items");
        if (items != null) {
            for (int i = 0; i < items.length(); i++) {
                JSONObject item = items.optJSONObject(i);
                if (item == null) continue;
                details.append("\n• ")
                        .append(item.optString("name", "Məhsul"))
                        .append(" x")
                        .append(item.optInt("qty", 1));
            }
        }

        Intent openApp = new Intent(this, MainActivity.class);
        openApp.putExtra("open_kitchen", true);
        openApp.addFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP | Intent.FLAG_ACTIVITY_CLEAR_TOP);
        PendingIntent contentIntent = PendingIntent.getActivity(
                this,
                7303,
                openApp,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        String channelId = ensureKitchenNotificationChannel();
        Notification.Builder builder = new Notification.Builder(this, channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Yeni mətbəx sifarişi")
                .setContentText(shortText)
                .setStyle(new Notification.BigTextStyle().bigText(details.toString()))
                .setContentIntent(contentIntent)
                .setAutoCancel(true)
                .setCategory(Notification.CATEGORY_MESSAGE)
                .setPriority(Notification.PRIORITY_HIGH)
                .setVisibility(Notification.VISIBILITY_PUBLIC)
                .setWhen(System.currentTimeMillis())
                .setShowWhen(true);

        // v38: Samsung/Android-un bildiriş mətnindən "Haritayı aç" kimi
        // lazımsız smart/contextual action yaratmasına icazə vermə.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            builder.setAllowSystemGeneratedContextualActions(false);
        }

        NotificationManager manager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager != null) {
            int ticketId = ticket.optInt("id", 0);
            int notificationId = ticketId > 0 ? 41000 + ticketId : ++kitchenNotificationSequence;
            manager.notify(notificationId, builder.build());
        }
    }

    private void installKitchenGestures(View target, String category) {
        final int swipeThreshold = dp(64);
        GestureDetector detector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onDown(MotionEvent e) {
                return true;
            }

            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                if (e1 == null || e2 == null) return false;
                float dx = e2.getX() - e1.getX();
                float dy = e2.getY() - e1.getY();
                if (Math.abs(dx) < swipeThreshold || Math.abs(dx) <= Math.abs(dy) * 1.60f) return false;

                if (dx > 0) {
                    // Hazırdır -> Hazırlanır -> ana ekran.
                    if ("Hazırdır".equals(category)) showKitchen("Hazırlanır");
                    else showDashboard();
                } else {
                    // Hazırlanır -> Hazırdır.
                    if ("Hazırlanır".equals(category)) showKitchen("Hazırdır");
                }
                return true;
            }
        });
        target.setOnTouchListener((v, event) -> {
            detector.onTouchEvent(event);
            return false;
        });
    }

    private LinearLayout buildKitchenFooter(String activeCategory) {
        LinearLayout footer = new LinearLayout(this);
        footer.setOrientation(LinearLayout.HORIZONTAL);
        footer.setGravity(Gravity.CENTER);
        footer.setPadding(dp(6), dp(8), dp(6), dp(8));
        footer.setBackground(bg(Color.WHITE, 22, BORDER));
        footer.setElevation(dp(12));

        String[] icons = {"⏳", "✅"};
        for (int i = 0; i < KITCHEN_CATEGORIES.length; i++) {
            String category = KITCHEN_CATEGORIES[i];
            boolean active = category.equals(activeCategory);
            LinearLayout tab = buildKitchenFooterTab(icons[i], category, active);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT, 1f);
            if (i > 0) lp.setMargins(dp(6), 0, 0, 0);
            tab.setLayoutParams(lp);
            tab.setOnClickListener(v -> showKitchen(category));
            footer.addView(tab);
        }
        return footer;
    }

    private LinearLayout buildKitchenFooterTab(String iconText, String label, boolean active) {
        LinearLayout tab = new LinearLayout(this);
        tab.setOrientation(LinearLayout.VERTICAL);
        tab.setGravity(Gravity.CENTER);
        tab.setPadding(dp(8), dp(6), dp(8), dp(6));
        int bgColor = active ? Color.rgb(238, 241, 245) : Color.WHITE;
        int stroke = active ? Color.rgb(210, 218, 226) : Color.TRANSPARENT;
        tab.setBackground(bg(bgColor, 18, stroke));

        TextView icon = text(iconText, 17, active ? TEXT : MUTED, false);
        icon.setGravity(Gravity.CENTER);
        tab.addView(icon, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(24)));

        TextView title = text(label, 14, active ? TEXT : MUTED, true);
        title.setGravity(Gravity.CENTER);
        tab.addView(title, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(24)));
        return tab;
    }

    private void renderKitchenTickets(LinearLayout host, JSONArray tickets, String category) {
        host.removeAllViews();
        boolean showReady = "Hazırdır".equals(category);
        int visible = 0;
        boolean clearedSetChanged = false;
        for (int i = 0; i < tickets.length(); i++) {
            JSONObject t = tickets.optJSONObject(i);
            if (t == null) continue;
            boolean isReady = "ready".equalsIgnoreCase(t.optString("status", ""));
            if (showReady != isReady) continue;

            int id = t.optInt("id", 0);
            boolean fullyRemoved = isKitchenTicketFullyRemoved(t);
            if (id > 0 && kitchenClearedTicketIds.contains(id)) {
                if (fullyRemoved) {
                    continue;
                }
                // Eyni ticket sonradan yenidən aktiv məhsul alarsa lokal gizlətmə ləğv edilir.
                kitchenClearedTicketIds.remove(id);
                clearedSetChanged = true;
            }
            visible++;

            LinearLayout c = card();
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.addView(text(t.optString("station_name", ""), 18, BLUE, true), new LinearLayout.LayoutParams(0, dp(40), 1f));
            String statusLabel = fullyRemoved ? "Ləğv edilib" : t.optString("status_label", showReady ? "Hazırdır" : "Hazırlanır");
            int statusColor = fullyRemoved ? Color.rgb(180, 52, 52) : (isReady ? GREEN : BLUE);
            row.addView(text(statusLabel, 14, statusColor, true), new LinearLayout.LayoutParams(dp(110), dp(40)));
            c.addView(row);
            c.addView(text(t.optString("created_at_text", "") + "  •  " + t.optInt("total_qty", 0) + " məhsul", 12, MUTED, true), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(32)));

            JSONArray items = t.optJSONArray("items");
            if (items != null) {
                for (int j = 0; j < items.length(); j++) {
                    JSONObject it = items.optJSONObject(j);
                    if (it == null) continue;
                    String itemName = it.optString("name", "");
                    int orderedQty = Math.max(0, it.optInt("ordered_qty", it.optInt("qty", 1)));
                    int removedQty = Math.max(0, it.optInt("removed_qty", 0));
                    int activeQty = it.has("active_qty")
                            ? Math.max(0, it.optInt("active_qty", 0))
                            : Math.max(0, orderedQty - removedQty);

                    if (activeQty > 0) {
                        TextView activeLine = text("• " + itemName + " x" + activeQty, 15, TEXT, true);
                        c.addView(activeLine, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(32)));
                    }
                    if (removedQty > 0) {
                        TextView removedLine = text("• " + itemName + " x" + removedQty, 15, Color.rgb(180, 52, 52), true);
                        removedLine.setPaintFlags(removedLine.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
                        removedLine.setAlpha(0.82f);
                        c.addView(removedLine, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(32)));
                    }
                }
            }

            LinearLayout a = new LinearLayout(this);
            a.setOrientation(LinearLayout.HORIZONTAL);
            if (fullyRemoved) {
                Button clearButton = button("Təmizlə", Color.rgb(246, 239, 239), Color.rgb(150, 55, 55));
                a.addView(clearButton, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));
                clearButton.setOnClickListener(v -> {
                    markKitchenTicketClearedLocally(id);
                    // Yalnız mobil görünüşdən təmizlənir. PC/server API-yə heç bir status cavabı göndərilmir.
                    renderKitchenTickets(host, tickets, category);
                });
            } else if (showReady) {
                Button undo = button("Geri al", Color.rgb(238, 246, 255), BLUE);
                a.addView(undo, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));
                undo.setOnClickListener(v -> updateKitchen(id, "preparing", category));
            } else {
                Button ready = button("Hazırdır", Color.rgb(234, 247, 241), GREEN);
                a.addView(ready, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(46)));
                ready.setOnClickListener(v -> updateKitchen(id, "ready", category));
            }
            c.addView(a);
            host.addView(c);
        }
        if (clearedSetChanged) persistKitchenClearedTicketIds();
        if (visible == 0) host.addView(empty(showReady ? "Hazırdır sifarişi yoxdur." : "Hazırlanır sifarişi yoxdur."));
    }

    private void updateKitchen(int ticketId,String status,String refreshCategory){JSONObject p=new JSONObject();try{p.put("ticket_id",ticketId);p.put("status",status);if("ready".equals(status))p.put("active_only",true);}catch(Exception ignored){}postJson("/api/mobile/kitchen/ticket/update",p,r->showKitchen(refreshCategory));}

    private void logout() {
        MarakanaPush.disable(this);
        terminalRefreshHandler.removeCallbacks(terminalRefreshTask);
        terminalSnapshot = null;
        terminalCacheScope = "";
        terminalListHost = null;
        terminalListStatus = null;
        dashboardVisible = false;
        stopKitchenAutoRefresh();
        stopKitchenBackgroundService(true);
        currentBackAction = null;
        sessionPassword = "";
        canHall = false;
        canKitchen = false;
        canAdmin = false;
        orderCarts.clear();
        prefs.edit().putBoolean(KEY_AUTO_LOGIN, false).apply();
        if (sessionToken.isEmpty()) { showLogin(); return; }
        String old=sessionToken; sessionToken=""; io.execute(()->{try{request(serverBase,"/api/mobile/logout","POST",new JSONObject(),old);}catch(Exception ignored){}runOnUiThread(this::showLogin);});
    }

    private TextView empty(String msg) { TextView e=text(msg,14,MUTED,true);e.setGravity(Gravity.CENTER);e.setBackground(bg(CARD,16,BORDER));e.setPadding(dp(12),dp(20),dp(12),dp(20));return e; }
    private void spacer(LinearLayout l,int h){View v=new View(this);l.addView(v,new LinearLayout.LayoutParams(1,dp(h)));}
    private void toast(String s){runOnUiThread(()->Toast.makeText(this,s,Toast.LENGTH_LONG).show());}
    private String urlEncode(String s){try{return java.net.URLEncoder.encode(s,"UTF-8");}catch(Exception e){return s;}}

    private interface JsonConsumer { void accept(JSONObject object); }
    private interface StringConsumer { void accept(String value); }

    private void loadRentalJsonOnce(String path, JsonConsumer success, StringConsumer failure) {
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject r = request(serverBase, path, "GET", null, sessionToken);
                if (r.has("ok") && !r.optBoolean("ok", true)) {
                    String message = r.optString("message", r.optString("error", "İcarə məlumatı alınmadı."));
                    throw new Exception(message);
                }
                runOnUiThread(() -> {
                    setBusy(false);
                    success.accept(r);
                });
            } catch (Exception ex) {
                String message = ex.getMessage() == null ? "Bağlantı xətası" : ex.getMessage();
                runOnUiThread(() -> {
                    setBusy(false);
                    if (message.contains("401") || message.toLowerCase(Locale.ROOT).contains("sessiya")) {
                        sessionToken = "";
                        toast("Sessiya bitib. Yenidən daxil olun.");
                        showLogin();
                    } else if (failure != null) {
                        failure.accept(message);
                    } else {
                        toast(message);
                    }
                });
            }
        });
    }

    private void loadRentalJson(String path, int retries, JsonConsumer success, StringConsumer failure) {
        setBusy(true);
        loadRentalJsonAttempt(path, Math.max(0, retries), success, failure);
    }

    private void loadRentalJsonAttempt(String path, int retries, JsonConsumer success, StringConsumer failure) {
        io.execute(() -> {
            try {
                JSONObject r = request(serverBase, path, "GET", null, sessionToken);
                if (r.has("ok") && !r.optBoolean("ok", true)) {
                    String message = r.optString("message", r.optString("error", "İcarə məlumatı alınmadı."));
                    throw new Exception(message);
                }
                runOnUiThread(() -> {
                    setBusy(false);
                    success.accept(r);
                });
            } catch (Exception ex) {
                String message = ex.getMessage() == null ? "Bağlantı xətası" : ex.getMessage();
                if (retries > 0 && !(message.contains("401") || message.toLowerCase(Locale.ROOT).contains("sessiya"))) {
                    kitchenRefreshHandler.postDelayed(() -> loadRentalJsonAttempt(path, retries - 1, success, failure), 900L);
                    return;
                }
                runOnUiThread(() -> {
                    setBusy(false);
                    if (message.contains("401") || message.toLowerCase(Locale.ROOT).contains("sessiya")) {
                        sessionToken = "";
                        toast("Sessiya bitib. Yenidən daxil olun.");
                        showLogin();
                    } else if (failure != null) {
                        failure.accept(message);
                    } else {
                        toast(message);
                    }
                });
            }
        });
    }

    private void loadJson(String path, JsonConsumer success) {
        setBusy(true); io.execute(()->{try{JSONObject r=request(serverBase,path,"GET",null,sessionToken);runOnUiThread(()->success.accept(r));}catch(Exception ex){handleApiError(ex);}finally{setBusy(false);}});
    }
    private void postJson(String path, JSONObject payload, JsonConsumer success) {
        setBusy(true); io.execute(()->{try{JSONObject r=request(serverBase,path,"POST",payload,sessionToken);runOnUiThread(()->success.accept(r));}catch(Exception ex){handleApiError(ex);}finally{setBusy(false);}});
    }
    private void postJson(String path, JSONObject payload, JsonConsumer success, java.util.function.Consumer<Exception> failure) {
        setBusy(true);
        io.execute(() -> {
            try {
                JSONObject r = request(serverBase, path, "POST", payload, sessionToken);
                runOnUiThread(() -> success.accept(r));
            } catch (Exception ex) {
                if (failure != null) runOnUiThread(() -> failure.accept(ex));
                else handleApiError(ex);
            } finally {
                setBusy(false);
            }
        });
    }
    private void handleApiError(Exception ex){String m=ex.getMessage()==null?"Bağlantı xətası":ex.getMessage();if(m.contains("401")||m.toLowerCase(Locale.ROOT).contains("sessiya")){sessionToken="";runOnUiThread(()->{toast("Sessiya bitib. Yenidən daxil olun.");showLogin();});}else showError(ex);}
    private void showError(Exception ex){toast(ex.getMessage()==null?ex.toString():ex.getMessage());}

    // v135: Online rejimdə server-authoritative WordPress modullarını PC relay queue-suna
    // salmırıq. Seçilmiş filial Master Token + X-Marakana-Branch-Id ilə birbaşa
    // həmin pluginin REST API-sinə gedir. Local IP axını bu mapper-dən keçmir.
    private String directPluginEndpointForMobilePath(String path) {
        if (!isOnlineMode() || path == null) return "";
        String value = path.trim();
        if (value.isEmpty()) return "";

        if (value.startsWith("/api/mobile/debt/list")) {
            String query = value.length() > "/api/mobile/debt/list".length() ? value.substring("/api/mobile/debt/list".length()) : "";
            return DIRECT_DEBT_MOBILE_API + "/list" + query;
        }
        if (value.equals("/api/mobile/debt/update")) return DIRECT_DEBT_MOBILE_API + "/update";
        if (value.equals("/api/mobile/debt/create")) return DIRECT_DEBT_MOBILE_API + "/create";
        if (value.equals("/api/mobile/debt/salary/settle")) return DIRECT_DEBT_MOBILE_API + "/salary/settle";

        if (value.startsWith("/api/mobile/rental/list")) {
            String query = value.length() > "/api/mobile/rental/list".length() ? value.substring("/api/mobile/rental/list".length()) : "";
            return DIRECT_RENTAL_MOBILE_API + "/list" + query;
        }
        if (value.equals("/api/mobile/rental/options")) return DIRECT_RENTAL_MOBILE_API + "/options";
        if (value.startsWith("/api/mobile/rental/customer_detail")) {
            String query = value.length() > "/api/mobile/rental/customer_detail".length() ? value.substring("/api/mobile/rental/customer_detail".length()) : "";
            return DIRECT_RENTAL_MOBILE_API + "/customer-detail" + query;
        }
        // v151: customer_approve mövcud Rental V2 /customers POST action-ından istifadə edir.
        if (value.equals("/api/mobile/rental/customer_approve")) return "/wp-json/marakana-rental/v2/customers";
        if (value.equals("/api/mobile/rental/quote")) return DIRECT_RENTAL_MOBILE_API + "/quote";
        if (value.equals("/api/mobile/rental/create")) return DIRECT_RENTAL_MOBILE_API + "/create";
        // v178: Eyni Rental V2 serverinin mövcud rental_return action-u.
        if (value.equals("/api/mobile/rental/return")) return "/wp-json/marakana-rental/v2/rentals";

        if (value.equals("/api/mobile/messages/schedule/cancel")) return DIRECT_BRANCH_MESSAGES_API + "/schedules/cancel";
        if (value.equals("/api/mobile/messages")) return DIRECT_BRANCH_MESSAGES_API + "/messages";
        return "";
    }

    private JSONObject directPluginRequest(String endpoint, String method, JSONObject payload) throws Exception {
        String master = loadRemoteTokenSecurely();
        int branchId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
        if (master.isEmpty() || branchId <= 0) throw new Exception("Online filial bağlantısı qurulmayıb.");
        if (endpoint == null || !endpoint.startsWith("/wp-json/")) throw new Exception("Plugin API ünvanı düzgün deyil.");

        URL url = new URL(REMOTE_GATEWAY_BASE + endpoint);
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setConnectTimeout(7000);
        c.setReadTimeout(15000);
        c.setInstanceFollowRedirects(true);
        c.setRequestMethod(method == null ? "GET" : method.toUpperCase(Locale.ROOT));
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("Authorization", "Bearer " + master);
        c.setRequestProperty("X-Marakana-Branch-Token", master);
        c.setRequestProperty("X-Marakana-Master-Token", master);
        c.setRequestProperty("X-Marakana-Branch-Id", String.valueOf(branchId));
        c.setRequestProperty("Cache-Control", "no-cache");
        if (payload != null && !"GET".equalsIgnoreCase(method)) {
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            byte[] bytes = payload.toString().getBytes(StandardCharsets.UTF_8);
            try (OutputStream os = c.getOutputStream()) { os.write(bytes); }
        }
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        StringBuilder sb = new StringBuilder();
        if (is != null) try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line; while ((line = br.readLine()) != null) sb.append(line);
        }
        String raw = sb.toString();
        JSONObject obj = raw.isEmpty() ? new JSONObject() : new JSONObject(raw);
        if (code < 200 || code >= 300 || (obj.has("ok") && !obj.optBoolean("ok", true))) {
            String err = obj.optString("message", obj.optString("error", "HTTP " + code));
            throw new Exception(code + ": " + err);
        }
        return obj;
    }

    private boolean shouldUseRemoteRelay(String base, String path) {
        if (!isOnlineMode()) return false;
        if (path == null || !path.startsWith("/api/mobile/")) return false;
        String normalized = normalizeServerBase(base);
        return normalized.isEmpty() || REMOTE_GATEWAY_BASE.equalsIgnoreCase(normalized);
    }

    private JSONObject remoteGatewayCall(String method, String endpoint, JSONObject payload, String remoteToken, int readTimeoutMs) throws Exception {
        String tokenValue = remoteToken == null ? "" : remoteToken.trim();
        if (tokenValue.isEmpty()) throw new Exception("Master Token yoxdur.");
        URL url = new URL(REMOTE_GATEWAY_BASE + endpoint);
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setConnectTimeout(7000);
        c.setReadTimeout(Math.max(7000, readTimeoutMs));
        c.setRequestMethod(method == null ? "GET" : method.toUpperCase(Locale.ROOT));
        c.setRequestProperty("Accept", "application/json");
        c.setRequestProperty("Authorization", "Bearer " + tokenValue);
        c.setRequestProperty("X-Marakana-Branch-Token", tokenValue);
        c.setRequestProperty("X-Marakana-Master-Token", tokenValue);
        c.setRequestProperty("Cache-Control", "no-cache");
        if (payload != null && !"GET".equalsIgnoreCase(method)) {
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            byte[] bytes = payload.toString().getBytes(StandardCharsets.UTF_8);
            try (OutputStream os = c.getOutputStream()) { os.write(bytes); }
        }
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        StringBuilder sb = new StringBuilder();
        if (is != null) try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line; while ((line = br.readLine()) != null) sb.append(line);
        }
        String raw = sb.toString();
        JSONObject obj = raw.isEmpty() ? new JSONObject() : new JSONObject(raw);
        if (code < 200 || code >= 300 || (obj.has("ok") && !obj.optBoolean("ok", true))) {
            String err = obj.optString("message", obj.optString("error", "HTTP " + code));
            throw new Exception(code + ": " + err);
        }
        return obj;
    }

    private JSONObject remoteMobileRequest(String path, String method, JSONObject payload, String sessionTokenForRequest) throws Exception {
        int branchId = prefs.getInt(KEY_REMOTE_BRANCH_ID, 0);
        return remoteMobileRequestForBranch(branchId, path, method, payload, sessionTokenForRequest);
    }

    private JSONObject remoteMobileRequestForBranch(int branchId, String path, String method, JSONObject payload, String sessionTokenForRequest) throws Exception {
        String remoteToken = loadRemoteTokenSecurely();
        if (remoteToken.isEmpty() || branchId <= 0) throw new Exception("Online filial bağlantısı qurulmayıb.");

        JSONObject envelope = new JSONObject();
        envelope.put("branch_id", branchId);
        envelope.put("method", method == null ? "GET" : method.toUpperCase(Locale.ROOT));
        envelope.put("path", path == null ? "" : path);
        envelope.put("session_token", sessionTokenForRequest == null ? "" : sessionTokenForRequest);
        if (payload != null) envelope.put("payload", payload);

        JSONObject queued = remoteGatewayCall("POST", REMOTE_GATEWAY_API + "/request", envelope, remoteToken, 12000);
        String requestId = queued.optString("request_id", "").trim();
        if (requestId.isEmpty()) throw new Exception("Remote sorğu nömrəsi alınmadı.");

        long deadline = System.currentTimeMillis() + 30000L;
        while (System.currentTimeMillis() < deadline) {
            long resultStartedAt = System.currentTimeMillis();
            JSONObject result = remoteGatewayCall("GET", REMOTE_GATEWAY_API + "/result?request_id=" + urlEncode(requestId) + "&wait_ms=2500", null, remoteToken, 7000);
            long resultElapsedMs = System.currentTimeMillis() - resultStartedAt;
            String status = result.optString("status", "pending").trim().toLowerCase(Locale.ROOT);
            if ("done".equals(status)) {
                int httpCode = result.optInt("http_code", 200);
                JSONObject body = result.optJSONObject("body");
                if (body == null) body = new JSONObject();
                if (httpCode < 200 || httpCode >= 300) {
                    String err = body.optString("error", body.optString("message", "HTTP " + httpCode));
                    throw new Exception(httpCode + ": " + err);
                }
                return body;
            }
            if ("error".equals(status)) {
                throw new Exception(result.optString("message", "Remote sorğu icra edilmədi."));
            }
            long pendingDelayMs = resultElapsedMs < 450L ? Math.max(80L, 450L - resultElapsedMs) : 80L;
            try { Thread.sleep(pendingDelayMs); } catch (InterruptedException interrupted) { Thread.currentThread().interrupt(); throw new Exception("Remote sorğu dayandırıldı."); }
        }
        throw new Exception("Remote filial sorğusu vaxt aşımına düşdü.");
    }

    private JSONObject directHttpRequest(String base, String path, String method, JSONObject payload, String token, int connectTimeoutMs, int readTimeoutMs) throws Exception {
        URL url = new URL(base + path);
        HttpURLConnection c = (HttpURLConnection) url.openConnection();
        c.setConnectTimeout(connectTimeoutMs);
        c.setReadTimeout(readTimeoutMs);
        c.setRequestMethod(method);
        c.setRequestProperty("Accept", "application/json");
        if (token != null && !token.isEmpty()) c.setRequestProperty("X-Session-Token", token);
        if (payload != null && "POST".equalsIgnoreCase(method)) {
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
            byte[] bytes = payload.toString().getBytes(StandardCharsets.UTF_8);
            try (OutputStream os = c.getOutputStream()) { os.write(bytes); }
        }
        int code = c.getResponseCode();
        InputStream is = (code >= 200 && code < 300) ? c.getInputStream() : c.getErrorStream();
        StringBuilder sb = new StringBuilder();
        if (is != null) try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line; while ((line = br.readLine()) != null) sb.append(line);
        }
        String raw = sb.toString();
        JSONObject obj = raw.isEmpty() ? new JSONObject() : new JSONObject(raw);
        if (code < 200 || code >= 300) {
            String err = obj.optString("error", obj.optString("message", "HTTP " + code));
            throw new Exception(code + ": " + err);
        }
        return obj;
    }

    private JSONObject request(String base, String path, String method, JSONObject payload, String token) throws Exception {
        String directEndpoint = directPluginEndpointForMobilePath(path);
        if (!directEndpoint.isEmpty()) return directPluginRequest(directEndpoint, method, payload);
        if (shouldUseRemoteRelay(base, path)) return remoteMobileRequest(path, method, payload, token);
        return directHttpRequest(base, path, method, payload, token, 7000, 25000);
    }

    private static class OrderCartItem {
        final String barcode;
        String name;
        double price;
        int qty;

        OrderCartItem(String barcode, String name, double price, int qty) {
            this.barcode = barcode == null ? "" : barcode;
            this.name = name == null ? "" : name;
            this.price = price;
            this.qty = qty;
        }
    }

    private static class SimpleTextWatcher implements android.text.TextWatcher {
        private final Runnable action; SimpleTextWatcher(Runnable action){this.action=action;}
        public void beforeTextChanged(CharSequence s,int start,int count,int after){}
        public void onTextChanged(CharSequence s,int start,int before,int count){action.run();}
        public void afterTextChanged(android.text.Editable s){}
    }
}
