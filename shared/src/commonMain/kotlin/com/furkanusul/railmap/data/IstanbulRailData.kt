package com.furkanusul.railmap.data

import com.furkanusul.railmap.domain.model.RailLine
import com.furkanusul.railmap.domain.model.Station
import com.furkanusul.railmap.domain.model.TransportType

object IstanbulRailData {
    private val stationById: Map<String, Station> = listOf(
        Station("ST_15_TEMMUZ", "15 Temmuz", 41.036903864, 28.8141344326, listOf("M9")),
        Station("ST_15_TEMMUZ_SEHITLER_KOPRUSU", "15 Temmuz Şehitler Köprüsü", 41.036750, 29.043541, listOf("METROBUS")),
        Station("ST_29_EKIM_CUMHURIYET", "29 Ekim Cumhuriyet", 41.0061906335, 28.8186252974, listOf("M9")),
        Station("ST_4_LEVENT", "4. Levent", 41.086006, 29.007094, listOf("M2")),
        Station("ST_ACIBADEM", "Acıbadem", 41.015031, 29.056570, listOf("METROBUS")),
        Station("ST_ACIBADEM_M4", "Acıbadem", 41.0022997833, 29.0445867059, listOf("M4")),
        Station("ST_AKINCILAR", "Akıncılar", 41.0173348574, 28.8710345188, listOf("T1")),
        Station("ST_AKSARAY", "Aksaray", 41.0120083811, 28.9480900733, listOf("M1A", "M1B", "T1"), isTransferHub = true),
        Station("ST_AKSARAY_T1", "Aksaray", 41.0095921116, 28.9538638023, listOf("T1", "M1A", "M1B"), isTransferHub = true),
        Station("ST_ALIBEYKOY", "Alibeyköy", 41.0791146521, 28.9496326544, listOf("M7", "T5"), isTransferHub = true),
        Station("ST_ALIBEYKOY_CEP_OTOGARI", "Alibeyköy Cep Otogarı", 41.0868880935, 28.9439170961, listOf("T5")),
        Station("ST_ALIBEYKOY_MERKEZ", "Alibeyköy Merkez", 41.0737690827, 28.9460604337, listOf("T5")),
        Station("ST_ALIBEYKOY_METRO", "Alibeyköy Metro", 41.0784579664, 28.9494471692, listOf("T5", "M7"), isTransferHub = true),
        Station("ST_ALI_FUAT_BASGIL", "Ali Fuat Başgil", 41.0685637951, 28.8954815845, listOf("T4")),
        Station("ST_ALTINSEHIR", "Altınşehir", 41.0165423463, 29.1405619719, listOf("M5")),
        Station("ST_ALTIYOL", "Altıyol", 40.9897914366, 29.0289380334, listOf("T3")),
        Station("ST_ALTUNIZADE", "Altunizade", 41.021126, 29.048928, listOf("METROBUS", "M5"), isTransferHub = true),
        Station("ST_ALTUNIZADE_M5", "Altunizade", 41.021954492, 29.0482914336, listOf("M5", "METROBUS"), isTransferHub = true),
        Station("ST_ARNAVUTKOY_HASTANE", "Arnavutköy Hastane", 41.17880981, 28.74684772, listOf("M11")),
        Station("ST_IBN_HALDUN_UNI", "İbn Haldun Üniversitesi", 41.1401736811, 28.7963380971, listOf("M11")),
        Station("ST_ASIYAN", "Aşiyan", 41.0813857171, 29.0536539042, listOf("F4")),
        Station("ST_ATAKOY", "Ataköy", 40.9802159969, 28.8562244497, listOf("B1", "M9"), isTransferHub = true),
        Station("ST_ATAKOY_M9", "Ataköy", 40.979913638, 28.8562110538, listOf("M9", "B1"), isTransferHub = true),
        Station("ST_ATAKOY_SIRINEVLER", "Ataköy - Şirinevler", 40.9913483432, 28.8460862329, listOf("M1A", "METROBUS"), isTransferHub = true),
        Station("ST_ATALAR", "Atalar", 40.8985880196, 29.1694542075, listOf("B1")),
        Station("ST_ATATURK_HAVALIMANI", "Atatürk Havalimanı", 40.9795412044, 28.821128321, listOf("M1A")),
        Station("ST_ATATURK_MAHALLESI", "Atatürk Mahallesi", 41.0521039707, 28.7987700317, listOf("M9")),
        Station("ST_ATATURK_OTO_SANAYI", "Atatürk Oto Sanayi", 41.117669, 29.024269, listOf("M2")),
        Station("ST_AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU", "Avcılar Merkez - Üniversite Kampüsü", 40.983601, 28.725913, listOf("METROBUS")),
        Station("ST_AYDINTEPE", "Aydıntepe", 40.8522885877, 29.2931664015, listOf("B1")),
        Station("ST_AYRILIK_CESMESI", "Ayrılık Çeşmesi", 41.0000768042, 29.0301236137, listOf("B1", "M4"), isTransferHub = true),
        Station("ST_AYRILIK_CESMESI_M4", "Ayrılık Çeşmesi", 41.0000996226, 29.0303161782, listOf("M4", "B1"), isTransferHub = true),
        Station("ST_AYSEKADIN", "Ayşekadın", 40.9667774717, 29.0867181509, listOf("M8")),
        Station("ST_AYVANSARAY", "Ayvansaray", 41.03956207, 28.9439490435, listOf("T5")),
        Station("ST_AYVANSARAY_EYUPSULTAN", "Ayvansaray - Eyüpsultan", 41.038476, 28.937238, listOf("METROBUS")),
        Station("ST_BAGCILAR_MEYDAN", "Bağcılar Meydan", 41.034514697, 28.8561754626, listOf("M1B", "T1"), isTransferHub = true),
        Station("ST_BAGCILAR", "Bağcılar", 41.0330845374, 28.8606511837, listOf("T1", "M1B"), isTransferHub = true),
        Station("ST_BAGLARBASI", "Bağlarbaşı", 41.0219145673, 29.0364140056, listOf("M5")),
        Station("ST_BAHARIYE", "Bahariye", 41.058395086, 28.7993743238, listOf("M9")),
        Station("ST_BAHARIYE_T3", "Bahariye", 40.9878694508, 29.0285260083, listOf("T3")),
        Station("ST_BAHCELIEVLER", "Bahçelievler", 40.995186, 28.863941, listOf("METROBUS", "M1A"), isTransferHub = true),
        Station("ST_BAHCELIEVLER_M1", "Bahçelievler", 40.9953514712, 28.8630701218, listOf("M1A", "METROBUS"), isTransferHub = true),
        Station("ST_BAKIRKOY", "Bakırköy", 40.980241915, 28.8723322859, listOf("B1", "M3"), isTransferHub = true),
        Station("ST_BAKIRKOY_INCIRLI", "Bakırköy - İncirli", 40.9966103583, 28.8754036789, listOf("M1A", "M3", "METROBUS"), isTransferHub = true),
        Station("ST_BAKIRKOY_SAHIL", "Bakırköy Sahil", 40.9736222874, 28.8680772574, listOf("M3")),
        Station("ST_BALAT", "Balat", 41.0340557692, 28.9480367019, listOf("T5")),
        Station("ST_BASAK", "Başak", 40.8905590783, 29.1773527137, listOf("B1")),
        Station("ST_BASAKSEHIR_METROKENT", "Başakşehir - Metrokent", 41.1075881712, 28.8014808953, listOf("M3")),
        Station("ST_BASAK_KONUTLARI", "Başak Konutları", 41.097669, 28.791287, listOf("M3")),
        Station("ST_BAYRAMPASA_MALTEPE", "Bayrampaşa - Maltepe / Koç Üniversitesi Hastanesi", 41.023933, 28.921484, listOf("METROBUS")),
        Station("ST_BAYRAMPASA_MALTEPE_M1", "Bayrampaşa - Maltepe", 41.034096046, 28.9202426412, listOf("M1A", "M1B"), isTransferHub = true),
        Station("ST_BESYOL", "Beşyol", 40.994992, 28.795078, listOf("METROBUS")),
        Station("ST_BEYAZIT_KAPALICARSI", "Beyazıt - Kapalıçarşı", 41.0090671307, 28.9666983534, listOf("T1")),
        Station("ST_BEYKENT", "Beykent", 41.019286,  28.631496, listOf("METROBUS")),
        Station("ST_BEYLIKDUZU_BELEDIYESI", "Beylikdüzü Belediye", 41.012418, 28.649437, listOf("METROBUS")),
        Station("ST_BEYLIKDUZU_SON_DURAK", "Beylikdüzü Son Durak", 41.02243995, 28.62409659, listOf("METROBUS")),
        Station("ST_BEYLIKDUZU", "Beylikdüzü", 41.009508, 28.657147, listOf("METROBUS")),
        Station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU", "Boğaziçi Üniversitesi / Hisarüstü", 41.0849124744, 29.0461832253, listOf("F4", "M6"), isTransferHub = true),
        Station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU_M6", "Boğaziçi Üniversitesi / Hisarüstü", 41.0853512482, 29.0455710525, listOf("M6", "F4"), isTransferHub = true),
        Station("ST_BOSNA_CUKURCESME", "Bosna - Çukurçeşme", 41.0618358936, 28.9020835612, listOf("T4")),
        Station("ST_BOSTANCI", "Bostancı", 40.9538001485, 29.0950591486, listOf("B1", "M8"), isTransferHub = true),
        Station("ST_BOSTANCI_M4", "Bostancı", 40.9645784145, 29.1053503103, listOf("M4")),
        Station("ST_BOSTANCI_M8", "Bostancı", 40.9509636456, 29.0977225047, listOf("M8", "B1"), isTransferHub = true),
        Station("ST_BULGURLU", "Bulgurlu", 41.0163439849, 29.076243829, listOf("M5")),
        Station("ST_BURHANIYE", "Burhaniye", 41.031934, 29.046852, listOf("METROBUS")),
        Station("ST_CAGLAYAN", "Çağlayan", 41.067320, 28.981552, listOf("METROBUS", "M7"), isTransferHub = true),
        Station("ST_CAGLAYAN_M7", "Çağlayan", 41.0706569134, 28.9804834482, listOf("M7", "METROBUS"), isTransferHub = true),
        Station("ST_CAKMAK", "Çakmak", 41.0215409985, 29.1183812217, listOf("M5")),
        Station("ST_CANKURTARAN", "Cankurtaran", 41.005278, 28.982500, listOf("T6")),
        Station("ST_CARSI", "Çarşı", 41.0259432808, 29.0973186221, listOf("M5")),
        Station("ST_CARSI_T3", "Çarşı", 40.9910897361, 29.025473107, listOf("T3")),
        Station("ST_CAYIROVA", "Çayırova", 40.8103767335, 29.3474462443, listOf("B1")),
        Station("ST_CEBECI", "Cebeci", 41.111919952, 28.8578112, listOf("T4")),
        Station("ST_CEKMEKOY", "Çekmeköy", 41.0145632479, 29.189207926, listOf("M5")),
        Station("ST_CEMBERLITAS", "Çemberlitaş", 41.0084351413, 28.9711299487, listOf("T1")),
        Station("ST_CENNET_MAHALLESI", "Cennet Mahallesi", 40.985346, 28.782645, listOf("METROBUS")),
        Station("ST_CEVIZLI", "Cevizli", 40.9100151225, 29.1560454699, listOf("B1")),
        Station("ST_CEVIZLIBAG", "Cevizlibağ", 41.016555, 28.911123, listOf("METROBUS", "T1"), isTransferHub = true),
        Station("ST_CEVIZLIBAG_AOY", "Cevizlibağ - AÖY", 41.0159539922, 28.9115778282, listOf("T1", "METROBUS"), isTransferHub = true),
        Station("ST_CIBALI", "Cibali", 41.0242383795, 28.9603097439, listOf("T5")),
        Station("ST_CIHANGIR_UNIVERSITE_MAHALLESI", "Cihangir - Üniversite Mahallesi", 40.990706, 28.713657, listOf("METROBUS")),
        Station("ST_CIRCIR_MAHALLESI", "Çırçır", 41.0802283123, 28.9362253204, listOf("M7")),
        Station("ST_COBANCESME", "Çobançeşme", 40.9992732598, 28.8226568462, listOf("M9")),
        Station("ST_CUMHURIYET_MAHALLESI", "Cumhuriyet Mahallesi", 41.015463, 28.641471, listOf("METROBUS")),
        Station("ST_CUMHURIYET_MAHALLESI_T4", "Cumhuriyet Mahallesi", 41.0841529031, 28.8719867341, listOf("T4")),
        Station("ST_BASTABYA", "50. Yıl - Baştabya", 41.0879075061, 28.8667654908, listOf("T4")),
        Station("ST_HACI_SUKRU", "Hacı Şükrü", 41.0928320034, 28.864009196, listOf("T4")),
        Station("ST_DAMGA_SOKAK", "Damga Sokak", 40.9884331596, 29.020752372, listOf("T3")),
        Station("ST_DARICA", "Darıca", 40.7913449435, 29.3919754761, listOf("B1")),
        Station("ST_DARULACEZE_PERPA", "Darülaceze - Perpa", 41.063086, 28.968340, listOf("METROBUS")),
        Station("ST_DARUSSAFAKA", "Darüşşafaka", 41.129580, 29.025129, listOf("M2")),
        Station("ST_DAVUTPASA_YTU", "Davutpaşa - YTÜ", 41.0206505824, 28.900212216, listOf("M1A")),
        Station("ST_DEMIRKAPI", "Demirkapı", 41.0370058895, 28.9233777611, listOf("T4")),
        Station("ST_DOGU_SANAYI", "Doğu Sanayi", 41.0150158062, 28.8179826163, listOf("M9")),
        Station("ST_DTM_ISTANBUL_FUAR_MERKEZI", "DTM - İstanbul Fuar Merkezi", 40.9866437703, 28.8285542483, listOf("M1A")),
        Station("ST_DUDULLU", "Dudullu", 41.0152668658, 29.1623536613, listOf("M5", "M8"), isTransferHub = true),
        Station("ST_DUDULLU_M8", "Dudullu", 41.0152325915, 29.1632870725, listOf("M8", "M5"), isTransferHub = true),
        Station("ST_EDIRNEKAPI", "Edirnekapı", 41.032933, 28.928614, listOf("METROBUS", "T4"), isTransferHub = true),
        Station("ST_EDIRNEKAPI_T4", "Edirnekapı", 41.0314391067, 28.9339749517, listOf("T4")),
        Station("ST_EMINONU", "Eminönü", 41.0174751806, 28.9732136953, listOf("T1", "T5"), isTransferHub = true),
        Station("ST_EMINONU_T5", "Eminönü", 41.0182506722, 28.9700504844, listOf("T5", "T1"), isTransferHub = true),
        Station("ST_EMIN_ALI_PASA", "Emin Ali Paşa", 40.9605472642, 29.0937084923, listOf("M8")),
        Station("ST_EMNIYET_FATIH", "Emniyet - Fatih", 41.0176097243, 28.9396003277, listOf("M1A", "M1B"), isTransferHub = true),
        Station("ST_ERENKOY", "Erenköy", 40.9714092752, 29.0764726676, listOf("B1")),
        Station("ST_ESENKENT", "Esenkent", 40.9208832243, 29.1663490467, listOf("M4")),
        Station("ST_ESENLER", "Esenler", 41.03749118, 28.88842406, listOf("M1B")),
        Station("ST_ETILER", "Etiler", 41.0823435461, 29.0375407815, listOf("M6")),
        Station("ST_EYUPSULTAN_TELEFERIK", "Eyüpsultan Teleferik", 41.0504706073, 28.9351655775, listOf("T5", "TF2"), isTransferHub = true),
        Station("ST_EYUP", "Eyüp", 41.0500152491, 28.9340681863, listOf("TF2", "T5"), isTransferHub = true),
        Station("ST_EYUPSULTAN_DEVLET", "Eyüpsultan Devlet Hastanesi", 41.056729923, 28.9411189488, listOf("T5")),
        Station("ST_FATIH", "Gebze Teknik Üniversitesi - Fatih", 40.8075100987, 29.3638554302, listOf("B1")),
        Station("ST_FENER", "Fener", 41.0286247834, 28.9544622861, listOf("T5")),
        Station("ST_FENERYOLU", "Feneryolu", 40.978696151, 29.0490084627, listOf("B1")),
        Station("ST_FESHANE", "Feshane", 41.0455174821, 28.9379603124, listOf("T5")),
        Station("ST_FETIHKAPI", "Fetihkapı", 41.0218231939, 28.9253384078, listOf("T4")),
        Station("ST_FEVZI_CAKMAK_HASTANE", "Fevzi Çakmak - Hastane", 40.8886417085, 29.2624037531, listOf("M4")),
        Station("ST_FIKIRTEPE", "Fikirtepe", 40.993656, 29.047085, listOf("METROBUS")),
        Station("ST_FINDIKLI_MIMAR_SINAN_UNIVERSITESI", "Fındıklı - Mimar Sinan Üniversitesi", 41.0314532963, 28.9894418022, listOf("T1")),
        Station("ST_FISTIKAGACI", "Fıstıkağacı", 41.0282537069, 29.028844655, listOf("M5")),
        Station("ST_FLORYA", "Florya", 40.987586, 28.790428, listOf("METROBUS")),
        Station("ST_FLORYA_B1", "Florya", 40.9729608799, 28.7874733117, listOf("B1")),
        Station("ST_FLORYA_AKVARYUM", "Florya Akvaryum", 40.9677662609, 28.7970279467, listOf("B1")),
        Station("ST_FULYA", "Fulya", 41.0619944468, 29.0074130115, listOf("M7")),
        Station("ST_GAYRETTEPE", "Gayrettepe", 41.0666, 29.0116, listOf("M11", "M2", "METROBUS"), isTransferHub = true),
        Station("ST_GAYRETTEPE_M2", "Gayrettepe", 41.068999, 29.010924, listOf("M2", "M11", "METROBUS"), isTransferHub = true),
        Station("ST_GEBZE", "Gebze", 40.7840644551, 29.409965741, listOf("B1")),
        Station("ST_GOKTURK", "Göktürk", 41.1768, 28.8838, listOf("M11")),
        Station("ST_GOZTEPE", "Göztepe", 40.9791648388, 29.0625591735, listOf("B1")),
        Station("ST_GOZTEPE_M4", "Göztepe", 40.994046, 29.070726, listOf("M4")),
        Station("ST_GOZTEPE_MAHALLESI", "Göztepe Mahallesi", 41.0568370074, 28.848131392, listOf("M7")),
        Station("ST_GULHANE", "Gülhane", 41.0121629659, 28.9784244836, listOf("T1")),
        Station("ST_GULSUYU", "Gülsuyu", 40.9238194899, 29.1546230461, listOf("M4")),
        Station("ST_GUNGOREN", "Güngören", 41.0152086456, 28.8775129878, listOf("T1")),
        Station("ST_GUZELYALI", "Güzelyalı", 40.8568547122, 29.2834955975, listOf("B1")),
        Station("ST_GUZELYURT", "Güzelyurt", 41.006637, 28.665256, listOf("METROBUS")),
        Station("ST_HACIOSMAN", "Hacıosman", 41.139773, 29.030436, listOf("M2")),
        Station("ST_HALIC", "Haliç", 41.022434782, 28.9664222621, listOf("M2", "T5"), isTransferHub = true),
        Station("ST_HALICIOGLU", "Halıcıoğlu", 41.048658, 28.946185, listOf("METROBUS")),
        Station("ST_HALKALI", "Halkalı", 41.0178236153, 28.7663997635, listOf("B1", "M11"), isTransferHub = true),
        Station("ST_HALKALI_CADDESI", "Halkalı Caddesi", 41.0449675987, 28.80672735, listOf("M9")),
        Station("ST_HALKALI_STADI", "Halkalı Stadı", 41.04756777, 28.77385086, listOf("M11")),
        Station("ST_HALKALI_M11", "Halkalı", 41.01972, 28.76806, listOf("M11", "B1"), isTransferHub = true),
        Station("ST_HARAMIDERE", "Haramidere", 41.005981, 28.673016, listOf("METROBUS")),
        Station("ST_HARAMIDERE_SANAYI", "Haramidere Sanayi", 41.004230, 28.685371, listOf("METROBUS")),
        Station("ST_HASANPASA", "Hasanpaşa", 40.9686747563, 29.2549242235, listOf("M5")),
        Station("ST_HASDAL", "Hasdal", 41.1212093476, 28.9467502685, listOf("M11")),
        Station("ST_HASTANE_ADLIYE", "Hastane - Adliye", 40.9161698138, 29.178771727, listOf("M4")),
        Station("ST_HAZNEDAR", "Haznedar", 41.004655, 28.871719, listOf("M3")),
        Station("ST_HUZUR", "Huzur", 41.0226344203, 29.1595514004, listOf("M8")),
        Station("ST_HUZUREVI", "Huzurevi", 40.929943, 29.147008, listOf("M4")),
        Station("ST_IBB_SOSYAL_TESISLER", "Büyükşehir Belediyesi Sosyal Tesisleri", 40.978088, 28.745463, listOf("METROBUS")),
        Station("ST_ICERENKOY", "İçerenköy", 40.9789845394, 29.126424906, listOf("M8")),
        Station("ST_ICMELER", "İçmeler", 40.8456508905, 29.3000611747, listOf("B1")),
        Station("ST_IDEALTEPE", "İdealtepe", 40.9378068715, 29.114255858, listOf("B1")),
        Station("ST_IHLAMURKUYU", "Ihlamurkuyu", 41.0197169944, 29.1304702884, listOf("M5")),
        Station("ST_IHSANIYE", "İhsaniye", 41.2428745856, 28.8089031067, listOf("M11")),
        Station("ST_IKITELLI_SANAYI", "İkitelli Sanayi", 41.072432, 28.802333, listOf("M3", "M9"), isTransferHub = true),
        Station("ST_IKITELLI_SANAYI_M9", "İkitelli Sanayi", 41.0723497502, 28.802129563, listOf("M9", "M3"), isTransferHub = true),
        Station("ST_ILKYUVA", "İlkyuva", 41.011611, 28.865649, listOf("M3")),
        Station("ST_IMAM_HATIP_LISESI", "İmam Hatip Lisesi", 41.0159627424, 29.1515186058, listOf("M5")),
        Station("ST_IMES", "İMES", 41.0001481272, 29.1562117564, listOf("M8")),
        Station("ST_INCIRLI", "İncirli",40.997877, 28.872609, listOf("METROBUS", "M1A", "M3"), isTransferHub = true),
        Station("ST_INCIRLI_M3", "İncirli",40.997791003, 28.874947155, listOf("M3", "METROBUS", "M1A"), isTransferHub = true),
        Station("ST_ISKELE_CAMII", "İskele Camii", 40.9908757898, 29.0234841795, listOf("T3", "M4"), isTransferHub = true),
        Station("ST_ISTANBUL_HAVALIMANI", "İstanbul Havalimanı", 41.2561, 28.7425, listOf("M11")),
        Station("ST_ISTOC", "İSTOÇ", 41.064998, 28.825963, listOf("M3")),
        Station("ST_ITU_AYAZAGA", "İTÜ - Ayazağa", 41.108093, 29.020799, listOf("M2")),
        Station("ST_KABATAS", "Kabataş", 41.0342600076, 28.9925196278, listOf("T1", "F1"), isTransferHub = true),
        Station("ST_KABATAS_F1", "Kabataş", 41.0339800289, 28.9920304059, listOf("F1", "T1"), isTransferHub = true),
        Station("ST_KADIKOY", "Kadıköy", 40.9904063985, 29.0219549908, listOf("M4", "T3"), isTransferHub = true),
        Station("ST_KADIKOY_IDO", "Kadıköy - İDO", 40.9899103415, 29.0207706082, listOf("T3")),
        Station("ST_KAGITHANE", "Kağıthane", 41.0795639497, 28.9733006431, listOf("M7", "M11"), isTransferHub = true),
        Station("ST_KAGITHANE_M11", "Kağıthane", 41.0802, 28.9761, listOf("M11", "M7"), isTransferHub = true),
        Station("ST_KARADENIZ", "Karadeniz", 41.0752974339, 28.8822397351, listOf("T4")),
        Station("ST_KIPTAS_VENEZIA", "Kiptaş - Venezia", 41.0802277875, 28.8756232689, listOf("T4", "M7"), isTransferHub = true),
        Station("ST_KARADENIZ_MAHALLESI", "Karadeniz Mahallesi", 41.0811903035, 28.8750662124, listOf("M7", "T4"), isTransferHub = true),
        Station("ST_KARAKOY", "Karaköy", 41.0221147392, 28.9746879491, listOf("T1", "F2"), isTransferHub = true),
        Station("ST_KARAKOY_F2", "Karaköy", 41.0227730939, 28.9740377459, listOf("F2", "T1"), isTransferHub = true),
        Station("ST_KARGO_TERMINALI", "Kargo Terminali", 41.2555264947, 28.7126971343, listOf("M11")),
        Station("ST_OLIMPIYATKOY", "Olimpiyatköy", 41.07801, 28.76974, listOf("M11", "M9"), isTransferHub = true),
        Station("ST_KARTAL", "Kartal", 40.8886128832, 29.191190141, listOf("B1")),
        Station("ST_KARTAL_M4", "Kartal", 40.9066447114, 29.2113837621, listOf("M4")),
        Station("ST_KAYASEHIR_MERKEZ", "Kayaşehir Merkez", 41.1195507427, 28.7665088663, listOf("M3", "M11"), isTransferHub = true),
        Station("ST_KAYASEHIR_MERKEZ_M11", "Kayaşehir Merkez", 41.1183, 28.7663, listOf("M11", "M3"), isTransferHub = true),
        Station("ST_KAYISDAGI", "Kayışdağı", 40.9846900159, 29.1377306108, listOf("M8")),
        Station("ST_KAYNARCA", "Kaynarca", 40.8713029434, 29.2560336339, listOf("B1")),
        Station("ST_KAZIM_KARABEKIR", "Kazım Karabekir", 41.0853738983, 28.9083979482, listOf("M7")),
        Station("ST_KAZLICESME", "Kazlıçeşme", 40.9926862409, 28.9168778133, listOf("B1", "T6"), isTransferHub = true),
        Station("ST_KAZLICESME_T6", "Kazlıçeşme", 40.992778, 28.916944, listOf("T6", "B1"), isTransferHub = true),
        Station("ST_KEMERBURGAZ", "Kemerburgaz", 41.1591905822, 28.9103083271, listOf("M11")),
        Station("ST_KILISE", "Kilise", 40.9848860823, 29.0275960507, listOf("T3")),
        Station("ST_KIRAZLI", "Kirazlı - Bağcılar", 41.0331712495, 28.8427537611, listOf("M1B", "M3"), isTransferHub = true),
        Station("ST_KIRAZLI_M3", "Kirazlı - Bağcılar", 41.0327712121, 28.8424316868, listOf("M3", "M1B"), isTransferHub = true),
        Station("ST_KISIKLI", "Kısıklı", 41.0221826659, 29.0620828309, listOf("M5")),
        Station("ST_KOCAMUSTAFAPASA", "Kocamustafapaşa", 41.0000, 28.9331, listOf("T6")),
        Station("ST_CERRAHPASA", "Cerrahpaşa", 41.002778, 28.940000, listOf("T6")),
        Station("ST_KOCATEPE", "Kocatepe", 41.0484570927, 28.8955204746, listOf("M1A", "M1B"), isTransferHub = true),
        Station("ST_KOZYATAGI", "Kozyatağı", 40.9752225, 29.0996930943, listOf("M4", "M8"), isTransferHub = true),
        Station("ST_KOZYATAGI_M8", "Kozyatağı", 40.9775015583, 29.0999002371, listOf("M8", "M4"), isTransferHub = true),
        Station("ST_KUCUKBAKKALKOY", "Küçükbakkalköy", 40.9789184865, 29.1117414468, listOf("M8")),
        Station("ST_KUCUKCEKMECE", "Küçükçekmece", 40.986372, 28.769420, listOf("METROBUS", "B1"), isTransferHub = true),
        Station("ST_KUCUKCEKMECE_B1", "Küçükçekmece", 40.9885240376, 28.7729423261, listOf("B1", "METROBUS"), isTransferHub = true),
        Station("ST_KUCUKPAZAR", "Küçükpazar", 41.0209082584, 28.9633072364, listOf("T5", "M2"), isTransferHub = true),
        Station("ST_KUCUKYALI", "Küçükyalı", 40.9462573976, 29.1068216034, listOf("B1")),
        Station("ST_KUCUKYALI_M4", "Küçükyalı", 40.9490497377, 29.121853858, listOf("M4")),
        Station("ST_KUMKAPI", "Kumkapı", 41.003333, 28.963056, listOf("T6")),
        Station("ST_KURTKOY", "Kurtköy", 40.9101335948, 29.2962830984, listOf("M4")),
        Station("ST_LALELI_ISTANBUL_UNIVERSITESI", "Laleli - İstanbul Üniversitesi", 41.0095852413, 28.9597904528, listOf("T1", "M2"), isTransferHub = true),
        Station("ST_LEVENT", "Levent", 41.076772, 29.013692, listOf("M2", "M6"), isTransferHub = true),
        Station("ST_LEVENT_M6", "Levent", 41.0755084748, 29.0145271463, listOf("M6","M2"), isTransferHub = true),
        Station("ST_MACKA", "Maçka", 41.044737154, 28.9939499162, listOf("TF1")),
        Station("ST_MAHMUTBEY", "Mahmutbey", 41.0548941972, 28.8305389157, listOf("M3", "M7"), isTransferHub = true),
        Station("ST_MAHMUTBEY_M7", "Mahmutbey", 41.0549034307, 28.8315007416, listOf("M7", "M3"), isTransferHub = true),
        Station("ST_MALTEPE", "Maltepe", 40.9206463836, 29.1335259971, listOf("B1")),
        Station("ST_MALTEPE_M4", "Maltepe", 40.935819, 29.139560, listOf("M4")),
        Station("ST_MASKO", "MASKO", 41.0640636378, 28.8039976708, listOf("M9")),
        Station("ST_MECIDIYEKOY", "Mecidiyeköy", 41.066822, 28.992503, listOf("METROBUS", "M2", "M7"), isTransferHub = true),
        Station("ST_MECLIS", "Meclis", 41.0096652612, 29.1988611401, listOf("M5")),
        Station("ST_MEHMET_AKIF", "Mehmet Akif", 41.0058001386, 28.881680707, listOf("T1")),
        Station("ST_MENDERES", "Menderes", 41.0427573125, 28.8784918018, listOf("M1B")),
        Station("ST_MERKEZEFENDI", "Merkezefendi", 41.0103904554, 28.9095053582, listOf("T1")),
        Station("ST_MERTER", "Merter", 41.007522, 28.897266, listOf("METROBUS", "M1A"), isTransferHub = true),
        Station("ST_MERTER_M1", "Merter", 41.00750, 28.89611, listOf("M1A", "METROBUS"), isTransferHub = true),
        Station("ST_MERTER_TEKSTIL_MERKEZI", "Merter Tekstil Merkezi", 41.0115575409, 28.8807589097, listOf("T1")),
        Station("ST_MESCID_I_SELAM", "Mescid-i Selam", 41.11621368, 28.8512631642, listOf("T4")),
        Station("ST_MEVLANA", "Mevlana", 40.992156465, 29.1533571204, listOf("M8")),
        Station("ST_MIMAR_SINAN", "Mimar Sinan", 41.0251024172, 28.8165137276, listOf("M9")),
        Station("ST_MITHATPASA", "Mithatpaşa", 41.003333, 28.901111, listOf("T1")),
        Station("ST_MODA_CADDESI", "Moda", 40.984062436, 29.0244084241, listOf("T3")),
        Station("ST_MODA_ILKOKULU", "Moda İlkokulu", 40.9840909558, 29.0267349436, listOf("T3")),
        Station("ST_MODOKO_KEYAP", "MODOKO - KEYAP", 41.0071876376, 29.161855314, listOf("M8")),
        Station("ST_MOLLA_GURANI", "Molla Gürani", 41.026045, 28.847888, listOf("M3")),
        Station("ST_MUHURDAR", "Mühürdar", 40.985181343, 29.0213268333, listOf("T3")),
        Station("ST_MUSTAFA_KEMAL", "Mustafa Kemal", 41.0062619961, 28.7739273174, listOf("B1")),
        Station("ST_MUSTAFA_KEMALPASA", "Mustafa Kemal Paşa", 40.994998, 28.706146, listOf("METROBUS")),
        Station("ST_NECIP_FAZIL", "Necip Fazıl", 41.0160785116, 29.1792056992, listOf("M5")),
        Station("ST_NISPETIYE", "Nispetiye", 41.0773106797, 29.0242490175, listOf("M6")),
        Station("ST_NURTEPE", "Nurtepe", 41.0797649097, 28.9635421453, listOf("M7")),
        Station("ST_OKMEYDANI", "Okmeydanı", 41.056704, 28.961473, listOf("METROBUS")),
        Station("ST_OKMEYDANI_HASTANE", "Okmeydanı Hastane", 41.067358, 28.975802, listOf("METROBUS")),
        Station("ST_OLIMPIYAT", "Olimpiyat", 41.0794660403, 28.7672340276, listOf("M9", "M11"), isTransferHub = true),
        Station("ST_ONURKENT", "Onurkent", 41.113356, 28.790453, listOf("M3")),
        Station("ST_ORUC_REIS", "Oruç Reis", 41.0628471179, 28.8553800128, listOf("M7")),
        Station("ST_OSMANBEY", "Osmanbey", 41.052493, 28.987415, listOf("M2")),
        Station("ST_OSMANGAZI", "Osmangazi", 40.799227689, 29.3800379757, listOf("B1")),
        Station("ST_OTOGAR", "Otogar", 41.0401423681, 28.8945640632, listOf("M1A", "M1B"), isTransferHub = true),
        Station("ST_OZGURLUK_MEYDANI", "Özgürlük Meydanı", 40.981735, 28.874063, listOf("M3", "B1"), isTransferHub = true),
        Station("ST_PARSELLER", "Parseller", 41.0312433529, 29.1526674022, listOf("M8")),
        Station("ST_PAZARTEKKE", "Pazartekke", 41.0182643876, 28.9271565618, listOf("T1")),
        Station("ST_GUNESTEPE", "Güneştepe", 41.0289932752, 28.8609536978, listOf("T1")),
        Station("ST_PENDIK", "Pendik", 40.8802067715, 29.2316720558, listOf("B1")),
        Station("ST_PENDIK_M4", "Pendik", 40.8887242519, 29.2385281454, listOf("M4")),
        Station("ST_PIERRE_LOTI", "Piyer Loti", 41.0540348217, 28.932979553, listOf("TF2")),
        Station("ST_RAMI", "Rami", 41.0466419975, 28.915524597, listOf("T4")),
        Station("ST_SAADETDERE_MAHALLESI", "Saadetdere Mahallesi", 40.999715, 28.693001, listOf("METROBUS")),
        Station("ST_SABIHA_GOKCEN_HAVALIMANI", "Sabiha Gökçen Havalimanı", 40.9065447646, 29.3114239088, listOf("M4")),
        Station("ST_SAGMALCILAR", "Sağmalcılar", 41.040852645, 28.9072392503, listOf("M1A", "M1B"), isTransferHub = true),
        Station("ST_SAGMALCILAR_T4", "Sağmalcılar", 41.0572800041, 28.906939745, listOf("T4")),
        Station("ST_SAMANDIRA_MERKEZ", "Samandıra Merkez", 40.983759202, 29.2314617555, listOf("M5")),
        Station("ST_SANAYI_MAHALLESI", "Sanayi Mahallesi", 41.094342, 29.005166, listOf("M2", "SEYRANTEPE_SHUTTLE_EXTENSION"), isTransferHub = true),
        Station("ST_SANCAKTEPE", "Sancaktepe", 40.9914198992, 29.2292423995, listOf("M5")),
        Station("ST_SANCAKTEPE_SEHIR_HASTANESI", "Sancaktepe Şehir Hastanesi", 41.0009067942, 29.2175514237, listOf("M5")),
        Station("ST_SARIGAZI", "Sarıgazi", 41.010138601, 29.2120882819, listOf("M5")),
        Station("ST_SEFAKOY", "Sefaköy", 40.998818, 28.798906, listOf("METROBUS")),
        Station("ST_SEHIR_HASTANESI", "Şehir Hastanesi", 41.103310, 28.777879, listOf("M3")),
        Station("ST_SEHITLIK", "Şehitlik", 41.0341805312, 28.9282569721, listOf("T4", "METROBUS"), isTransferHub = true),
        Station("ST_SEYITNIZAM_AKSEMSETTIN", "Seyitnizam - Akşemsettin", 41.0078444838, 28.9093460025, listOf("T1")),
        Station("ST_SEYRANTEPE", "Seyrantepe", 41.101113, 28.996097, listOf("SEYRANTEPE_SHUTTLE_EXTENSION", "F3"), isTransferHub = true),
        Station("ST_SILAHTARAGA_MAHALLESI", "Silahtarağa Mahallesi", 41.0647767596, 28.9428944835, listOf("T5")),
        Station("ST_SIRINEVLER", "Şirinevler", 40.991741, 28.845778, listOf("METROBUS", "M1A"), isTransferHub = true),
        Station("ST_SIRKECI", "Sirkeci", 41.01366558, 28.97624375, listOf("B1", "T1", "T6"), isTransferHub = true),
        Station("ST_SIRKECI_T6", "Sirkeci", 41.01503122, 28.97712988, listOf("T6", "T1", "B1"), isTransferHub = true),
        Station("ST_SIRKECI_T1", "Sirkeci", 41.0151787938, 28.9758940742, listOf("T1", "B1", "T6"), isTransferHub = true),
        Station("ST_SISHANE", "Şişhane - Zemin İstanbul", 41.0282905337, 28.9728491187, listOf("M2", "T2", "F2"), isTransferHub = true),
        Station("ST_SISLI_MECIDIYEKOY", "Şişli - Mecidiyeköy", 41.064505, 28.992674, listOf("M2", "M7", "METROBUS"), isTransferHub = true),
        Station("ST_MECIDIYEKOY_M7", "Mecidiyeköy", 41.065230, 28.995391, listOf("M7", "M2", "METROBUS"), isTransferHub = true, isUnderMaintenance = true),
        Station("ST_SITELER", "Siteler", 41.088201, 28.796514, listOf("M3")),
        Station("ST_SOGANLI", "Soğanlı", 41.0209671886, 28.8670836783, listOf("T1")),
        Station("ST_SOGANLIK", "Soğanlık", 40.9132883838, 29.1923983239, listOf("M4")),
        Station("ST_SOGUTLUCESME", "Söğütlüçeşme", 40.991442, 29.037863, listOf("METROBUS", "B1"), isTransferHub = true),
        Station("ST_SOGUTLUCESME_B1", "Söğütlüçeşme", 40.9909023378, 29.0376279459, listOf("B1", "METROBUS"), isTransferHub = true),
        Station("ST_SUADIYE", "Suadiye", 40.9604752408, 29.0844186912, listOf("B1")),
        Station("ST_SUKRUBEY", "Şükrübey", 40.980358, 28.731326, listOf("METROBUS")),
        Station("ST_SULTANAHMET", "Sultanahmet", 41.008087187, 28.975587398, listOf("T1")),
        Station("ST_SULTANBEYLI", "Sultanbeyli", 40.9660720865, 29.2724939011, listOf("M5")),
        Station("ST_SULTANCIFTLIGI", "Sultançiftliği", 41.1061810067, 28.8606058814, listOf("T4")),
        Station("ST_SUREYYAPASA", "Süreyya Plajı", 40.9268299859, 29.1242047148, listOf("B1")),
        Station("ST_TAKSIM", "Taksim", 41.0381565458, 28.9856591013, listOf("M2", "T2", "F1"), isTransferHub = true),
        Station("ST_TAKSIM_T2", "Taksim", 41.0364439551, 28.9848224845, listOf("T2", "M2", "F1"), isTransferHub = true),
        Station("ST_TAKSIM_F1", "Taksim", 41.0366106262, 28.986995331, listOf("F1", "M2", "T2"), isTransferHub = true),
        Station("ST_HUSEYIN_AGA_CAMII", "Hüseyin Ağa Camii", 41.0349043369, 28.9806297370, listOf("T2")),
        Station("ST_GALATASARAY_LISESI", "Galatasaray Lisesi", 41.0335986746, 28.9775076751, listOf("T2")),
        Station("ST_ODAKULE", "Odakule", 41.0316575970, 28.9761570871, listOf("T2")),
        Station("ST_TUNEL", "Tünel", 41.0288334056, 28.9748494844, listOf("T2", "M2", "F2"), isTransferHub = true),
        Station("ST_TASKISLA", "Taşkışla", 41.0436318448, 28.9905733691, listOf("TF1")),
        Station("ST_TASKOPRU", "Taşköprü", 41.0726561721, 28.8876515183, listOf("T4")),
        Station("ST_TASOLUK", "Taşoluk", 41.2070547376, 28.7157635503, listOf("M11")),
        Station("ST_TAVSANTEPE", "Tavşantepe", 40.882088389, 29.2488374197, listOf("M4")),
        Station("ST_TEKSTILKENT_GIYIMKENT", "Tekstilkent - Giyimkent", 41.0714904542, 28.8669783971, listOf("M7")),
        Station("ST_TERAZIDERE", "Terazidere", 41.0303299066, 28.8979561956, listOf("M1A")),
        Station("ST_TERSANE", "Tersane", 40.8609774864, 29.2733636214, listOf("B1")),
        Station("ST_TOPCULAR", "Topçular", 41.0416185494, 28.9195379435, listOf("T4")),
        Station("ST_TOPHANE", "Tophane", 41.0269906403, 28.9808666, listOf("T1")),
        Station("ST_TOPKAPI", "Topkapı - Şehit Mustafa Cambaz", 41.020432, 28.917463, listOf("METROBUS", "T1", "T4"), isTransferHub = true),
        Station("ST_TOPKAPI_T1", "Topkapı", 41.0192277354, 28.9194509655, listOf("T1", "METROBUS", "T4"), isTransferHub = true),
        Station("ST_TOPKAPI_ULUBATLI", "Topkapı - Ulubatlı", 41.0240232433, 28.9305073648, listOf("M1A", "M1B", "T4"), isTransferHub = true),
        Station("ST_TOPKAPI_T4", "Topkapı", 41.019722, 28.920556, listOf("T4", "T1", "METROBUS"), isTransferHub = true),
        Station("ST_TOPLU_KONUTLAR", "Toplu Konutlar", 41.107395, 28.767871, listOf("M3")),
        Station("ST_TURGUT_OZAL", "Turgut Özal", 41.081184, 28.797409, listOf("M3")),
        Station("ST_TUZLA", "Tuzla", 40.829952436, 29.3223601331, listOf("B1")),
        Station("ST_UCYUZLU", "Üçyüzlü", 41.0367198157, 28.8706380252, listOf("M1B")),
        Station("ST_ULUYOL_BEREC", "Uluyol - Bereç", 41.0541363716, 28.9102501142, listOf("T4")),
        Station("ST_UMRANIYE", "Ümraniye", 41.0246243207, 29.0847807184, listOf("M5")),
        Station("ST_UNALAN", "Ünalan", 40.998174, 29.059885, listOf("M4", "METROBUS"), isTransferHub = true),
        Station("ST_UNIVERSITE", "Üniversite", 41.0698014663, 28.9428477215, listOf("T5")),
        Station("ST_USKUDAR", "Üsküdar", 41.0256996122, 29.0135223765, listOf("B1", "M5"), isTransferHub = true),
        Station("ST_USKUDAR_M5", "Üsküdar", 41.0252969925, 29.0128155731, listOf("M5", "B1"), isTransferHub = true),
        Station("ST_UZUNCAYIR", "Uzunçayır", 40.998883, 29.056412, listOf("METROBUS", "M4"), isTransferHub = true),
        Station("ST_VATAN", "Vatan", 41.0256928527, 28.9293599063, listOf("T4", "M1A", "M1B"), isTransferHub = true),
        Station("ST_VEYSEL_KARANI", "Veysel Karani", 40.9689823866, 29.2399332527, listOf("M5")),
        Station("ST_VEYSEL_KARANI_AKSEMSETTIN", "Veysel Karani - Akşemsettin", 41.0796856699, 28.9281017456, listOf("M7")),
        Station("ST_VEZNECILER_ISTANBUL_UNIVERSITESI", "Vezneciler - İstanbul Üniversitesi", 41.0122648278, 28.9598347809, listOf("M2", "T1"), isTransferHub = true),
        Station("ST_YAKACIK_ADNAN_KAHVECI", "Yakacık - Adnan Kahveci", 40.8967288368, 29.2271981056, listOf("M4")),
        Station("ST_YAMANEVLER", "Yamanevler", 41.0241552372, 29.108777832, listOf("M5")),
        Station("ST_YAVUZ_SELIM", "Yavuz Selim", 41.0238202101, 28.8636557132, listOf("T1")),
        Station("ST_YAYALAR_SEYHLI", "Yayalar - Şeyhli", 40.9037407838, 29.2751192864, listOf("M4")),
        Station("ST_YEDIKULE", "Yedikule", 40.993333, 28.926667, listOf("T6")),
        Station("ST_YENIBOSNA", "Yenibosna", 40.992316, 28.834746, listOf("METROBUS", "M1A", "M9"), isTransferHub = true),
        Station("ST_YENIBOSNA_M9", "Yenibosna", 40.9892636065, 28.8380437874, listOf("M9", "M1A", "METROBUS"), isTransferHub = true),
        Station("ST_YENIBOSNA_M1", "Yenibosna", 40.9893132336, 28.8367082249, listOf("M1A", "M9", "METROBUS"), isTransferHub = true),
        Station("ST_YENIKAPI", "Yenikapı", 41.005588975, 28.9504763048, listOf("M1A", "M1B", "M2", "B1", "T6"), isTransferHub = true),
        Station("ST_YENIKAPI_T6", "Yenikapı", 41.00475239, 28.95161069, listOf("T6", "M1A", "M1B", "M2", "B1"), isTransferHub = true),
        Station("ST_YENIKAPI_M2", "Yenikapı", 41.0055856644, 28.9514201471, listOf("M2", "M1A", "M1B", "B1", "T6"), isTransferHub = true),
        Station("ST_YENIKAPI_B1", "Yenikapı", 41.0050201028, 28.950826891, listOf("B1", "M1A", "M1B", "M2", "T6"), isTransferHub = true),
        Station("ST_YENIMAHALLE", "Yenimahalle", 40.9817327416, 28.8810549364, listOf("B1")),
        Station("ST_YENIMAHALLE_T4", "Yenimahalle", 41.0998271111, 28.86297747, listOf("T4")),
        Station("ST_YENIMAHALLE_M3", "Yenimahalle", 41.040355, 28.835942, listOf("M3")),
        Station("ST_YENIMAHALLE_M7", "Yenimahalle", 41.0838545405, 28.8926872572, listOf("M7")),
        Station("ST_YENISAHRA", "Yenisahra", 40.9847287608, 29.0903877924, listOf("M4")),
        Station("ST_YESILKOY", "Yeşilköy", 40.962652581, 28.8248930566, listOf("B1")),
        Station("ST_YESILPINAR", "Yeşilpınar", 41.0823042034, 28.9183127582, listOf("M7")),
        Station("ST_YESILYURT", "Yeşilyurt", 40.9654691979, 28.8372751097, listOf("B1")),
        Station("ST_YILDIZ", "Yıldız", 41.054110438, 29.0096778157, listOf("M7")),
        Station("ST_YILDIZTEPE", "Yıldıztepe", 41.019391, 28.857845, listOf("M3")),
        Station("ST_YUNUS", "Yunus", 40.8845046267, 29.2105353314, listOf("B1")),
        Station("ST_YUSUFPASA", "Yusufpaşa", 41.0099969873, 28.94712091, listOf("T1", "M1A", "M1B"), isTransferHub = true),
        Station("ST_HASEKI", "Haseki", 41.0107080395, 28.9442967061, listOf("T1")),
        Station("ST_FINDIKZADE", "Fındıkzade", 41.0123552716, 28.9391494468, listOf("T1")),
        Station("ST_CAPA_SEHREMINI", "Çapa - Şehremini", 41.0158815142, 28.9320311155, listOf("T1")),
        Station("ST_ZEYTINBURNU", "Zeytinburnu", 41.003521, 28.891227, listOf("METROBUS", "M1A", "T1"), isTransferHub = true),
        Station("ST_ZEYTINBURNU_M1", "Zeytinburnu", 41.0016990483, 28.8896559931, listOf("M1A", "T1", "METROBUS"), isTransferHub = true),
        Station("ST_ZEYTINBURNU_T1", "Zeytinburnu", 41.00148356, 28.8902959262, listOf("T1", "M1A", "METROBUS"), isTransferHub = true),
        Station("ST_ZEYTINBURNU_B1", "Zeytinburnu", 40.985877775, 28.9054442225, listOf("B1")),
        Station("ST_ZINCIRLIKUYU", "Zincirlikuyu", 41.06665045, 29.01411533, listOf("METROBUS", "M2", "M11"), isTransferHub = true),
        Station("ST_ZIYA_GOKALP_MAHALLESI", "Ziya Gökalp Mahallesi", 41.0744821902, 28.7865302451, listOf("M9")),
        Station("ST_BEYOGLU_TUNEL", "Beyoğlu", 41.0284213663, 28.9740491197, listOf("F2", "M2", "T2"), isTransferHub = true),
        Station("ST_SEYRANTEPE_F3", "Seyrantepe", 41.103072, 28.994672, listOf("F3", "SEYRANTEPE_SHUTTLE_EXTENSION"), isTransferHub = true),
        Station("ST_VADISTANBUL", "Vadistanbul", 41.10756, 28.98843, listOf("F3")),
    ).associateBy { it.id }

