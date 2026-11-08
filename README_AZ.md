# Marakana Mobile v180 — Mesaj Qutusunda uzun mətnlər

Baza: v179. Mesaj siyahısında və təkrarlanan plan kartlarında mesaj mətninin hündürlüyü sabitdir; uzun mətni kartın daxilində barmaqla sürüşdürmək olar. Mesaj məlumatı, təsdiq, təkrarlanma və göndərmə funksiyaları dəyişdirilməyib.

versionCode=180, versionName=3.5.41-native-v180.

# Marakana Mobile v178 — İcarə Panelində Təhvil al

Baza: v177 (açılış videosu silinmiş tam Android layihəsi).

- İcarə Paneli → Aktiv icarələr kartlarında `Təhvil al` düyməsi və detal pəncərəsində əməliyyat əlavə edilib.
- İcarə əvvəlcə təsdiqlənir; qalıq borc varsa ayrıca xəbərdarlıq edilir. Borc avtomatik bağlanmır.
- Təhvil statusu yalnız Marakana Rental V2 serveri `rental_return` əməliyyatını təsdiq etdikdən sonra yenilənir.
- Onlayn rejimdə mövcud Rental V2 `/wp-json/marakana-rental/v2/rentals` POST istifadə olunur; server / Filiallar tokeni və filial ID-ni yoxlayır.
- Local IP rejimində PC v1675 və ya daha yeni mənbədən yığılmış PC tətbiqi tələb olunur (`/api/mobile/rental/return`).
- Yeniləmə sistemi, QR admin, giriş, digər bölmələr və daimi imzalama ayarları dəyişməyib.
- `versionCode=178`; `versionName=3.5.39-native-v178`; `applicationId=az.marakana.mobile`.

GitHub Actions-da əvvəlki release ilə eyni keystore vasitəsilə imzalanmış APK build edin. Real Android APK, real telefon və canlı Rental V2 serveri testi burada aparılmayıb.
