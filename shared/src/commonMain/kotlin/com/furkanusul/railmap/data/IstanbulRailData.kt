package com.furkanusul.railmap.data

import com.furkanusul.railmap.domain.model.RailLine
import com.furkanusul.railmap.domain.model.Station
import com.furkanusul.railmap.domain.model.TransportType

object IstanbulRailData {
    private val stationById: Map<String, Station> = listOf(
        Station("ST_15_TEMMUZ", "15 Temmuz", 41.063479, 29.004691, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_15_TEMMUZ_SEHITLER_KOPRUSU", "15 Temmuz Şehitler Köprüsü", 41.036489, 29.043291, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_29_EKIM_CUMHURIYET", "29 Ekim Cumhuriyet", 41.042212, 28.838976, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_4_LEVENT", "4. Levent", 41.083925, 29.006836, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ACIBADEM", "Acıbadem", 41.015714, 29.058128, listOf("M4", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_AKINCILAR", "Akıncılar", 41.084134, 28.979312, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AKSARAY", "Aksaray", 41.009657, 28.951464, listOf("M1A", "M1B", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_AKSEMSETTIN", "Akşemsettin", 41.065578, 28.968253, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALIBEYKOY", "Alibeyköy", 41.078101, 28.950281, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALIBEYKOY_CEP_OTOGARI", "Alibeyköy Cep Otogarı", 41.076852, 28.949461, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALIBEYKOY_MERKEZ", "Alibeyköy Merkez", 41.076852, 28.949461, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALI_FUAT_BASGIL", "Ali Fuat Başgil", 41.073375, 28.921664, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALTINSEHIR", "Altınşehir", 41.016341, 29.142117, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALTIYOL", "Altıyol", 40.990345, 29.029604, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ALTUNIZADE", "Altunizade", 41.0219, 29.0394, listOf("M5", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ARNAVUTKOY", "Arnavutköy", 41.1265, 28.8773, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ASIYAN", "Aşiyan", 41.081624, 29.055161, listOf("F4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATAKENT", "Atakent", 41.0425, 28.7868, listOf("B2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATAKOY", "Ataköy", 40.987845, 28.855114, listOf("M9", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ATAKOY_SIRINEVLER", "Ataköy - Şirinevler", 41.044528, 28.999411, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATALAR", "Atalar", 40.900403, 29.168088, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATATURK_HAVALIMANI", "Atatürk Havalimanı", 40.9781, 28.8214, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATATURK_MAHALLESI", "Atatürk Mahallesi", 41.093352, 28.97198, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ATATURK_OTO_SANAYI", "Atatürk Oto Sanayi", 41.117669, 29.024269, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU", "Avcılar Merkez Üniversite Kampüsü", 41.035826, 29.004731, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AYDINTEPE", "Aydıntepe", 40.85238, 29.293263, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AYRILIK_CESMESI", "Ayrılık Çeşmesi", 40.9958, 29.0289, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_AYSEKADIN", "Ayşekadın", 40.966152, 29.087149, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AYVANSARAY", "Ayvansaray", 41.038324, 28.937415, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_AYVANSARAY_EYUPSULTAN", "Ayvansaray - Eyüpsultan", 41.038737, 28.937745, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAGCILAR_MEYDAN", "Bağcılar Meydan", 41.04527, 28.897877, listOf("M1B", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BAGLARBASI", "Bağlarbaşı", 41.023804, 29.036133, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAHARIYE", "Bahariye", 41.060429, 28.800914, listOf("M9", "T3"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BAHCELIEVLER", "Bahçelievler", 41.040923, 29.003823, listOf("M1A", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BAHCESEHIR", "Bahçeşehir", 41.0658, 28.6942, listOf("B2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAKIRKOY", "Bakırköy", 41.000196, 28.884248, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAKIRKOY_INCIRLI", "Bakırköy - İncirli", 41.042177, 28.966878, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAKIRKOY_SAHIL", "Bakırköy Sahil", 41.009782, 28.950811, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BALAT", "Balat", 41.03427, 28.94719, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BASAK", "Başak", 41.084865, 28.962373, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BASAKSEHIR_METROKENT", "Başakşehir - Metrokent", 41.108363, 28.801071, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BASAK_KONUTLARI", "Başak Konutları", 41.108363, 28.801071, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BAYRAMPASA_MALTEPE", "Bayrampaşa - Maltepe", 41.027438, 28.922287, listOf("M1A", "M1B", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BESYOL", "Beşyol", 41.055293, 28.876159, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BEYAZIT_KAPALICARSI", "Beyazıt - Kapalıçarşı", 41.009324, 28.965253, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BEYKENT", "Beykent", 41.051612, 28.755409, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BEYLIKDUZU_BELEDIYESI", "Beylikdüzü Belediyesi", 40.993306, 29.037206, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BEYLIKDUZU_SON_DURAK", "Beylikdüzü Son Durak", 41.0078, 28.657, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU", "Boğaziçi Üniversitesi / Hisarüstü", 41.0844, 29.0548, listOf("M6", "F4"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BOSNA_CUKURCESME", "Bosna - Çukurçeşme", 41.05921, 28.906813, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BOSTANCI", "Bostancı", 40.960656, 29.095592, listOf("M4", "M8", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_BULGURLU", "Bulgurlu", 41.016784, 29.074117, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BURHANIYE", "Burhaniye", 41.031442, 29.047654, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CAGLAYAN", "Çağlayan", 41.067265, 28.980715, listOf("M7", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_CAKMAK", "Çakmak", 40.953199, 29.171781, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CANKURTARAN", "Cankurtaran", 41.151774, 29.170163, listOf("T6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CARSI", "Çarşı", 41.023027, 29.054577, listOf("M5", "T3"), isTransferHub = true, district = "İstanbul"),
        Station("ST_CAYIROVA", "Çayırova", 40.837094, 29.403663, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEBECI", "Cebeci", 41.100008, 28.884248, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEKMEKOY", "Çekmeköy", 41.0269, 29.1764, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEMBERLITAS", "Çemberlitaş", 40.993651, 29.059688, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CENNET_MAHALLESI", "Cennet Mahallesi", 40.951661, 28.876124, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEVIZLI", "Cevizli", 41.01706, 28.911308, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEVIZLIBAG", "Cevizlibağ", 41.01706, 28.911308, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CEVIZLIBAG_AOY", "Cevizlibağ - AÖY", 41.01706, 28.911308, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CIBALI", "Cibali", 41.022159, 28.962757, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CIHANGIR_UNIVERSITE_MAHALLESI", "Cihangir - Üniversite Mahallesi", 41.019021, 28.961382, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CIRCIR", "Çırçır", 41.077566, 28.939377, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CIRCIR_MAHALLESI", "Çırçır Mahallesi", 41.079847, 28.937617, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_COBANCESME", "Çobançeşme", 41.083672, 28.953508, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_CUMHURIYET_MAHALLESI", "Cumhuriyet Mahallesi", 41.042212, 28.838976, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DAMGA_SOKAK", "Damga Sokak", 41.025583, 29.001373, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DARICA", "Darıca", 40.792059, 29.390437, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DARULACEZE_PERPA", "Darülaceze - Perpa", 41.061173, 28.968534, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DARUSSAFAKA", "Darüşşafaka", 40.921401, 29.223974, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DAVUTPASA_YTU", "Davutpaşa - YTÜ", 41.007635, 28.93249, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DEMIRKAPI", "Demirkapı", 41.036139, 28.924268, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DOGU_SANAYI", "Doğu Sanayi", 41.015849, 28.824378, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DTM_ISTANBUL_FUAR_MERKEZI", "DTM - İstanbul Fuar Merkezi", 40.984709, 28.829937, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_DUDULLU", "Dudullu", 41.01121, 29.154611, listOf("M5", "M8"), isTransferHub = true, district = "İstanbul"),
        Station("ST_EDIRNEKAPI", "Edirnekapı", 41.030567, 28.935852, listOf("METROBUS", "T4"), isTransferHub = true, district = "İstanbul"),
        Station("ST_EMINONU", "Eminönü", 41.0168, 28.9719, listOf("T1", "T5"), isTransferHub = true, district = "İstanbul"),
        Station("ST_EMIN_ALI_PASA", "Emin Ali Paşa", 41.027438, 28.922287, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_EMNIYET_FATIH", "Emniyet - Fatih", 41.01695, 28.950998, listOf("M1A", "M1B"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ERENKOY", "Erenköy", 40.971999, 29.07336, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ESENKENT", "Esenkent", 40.921167, 29.165927, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ESENLER", "Esenler", 41.036692, 28.887257, listOf("M1B"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ETILER", "Etiler", 41.076913, 29.024379, listOf("M6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_EYUPSULTAN_TELEFERIK", "Eyüpsultan - Teleferik", 41.0481, 28.9347, listOf("T5", "TF2"), isTransferHub = true, district = "İstanbul"),
        Station("ST_FATIH", "Fatih", 41.01695, 28.950998, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FENER", "Fener", 41.01006, 28.980193, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FENERTEPE", "Fenertepe", 41.141821, 28.795469, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FENERYOLU", "Feneryolu", 40.97822, 29.046613, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FESHANE", "Feshane", 41.042676, 28.937793, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FETIHKAPI", "Fetihkapı", 41.082648, 28.99063, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FEVZI_CAKMAK_HASTANE", "Fevzi Çakmak - Hastane", 40.953199, 29.171781, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FIKIRTEPE", "Fikirtepe", 40.993829, 29.048133, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FINDIKLI_MIMAR_SINAN_UNIVERSITESI", "Fındıklı - Mimar Sinan Üniversitesi", 41.050443, 28.977056, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FISTIKAGACI", "Fıstıkağacı", 41.027843, 29.029962, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FLORYA", "Florya", 40.98817, 28.789481, listOf("METROBUS", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_FLORYA_AKVARYUM", "Florya Akvaryum", 40.98817, 28.789481, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_FULYA", "Fulya", 41.055438, 28.998926, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GAYRETTEPE", "Gayrettepe", 41.0689, 29.0069, listOf("M11", "M2"), isTransferHub = true, district = "İstanbul"),
        Station("ST_GEBZE", "Gebze", 40.899921, 29.20996, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GOKTURK", "Göktürk", 41.16602, 28.902623, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GOZTEPE", "Göztepe", 40.987906, 29.057963, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_GOZTEPE_MAHALLESI", "Göztepe Mahallesi", 40.987906, 29.057963, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GULHANE", "Gülhane", 41.288334, 28.664257, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GULSUYU", "Gülsuyu", 40.923778, 29.156255, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GUNGOREN", "Güngören", 41.039397, 28.902427, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GUZELYALI", "Güzelyalı", 40.860501, 29.281889, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_GUZELYURT", "Güzelyurt", 41.00678, 28.665163, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HACIOSMAN", "Hacıosman", 41.1396, 29.0229, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HADIMKOY", "Hadımköy", 41.02777, 28.626647, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HALIC", "Haliç", 41.022655, 28.961414, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HALICIOGLU", "Halıcıoğlu", 41.045767, 28.945128, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HALKALI", "Halkalı", 41.0194, 28.7708, listOf("B1", "B2"), isTransferHub = true, district = "İstanbul"),
        Station("ST_HALKALI_CADDESI", "Halkalı Caddesi", 41.039646, 28.809319, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HARAMIDERE", "Haramidere", 41.004549, 28.681906, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HARAMIDERE_SANAYI", "Haramidere Sanayi", 41.015173, 28.764727, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HASANPASA", "Hasanpaşa", 40.99485, 29.041379, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HASDAL", "Hasdal", 41.109658, 28.953561, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HASTANE_ADLIYE", "Hastane - Adliye", 41.045173, 28.966625, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HAZNEDAR", "Haznedar", 41.007582, 28.871453, listOf("M3", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_HUZUR", "Huzur", 40.992486, 29.155394, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_HUZUREVI", "Huzurevi", 41.031981, 29.074206, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IBB_SOSYAL_TESISLER", "İBB Sosyal Tesisler", 41.040934, 28.99354, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ICERENKOY", "İçerenköy", 40.97333, 29.115928, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ICMELER", "İçmeler", 40.849465, 29.297389, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IDEALTEPE", "İdealtepe", 40.939434, 29.115571, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IHLAMURKUYU", "Ihlamurkuyu", 41.017849, 29.135514, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IHSANIYE", "İhsaniye", 41.167005, 28.876945, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IKITELLI_SANAYI", "İkitelli Sanayi", 41.023739, 28.911959, listOf("M3", "M9"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ILKYUVA", "İlkyuva", 41.011613, 28.868646, listOf("M3", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_IMAM_HATIP_LISESI", "İmam Hatip Lisesi", 41.060287, 28.956364, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_IMES", "İMES", 41.000847, 29.156577, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_INCIRLI", "İncirli", 41.065761, 29.012743, listOf("M3", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ISKELE_CAMII", "İskele Camii", 41.02292, 28.977145, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ISPARTAKULE", "Ispartakule", 41.063, 28.7369, listOf("B2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ISTANBUL_HAVALIMANI", "İstanbul Havalimanı", 41.2589, 28.7428, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ISTOC", "İSTOÇ", 41.065624, 28.830355, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ITU_AYAZAGA", "İTÜ - Ayazağa", 41.112163, 28.981654, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KABATAS", "Kabataş", 41.0353, 28.9936, listOf("F1", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KADIKOY", "Kadıköy", 40.9904, 29.0239, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KADIKOY_IDO", "Kadıköy - İDO", 40.994478, 29.02406, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KAGITHANE", "Kağıthane", 41.079167, 28.975267, listOf("M11", "M7"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KARADENIZ", "Karadeniz", 41.070745, 28.919717, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KARADENIZ_MAHALLESI", "Karadeniz Mahallesi", 41.070745, 28.919717, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KARAKOY", "Karaköy", 41.022422, 28.974456, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KARGO_TERMINALI", "Kargo Terminali", 41.2705, 28.7415, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KARTAL", "Kartal", 40.907232, 29.206847, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KAYASEHIR_MERKEZ", "Kayaşehir Merkez", 41.102328, 28.76343, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KAYISDAGI", "Kayışdağı", 40.980213, 29.133789, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KAYNARCA", "Kaynarca", 41.161968, 29.138088, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KAZIM_KARABEKIR", "Kazım Karabekir", 41.078821, 28.910938, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KAZLICESME", "Kazlıçeşme", 40.9912, 28.9157, listOf("B1", "T6"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KEMERBURGAZ", "Kemerburgaz", 41.145451, 28.92795, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KILISE", "Kilise", 40.879636, 29.086412, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KIRAZLI", "Kirazlı", 41.0326, 28.8415, listOf("M1B", "M3"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KISIKLI", "Kısıklı", 41.022157, 29.062979, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KOCAMUSTAFAPASA", "Kocamustafapaşa", 40.998988, 28.937049, listOf("T6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KOCATEPE", "Kocatepe", 41.033802, 28.894423, listOf("M1A", "M1B"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KOZYATAGI", "Kozyatağı", 40.975811, 29.099168, listOf("M4", "M8"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KUCUKBAKKALKOY", "Küçükbakkalköy", 40.97948, 29.117517, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KUCUKCEKMECE", "Küçükçekmece", 40.989842, 28.77237, listOf("METROBUS", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KUCUKPAZAR", "Küçükpazar", 41.01948, 28.967329, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KUCUKYALI", "Küçükyalı", 40.949103, 29.123562, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_KUMKAPI", "Kumkapı", 41.002871, 28.964202, listOf("T6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_KURTKOY", "Kurtköy", 40.920992, 29.30461, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_LALELI_ISTANBUL_UNIVERSITESI", "Laleli - İstanbul Üniversitesi", 41.063889, 29.00694, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_LEVENT", "Levent", 41.0782, 29.0118, listOf("M2", "M6"), isTransferHub = true, district = "İstanbul"),
        Station("ST_MACKA", "Maçka", 41.0425, 28.9939, listOf("TF1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MAHMUTBEY", "Mahmutbey", 41.053415, 28.83013, listOf("M3", "M7"), isTransferHub = true, district = "İstanbul"),
        Station("ST_MALTEPE", "Maltepe", 40.995163, 28.994707, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_MASKO", "MASKO", 41.063818, 28.801, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MECIDIYEKOY", "Mecidiyeköy", 41.06671, 28.991723, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MECLIS", "Meclis", 41.011158, 29.209223, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MEHMET_AKIF", "Mehmet Akif", 41.026376, 28.943594, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MENDERES", "Menderes", 41.053212, 28.904326, listOf("M1B"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MERKEZEFENDI", "Merkezefendi", 41.017257, 28.930644, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MERTER", "Merter", 41.009924, 28.895393, listOf("M1A", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_MERTER_TEKSTIL_MERKEZI", "Merter Tekstil Merkezi", 41.032887, 28.923011, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MESCID_I_SELAM", "Mescid-i Selam", 41.117362, 28.850628, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MEVLANA", "Mevlana", 40.999143, 29.076762, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MIMAR_SINAN", "Mimar Sinan", 41.050443, 28.977056, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MITHATPASA", "Mithatpaşa", 41.017455, 28.949981, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MODA_CADDESI", "Moda Caddesi", 41.025583, 29.001373, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MODA_ILKOKULU", "Moda İlkokulu", 41.025583, 29.001373, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MODOKO_KEYAP", "Modoko - Keyap", 41.006067, 29.157229, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MOLLA_GURANI", "Molla Gürani", 41.027779, 28.846957, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MUHURDAR", "Mühürdar", 41.025583, 29.001373, listOf("T3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MUSTAFA_KEMAL", "Mustafa Kemal", 41.062979, 29.049394, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_MUSTAFA_KEMALPASA", "Mustafa Kemalpaşa", 41.007143, 28.805518, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_NECIP_FAZIL", "Necip Fazıl", 41.016294, 29.178926, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_NISPETIYE", "Nispetiye", 41.080681, 29.02953, listOf("M6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_NURTEPE", "Nurtepe", 41.076389, 28.962076, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OKMEYDANI", "Okmeydanı", 41.063236, 28.971685, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OKMEYDANI_HASTANE", "Okmeydanı Hastane", 41.067275, 28.975648, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OLIMPIYAT", "Olimpiyat", 41.080024, 28.766446, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ONURKENT", "Onurkent", 41.108944, 28.788959, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ORUC_REIS", "Oruç Reis", 41.058338, 28.858663, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OSMANBEY", "Osmanbey", 41.054232, 28.986175, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OSMANGAZI", "Osmangazi", 41.050674, 28.85872, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_OTOGAR", "Otogar", 41.0397, 28.8942, listOf("M1A", "M1B"), isTransferHub = true, district = "İstanbul"),
        Station("ST_OZGURLUK_MEYDANI", "Özgürlük Meydanı", 41.055673, 28.974696, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_PARSELLER", "Parseller", 41.061132, 28.906973, listOf("M8"), isTransferHub = false, district = "İstanbul"),
        Station("ST_PAZARTEKKE", "Pazartekke", 41.017248, 28.929215, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_PENDIK", "Pendik", 40.881668, 29.219502, listOf("M4", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_PIERRE_LOTI", "Pierre Loti", 41.050148, 28.934614, listOf("TF2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_RAMI", "Rami", 41.046964, 28.919272, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SAADETDERE_MAHALLESI", "Saadetdere Mahallesi", 40.999756, 28.693495, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SABIHA_GOKCEN_HAVALIMANI", "Sabiha Gökçen Havalimanı", 40.9068, 29.3105, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SAGMALCILAR", "Sağmalcılar", 41.057627, 28.906427, listOf("M1A", "M1B", "T4"), isTransferHub = true, district = "İstanbul"),
        Station("ST_SAMANDIRA_MERKEZ", "Samandıra Merkez", 40.982813, 29.223528, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SANAYI_MAHALLESI", "Sanayi Mahallesi", 41.023739, 28.911959, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SANCAKTEPE", "Sancaktepe", 41.01375, 29.207881, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SANCAKTEPE_SEHIR_HASTANESI", "Sancaktepe Şehir Hastanesi", 41.063984, 28.974913, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SARIGAZI", "Sarıgazi", 41.006355, 29.205115, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SEFAKOY", "Sefaköy", 41.002705, 28.798146, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SEHIR_HASTANESI", "Şehir Hastanesi", 41.077684, 28.914046, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SEHITLIK", "Şehitlik", 41.033895, 28.930526, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SEYITNIZAM_AKSEMSETTIN", "Seyitnizam - Akşemsettin", 41.065578, 28.968253, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SEYRANTEPE", "Seyrantepe", 41.097097, 28.984771, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SILAHTARAGA_MAHALLESI", "Silahtarağa Mahallesi", 41.065174, 28.941697, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SIRINEVLER", "Şirinevler", 41.044163, 28.997923, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SIRKECI", "Sirkeci", 41.0139, 28.9772, listOf("B1", "T1", "T6"), isTransferHub = true, district = "İstanbul"),
        Station("ST_SISHANE", "Şişhane", 41.029018, 28.971149, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SISLI_MECIDIYEKOY", "Şişli - Mecidiyeköy", 41.0664, 28.9934, listOf("M2", "M7"), isTransferHub = true, district = "İstanbul"),
        Station("ST_SITELER", "Siteler", 41.037044, 28.907526, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SOGANLI", "Soğanlı", 41.018985, 28.863614, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SOGANLIK", "Soğanlık", 40.914333, 29.196915, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SOGUTLUCESME", "Söğütlüçeşme", 40.9917, 29.0375, listOf("METROBUS", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_SUADIYE", "Suadiye", 40.958176, 29.079914, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SUKRUBEY", "Şükrübey", 40.980125, 28.732021, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SULTANAHMET", "Sultanahmet", 40.977979, 29.154122, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SULTANBEYLI", "Sultanbeyli", 40.989489, 29.260229, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SULTANCIFTLIGI", "Sultançiftliği", 41.099802, 28.862516, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_SUREYYAPASA", "Süreyyapaşa", 40.950891, 29.144092, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TAKSIM", "Taksim", 41.0369, 28.9858, listOf("M2", "F1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_TASKISLA", "Taşkışla", 41.0411, 28.9897, listOf("TF1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TASKOPRU", "Taşköprü", 41.075588, 28.90671, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TASOLUK", "Taşoluk", 41.1954, 28.7226, listOf("M11"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TAVSANTEPE", "Tavşantepe", 40.881866, 29.249343, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TEKSTILKENT_GIYIMKENT", "Tekstilkent - Giyimkent", 41.069593, 28.866397, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TERAZIDERE", "Terazidere", 41.023668, 28.913345, listOf("M1A"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TERSANE", "Tersane", 41.11315, 29.054078, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TOPCULAR", "Topçular", 41.100774, 28.956568, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TOPHANE", "Tophane", 41.023408, 29.001195, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TOPKAPI", "Topkapı", 41.018699, 28.928473, listOf("METROBUS", "T1", "T4"), isTransferHub = true, district = "İstanbul"),
        Station("ST_TOPKAPI_ULUBATLI", "Topkapı - Ulubatlı", 41.020968, 28.928708, listOf("M1A", "M1B"), isTransferHub = true, district = "İstanbul"),
        Station("ST_TOPLU_KONUTLAR", "Toplu Konutlar", 41.063995, 29.004066, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TURGUT_OZAL", "Turgut Özal", 40.97773, 29.116524, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_TUZLA", "Tuzla", 40.894465, 29.330859, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_UCYUZLU", "Üçyüzlü", 41.036572, 28.871177, listOf("M1B"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ULUYOL_BEREC", "Uluyol - Bereç", 41.049552, 28.911371, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_UMRANIYE", "Ümraniye", 41.025472, 29.092521, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_UNALAN", "Ünalan", 41.000257, 29.063512, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_UNIVERSITE", "Üniversite", 41.019021, 28.961382, listOf("T5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_USKUDAR", "Üsküdar", 41.0267, 29.0053, listOf("M5", "B1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_UZUNCAYIR", "Uzunçayır", 40.998857, 29.05572, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_VATAN", "Vatan", 41.064521, 29.024692, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_VATAN_CADDESI", "Vatan Caddesi", 41.064521, 29.024692, listOf("T4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_VEYSEL_KARANI", "Veysel Karani", 41.031439, 28.901299, listOf("M5", "T5"), isTransferHub = true, district = "İstanbul"),
        Station("ST_VEYSEL_KARANI_AKSEMSETTIN", "Veysel Karani - Akşemsettin", 41.031439, 28.901299, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_VEZNECILER_ISTANBUL_UNIVERSITESI", "Vezneciler - İstanbul Üniversitesi", 41.063889, 29.00694, listOf("M2"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YAKACIK_ADNAN_KAHVECI", "Yakacık - Adnan Kahveci", 41.048706, 28.925364, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YAMANEVLER", "Yamanevler", 41.026805, 29.10553, listOf("M5"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YAVUZ_SELIM", "Yavuz Selim", 41.022226, 28.94506, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YAYALAR_SEYHLI", "Yayalar - Şeyhli", 40.904216, 29.271695, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YEDIKULE", "Yedikule", 40.992177, 28.924098, listOf("T6"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YENIBOSNA", "Yenibosna", 40.991318, 28.838474, listOf("M1A", "M9", "METROBUS"), isTransferHub = true, district = "İstanbul"),
        Station("ST_YENIKAPI", "Yenikapı", 41.0058, 28.95, listOf("M1A", "M1B", "M2", "B1", "T6"), isTransferHub = true, district = "İstanbul"),
        Station("ST_YENIMAHALLE", "Yenimahalle", 41.059657, 28.997306, listOf("B1", "T4"), isTransferHub = true, district = "İstanbul"),
        Station("ST_YENIMAHALLE_M3", "Yenimahalle (M3)", 41.060293, 28.997911, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YENIMAHALLE_M7", "Yenimahalle (M7)", 41.060293, 28.997911, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YENISAHRA", "Yenisahra", 40.985323, 29.088834, listOf("M4"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YESILKOY", "Yeşilköy", 40.963258, 28.825111, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YESILPINAR", "Yeşilpınar", 41.072587, 28.915973, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YESILYURT", "Yeşilyurt", 41.04282, 29.096902, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YILDIZ", "Yıldız", 41.051833, 29.00896, listOf("M7"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YILDIZTEPE", "Yıldıztepe", 41.021592, 28.857, listOf("M3"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YUNUS", "Yunus", 41.043134, 28.953326, listOf("B1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_YUSUFPASA", "Yusufpaşa", 41.00992, 28.947798, listOf("T1"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ZEYTINBURNU", "Zeytinburnu", 41.006267, 28.916614, listOf("M1A", "METROBUS", "B1", "T1"), isTransferHub = true, district = "İstanbul"),
        Station("ST_ZINCIRLIKUYU", "Zincirlikuyu", 41.0672, 29.0125, listOf("METROBUS"), isTransferHub = false, district = "İstanbul"),
        Station("ST_ZIYA_GOKALP_MAHALLESI", "Ziya Gökalp Mahallesi", 41.069586, 28.809318, listOf("M9"), isTransferHub = false, district = "İstanbul"),
        Station("ST_BEYOGLU_TUNEL", "Beyoğlu", 41.02835, 28.97399, listOf("F2"), isTransferHub = true, district = "Beyoğlu"),
        Station("ST_SEYRANTEPE_F3", "Seyrantepe", 41.10317, 28.99451, listOf("F3"), isTransferHub = true, district = "Sarıyer"),
        Station("ST_VADISTANBUL", "Vadistanbul", 41.10756, 28.98843, listOf("F3"), isTransferHub = false, district = "Sarıyer"),
        ).associateBy { it.id }

    private fun station(id: String): Station = stationById.getValue(id)

    private val S_15_TEMMUZ = station("ST_15_TEMMUZ")
    private val S_15_TEMMUZ_SEHITLER_KOPRUSU = station("ST_15_TEMMUZ_SEHITLER_KOPRUSU")
    private val S_29_EKIM_CUMHURIYET = station("ST_29_EKIM_CUMHURIYET")
    private val S_4_LEVENT = station("ST_4_LEVENT")
    private val ACIBADEM = station("ST_ACIBADEM")
    private val AKINCILAR = station("ST_AKINCILAR")
    private val AKSARAY = station("ST_AKSARAY")
    private val AKSEMSETTIN = station("ST_AKSEMSETTIN")
    private val ALIBEYKOY = station("ST_ALIBEYKOY")
    private val ALIBEYKOY_CEP_OTOGARI = station("ST_ALIBEYKOY_CEP_OTOGARI")
    private val ALIBEYKOY_MERKEZ = station("ST_ALIBEYKOY_MERKEZ")
    private val ALI_FUAT_BASGIL = station("ST_ALI_FUAT_BASGIL")
    private val ALTINSEHIR = station("ST_ALTINSEHIR")
    private val ALTIYOL = station("ST_ALTIYOL")
    private val ALTUNIZADE = station("ST_ALTUNIZADE")
    private val ARNAVUTKOY = station("ST_ARNAVUTKOY")
    private val ASIYAN = station("ST_ASIYAN")
    private val ATAKENT = station("ST_ATAKENT")
    private val ATAKOY = station("ST_ATAKOY")
    private val ATAKOY_SIRINEVLER = station("ST_ATAKOY_SIRINEVLER")
    private val ATALAR = station("ST_ATALAR")
    private val ATATURK_HAVALIMANI = station("ST_ATATURK_HAVALIMANI")
    private val ATATURK_MAHALLESI = station("ST_ATATURK_MAHALLESI")
    private val ATATURK_OTO_SANAYI = station("ST_ATATURK_OTO_SANAYI")
    private val AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU = station("ST_AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU")
    private val AYDINTEPE = station("ST_AYDINTEPE")
    private val AYRILIK_CESMESI = station("ST_AYRILIK_CESMESI")
    private val AYSEKADIN = station("ST_AYSEKADIN")
    private val AYVANSARAY = station("ST_AYVANSARAY")
    private val AYVANSARAY_EYUPSULTAN = station("ST_AYVANSARAY_EYUPSULTAN")
    private val BAGCILAR_MEYDAN = station("ST_BAGCILAR_MEYDAN")
    private val BAGLARBASI = station("ST_BAGLARBASI")
    private val BAHARIYE = station("ST_BAHARIYE")
    private val BAHCELIEVLER = station("ST_BAHCELIEVLER")
    private val BAHCESEHIR = station("ST_BAHCESEHIR")
    private val BAKIRKOY = station("ST_BAKIRKOY")
    private val BAKIRKOY_INCIRLI = station("ST_BAKIRKOY_INCIRLI")
    private val BAKIRKOY_SAHIL = station("ST_BAKIRKOY_SAHIL")
    private val BALAT = station("ST_BALAT")
    private val BASAK = station("ST_BASAK")
    private val BASAKSEHIR_METROKENT = station("ST_BASAKSEHIR_METROKENT")
    private val BASAK_KONUTLARI = station("ST_BASAK_KONUTLARI")
    private val BAYRAMPASA_MALTEPE = station("ST_BAYRAMPASA_MALTEPE")
    private val BESYOL = station("ST_BESYOL")
    private val BEYAZIT_KAPALICARSI = station("ST_BEYAZIT_KAPALICARSI")
    private val BEYKENT = station("ST_BEYKENT")
    private val BEYLIKDUZU_BELEDIYESI = station("ST_BEYLIKDUZU_BELEDIYESI")
    private val BEYLIKDUZU_SON_DURAK = station("ST_BEYLIKDUZU_SON_DURAK")
    private val BOGAZICI_UNIVERSITESI_HISARUSTU = station("ST_BOGAZICI_UNIVERSITESI_HISARUSTU")
    private val BOSNA_CUKURCESME = station("ST_BOSNA_CUKURCESME")
    private val BOSTANCI = station("ST_BOSTANCI")
    private val BULGURLU = station("ST_BULGURLU")
    private val BURHANIYE = station("ST_BURHANIYE")
    private val CAGLAYAN = station("ST_CAGLAYAN")
    private val CAKMAK = station("ST_CAKMAK")
    private val CANKURTARAN = station("ST_CANKURTARAN")
    private val CARSI = station("ST_CARSI")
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
    private val CIRCIR = station("ST_CIRCIR")
    private val CIRCIR_MAHALLESI = station("ST_CIRCIR_MAHALLESI")
    private val COBANCESME = station("ST_COBANCESME")
    private val CUMHURIYET_MAHALLESI = station("ST_CUMHURIYET_MAHALLESI")
    private val DAMGA_SOKAK = station("ST_DAMGA_SOKAK")
    private val DARICA = station("ST_DARICA")
    private val DARULACEZE_PERPA = station("ST_DARULACEZE_PERPA")
    private val DARUSSAFAKA = station("ST_DARUSSAFAKA")
    private val DAVUTPASA_YTU = station("ST_DAVUTPASA_YTU")
    private val DEMIRKAPI = station("ST_DEMIRKAPI")
    private val DOGU_SANAYI = station("ST_DOGU_SANAYI")
    private val DTM_ISTANBUL_FUAR_MERKEZI = station("ST_DTM_ISTANBUL_FUAR_MERKEZI")
    private val DUDULLU = station("ST_DUDULLU")
    private val EDIRNEKAPI = station("ST_EDIRNEKAPI")
    private val EMINONU = station("ST_EMINONU")
    private val EMIN_ALI_PASA = station("ST_EMIN_ALI_PASA")
    private val EMNIYET_FATIH = station("ST_EMNIYET_FATIH")
    private val ERENKOY = station("ST_ERENKOY")
    private val ESENKENT = station("ST_ESENKENT")
    private val ESENLER = station("ST_ESENLER")
    private val ETILER = station("ST_ETILER")
    private val EYUPSULTAN_TELEFERIK = station("ST_EYUPSULTAN_TELEFERIK")
    private val FATIH = station("ST_FATIH")
    private val FENER = station("ST_FENER")
    private val FENERTEPE = station("ST_FENERTEPE")
    private val FENERYOLU = station("ST_FENERYOLU")
    private val FESHANE = station("ST_FESHANE")
    private val FETIHKAPI = station("ST_FETIHKAPI")
    private val FEVZI_CAKMAK_HASTANE = station("ST_FEVZI_CAKMAK_HASTANE")
    private val FIKIRTEPE = station("ST_FIKIRTEPE")
    private val FINDIKLI_MIMAR_SINAN_UNIVERSITESI = station("ST_FINDIKLI_MIMAR_SINAN_UNIVERSITESI")
    private val FISTIKAGACI = station("ST_FISTIKAGACI")
    private val FLORYA = station("ST_FLORYA")
    private val FLORYA_AKVARYUM = station("ST_FLORYA_AKVARYUM")
    private val FULYA = station("ST_FULYA")
    private val GAYRETTEPE = station("ST_GAYRETTEPE")
    private val GEBZE = station("ST_GEBZE")
    private val GOKTURK = station("ST_GOKTURK")
    private val GOZTEPE = station("ST_GOZTEPE")
    private val GOZTEPE_MAHALLESI = station("ST_GOZTEPE_MAHALLESI")
    private val GULHANE = station("ST_GULHANE")
    private val GULSUYU = station("ST_GULSUYU")
    private val GUNGOREN = station("ST_GUNGOREN")
    private val GUZELYALI = station("ST_GUZELYALI")
    private val GUZELYURT = station("ST_GUZELYURT")
    private val HACIOSMAN = station("ST_HACIOSMAN")
    private val HADIMKOY = station("ST_HADIMKOY")
    private val HALIC = station("ST_HALIC")
    private val HALICIOGLU = station("ST_HALICIOGLU")
    private val HALKALI = station("ST_HALKALI")
    private val HALKALI_CADDESI = station("ST_HALKALI_CADDESI")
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
    private val ILKYUVA = station("ST_ILKYUVA")
    private val IMAM_HATIP_LISESI = station("ST_IMAM_HATIP_LISESI")
    private val IMES = station("ST_IMES")
    private val INCIRLI = station("ST_INCIRLI")
    private val ISKELE_CAMII = station("ST_ISKELE_CAMII")
    private val ISPARTAKULE = station("ST_ISPARTAKULE")
    private val ISTANBUL_HAVALIMANI = station("ST_ISTANBUL_HAVALIMANI")
    private val ISTOC = station("ST_ISTOC")
    private val ITU_AYAZAGA = station("ST_ITU_AYAZAGA")
    private val KABATAS = station("ST_KABATAS")
    private val KADIKOY = station("ST_KADIKOY")
    private val KADIKOY_IDO = station("ST_KADIKOY_IDO")
    private val KAGITHANE = station("ST_KAGITHANE")
    private val KARADENIZ = station("ST_KARADENIZ")
    private val KARADENIZ_MAHALLESI = station("ST_KARADENIZ_MAHALLESI")
    private val KARAKOY = station("ST_KARAKOY")
    private val KARGO_TERMINALI = station("ST_KARGO_TERMINALI")
    private val KARTAL = station("ST_KARTAL")
    private val KAYASEHIR_MERKEZ = station("ST_KAYASEHIR_MERKEZ")
    private val KAYISDAGI = station("ST_KAYISDAGI")
    private val KAYNARCA = station("ST_KAYNARCA")
    private val KAZIM_KARABEKIR = station("ST_KAZIM_KARABEKIR")
    private val KAZLICESME = station("ST_KAZLICESME")
    private val KEMERBURGAZ = station("ST_KEMERBURGAZ")
    private val KILISE = station("ST_KILISE")
    private val KIRAZLI = station("ST_KIRAZLI")
    private val KISIKLI = station("ST_KISIKLI")
    private val KOCAMUSTAFAPASA = station("ST_KOCAMUSTAFAPASA")
    private val KOCATEPE = station("ST_KOCATEPE")
    private val KOZYATAGI = station("ST_KOZYATAGI")
    private val KUCUKBAKKALKOY = station("ST_KUCUKBAKKALKOY")
    private val KUCUKCEKMECE = station("ST_KUCUKCEKMECE")
    private val KUCUKPAZAR = station("ST_KUCUKPAZAR")
    private val KUCUKYALI = station("ST_KUCUKYALI")
    private val KUMKAPI = station("ST_KUMKAPI")
    private val KURTKOY = station("ST_KURTKOY")
    private val LALELI_ISTANBUL_UNIVERSITESI = station("ST_LALELI_ISTANBUL_UNIVERSITESI")
    private val LEVENT = station("ST_LEVENT")
    private val MACKA = station("ST_MACKA")
    private val MAHMUTBEY = station("ST_MAHMUTBEY")
    private val MALTEPE = station("ST_MALTEPE")
    private val MASKO = station("ST_MASKO")
    private val MECIDIYEKOY = station("ST_MECIDIYEKOY")
    private val MECLIS = station("ST_MECLIS")
    private val MEHMET_AKIF = station("ST_MEHMET_AKIF")
    private val MENDERES = station("ST_MENDERES")
    private val MERKEZEFENDI = station("ST_MERKEZEFENDI")
    private val MERTER = station("ST_MERTER")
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
    private val PENDIK = station("ST_PENDIK")
    private val PIERRE_LOTI = station("ST_PIERRE_LOTI")
    private val RAMI = station("ST_RAMI")
    private val SAADETDERE_MAHALLESI = station("ST_SAADETDERE_MAHALLESI")
    private val SABIHA_GOKCEN_HAVALIMANI = station("ST_SABIHA_GOKCEN_HAVALIMANI")
    private val SAGMALCILAR = station("ST_SAGMALCILAR")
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
    private val SISHANE = station("ST_SISHANE")
    private val SISLI_MECIDIYEKOY = station("ST_SISLI_MECIDIYEKOY")
    private val SITELER = station("ST_SITELER")
    private val SOGANLI = station("ST_SOGANLI")
    private val SOGANLIK = station("ST_SOGANLIK")
    private val SOGUTLUCESME = station("ST_SOGUTLUCESME")
    private val SUADIYE = station("ST_SUADIYE")
    private val SUKRUBEY = station("ST_SUKRUBEY")
    private val SULTANAHMET = station("ST_SULTANAHMET")
    private val SULTANBEYLI = station("ST_SULTANBEYLI")
    private val SULTANCIFTLIGI = station("ST_SULTANCIFTLIGI")
    private val SUREYYAPASA = station("ST_SUREYYAPASA")
    private val TAKSIM = station("ST_TAKSIM")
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
    private val TOPLU_KONUTLAR = station("ST_TOPLU_KONUTLAR")
    private val TURGUT_OZAL = station("ST_TURGUT_OZAL")
    private val TUZLA = station("ST_TUZLA")
    private val UCYUZLU = station("ST_UCYUZLU")
    private val ULUYOL_BEREC = station("ST_ULUYOL_BEREC")
    private val UMRANIYE = station("ST_UMRANIYE")
    private val UNALAN = station("ST_UNALAN")
    private val UNIVERSITE = station("ST_UNIVERSITE")
    private val USKUDAR = station("ST_USKUDAR")
    private val UZUNCAYIR = station("ST_UZUNCAYIR")
    private val VATAN = station("ST_VATAN")
    private val VATAN_CADDESI = station("ST_VATAN_CADDESI")
    private val VEYSEL_KARANI = station("ST_VEYSEL_KARANI")
    private val VEYSEL_KARANI_AKSEMSETTIN = station("ST_VEYSEL_KARANI_AKSEMSETTIN")
    private val VEZNECILER_ISTANBUL_UNIVERSITESI = station("ST_VEZNECILER_ISTANBUL_UNIVERSITESI")
    private val YAKACIK_ADNAN_KAHVECI = station("ST_YAKACIK_ADNAN_KAHVECI")
    private val YAMANEVLER = station("ST_YAMANEVLER")
    private val YAVUZ_SELIM = station("ST_YAVUZ_SELIM")
    private val YAYALAR_SEYHLI = station("ST_YAYALAR_SEYHLI")
    private val YEDIKULE = station("ST_YEDIKULE")
    private val YENIBOSNA = station("ST_YENIBOSNA")
    private val YENIKAPI = station("ST_YENIKAPI")
    private val YENIMAHALLE = station("ST_YENIMAHALLE")
    private val YENIMAHALLE_M3 = station("ST_YENIMAHALLE_M3")
    private val YENIMAHALLE_M7 = station("ST_YENIMAHALLE_M7")
    private val YENISAHRA = station("ST_YENISAHRA")
    private val YESILKOY = station("ST_YESILKOY")
    private val YESILPINAR = station("ST_YESILPINAR")
    private val YESILYURT = station("ST_YESILYURT")
    private val YILDIZ = station("ST_YILDIZ")
    private val YILDIZTEPE = station("ST_YILDIZTEPE")
    private val YUNUS = station("ST_YUNUS")
    private val YUSUFPASA = station("ST_YUSUFPASA")
    private val ZEYTINBURNU = station("ST_ZEYTINBURNU")
    private val ZINCIRLIKUYU = station("ST_ZINCIRLIKUYU")
    private val ZIYA_GOKALP_MAHALLESI = station("ST_ZIYA_GOKALP_MAHALLESI")
    private val BEYOGLU_TUNEL = station("ST_BEYOGLU_TUNEL")
    private val SEYRANTEPE_F3 = station("ST_SEYRANTEPE_F3")
    private val VADISTANBUL = station("ST_VADISTANBUL")

    val metroLines = listOf(
        RailLine("M1A", "Yenikapı - Atatürk Havalimanı", TransportType.METRO, "#E30613", listOf(YENIKAPI, AKSARAY, EMNIYET_FATIH, TOPKAPI_ULUBATLI, BAYRAMPASA_MALTEPE, SAGMALCILAR, KOCATEPE, OTOGAR, TERAZIDERE, DAVUTPASA_YTU, MERTER, ZEYTINBURNU, BAKIRKOY_INCIRLI, BAHCELIEVLER, ATAKOY_SIRINEVLER, YENIBOSNA, DTM_ISTANBUL_FUAR_MERKEZI, ATATURK_HAVALIMANI), hasNightService = true),
        RailLine("M1B", "Yenikapı - Kirazlı", TransportType.METRO, "#E30613", listOf(YENIKAPI, AKSARAY, EMNIYET_FATIH, TOPKAPI_ULUBATLI, BAYRAMPASA_MALTEPE, SAGMALCILAR, KOCATEPE, OTOGAR, ESENLER, MENDERES, UCYUZLU, BAGCILAR_MEYDAN, KIRAZLI), hasNightService = true),
        RailLine("M2", "Yenikapı - Hacıosman", TransportType.METRO, "#009640", listOf(YENIKAPI, VEZNECILER_ISTANBUL_UNIVERSITESI, HALIC, SISHANE, TAKSIM, OSMANBEY, SISLI_MECIDIYEKOY, GAYRETTEPE, LEVENT, S_4_LEVENT, SANAYI_MAHALLESI, SEYRANTEPE, ITU_AYAZAGA, ATATURK_OTO_SANAYI, DARUSSAFAKA, HACIOSMAN), hasNightService = true),
        RailLine("M3", "Bakırköy Sahil - Kayaşehir Merkez", TransportType.METRO, "#00A3E0", listOf(BAKIRKOY_SAHIL, OZGURLUK_MEYDANI, INCIRLI, HAZNEDAR, ILKYUVA, YILDIZTEPE, MOLLA_GURANI, KIRAZLI, YENIMAHALLE_M3, MAHMUTBEY, ISTOC, IKITELLI_SANAYI, TURGUT_OZAL, SITELER, BASAK_KONUTLARI, BASAKSEHIR_METROKENT, ONURKENT, SEHIR_HASTANESI, TOPLU_KONUTLAR, KAYASEHIR_MERKEZ)),
        RailLine("M4", "Kadıköy - Sabiha Gökçen Havalimanı", TransportType.METRO, "#E4007D", listOf(KADIKOY, AYRILIK_CESMESI, ACIBADEM, UNALAN, GOZTEPE, YENISAHRA, KOZYATAGI, BOSTANCI, KUCUKYALI, MALTEPE, HUZUREVI, GULSUYU, ESENKENT, HASTANE_ADLIYE, SOGANLIK, KARTAL, YAKACIK_ADNAN_KAHVECI, PENDIK, TAVSANTEPE, FEVZI_CAKMAK_HASTANE, YAYALAR_SEYHLI, KURTKOY, SABIHA_GOKCEN_HAVALIMANI), hasNightService = true),
        RailLine("M5", "Üsküdar - Sultanbeyli", TransportType.METRO, "#8E44AD", listOf(USKUDAR, FISTIKAGACI, BAGLARBASI, ALTUNIZADE, KISIKLI, BULGURLU, UMRANIYE, CARSI, YAMANEVLER, CAKMAK, IHLAMURKUYU, ALTINSEHIR, IMAM_HATIP_LISESI, DUDULLU, NECIP_FAZIL, CEKMEKOY, MECLIS, SARIGAZI, SANCAKTEPE_SEHIR_HASTANESI, SANCAKTEPE, SAMANDIRA_MERKEZ, VEYSEL_KARANI, HASANPASA, SULTANBEYLI), hasNightService = true),
        RailLine("M6", "Levent - Boğaziçi Ü./Hisarüstü", TransportType.METRO, "#A569BD", listOf(LEVENT, NISPETIYE, ETILER, BOGAZICI_UNIVERSITESI_HISARUSTU), hasNightService = true),
        RailLine("M7", "Yıldız - Mahmutbey", TransportType.METRO, "#FF7F00", listOf(YILDIZ, FULYA, SISLI_MECIDIYEKOY, CAGLAYAN, KAGITHANE, NURTEPE, ALIBEYKOY, CIRCIR_MAHALLESI, VEYSEL_KARANI_AKSEMSETTIN, YESILPINAR, KAZIM_KARABEKIR, YENIMAHALLE_M7, KARADENIZ_MAHALLESI, TEKSTILKENT_GIYIMKENT, ORUC_REIS, GOZTEPE_MAHALLESI, MAHMUTBEY), hasNightService = true),
        RailLine("M8", "Bostancı - Parseller", TransportType.METRO, "#00A19A", listOf(BOSTANCI, EMIN_ALI_PASA, AYSEKADIN, KOZYATAGI, KUCUKBAKKALKOY, ICERENKOY, KAYISDAGI, MEVLANA, IMES, MODOKO_KEYAP, DUDULLU, HUZUR, PARSELLER)),
        RailLine("M9", "Ataköy - Olimpiyat", TransportType.METRO, "#F4A900", listOf(ATAKOY, YENIBOSNA, COBANCESME, S_29_EKIM_CUMHURIYET, DOGU_SANAYI, MIMAR_SINAN, S_15_TEMMUZ, HALKALI_CADDESI, ATATURK_MAHALLESI, BAHARIYE, MASKO, IKITELLI_SANAYI, ZIYA_GOKALP_MAHALLESI, OLIMPIYAT)),
        RailLine("M11", "Gayrettepe - İstanbul Havalimanı - Arnavutköy", TransportType.METRO, "#9B2335", listOf(GAYRETTEPE, KAGITHANE, HASDAL, KEMERBURGAZ, GOKTURK, IHSANIYE, ISTANBUL_HAVALIMANI, KARGO_TERMINALI, TASOLUK, ARNAVUTKOY), description = "M11 adı ve işletme dizisi için Metro İstanbul/TCDD tarafından kullanılan güncel işletme adları esas alındı."),
    )

    val tramLines = listOf(
        RailLine("T1", "Kabataş - Bağcılar", TransportType.TRAM, "#003399", listOf(KABATAS, FINDIKLI_MIMAR_SINAN_UNIVERSITESI, TOPHANE, KARAKOY, EMINONU, SIRKECI, GULHANE, SULTANAHMET, CEMBERLITAS, BEYAZIT_KAPALICARSI, LALELI_ISTANBUL_UNIVERSITESI, AKSARAY, YUSUFPASA, TOPKAPI, PAZARTEKKE, CEVIZLIBAG_AOY, MERKEZEFENDI, MITHATPASA, AKSEMSETTIN, SEYITNIZAM_AKSEMSETTIN, ZEYTINBURNU, MEHMET_AKIF, MERTER_TEKSTIL_MERKEZI, GUNGOREN, HAZNEDAR, ILKYUVA, YAVUZ_SELIM, SOGANLI, AKINCILAR, BAGCILAR_MEYDAN)),
        RailLine("T3", "Kadıköy - Moda", TransportType.TRAM, "#D81B60", listOf(KADIKOY_IDO, ISKELE_CAMII, CARSI, ALTIYOL, BAHARIYE, KILISE, MODA_ILKOKULU, MODA_CADDESI, MUHURDAR, DAMGA_SOKAK)),
        RailLine("T4", "Topkapı - Mescid-i Selam", TransportType.TRAM, "#7E57C2", listOf(TOPKAPI, VATAN, FETIHKAPI, TOPCULAR, RAMI, ULUYOL_BEREC, SAGMALCILAR, BOSNA_CUKURCESME, ALI_FUAT_BASGIL, TASKOPRU, KARADENIZ, YENIMAHALLE, DEMIRKAPI, SEHITLIK, EDIRNEKAPI, VATAN_CADDESI, FENERTEPE, SULTANCIFTLIGI, CEBECI, MESCID_I_SELAM)),
        RailLine("T5", "Eminönü - Alibeyköy Cep Otogarı", TransportType.TRAM, "#009688", listOf(EMINONU, KUCUKPAZAR, CIBALI, FENER, BALAT, AYVANSARAY, FESHANE, EYUPSULTAN_TELEFERIK, SILAHTARAGA_MAHALLESI, UNIVERSITE, ALIBEYKOY_MERKEZ, CIRCIR, VEYSEL_KARANI, ALIBEYKOY_CEP_OTOGARI)),
        RailLine("T6", "Sirkeci - Kazlıçeşme", TransportType.TRAM, "#C0392B", listOf(SIRKECI, CANKURTARAN, KUMKAPI, YENIKAPI, KOCAMUSTAFAPASA, YEDIKULE, KAZLICESME)),
    )

    val funicularLines = listOf(
        RailLine("F1", "Taksim - Kabataş Füniküler", TransportType.FUNICULAR, "#F39C12", listOf(TAKSIM, KABATAS)),
        RailLine("F2", "Karaköy - Beyoğlu Tarihi Tünel", TransportType.FUNICULAR, "#795548", listOf(KARAKOY, BEYOGLU_TUNEL)),
        RailLine("F3", "Seyrantepe - Vadistanbul Füniküler", TransportType.FUNICULAR, "#607D8B", listOf(SEYRANTEPE_F3, VADISTANBUL),),
        RailLine("F4", "Boğaziçi Ü./Hisarüstü - Aşiyan Füniküler", TransportType.FUNICULAR, "#6C5CE7", listOf(BOGAZICI_UNIVERSITESI_HISARUSTU, ASIYAN)),
    )

    val cableCarLines = listOf(
        RailLine("TF1", "Maçka - Taşkışla Teleferik", TransportType.CABLE_CAR, "#9C27B0", listOf(MACKA, TASKISLA)),
        RailLine("TF2", "Eyüpsultan - Pierre Loti Teleferik", TransportType.CABLE_CAR, "#FF5722", listOf(EYUPSULTAN_TELEFERIK, PIERRE_LOTI)),
    )

    val suburbanLines = listOf(
        RailLine("B1", "Marmaray (Halkalı - Gebze)", TransportType.SUBURBAN, "#0072CE", listOf(HALKALI, MUSTAFA_KEMAL, KUCUKCEKMECE, FLORYA_AKVARYUM, FLORYA, YESILKOY, YESILYURT, ATAKOY, BAKIRKOY, YENIMAHALLE, ZEYTINBURNU, KAZLICESME, YENIKAPI, SIRKECI, USKUDAR, AYRILIK_CESMESI, SOGUTLUCESME, FENERYOLU, GOZTEPE, ERENKOY, SUADIYE, BOSTANCI, KUCUKYALI, IDEALTEPE, SUREYYAPASA, MALTEPE, CEVIZLI, ATALAR, BASAK, KARTAL, YUNUS, PENDIK, KAYNARCA, TERSANE, GUZELYALI, AYDINTEPE, ICMELER, TUZLA, CAYIROVA, FATIH, OSMANGAZI, DARICA, GEBZE)),
        RailLine("B2", "Halkalı - Bahçeşehir Banliyö", TransportType.SUBURBAN, "#00838F", listOf(HALKALI, ATAKENT, ISPARTAKULE, BAHCESEHIR)),
    )

    val metrobusLines = listOf(
        RailLine("METROBUS", "Metrobüs (Beylikdüzü - Söğütlüçeşme)", TransportType.METROBUS, "#8E44AD", listOf(BEYLIKDUZU_SON_DURAK, HADIMKOY, CUMHURIYET_MAHALLESI, BEYLIKDUZU_BELEDIYESI, BEYKENT, GUZELYURT, HARAMIDERE, HARAMIDERE_SANAYI, SAADETDERE_MAHALLESI, MUSTAFA_KEMALPASA, CIHANGIR_UNIVERSITE_MAHALLESI, AVCILAR_MERKEZ_UNIVERSITE_KAMPUSU, SUKRUBEY, IBB_SOSYAL_TESISLER, KUCUKCEKMECE, CENNET_MAHALLESI, FLORYA, BESYOL, SEFAKOY, YENIBOSNA, SIRINEVLER, BAHCELIEVLER, INCIRLI, ZEYTINBURNU, MERTER, CEVIZLIBAG, TOPKAPI, BAYRAMPASA_MALTEPE, EDIRNEKAPI, AYVANSARAY_EYUPSULTAN, HALICIOGLU, OKMEYDANI, DARULACEZE_PERPA, OKMEYDANI_HASTANE, CAGLAYAN, MECIDIYEKOY, ZINCIRLIKUYU, S_15_TEMMUZ_SEHITLER_KOPRUSU, BURHANIYE, ALTUNIZADE, ACIBADEM, UZUNCAYIR, FIKIRTEPE, SOGUTLUCESME), is24HourEveryday = true),
    )

    val allStations = stationById.values.toList()

    val allLines = metroLines + tramLines + funicularLines + cableCarLines + suburbanLines + metrobusLines
}