    private fun station(id: String): Station = stationById.getValue(id)

    private val S_15_TEMMUZ = station("ST_15_TEMMUZ")
    private val S_15_TEMMUZ_SEHITLER_KOPRUSU = station("ST_15_TEMMUZ_SEHITLER_KOPRUSU")
    private val S_29_EKIM_CUMHURIYET = station("ST_29_EKIM_CUMHURIYET")
    private val S_4_LEVENT = station("ST_4_LEVENT")
    private val ACIBADEM = station("ST_ACIBADEM")
    private val ACIBADEM_M4 = station("ST_ACIBADEM_M4")
    private val AKINCILAR = station("ST_AKINCILAR")
    private val AKSARAY = station("ST_AKSARAY")
    private val AKSARAY_T1 = station("ST_AKSARAY_T1")
    private val ALIBEYKOY = station("ST_ALIBEYKOY")
    private val ALIBEYKOY_CEP_OTOGARI = station("ST_ALIBEYKOY_CEP_OTOGARI")
    private val ALIBEYKOY_MERKEZ = station("ST_ALIBEYKOY_MERKEZ")
    private val ALIBEYKOY_METRO = station("ST_ALIBEYKOY_METRO")
    private val ALI_FUAT_BASGIL = station("ST_ALI_FUAT_BASGIL")
    private val ALTINSEHIR = station("ST_ALTINSEHIR")
    private val ALTIYOL = station("ST_ALTIYOL")
    private val ALTUNIZADE = station("ST_ALTUNIZADE")
    private val ALTUNIZADE_M5 = station("ST_ALTUNIZADE_M5")
    private val ARNAVUTKOY_HASTANE = station("ST_ARNAVUTKOY_HASTANE")
    private val IBN_HALDUN_UNI = station("ST_IBN_HALDUN_UNI")
    private val ASIYAN = station("ST_ASIYAN")
    private val ATAKOY = station("ST_ATAKOY")
    private val ATAKOY_M9 = station("ST_ATAKOY_M9")
    private val ATAKOY_SIRINEVLER = station("ST_ATAKOY_SIRINEVLER")
    private val ATALAR = station("ST_ATALAR")
    private val ATATURK_HAVALIMANI = station("ST_ATATURK_HAVALIMANI")
    private val ATATURK_MAHALLESI = station("ST_ATATURK_MAHALLESI")
    private val ATATURK_OTO_SANAYI = station("ST_ATATURK_OTO_SANAYI")
    private val AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU = station("ST_AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU")
    private val AYDINTEPE = station("ST_AYDINTEPE")
    private val AYRILIK_CESMESI = station("ST_AYRILIK_CESMESI")
    private val AYRILIK_CESMESI_M4 = station("ST_AYRILIK_CESMESI_M4")
    private val AYSEKADIN = station("ST_AYSEKADIN")
    private val AYVANSARAY = station("ST_AYVANSARAY")
    private val AYVANSARAY_EYUPSULTAN = station("ST_AYVANSARAY_EYUPSULTAN")
    private val BAGCILAR_MEYDAN = station("ST_BAGCILAR_MEYDAN")
    private val BAGCILAR = station("ST_BAGCILAR")
    private val BAGLARBASI = station("ST_BAGLARBASI")
    private val BAHARIYE = station("ST_BAHARIYE")
    private val BAHARIYE_T3 = station("ST_BAHARIYE_T3")
    private val BAHCELIEVLER = station("ST_BAHCELIEVLER")
    private val BAHCELIEVLER_M1 = station("ST_BAHCELIEVLER_M1")
    private val BAKIRKOY = station("ST_BAKIRKOY")
    private val BAKIRKOY_INCIRLI = station("ST_BAKIRKOY_INCIRLI")
    private val BAKIRKOY_SAHIL = station("ST_BAKIRKOY_SAHIL")
    private val BALAT = station("ST_BALAT")
    private val BASAK = station("ST_BASAK")
    private val BASAKSEHIR_METROKENT = station("ST_BASAKSEHIR_METROKENT")
    private val BASAK_KONUTLARI = station("ST_BASAK_KONUTLARI")
    private val BAYRAMPASA_MALTEPE = station("ST_BAYRAMPASA_MALTEPE")
    private val BAYRAMPASA_MALTEPE_M1 = station("ST_BAYRAMPASA_MALTEPE_M1")
    private val BESYOL = station("ST_BESYOL")
    private val BEYAZIT_KAPALICARSI = station("ST_BEYAZIT_KAPALICARSI")
    private val BEYKENT = station("ST_BEYKENT")
    private val BEYLIKDUZU = station("ST_BEYLIKDUZU")
    private val BEYLIKDUZU_BELEDIYESI = station("ST_BEYLIKDUZU_BELEDIYESI")
    private val BEYLIKDUZU_SON_DURAK = station("ST_BEYLIKDUZU_SON_DURAK")
    private val BOGAZICI_UNIVERSITESI_HISARUSTU = station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU")
    private val BOGAZICI_UNIVERSITESI_HISARUSTU_M6 = station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU_M6")
    private val BOSNA_CUKURCESME = station("ST_BOSNA_CUKURCESME")
    private val BOSTANCI = station("ST_BOSTANCI")
    private val BOSTANCI_M4 = station("ST_BOSTANCI_M4")
    private val BOSTANCI_M8 = station("ST_BOSTANCI_M8")
    private val BULGURLU = station("ST_BULGURLU")
    private val BURHANIYE = station("ST_BURHANIYE")
    private val CAGLAYAN = station("ST_CAGLAYAN")
    private val CAGLAYAN_M7 = station("ST_CAGLAYAN_M7")
    private val CAKMAK = station("ST_CAKMAK")
    private val CANKURTARAN = station("ST_CANKURTARAN")
    private val CARSI = station("ST_CARSI")
    private val CARSI_T3 = station("ST_CARSI_T3")
    private val CAYIROVA = station("ST_CAYIROVA")
    private val CEBECI = station("ST_CEBECI")
    private val CEKMEKOY = station("ST_CEKMEKOY")
    private val CEMBERLITAS = station("ST_CEMBERLITAS")
    private val CENNET_MAHALLESI = station("ST_CENNET_MAHALLESI")
    private val CEVIZLI = station("ST_CEVIZLI")
    private val CEVIZLIBAG = station("ST_CEVIZLIBAG")
    private val CEVIZLIBAG_AOY = station("ST_CEVIZLIBAG_AOY")
    private val CIBALI = station("ST_CIBALI")
    private val CIHANGIR_UNIVERSITE_MAHALLESI = station("ST_CIHANGIR_UNIVERSITE_MAHALLESI")
    private val CIRCIR_MAHALLESI = station("ST_CIRCIR_MAHALLESI")
    private val COBANCESME = station("ST_COBANCESME")
    private val CUMHURIYET_MAHALLESI = station("ST_CUMHURIYET_MAHALLESI")
    private val CUMHURIYET_MAHALLESI_T4 = station("ST_CUMHURIYET_MAHALLESI_T4")
    private val BASTABYA= station("ST_BASTABYA")
    private val HACI_SUKRU= station("ST_HACI_SUKRU")
    private val DAMGA_SOKAK = station("ST_DAMGA_SOKAK")
    private val DARICA = station("ST_DARICA")
    private val DARULACEZE_PERPA = station("ST_DARULACEZE_PERPA")
    private val DARUSSAFAKA = station("ST_DARUSSAFAKA")
    private val DAVUTPASA_YTU = station("ST_DAVUTPASA_YTU")
    private val DEMIRKAPI = station("ST_DEMIRKAPI")
    private val DOGU_SANAYI = station("ST_DOGU_SANAYI")
    private val DTM_ISTANBUL_FUAR_MERKEZI = station("ST_DTM_ISTANBUL_FUAR_MERKEZI")
    private val DUDULLU = station("ST_DUDULLU")
    private val DUDULLU_M8 = station("ST_DUDULLU_M8")
    private val EDIRNEKAPI = station("ST_EDIRNEKAPI")
    private val EDIRNEKAPI_T4 = station("ST_EDIRNEKAPI_T4")
    private val EMINONU = station("ST_EMINONU")
    private val EMINONU_T5 = station("ST_EMINONU_T5")
    private val EMIN_ALI_PASA = station("ST_EMIN_ALI_PASA")
    private val EMNIYET_FATIH = station("ST_EMNIYET_FATIH")
    private val ERENKOY = station("ST_ERENKOY")
    private val ESENKENT = station("ST_ESENKENT")
    private val ESENLER = station("ST_ESENLER")
    private val ETILER = station("ST_ETILER")
    private val EYUPSULTAN_TELEFERIK = station("ST_EYUPSULTAN_TELEFERIK")
    private val EYUP = station("ST_EYUP")
    private val EYUPSULTAN_DEVLET = station("ST_EYUPSULTAN_DEVLET")
    private val FATIH = station("ST_FATIH")
    private val FENER = station("ST_FENER")
    private val FENERYOLU = station("ST_FENERYOLU")
    private val FESHANE = station("ST_FESHANE")
    private val FETIHKAPI = station("ST_FETIHKAPI")
    private val FEVZI_CAKMAK_HASTANE = station("ST_FEVZI_CAKMAK_HASTANE")
    private val FIKIRTEPE = station("ST_FIKIRTEPE")
    private val FINDIKLI_MIMAR_SINAN_UNIVERSITESI = station("ST_FINDIKLI_MIMAR_SINAN_UNIVERSITESI")
    private val FISTIKAGACI = station("ST_FISTIKAGACI")
    private val FLORYA = station("ST_FLORYA")
    private val FLORYA_B1 = station("ST_FLORYA_B1")
    private val FLORYA_AKVARYUM = station("ST_FLORYA_AKVARYUM")
    private val FULYA = station("ST_FULYA")
    private val GAYRETTEPE = station("ST_GAYRETTEPE")
    private val GAYRETTEPE_M2 = station("ST_GAYRETTEPE_M2")
    private val GEBZE = station("ST_GEBZE")
    private val GOKTURK = station("ST_GOKTURK")
    private val GOZTEPE = station("ST_GOZTEPE")
    private val GOZTEPE_M4 = station("ST_GOZTEPE_M4")
    private val GOZTEPE_MAHALLESI = station("ST_GOZTEPE_MAHALLESI")
    private val GULHANE = station("ST_GULHANE")
    private val GULSUYU = station("ST_GULSUYU")
    private val GUNGOREN = station("ST_GUNGOREN")
    private val GUZELYALI = station("ST_GUZELYALI")
    private val GUZELYURT = station("ST_GUZELYURT")
    private val HACIOSMAN = station("ST_HACIOSMAN")
    private val HALIC = station("ST_HALIC")
    private val HALICIOGLU = station("ST_HALICIOGLU")
    private val HALKALI = station("ST_HALKALI")
    private val HALKALI_CADDESI = station("ST_HALKALI_CADDESI")
    private val HALKALI_STADI = station("ST_HALKALI_STADI")
    private val HALKALI_M11 = station("ST_HALKALI_M11")
    private val HARAMIDERE = station("ST_HARAMIDERE")
    private val HARAMIDERE_SANAYI = station("ST_HARAMIDERE_SANAYI")
    private val HASANPASA = station("ST_HASANPASA")
    private val HASDAL = station("ST_HASDAL")
    private val HASTANE_ADLIYE = station("ST_HASTANE_ADLIYE")
    private val HAZNEDAR = station("ST_HAZNEDAR")
    private val HUZUR = station("ST_HUZUR")
    private val HUZUREVI = station("ST_HUZUREVI")
    private val IBB_SOSYAL_TESISLER = station("ST_IBB_SOSYAL_TESISLER")
    private val ICERENKOY = station("ST_ICERENKOY")
    private val ICMELER = station("ST_ICMELER")
    private val IDEALTEPE = station("ST_IDEALTEPE")
    private val IHLAMURKUYU = station("ST_IHLAMURKUYU")
    private val IHSANIYE = station("ST_IHSANIYE")
    private val IKITELLI_SANAYI = station("ST_IKITELLI_SANAYI")
    private val IKITELLI_SANAYI_M9 = station("ST_IKITELLI_SANAYI_M9")
    private val ILKYUVA = station("ST_ILKYUVA")
    private val IMAM_HATIP_LISESI = station("ST_IMAM_HATIP_LISESI")
    private val IMES = station("ST_IMES")
    private val INCIRLI = station("ST_INCIRLI")
    private val INCIRLI_M3 = station("ST_INCIRLI_M3")
    private val ISKELE_CAMII = station("ST_ISKELE_CAMII")
    private val ISTANBUL_HAVALIMANI = station("ST_ISTANBUL_HAVALIMANI")
    private val ISTOC = station("ST_ISTOC")
    private val ITU_AYAZAGA = station("ST_ITU_AYAZAGA")
    private val KABATAS = station("ST_KABATAS")
    private val KABATAS_F1 = station("ST_KABATAS_F1")
    private val KADIKOY = station("ST_KADIKOY")
    private val KADIKOY_IDO = station("ST_KADIKOY_IDO")
    private val KAGITHANE = station("ST_KAGITHANE")
    private val KAGITHANE_M11 = station("ST_KAGITHANE_M11")
    private val KARADENIZ = station("ST_KARADENIZ")
    private val KIPTAS_VENEZIA = station("ST_KIPTAS_VENEZIA")
    private val KARADENIZ_MAHALLESI = station("ST_KARADENIZ_MAHALLESI")
    private val KARAKOY = station("ST_KARAKOY")
    private val KARAKOY_F2 = station("ST_KARAKOY_F2")
    private val KARGO_TERMINALI = station("ST_KARGO_TERMINALI")
    private val KARTAL = station("ST_KARTAL")
    private val KARTAL_M4 = station("ST_KARTAL_M4")
    private val KAYASEHIR_MERKEZ = station("ST_KAYASEHIR_MERKEZ")
    private val KAYASEHIR_MERKEZ_M11 = station("ST_KAYASEHIR_MERKEZ_M11")
    private val KAYISDAGI = station("ST_KAYISDAGI")
    private val KAYNARCA = station("ST_KAYNARCA")
    private val KAZIM_KARABEKIR = station("ST_KAZIM_KARABEKIR")
    private val KAZLICESME = station("ST_KAZLICESME")
    private val KAZLICESME_T6 = station("ST_KAZLICESME_T6")
    private val KEMERBURGAZ = station("ST_KEMERBURGAZ")
    private val KILISE = station("ST_KILISE")
    private val KIRAZLI = station("ST_KIRAZLI")
    private val KIRAZLI_M3 = station("ST_KIRAZLI_M3")
    private val KISIKLI = station("ST_KISIKLI")
    private val KOCAMUSTAFAPASA = station("ST_KOCAMUSTAFAPASA")
    private val CERRAHPASA = station("ST_CERRAHPASA")
    private val KOCATEPE = station("ST_KOCATEPE")
    private val KOZYATAGI = station("ST_KOZYATAGI")
    private val KOZYATAGI_M8 = station("ST_KOZYATAGI_M8")
    private val KUCUKBAKKALKOY = station("ST_KUCUKBAKKALKOY")
    private val KUCUKCEKMECE = station("ST_KUCUKCEKMECE")
    private val KUCUKCEKMECE_B1 = station("ST_KUCUKCEKMECE_B1")
    private val KUCUKPAZAR = station("ST_KUCUKPAZAR")
    private val KUCUKYALI = station("ST_KUCUKYALI")
    private val KUCUKYALI_M4 = station("ST_KUCUKYALI_M4")
    private val KUMKAPI = station("ST_KUMKAPI")
    private val KURTKOY = station("ST_KURTKOY")
    private val LALELI_ISTANBUL_UNIVERSITESI = station("ST_LALELI_ISTANBUL_UNIVERSITESI")
    private val LEVENT = station("ST_LEVENT")
    private val LEVENT_M6 = station("ST_LEVENT_M6")
    private val MACKA = station("ST_MACKA")
    private val MAHMUTBEY = station("ST_MAHMUTBEY")
    private val MAHMUTBEY_M7 = station("ST_MAHMUTBEY_M7")
    private val MALTEPE = station("ST_MALTEPE")
    private val MALTEPE_M4 = station("ST_MALTEPE_M4")
    private val MASKO = station("ST_MASKO")
    private val MECIDIYEKOY = station("ST_MECIDIYEKOY")
    private val MECIDIYEKOY_M7 = station("ST_MECIDIYEKOY_M7")
    private val MECLIS = station("ST_MECLIS")
    private val MEHMET_AKIF = station("ST_MEHMET_AKIF")
    private val MENDERES = station("ST_MENDERES")
    private val MERKEZEFENDI = station("ST_MERKEZEFENDI")
    private val MERTER = station("ST_MERTER")
    private val MERTER_M1 = station("ST_MERTER_M1")
    private val MERTER_TEKSTIL_MERKEZI = station("ST_MERTER_TEKSTIL_MERKEZI")
    private val MESCID_I_SELAM = station("ST_MESCID_I_SELAM")
    private val MEVLANA = station("ST_MEVLANA")
    private val MIMAR_SINAN = station("ST_MIMAR_SINAN")
    private val MITHATPASA = station("ST_MITHATPASA")
    private val MODA_CADDESI = station("ST_MODA_CADDESI")
    private val MODA_ILKOKULU = station("ST_MODA_ILKOKULU")
    private val MODOKO_KEYAP = station("ST_MODOKO_KEYAP")
    private val MOLLA_GURANI = station("ST_MOLLA_GURANI")
    private val MUHURDAR = station("ST_MUHURDAR")
    private val MUSTAFA_KEMAL = station("ST_MUSTAFA_KEMAL")
    private val MUSTAFA_KEMALPASA = station("ST_MUSTAFA_KEMALPASA")
    private val NECIP_FAZIL = station("ST_NECIP_FAZIL")
    private val NISPETIYE = station("ST_NISPETIYE")
    private val NURTEPE = station("ST_NURTEPE")
    private val OKMEYDANI = station("ST_OKMEYDANI")
    private val OKMEYDANI_HASTANE = station("ST_OKMEYDANI_HASTANE")
    private val OLIMPIYAT = station("ST_OLIMPIYAT")
    private val ONURKENT = station("ST_ONURKENT")
    private val ORUC_REIS = station("ST_ORUC_REIS")
    private val OSMANBEY = station("ST_OSMANBEY")
    private val OSMANGAZI = station("ST_OSMANGAZI")
    private val OTOGAR = station("ST_OTOGAR")
    private val OZGURLUK_MEYDANI = station("ST_OZGURLUK_MEYDANI")
    private val PARSELLER = station("ST_PARSELLER")
    private val PAZARTEKKE = station("ST_PAZARTEKKE")
    private val GUNESTEPE = station("ST_GUNESTEPE")
    private val PENDIK = station("ST_PENDIK")
    private val PENDIK_M4 = station("ST_PENDIK_M4")
    private val PIERRE_LOTI = station("ST_PIERRE_LOTI")
    private val RAMI = station("ST_RAMI")
    private val SAADETDERE_MAHALLESI = station("ST_SAADETDERE_MAHALLESI")
    private val SABIHA_GOKCEN_HAVALIMANI = station("ST_SABIHA_GOKCEN_HAVALIMANI")
    private val SAGMALCILAR = station("ST_SAGMALCILAR")
    private val SAGMALCILAR_T4 = station("ST_SAGMALCILAR_T4")
    private val SAMANDIRA_MERKEZ = station("ST_SAMANDIRA_MERKEZ")
    private val SANAYI_MAHALLESI = station("ST_SANAYI_MAHALLESI")
    private val SANCAKTEPE = station("ST_SANCAKTEPE")
    private val SANCAKTEPE_SEHIR_HASTANESI = station("ST_SANCAKTEPE_SEHIR_HASTANESI")
    private val SARIGAZI = station("ST_SARIGAZI")
    private val SEFAKOY = station("ST_SEFAKOY")
    private val SEHIR_HASTANESI = station("ST_SEHIR_HASTANESI")
    private val SEHITLIK = station("ST_SEHITLIK")
    private val SEYITNIZAM_AKSEMSETTIN = station("ST_SEYITNIZAM_AKSEMSETTIN")
    private val SEYRANTEPE = station("ST_SEYRANTEPE")
    private val SILAHTARAGA_MAHALLESI = station("ST_SILAHTARAGA_MAHALLESI")
    private val SIRINEVLER = station("ST_SIRINEVLER")
    private val SIRKECI = station("ST_SIRKECI")
    private val SIRKECI_T1 = station("ST_SIRKECI_T1")
    private val SIRKECI_T6 = station("ST_SIRKECI_T6")
    private val SISHANE = station("ST_SISHANE")
    private val SISLI_MECIDIYEKOY = station("ST_SISLI_MECIDIYEKOY")
    private val SITELER = station("ST_SITELER")
    private val SOGANLI = station("ST_SOGANLI")
    private val SOGANLIK = station("ST_SOGANLIK")
    private val SOGUTLUCESME = station("ST_SOGUTLUCESME")
    private val SOGUTLUCESME_B1 = station("ST_SOGUTLUCESME_B1")
    private val SUADIYE = station("ST_SUADIYE")
    private val SUKRUBEY = station("ST_SUKRUBEY")
    private val SULTANAHMET = station("ST_SULTANAHMET")
    private val SULTANBEYLI = station("ST_SULTANBEYLI")
    private val SULTANCIFTLIGI = station("ST_SULTANCIFTLIGI")
    private val SUREYYAPASA = station("ST_SUREYYAPASA")
    private val TAKSIM = station("ST_TAKSIM")
    private val TAKSIM_T2 = station("ST_TAKSIM_T2")
    private val TAKSIM_F1 = station("ST_TAKSIM_F1")
    private val HUSEYIN_AGA_CAMII = station("ST_HUSEYIN_AGA_CAMII")
    private val GALATASARAY_LISESI = station("ST_GALATASARAY_LISESI")
    private val ODAKULE = station("ST_ODAKULE")
    private val TUNEL = station("ST_TUNEL")
    private val TASKISLA = station("ST_TASKISLA")
    private val TASKOPRU = station("ST_TASKOPRU")
    private val TASOLUK = station("ST_TASOLUK")
    private val TAVSANTEPE = station("ST_TAVSANTEPE")
    private val TEKSTILKENT_GIYIMKENT = station("ST_TEKSTILKENT_GIYIMKENT")
    private val TERAZIDERE = station("ST_TERAZIDERE")
    private val TERSANE = station("ST_TERSANE")
    private val TOPCULAR = station("ST_TOPCULAR")
    private val TOPHANE = station("ST_TOPHANE")
    private val TOPKAPI = station("ST_TOPKAPI")
    private val TOPKAPI_ULUBATLI = station("ST_TOPKAPI_ULUBATLI")
    private val TOPKAPI_T1 = station("ST_TOPKAPI_T1")
    private val TOPKAPI_T4 = station("ST_TOPKAPI_T4")
    private val TOPLU_KONUTLAR = station("ST_TOPLU_KONUTLAR")
    private val TURGUT_OZAL = station("ST_TURGUT_OZAL")
    private val TUZLA = station("ST_TUZLA")
    private val UCYUZLU = station("ST_UCYUZLU")
    private val ULUYOL_BEREC = station("ST_ULUYOL_BEREC")
    private val UMRANIYE = station("ST_UMRANIYE")
    private val UNALAN = station("ST_UNALAN")
    private val UNIVERSITE = station("ST_UNIVERSITE")
    private val OLIMPIYATKOY = station("ST_OLIMPIYATKOY")
    private val USKUDAR = station("ST_USKUDAR")
    private val USKUDAR_M5 = station("ST_USKUDAR_M5")
    private val UZUNCAYIR = station("ST_UZUNCAYIR")
    private val VATAN = station("ST_VATAN")
    private val VEYSEL_KARANI = station("ST_VEYSEL_KARANI")
    private val VEYSEL_KARANI_AKSEMSETTIN = station("ST_VEYSEL_KARANI_AKSEMSETTIN")
    private val VEZNECILER_ISTANBUL_UNIVERSITESI = station("ST_VEZNECILER_ISTANBUL_UNIVERSITESI")
    private val YAKACIK_ADNAN_KAHVECI = station("ST_YAKACIK_ADNAN_KAHVECI")
    private val YAMANEVLER = station("ST_YAMANEVLER")
    private val YAVUZ_SELIM = station("ST_YAVUZ_SELIM")
    private val YAYALAR_SEYHLI = station("ST_YAYALAR_SEYHLI")
    private val YEDIKULE = station("ST_YEDIKULE")
    private val YENIBOSNA = station("ST_YENIBOSNA")
    private val YENIBOSNA_M1 = station("ST_YENIBOSNA_M1")
    private val YENIBOSNA_M9 = station("ST_YENIBOSNA_M9")
    private val YENIKAPI = station("ST_YENIKAPI")
    private val YENIKAPI_T6 = station("ST_YENIKAPI_T6")
    private val YENIKAPI_M2 = station("ST_YENIKAPI_M2")
    private val YENIKAPI_B1 = station("ST_YENIKAPI_B1")
    private val YENIMAHALLE = station("ST_YENIMAHALLE")
    private val YENIMAHALLE_M3 = station("ST_YENIMAHALLE_M3")
    private val YENIMAHALLE_M7 = station("ST_YENIMAHALLE_M7")
    private val YENIMAHALLE_T4 = station("ST_YENIMAHALLE_T4")
    private val YENISAHRA = station("ST_YENISAHRA")
    private val YESILKOY = station("ST_YESILKOY")
    private val YESILPINAR = station("ST_YESILPINAR")
    private val YESILYURT = station("ST_YESILYURT")
    private val YILDIZ = station("ST_YILDIZ")
    private val YILDIZTEPE = station("ST_YILDIZTEPE")
    private val YUNUS = station("ST_YUNUS")
    private val YUSUFPASA = station("ST_YUSUFPASA")
    private val HASEKI = station("ST_HASEKI")
    private val FINDIKZADE = station("ST_FINDIKZADE")
    private val CAPA_SEHREMINI = station("ST_CAPA_SEHREMINI")
    private val ZEYTINBURNU = station("ST_ZEYTINBURNU")
    private val ZEYTINBURNU_M1 = station("ST_ZEYTINBURNU_M1")
    private val ZEYTINBURNU_T1 = station("ST_ZEYTINBURNU_T1")
    private val ZEYTINBURNU_B1 = station("ST_ZEYTINBURNU_B1")
    private val ZINCIRLIKUYU = station("ST_ZINCIRLIKUYU")
    private val ZIYA_GOKALP_MAHALLESI = station("ST_ZIYA_GOKALP_MAHALLESI")
    private val BEYOGLU_TUNEL = station("ST_BEYOGLU_TUNEL")
    private val SEYRANTEPE_F3 = station("ST_SEYRANTEPE_F3")
    private val VADISTANBUL = station("ST_VADISTANBUL")

