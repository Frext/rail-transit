package com.furkanusul.railmap.data

import com.furkanusul.railmap.domain.model.RailLine
import com.furkanusul.railmap.domain.model.Station
import com.furkanusul.railmap.domain.model.TransportType

object IstanbulRailData {

    // Key Station Definitions with Coordinates
    val yenikapi = Station("ST_YENIKAPI", "Yenikapı", 41.0053, 28.9506, listOf("M1A", "M1B", "M2", "B1"), isTransferHub = true, district = "Fatih")
    val taksim = Station("ST_TAKSIM", "Taksim", 41.0369, 28.9858, listOf("M2", "F1"), isTransferHub = true, district = "Beyoğlu")
    val mecidiyekoy = Station("ST_MECIDIYEKOY", "Şişli - Mecidiyeköy", 41.0664, 28.9934, listOf("M2", "M7", "METROBUS"), isTransferHub = true, district = "Şişli")
    val levent = Station("ST_LEVENT", "Levent", 41.0782, 29.0118, listOf("M2", "M6"), isTransferHub = true, district = "Beşiktaş")
    val gayrettepe = Station("ST_GAYRETTEPE", "Gayrettepe", 41.0689, 29.0069, listOf("M2", "M11", "METROBUS"), isTransferHub = true, district = "Şişli")
    val haciosman = Station("ST_HACIOSMAN", "Hacıosman", 41.1396, 29.0229, listOf("M2"), district = "Sarıyer")
    val otogar = Station("ST_OTOGAR", "Otogar", 41.0397, 28.8942, listOf("M1A", "M1B"), isTransferHub = true, district = "Bayrampaşa")
    val ataturk_havalimani = Station("ST_ATH", "Atatürk Havalimanı", 40.9781, 28.8214, listOf("M1A"), district = "Bakırköy")
    val kirazli = Station("ST_KIRAZLI", "Kirazlı", 41.0326, 28.8415, listOf("M1B", "M3"), isTransferHub = true, district = "Bağcılar")
    val kadikoy = Station("ST_KADIKOY", "Kadıköy", 40.9904, 29.0239, listOf("M4", "T3"), isTransferHub = true, district = "Kadıköy")
    val ayrilik_cesmesi = Station("ST_AYRILIK", "Ayrılık Çeşmesi", 40.9958, 29.0289, listOf("M4", "B1"), isTransferHub = true, district = "Kadıköy")
    val sogutlucesme = Station("ST_SOGUTLUCESME", "Söğütlüçeşme", 40.9917, 29.0375, listOf("B1", "METROBUS"), isTransferHub = true, district = "Kadıköy")
    val sabiha_gokcen = Station("ST_SAW", "Sabiha Gökçen Havalimanı", 40.9068, 29.3105, listOf("M4"), district = "Pendik")
    val uskudar = Station("ST_USKUDAR", "Üsküdar", 41.0267, 29.0053, listOf("M5", "B1"), isTransferHub = true, district = "Üsküdar")
    val altunizade = Station("ST_ALTUNIZADE", "Altunizade", 41.0219, 29.0394, listOf("M5", "METROBUS"), isTransferHub = true, district = "Üsküdar")
    val cekmekoy = Station("ST_CEKMEKOY", "Çekmeköy", 41.0269, 29.1764, listOf("M5"), district = "Çekmeköy")
    val kabatas = Station("ST_KABATAS", "Kabataş", 41.0353, 28.9936, listOf("T1", "F1", "M7"), isTransferHub = true, district = "Beyoğlu")
    val eminonu = Station("ST_EMINONU", "Eminönü", 41.0168, 28.9719, listOf("T1", "T5"), isTransferHub = true, district = "Fatih")
    val sirkeci = Station("ST_SIRKECI", "Sirkeci", 41.0139, 28.9772, listOf("T1", "B1", "T6"), isTransferHub = true, district = "Fatih")
    val kazlicesme = Station("ST_KAZLICESME", "Kazlıçeşme", 40.9912, 28.9157, listOf("B1", "T6"), isTransferHub = true, district = "Zeytinburnu")
    val macka = Station("ST_MACKA", "Maçka", 41.0425, 28.9939, listOf("TF1"), district = "Şişli")
    val taskisla = Station("ST_TASKISLA", "Taşkışla", 41.0411, 28.9897, listOf("TF1"), district = "Şişli")
    val eyupsultan = Station("ST_EYUP", "Eyüpsultan", 41.0481, 28.9347, listOf("T5", "TF2"), isTransferHub = true, district = "Eyüpsultan")
    val piyyer_loti = Station("ST_PIYYER_LOTI", "Piyyer Loti", 41.0536, 28.9333, listOf("TF2"), district = "Eyüpsultan")
    val halkali = Station("ST_HALKALI", "Halkalı", 41.0194, 28.7708, listOf("B1", "B2", "M11"), isTransferHub = true, district = "Küçükçekmece")
    val bahcesehir = Station("ST_BAHCESEHIR", "Bahçeşehir", 41.0658, 28.6942, listOf("B2"), district = "Başakşehir")
    val zincirlikuyu = Station("ST_ZINCIRLIKUYU", "Zincirlikuyu", 41.0694, 29.0097, listOf("METROBUS", "M2"), isTransferHub = true, district = "Beşiktaş")
    val beylikduzu = Station("ST_BEYLIKDUZU", "Beylikdüzü Son Durak", 41.0125, 28.6433, listOf("METROBUS"), district = "Beylikdüzü")
    val istanbul_havalimani = Station("ST_IST_AIRPORT", "İstanbul Havalimanı", 41.2589, 28.7428, listOf("M11"), isTransferHub = true, district = "Arnavutköy")

