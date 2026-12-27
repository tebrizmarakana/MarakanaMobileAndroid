# v198 — Rezervasiya filial dəyişimi

Marakana Mobile v198 — Rezervasiya ekranında filial dəyişimi
• Yeni rezervasiya düyməsi qısaldıldı; sağda Filial dəyiş düyməsi.
• Online rejimdə canlı filial siyahısı açılır, hazırda göstərilən filial seçili görünür. Filial seçildikdən sonra yalnız həmin filialın aktiv rezervləri yüklənir; Offline PC-lərin sayt rezervləri də görünə bilər.
• Ana ekranın filialı, token və sessiya dəyişmir. Yeni rezerv seçilmiş filialla açılır; Düzənlə/Gəldi həmin rezervin filialında işləyir.
• Yenilə həmin filial siyahısını təzələyir. Köhnə ekran və sessiyaya aid asinxron cavablar rədd edilir. Səhv filial ID-li sətirlər göstərilmir.
• Local IP rejimində PC-nin öz filialı saxlanılır; digər filialları görmək üçün Online rejim lazımdır.
• PC v1763 və WordPress Rezervasiya v1.2.30 API olduğu kimi saxlanılır; əlavə PC və plugin yeniləməsi lazım deyil.

# v197 — Rezervasiya düzəlişi, gəldi, kontakt seçimi

v197 — Rezervasiya Düzənlə / Gəldi / Kişilər
Aktiv rezerv kartlarında Düzənlə və Gəldi düymələri; redaktədə əvvəlki dəyərlər açılır, UUID və filial dəyişmir. Gəldi təsdiqindən sonra aktiv siyahı yenilənir. Online mövcud WordPress v1.2.30 API, Local IP üçün PC v1763 tələb olunur (yaratma/siyahı əvvəlki kimi).
Yeni/düzəliş formunda Ad Soyad sağındakı Seç düyməsi telefon kontaktlarını açır, ad və telefon doldurulur. Bir neçə uyğun tətbiq varsa Samsung/Google və digər mövcud kontakt seçicilərindən seçmək, Standart olaraq yadda saxla mümkündür. Standartı dəyişmək üçün Seç düyməsini uzun basın. Kontakt tətbiqi quraşdırılmamışdırsa göstərilmir. READ_CONTACTS icazəsi tələb edilmir.
Telefon sahəsində xarici nömrə yazılarkən avtomatik Azərbaycan prefiksi əlavə edilmir. Təsdiq zamanı ölkə kodu yoxlanılır. 

# v196 – Rezervasiya filial seçimi

Marakana Mobile v196 — Rezervasiya / Filial seçimi
• Online: Yeni rezervasiya formasında Filial seçimi. Cari filial default; filial siyahısı real master token sorğusundan yüklənir. Seçilmiş filial ID-si həm HTTP başlığı, həm də branch_id mfb:<ID> kimi serverə göndərilir. Serverin qaytardığı filial ID-si yoxlanılır.
• Rezerv yaradıldıqdan sonra həmin filialın aktiv rezerv siyahısı göstərilir. Tətbiqin ana filial bağlantısı, tokeni və sessiyası dəyişmir. PC offline olsa da WordPress serveri əlçatandırsa rezerv yaradıla bilər.
• Local IP: bağlı PC-nin filialı göstərilir, digər filiallara yazı icazəsi saxtalaşdırılmır. Başqa filial seçmək üçün Online / Master Token rejimindən istifadə edin. Mövcud local API dəyişməyib.
• PC v1762 və Rezervasiya WP v1.2.30 ilə mövcud API saxlanılır; yeni plugin tələb olunmur.
• Xarici telefon, kontakt seçimi, push və daimi APK imzalama mexanizmi saxlanılıb.
• GitHub Actions artefakt adı, versionCode və versionName v196 ilə uyğunlaşdırıldı (v195 paketində CI yoxlaması v193 qalmışdı).
• Tam Android Studio/GitHub Actions mənbə layihəsi; canlı server/cihaz və imzalı APK build burada aparılmayıb.

# Marakana Mobile v188 — İcarə təhvil alanın adı

PC v1711 və WordPress İcarə V2 v0.17.20 ilə uyğunluq: Aktiv icarə Təhvil al zamanı adı boş buraxmaq olmaz, serverdə saxlanılır. Əvvəlki v185 funksiyaları saxlanılıb.

# Marakana Mobile v185 — 2 sütun düymələr və bağlı hesabdan satış/icarə

- Hesablar bölməsində hesaba klik zamanı əməliyyat düymələri **bir sətirdə iki ədəd** göstərilir; düymələr yığcamdır, yalnız ikon və əsas ad görünür. Ekran oxuyucusu üçün izah `contentDescription`-da qalır.
- Açılan pəncərənin **əməliyyat düymələrinin altında** eyni e-poçta aid digər Online/Universal PS5/Universal PS4 hesabları **əsas Hesablar siyahısı ilə eyni kart görünüşü** ilə göstərilir. Satılıb, Satılmayıb və İcarə statuslu hesabların hamısı göstərilir.
- Bağlı hesaba kliklədikdə onun öz statusuna uyğun pəncərə açılır. Satılmamış hesab seçiləndə **Sat** və **İcarə ver** mövcud orijinal formaları həmin hesabın ID-sinə tətbiq olunur. Digər hesabın üzərindən satış edilmir.
- `versionCode=185`, `versionName=3.5.46-native-v185`, `applicationId=az.marakana.mobile`. Tam mənbə ZIP-dir, imzalı APK üçün əvvəlki GitHub Actions imzalama açarlarından istifadə edilməlidir.
- v184 e-poçta bağlı hesabların önbellek/server yüklənməsi, v183 alt yazıların çıxarılması, v182 WhatsApp məxfi kodu, bütün əvvəlki əməliyyatlar saxlanılıb.