    val metroLines = listOf(
        RailLine("M1A", "Yenikapı - Atatürk Havalimanı", TransportType.METRO, "#E30613", listOf(YENIKAPI, AKSARAY, EMNIYET_FATIH, TOPKAPI_ULUBATLI, BAYRAMPASA_MALTEPE_M1, SAGMALCILAR, KOCATEPE, OTOGAR, TERAZIDERE, DAVUTPASA_YTU, MERTER_M1, ZEYTINBURNU_M1, BAKIRKOY_INCIRLI, BAHCELIEVLER_M1, ATAKOY_SIRINEVLER, YENIBOSNA_M1, DTM_ISTANBUL_FUAR_MERKEZI, ATATURK_HAVALIMANI), hasNightService = true),
        RailLine("M1B", "Yenikapı - Kirazlı Bağcılar", TransportType.METRO, "#E30613", listOf(YENIKAPI, AKSARAY, EMNIYET_FATIH, TOPKAPI_ULUBATLI, BAYRAMPASA_MALTEPE_M1, SAGMALCILAR, KOCATEPE, OTOGAR, ESENLER, MENDERES, UCYUZLU, BAGCILAR_MEYDAN, KIRAZLI), hasNightService = true),
        RailLine("M2", "Yenikapı - Hacıosman", TransportType.METRO, "#009640", listOf(YENIKAPI_M2, VEZNECILER_ISTANBUL_UNIVERSITESI, HALIC, SISHANE, TAKSIM, OSMANBEY, SISLI_MECIDIYEKOY, GAYRETTEPE_M2, LEVENT, S_4_LEVENT, SANAYI_MAHALLESI, ITU_AYAZAGA, ATATURK_OTO_SANAYI, DARUSSAFAKA, HACIOSMAN), hasNightService = true),
        RailLine("M3", "Bakırköy Sahil - Kayaşehir Merkez", TransportType.METRO, "#00A3E0", listOf(BAKIRKOY_SAHIL, OZGURLUK_MEYDANI, INCIRLI_M3, HAZNEDAR, ILKYUVA, YILDIZTEPE, MOLLA_GURANI, KIRAZLI_M3, YENIMAHALLE_M3, MAHMUTBEY, ISTOC, IKITELLI_SANAYI, TURGUT_OZAL, SITELER, BASAK_KONUTLARI, BASAKSEHIR_METROKENT, ONURKENT, SEHIR_HASTANESI, TOPLU_KONUTLAR, KAYASEHIR_MERKEZ)),
        RailLine("M4", "Kadıköy - Sabiha Gökçen Havalimanı", TransportType.METRO, "#E4007D", listOf(KADIKOY, AYRILIK_CESMESI_M4, ACIBADEM_M4, UNALAN, GOZTEPE_M4, YENISAHRA, KOZYATAGI, BOSTANCI_M4, KUCUKYALI_M4, MALTEPE_M4, HUZUREVI, GULSUYU, ESENKENT, HASTANE_ADLIYE, SOGANLIK, KARTAL_M4, YAKACIK_ADNAN_KAHVECI, PENDIK_M4, TAVSANTEPE, FEVZI_CAKMAK_HASTANE, YAYALAR_SEYHLI, KURTKOY, SABIHA_GOKCEN_HAVALIMANI), hasNightService = true),
        RailLine("M5", "Üsküdar - Sultanbeyli", TransportType.METRO, "#8E44AD", listOf(USKUDAR_M5, FISTIKAGACI, BAGLARBASI, ALTUNIZADE_M5, KISIKLI, BULGURLU, UMRANIYE, CARSI, YAMANEVLER, CAKMAK, IHLAMURKUYU, ALTINSEHIR, IMAM_HATIP_LISESI, DUDULLU, NECIP_FAZIL, CEKMEKOY, MECLIS, SARIGAZI, SANCAKTEPE_SEHIR_HASTANESI, SANCAKTEPE, SAMANDIRA_MERKEZ, VEYSEL_KARANI, HASANPASA, SULTANBEYLI), hasNightService = true),
        RailLine("M6", "Levent - Boğaziçi Ü. / Hisarüstü", TransportType.METRO, "#A569BD", listOf(LEVENT_M6, NISPETIYE, ETILER, BOGAZICI_UNIVERSITESI_HISARUSTU_M6), hasNightService = true),
        RailLine("M7", "Yıldız - Mahmutbey", TransportType.METRO, "#FF7F00", listOf(YILDIZ, FULYA, MECIDIYEKOY_M7, CAGLAYAN_M7, KAGITHANE, NURTEPE, ALIBEYKOY, CIRCIR_MAHALLESI, VEYSEL_KARANI_AKSEMSETTIN, YESILPINAR, KAZIM_KARABEKIR, YENIMAHALLE_M7, KARADENIZ_MAHALLESI, TEKSTILKENT_GIYIMKENT, ORUC_REIS, GOZTEPE_MAHALLESI, MAHMUTBEY_M7), hasNightService = true),
        RailLine("M8", "Bostancı - Parseller", TransportType.METRO, "#00A19A", listOf(BOSTANCI_M8, EMIN_ALI_PASA, AYSEKADIN, KOZYATAGI_M8, KUCUKBAKKALKOY, ICERENKOY, KAYISDAGI, MEVLANA, IMES, MODOKO_KEYAP, DUDULLU_M8, HUZUR, PARSELLER)),
        RailLine("M9", "Ataköy - Olimpiyat", TransportType.METRO, "#F4A900", listOf(ATAKOY_M9, YENIBOSNA_M9, COBANCESME, S_29_EKIM_CUMHURIYET, DOGU_SANAYI, MIMAR_SINAN, S_15_TEMMUZ, HALKALI_CADDESI, ATATURK_MAHALLESI, BAHARIYE, MASKO, IKITELLI_SANAYI_M9, ZIYA_GOKALP_MAHALLESI, OLIMPIYAT)),
        RailLine("M11", "(U1-U2) Gayrettepe - İstanbul Havalimanı - Arnavutköy", TransportType.METRO, "#9B2335", listOf(GAYRETTEPE, KAGITHANE_M11, HASDAL, KEMERBURGAZ, GOKTURK, IHSANIYE, ISTANBUL_HAVALIMANI, KARGO_TERMINALI, TASOLUK, ARNAVUTKOY_HASTANE, IBN_HALDUN_UNI, KAYASEHIR_MERKEZ_M11, OLIMPIYATKOY, HALKALI_STADI, HALKALI_M11)),
        RailLine("SEYRANTEPE_SHUTTLE_EXTENSION", "Seyrantepe Mekik Tren", TransportType.METRO, "#009640", listOf(SEYRANTEPE))
    )