    val allStations = listOf(
        yenikapi, taksim, mecidiyekoy, levent, gayrettepe, haciosman,
        otogar, ataturk_havalimani, kirazli, kadikoy, ayrilik_cesmesi,
        sogutlucesme, sabiha_gokcen, uskudar, altunizade, cekmekoy,
        kabatas, eminonu, sirkeci, kazlicesme, macka, taskisla,
        eyupsultan, piyyer_loti, halkali, bahcesehir, zincirlikuyu,
        beylikduzu, istanbul_havalimani
    )

    // Lines Definition
    val lines = listOf(
        RailLine("M1A", "Yenikapı - Atatürk Havalimanı", TransportType.METRO, "#E30613", listOf(yenikapi, otogar, ataturk_havalimani), hasNightService = true),
        RailLine("M1B", "Yenikapı - Kirazlı", TransportType.METRO, "#E30613", listOf(yenikapi, otogar, kirazli), hasNightService = true),
        RailLine("M2", "Yenikapı - Hacıosman", TransportType.METRO, "#009640", listOf(yenikapi, taksim, mecidiyekoy, gayrettepe, levent, haciosman), hasNightService = true),
        RailLine("M3", "Bakırköy Sahil - Kayaşehir Merkez", TransportType.METRO, "#00A3E0", listOf(kirazli)),
        RailLine("M4", "Kadıköy - Sabiha Gökçen Havalimanı", TransportType.METRO, "#E4007D", listOf(kadikoy, ayrilik_cesmesi, sabiha_gokcen), hasNightService = true),
        RailLine("M5", "Üsküdar - Çekmeköy", TransportType.METRO, "#8E44AD", listOf(uskudar, altunizade, cekmekoy), hasNightService = true),
        RailLine("M6", "Levent - Boğaziçi Üniv./Hisarüstü", TransportType.METRO, "#A569BD", listOf(levent), hasNightService = true),
        RailLine("M7", "Yıldız - Mahmutbey", TransportType.METRO, "#FF7F00", listOf(kabatas, mecidiyekoy), hasNightService = true),
        RailLine("M11", "Gayrettepe - İstanbul Havalimanı - Halkalı", TransportType.METRO, "#EC7063", listOf(gayrettepe, istanbul_havalimani, halkali)),
        RailLine("T1", "Kabataş - Bağcılar", TransportType.TRAM, "#003399", listOf(kabatas, eminonu, sirkeci)),
        RailLine("T5", "Eminönü - Alibeyköy Cep Otogarı", TransportType.TRAM, "#009688", listOf(eminonu, eyupsultan)),
        RailLine("T6", "Sirkeci - Kazlıçeşme Raylı Sistem", TransportType.TRAM, "#C0392B", listOf(sirkeci, kazlicesme)),
        RailLine("F1", "Taksim - Kabataş Füniküler", TransportType.FUNICULAR, "#F39C12", listOf(taksim, kabatas)),
        RailLine("TF1", "Maçka - Taşkışla Teleferik", TransportType.CABLE_CAR, "#9C27B0", listOf(macka, taskisla)),
        RailLine("TF2", "Eyüp - Piyyer Loti Teleferik", TransportType.CABLE_CAR, "#FF5722", listOf(eyupsultan, piyyer_loti)),
        RailLine("B1", "Marmaray (Halkalı - Gebze)", TransportType.MARMARAY, "#0072CE", listOf(halkali, kazlicesme, yenikapi, sirkeci, uskudar, ayrilik_cesmesi, sogutlucesme)),
        RailLine("B2", "Halkalı - Bahçeşehir Banliyö", TransportType.SUBURBAN, "#00838F", listOf(halkali, bahcesehir)),
        RailLine("METROBUS", "Metrobüs (Söğütlüçeşme - Beylikdüzü)", TransportType.METROBUS, "#8E44AD", listOf(sogutlucesme, zincirlikuyu, mecidiyekoy, beylikduzu), is24HourEveryday = true)
    )
}