---

# Marakana Mobile v184 — E-poçta bağlı hesablar dərhal görünür

- Hesablar bölməsində Online / Universal PS5 / Universal PS4 hesabına basanda eyni e-poçta aid **digər** variantlar əməliyyat popupunun başlığından dərhal sonra göstərilir.
- Hesablar siyahısı serverdən artıq yüklənibsə nəticə dərhal görünür; arxa planda `/overview?section=accounts` ilə yenilənir.
- V183-dəki ayrıca `search=email` sorğusuna və yalnız Online seçimi şərtinə bağlı qalmır.
- Satılıb, Satılmayıb və İcarə statusları gizlədilmir; klik edilmiş hesab eyni ID ilə ikinci dəfə göstərilmir.
- Sat, İcarə ver və s. düymələr yığcam qalır.
- WordPress Hesab Satışı pluginində dəyişiklik tələb olunmur.
- `versionCode=184`, `versionName=3.5.45-native-v184`, `applicationId=az.marakana.mobile`. Tam mənbə ZIP-dir; imzalı APK GitHub Actions-da yığılır.

---

# Marakana Mobile v184 — Online hesabın bağlı Universal versiyaları və yığcam düymələr

- Hesab Satışı → Hesablar: Online hesaba toxunanda açılan əməliyyat pəncərəsinin sonunda eyni e-poçta bağlı **Universal PS5 və Universal PS4** hesabları görünür.
- Vəziyyətdən asılı deyil: Satılıb, Satılmayıb və İcarə qeydləri göstərilir; bir növ tapılmırsa həmin növ üçün qeyd olmadığını bildirir. Birdən çox eyni növ hesab varsa hər birinin statusu və ID-si göstərilir.
- Məlumatlar e-poçt üzrə serverin `/overview?section=accounts&search=...` cavabından yenilənir; ayrı e-poçt qeydləri göstərilmir. Şəbəkə xətası ayrıca bildirilir.
- Sat, İcarə ver, Düzənlə və digər əməliyyat düymələri ikinci izah sətri olmadan yığcam göstərilir. Pəncərə kiçik ekranlarda scroll olur.
- Əvvəlki WhatsApp Məxfi kodu, hesab satışı, admin/filial bağlantıları saxlanılıb.
- `versionCode=183`, `versionName=3.5.45-native-v184`, `applicationId=az.marakana.mobile`.
- Hazır APK deyil; imzalı release APK əvvəlki keystore ilə GitHub Actions-dan hazırlanmalıdır.

---

# Marakana Mobile v182 — WhatsApp mesajında Məxfi kod

Baza: tam Android v181 (`3.5.42-native-v181`) layihəsi.

**Hesablar / Satılanlar / İcarə → Məlumatı göndər** əməliyyatı müştərinin nömrəsinə
WhatsApp və ya WhatsApp Business mesajı hazırlayır. Həmin hesab sətrinin `secret_code`
sahəsi doldurulubsa e-mailin altında `🔐 *Məxfi kod:* ...` əlavə olunur.
Məxfi kod boşdursa mesajda bu sətir olmur. Fərqli hesabın məxfi kodu oxunmur.
Digər satış/icarə hesab məlumatları və müştərinin nömrəsi dəyişmir.

**Göndərilmə:** WhatsApp-a hazırlanmış mesajla keçid açılır; son **Göndər** düyməsini
istifadəçi özü basır. Tətbiq mesajı səssiz və avtomatik göndərmir.

`versionCode=182`, `versionName=3.5.43-native-v182` və `applicationId=az.marakana.mobile`.
Əvvəlki release imzalama sertifikatı ilə imzalanmalıdır. WordPress/PC dəyişmir.

# Marakana Mobile v181 — Filial Mesajlarında Formatlı Mətn

- PC-də göndərilən WordPress v1.0.5 `message_html` sahəsi mobil mesaj qutusunda dəstəklənən HTML üslubları ilə göstərilir.
- Köhnə mesajlar əvvəlki sadə mətn kimi görünür. Daxili scroll sahəsi və kart ölçüləri dəyişməyib.
- Yeni göndərilən mobil mesajlar sadə mətn şəklindədir; PC-də yapışdırılan format mobil alıcıya da ötürülür.
- `versionCode=181`, `versionName=3.5.42-native-v181`, imzalama sertifikatı saxlanır.

# Marakana Mobile v181 — Mesaj Qutusunda uzun mətnlər

Baza: v179. Mesaj siyahısında və təkrarlanan plan kartlarında mesaj mətninin hündürlüyü sabitdir; uzun mətni kartın daxilində barmaqla sürüşdürmək olar. Mesaj məlumatı, təsdiq, təkrarlanma və göndərmə funksiyaları dəyişdirilməyib.

versionCode=181, versionName=3.5.41-native-v181.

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