    val tramLines = listOf(
        RailLine("T1", "Kabataş - Bağcılar", TransportType.TRAM, "#003399", listOf(KABATAS, FINDIKLI_MIMAR_SINAN_UNIVERSITESI, TOPHANE, KARAKOY, EMINONU, SIRKECI_T1, GULHANE, SULTANAHMET, CEMBERLITAS, BEYAZIT_KAPALICARSI, LALELI_ISTANBUL_UNIVERSITESI, AKSARAY_T1, YUSUFPASA, HASEKI, FINDIKZADE, CAPA_SEHREMINI, PAZARTEKKE, TOPKAPI_T1, CEVIZLIBAG_AOY, MERKEZEFENDI, SEYITNIZAM_AKSEMSETTIN, MITHATPASA, ZEYTINBURNU_T1, MEHMET_AKIF, MERTER_TEKSTIL_MERKEZI, GUNGOREN, AKINCILAR, SOGANLI, YAVUZ_SELIM, GUNESTEPE, BAGCILAR)),
        RailLine("T2", "Taksim - Tünel (Nostaljik Tramvay)", TransportType.TRAM, "#D84B00", listOf(TAKSIM_T2, HUSEYIN_AGA_CAMII, GALATASARAY_LISESI, ODAKULE, TUNEL)),
        RailLine("T3", "Kadıköy - Moda (Nostaljik Tramvay)", TransportType.TRAM, "#D81B60", listOf(KADIKOY_IDO, ISKELE_CAMII, CARSI_T3, ALTIYOL, BAHARIYE_T3, KILISE, MODA_ILKOKULU, MODA_CADDESI, MUHURDAR, DAMGA_SOKAK)),
        RailLine("T4", "Topkapı - Mescid-i Selam", TransportType.TRAM, "#7E57C2", listOf(TOPKAPI_T4, FETIHKAPI, VATAN, EDIRNEKAPI_T4, SEHITLIK, DEMIRKAPI, TOPCULAR, RAMI, ULUYOL_BEREC, SAGMALCILAR_T4, BOSNA_CUKURCESME, ALI_FUAT_BASGIL, TASKOPRU, KARADENIZ, KIPTAS_VENEZIA, CUMHURIYET_MAHALLESI_T4, BASTABYA, HACI_SUKRU, YENIMAHALLE_T4, SULTANCIFTLIGI, CEBECI, MESCID_I_SELAM)),
        RailLine("T5", "Eminönü - Alibeyköy Cep Otogarı", TransportType.TRAM, "#009688", listOf(EMINONU_T5, KUCUKPAZAR, CIBALI, FENER, BALAT, AYVANSARAY, FESHANE, EYUPSULTAN_TELEFERIK, EYUPSULTAN_DEVLET, SILAHTARAGA_MAHALLESI, UNIVERSITE, ALIBEYKOY_MERKEZ, ALIBEYKOY_METRO, ALIBEYKOY_CEP_OTOGARI)),
        RailLine("T6", "(U3) Sirkeci - Kazlıçeşme", TransportType.TRAM, "#C0392B", listOf(SIRKECI_T6, CANKURTARAN, KUMKAPI, YENIKAPI_T6, CERRAHPASA, KOCAMUSTAFAPASA, YEDIKULE, KAZLICESME_T6)),
    )

    val funicularLines = listOf(
        RailLine("F1", "Taksim - Kabataş Füniküler", TransportType.FUNICULAR, "#F39C12", listOf(TAKSIM_F1, KABATAS_F1)),
        RailLine("F2", "Karaköy - Beyoğlu Tarihi Tünel Füniküler", TransportType.FUNICULAR, "#795548", listOf(KARAKOY_F2, BEYOGLU_TUNEL)),
        RailLine("F3", "Seyrantepe - Vadistanbul Füniküler", TransportType.FUNICULAR, "#607D8B", listOf(SEYRANTEPE_F3, VADISTANBUL)),
        RailLine("F4", "Boğaziçi Ü./Hisarüstü - Aşiyan Füniküler", TransportType.FUNICULAR, "#6C5CE7", listOf(BOGAZICI_UNIVERSITESI_HISARUSTU, ASIYAN)),
    )

    val cableCarLines = listOf(
        RailLine("TF1", "Maçka - Taşkışla Teleferik", TransportType.CABLE_CAR, "#9C27B0", listOf(MACKA, TASKISLA)),
        RailLine("TF2", "Eyüp - Piyer Loti Teleferik", TransportType.CABLE_CAR, "#FF5722", listOf(EYUP, PIERRE_LOTI)),
    )

    val suburbanLines = listOf(
        RailLine("B1", "Marmaray (Halkalı - Gebze)", TransportType.SUBURBAN, "#0072CE", listOf(HALKALI, MUSTAFA_KEMAL, KUCUKCEKMECE_B1, FLORYA_B1, FLORYA_AKVARYUM, YESILKOY, YESILYURT, ATAKOY, BAKIRKOY, YENIMAHALLE, ZEYTINBURNU_B1, KAZLICESME, YENIKAPI_B1, SIRKECI, USKUDAR, AYRILIK_CESMESI, SOGUTLUCESME_B1, FENERYOLU, GOZTEPE, ERENKOY, SUADIYE, BOSTANCI, KUCUKYALI, IDEALTEPE, SUREYYAPASA, MALTEPE, CEVIZLI, ATALAR, BASAK, KARTAL, YUNUS, PENDIK, KAYNARCA, TERSANE, GUZELYALI, AYDINTEPE, ICMELER, TUZLA, CAYIROVA, FATIH, OSMANGAZI, DARICA, GEBZE)),
        // Omit the B2 line because it's rarely used and under construction at this time
        )

    val metrobusLines = listOf(
        RailLine("METROBUS", "Metrobüs (Beylikdüzü - Söğütlüçeşme)", TransportType.METROBUS, "#8E44AD", listOf(BEYLIKDUZU_SON_DURAK, BEYKENT, CUMHURIYET_MAHALLESI, BEYLIKDUZU_BELEDIYESI, BEYLIKDUZU, GUZELYURT, HARAMIDERE, HARAMIDERE_SANAYI, SAADETDERE_MAHALLESI, MUSTAFA_KEMALPASA, CIHANGIR_UNIVERSITE_MAHALLESI, AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU, SUKRUBEY, IBB_SOSYAL_TESISLER, KUCUKCEKMECE, CENNET_MAHALLESI, FLORYA, BESYOL, SEFAKOY, YENIBOSNA, SIRINEVLER, BAHCELIEVLER, INCIRLI, ZEYTINBURNU, MERTER, CEVIZLIBAG, TOPKAPI, BAYRAMPASA_MALTEPE, EDIRNEKAPI, AYVANSARAY_EYUPSULTAN, HALICIOGLU, OKMEYDANI, DARULACEZE_PERPA, OKMEYDANI_HASTANE, CAGLAYAN, MECIDIYEKOY, ZINCIRLIKUYU, S_15_TEMMUZ_SEHITLER_KOPRUSU, BURHANIYE, ALTUNIZADE, ACIBADEM, UZUNCAYIR, FIKIRTEPE, SOGUTLUCESME), is24HourEveryday = true),
    )

    val allStations = stationById.values.toList()

    val allLines = metroLines + tramLines + funicularLines + cableCarLines + suburbanLines + metrobusLines

    data class StationTransfer(
        val fromStationId: String,
        val toStationId: String
    )

    val stationTransfers = listOf(
        StationTransfer("ST_AKSARAY", "ST_YUSUFPASA"),
        StationTransfer("ST_AKSARAY", "ST_AKSARAY_T1"),
        StationTransfer("ST_ALIBEYKOY", "ST_ALIBEYKOY_METRO"),
        StationTransfer("ST_ALTUNIZADE", "ST_ALTUNIZADE_M5"),
        StationTransfer("ST_ATAKOY", "ST_ATAKOY_M9"),
        StationTransfer("ST_AYRILIK_CESMESI", "ST_AYRILIK_CESMESI_M4"),
        StationTransfer("ST_BAGCILAR_MEYDAN", "ST_BAGCILAR"),
        StationTransfer("ST_BAHCELIEVLER", "ST_BAHCELIEVLER_M1"),
        StationTransfer("ST_BAKIRKOY", "ST_OZGURLUK_MEYDANI"),
        StationTransfer("ST_BAKIRKOY_INCIRLI", "ST_INCIRLI"),
        StationTransfer("ST_BAKIRKOY_INCIRLI", "ST_INCIRLI_M3"),
        StationTransfer("ST_BOGAZICI_UNIVERSITESI_HISARUSTU", "ST_BOGAZICI_UNIVERSITESI_HISARUSTU_M6"),
        StationTransfer("ST_BOSTANCI", "ST_BOSTANCI_M8"),
        StationTransfer("ST_CAGLAYAN", "ST_CAGLAYAN_M7"),
        StationTransfer("ST_CEVIZLIBAG", "ST_CEVIZLIBAG_AOY"),
        StationTransfer("ST_DUDULLU", "ST_DUDULLU_M8"),
        StationTransfer("ST_EDIRNEKAPI", "ST_SEHITLIK"),
        StationTransfer("ST_EMINONU", "ST_EMINONU_T5"),
        StationTransfer("ST_EYUPSULTAN_TELEFERIK", "ST_EYUP"),
        StationTransfer("ST_GAYRETTEPE", "ST_GAYRETTEPE_M2"),
        StationTransfer("ST_GAYRETTEPE", "ST_ZINCIRLIKUYU"),
        StationTransfer("ST_GAYRETTEPE_M2", "ST_ZINCIRLIKUYU"),
        StationTransfer("ST_HALIC", "ST_KUCUKPAZAR"),
        StationTransfer("ST_HALKALI", "ST_HALKALI_M11"),
        StationTransfer("ST_IKITELLI_SANAYI", "ST_IKITELLI_SANAYI_M9"),
        StationTransfer("ST_INCIRLI", "ST_INCIRLI_M3"),
        StationTransfer("ST_ISKELE_CAMII", "ST_KADIKOY"),
        StationTransfer("ST_KABATAS", "ST_KABATAS_F1"),
        StationTransfer("ST_KAGITHANE", "ST_KAGITHANE_M11"),
        StationTransfer("ST_KIPTAS_VENEZIA", "ST_KARADENIZ_MAHALLESI"),
        StationTransfer("ST_KARAKOY", "ST_KARAKOY_F2"),
        StationTransfer("ST_OLIMPIYATKOY", "ST_OLIMPIYAT"),
        StationTransfer("ST_KAYASEHIR_MERKEZ", "ST_KAYASEHIR_MERKEZ_M11"),
        StationTransfer("ST_KAZLICESME", "ST_KAZLICESME_T6"),
        StationTransfer("ST_KIRAZLI", "ST_KIRAZLI_M3"),
        StationTransfer("ST_KOZYATAGI", "ST_KOZYATAGI_M8"),
        StationTransfer("ST_KUCUKCEKMECE", "ST_KUCUKCEKMECE_B1"),
        StationTransfer("ST_LALELI_ISTANBUL_UNIVERSITESI", "ST_VEZNECILER_ISTANBUL_UNIVERSITESI"),
        StationTransfer("ST_LEVENT", "ST_LEVENT_M6"),
        StationTransfer("ST_MAHMUTBEY", "ST_MAHMUTBEY_M7"),
        StationTransfer("ST_MECIDIYEKOY", "ST_SISLI_MECIDIYEKOY"),
        StationTransfer("ST_MECIDIYEKOY", "ST_MECIDIYEKOY_M7"),
        StationTransfer("ST_SEYRANTEPE", "ST_SEYRANTEPE_F3"),
        StationTransfer("ST_SIRKECI", "ST_SIRKECI_T6"),
        StationTransfer("ST_SIRKECI", "ST_SIRKECI_T1"),
        StationTransfer("ST_SIRKECI_T6", "ST_SIRKECI_T1"),
        StationTransfer("ST_SISHANE", "ST_TUNEL"),
        StationTransfer("ST_MERTER", "ST_MERTER_M1"),
        StationTransfer("ST_SISHANE", "ST_BEYOGLU_TUNEL"),
        StationTransfer("ST_TUNEL", "ST_BEYOGLU_TUNEL"),
        StationTransfer("ST_SISLI_MECIDIYEKOY", "ST_MECIDIYEKOY_M7"),
        StationTransfer("ST_SOGUTLUCESME", "ST_SOGUTLUCESME_B1"),
        StationTransfer("ST_TAKSIM", "ST_TAKSIM_T2"),
        StationTransfer("ST_SIRINEVLER", "ST_ATAKOY_SIRINEVLER"),
        StationTransfer("ST_TAKSIM", "ST_TAKSIM_F1"),
        StationTransfer("ST_TAKSIM_T2", "ST_TAKSIM_F1"),
        StationTransfer("ST_TOPKAPI", "ST_TOPKAPI_T1"),
        StationTransfer("ST_TOPKAPI", "ST_TOPKAPI_T4"),
        StationTransfer("ST_TOPKAPI_T1", "ST_TOPKAPI_T4"),
        StationTransfer("ST_SANAYI_MAHALLESI", "ST_SEYRANTEPE"),
        StationTransfer("ST_TOPKAPI_ULUBATLI", "ST_VATAN"),
        StationTransfer("ST_UNALAN", "ST_UZUNCAYIR"),
        StationTransfer("ST_USKUDAR", "ST_USKUDAR_M5"),
        StationTransfer("ST_YENIBOSNA", "ST_YENIBOSNA_M9"),
        StationTransfer("ST_YENIBOSNA", "ST_YENIBOSNA_M1"),
        StationTransfer("ST_YENIBOSNA_M9", "ST_YENIBOSNA_M1"),
        StationTransfer("ST_YENIKAPI", "ST_YENIKAPI_T6"),
        StationTransfer("ST_YENIKAPI", "ST_YENIKAPI_M2"),
        StationTransfer("ST_YENIKAPI", "ST_YENIKAPI_B1"),
        StationTransfer("ST_YENIKAPI_T6", "ST_YENIKAPI_M2"),
        StationTransfer("ST_YENIKAPI_T6", "ST_YENIKAPI_B1"),
        StationTransfer("ST_YENIKAPI_M2", "ST_YENIKAPI_B1"),
        StationTransfer("ST_ZEYTINBURNU", "ST_ZEYTINBURNU_M1"),
        StationTransfer("ST_ZEYTINBURNU", "ST_ZEYTINBURNU_T1"),
        StationTransfer("ST_ZEYTINBURNU_M1", "ST_ZEYTINBURNU_T1"),
        // These are for M1A and M1B
        StationTransfer("ST_YENIKAPI", "ST_YENIKAPI"),
        StationTransfer("ST_AKSARAY", "ST_AKSARAY"),
        StationTransfer("ST_EMNIYET_FATIH", "ST_EMNIYET_FATIH"),
        StationTransfer("ST_TOPKAPI_ULUBATLI", "ST_TOPKAPI_ULUBATLI"),
        StationTransfer("ST_BAYRAMPASA_MALTEPE_M1", "ST_BAYRAMPASA_MALTEPE_M1"),
        StationTransfer("ST_SAGMALCILAR", "ST_SAGMALCILAR"),
        StationTransfer("ST_KOCATEPE", "ST_KOCATEPE"),
        StationTransfer("ST_OTOGAR", "ST_OTOGAR"),
    )
}