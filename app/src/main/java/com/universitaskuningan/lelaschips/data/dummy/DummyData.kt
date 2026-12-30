package com.universitaskuningan.lelaschips.data.dummy

import com.universitaskuningan.lelaschips.data.model.*

object DummyData {
    val products = listOf(
        Product(
            id = "prod_1",
            name = "Keripik Singkong Pedas",
            category = "Singkong",
            subtitle = "Pedas dan Cabai",
            weight = "200gr",
            price = 16500,
            originalPrice = 20000,
            discountPercent = 18,
            rating = 4.8,
            soldCount = "1.2rb+",
            stock = 150,
            badge = "BEST SELLER",
            description = "Nikmati sensasi kerenyahan tiada tanding dari Lela's Chips. Dibuat dari singkong pilihan berkualitas tinggi yang diiris tipis secara presisi untuk menghasilkan tekstur yang sangat renyah.\n\nDibalut dengan bumbu balado pedas autentik racikan rahasia keluarga, menghadirkan perpaduan rasa pedas yang pas, sedikit manis, dan aroma rempah yang menggoda selera.",
            specification = "• Berat Bersih: 200 gram\n• Komposisi: Singkong pilihan, cabai merah, bawang putih, gula, garam, minyak nabati\n• Masa Simpan: 6 bulan dalam kemasan tertutup\n• Sertifikasi: Halal MUI & P-IRT",
            imageResName = "img_singkong_pedas"
        ),
        Product(
            id = "prod_2",
            name = "Keripik Talas Keju",
            category = "Talas",
            subtitle = "Manis dan Keju",
            weight = "200gr",
            price = 18500,
            rating = 4.9,
            soldCount = "2rb+",
            stock = 85,
            badge = null,
            description = "Keripik talas renyah dengan taburan bumbu keju premium yang gurih dan sedikit manis. Cocok untuk menemani waktu santai bersama keluarga.",
            specification = "• Berat Bersih: 200 gram\n• Komposisi: Talas segar, bumbu keju cheddar, minyak nabati\n• Masa Simpan: 6 bulan",
            imageResName = "img_talas_keju"
        ),
        Product(
            id = "prod_3",
            name = "Keripik Pisang Matcha",
            category = "Pisang",
            subtitle = "Manis dan Matcha",
            weight = "250gr",
            price = 19000,
            rating = 4.8,
            soldCount = "800+",
            stock = 60,
            badge = null,
            description = "Perpaduan unik keripik pisang kepok pilihan yang renyah dengan balutan cokelat matcha asli yang harum dan tidak terlalu manis.",
            specification = "• Berat Bersih: 250 gram\n• Komposisi: Pisang kepok, bubuk matcha, cokelat putih, minyak nabati",
            imageResName = "img_pisang_matcha"
        ),
        Product(
            id = "prod_4",
            name = "Keripik Talas Seblak",
            category = "Talas",
            subtitle = "Pedas dan Seblak",
            weight = "200gr",
            price = 18000,
            rating = 5.0,
            soldCount = "1.5rb+",
            stock = 120,
            badge = "BARU",
            description = "Sensasi pedas gurih aroma kencur dan daun jeruk khas seblak Bandung berpadu dengan renyahnya keripik talas pilihan.",
            specification = "• Berat Bersih: 200 gram\n• Komposisi: Talas, cabai rawit, kencur, daun jeruk, bawang putih",
            imageResName = "img_talas_seblak"
        ),
        Product(
            id = "prod_5",
            name = "Keripik Talas Balado",
            category = "Talas",
            subtitle = "Pedas Manis dan Balado",
            weight = "200gr",
            price = 17500,
            rating = 4.7,
            soldCount = "950+",
            stock = 90,
            badge = null,
            description = "Keripik talas dengan bumbu balado khas Nusantara yang pedas manis dan bikin nagih di setiap gigitan.",
            specification = "• Berat Bersih: 200 gram\n• Komposisi: Talas, bumbu balado tradisional",
            imageResName = "img_talas_balado"
        ),
        Product(
            id = "prod_6",
            name = "Keripik Pisang Strawberry",
            category = "Pisang",
            subtitle = "Manis dan Strawberry",
            weight = "250gr",
            price = 19000,
            rating = 4.9,
            soldCount = "1.1rb+",
            stock = 75,
            badge = null,
            description = "Keripik pisang renyah berlapis glasir rasa stroberi segar yang manis dan lembut.",
            specification = "• Berat Bersih: 250 gram\n• Komposisi: Pisang kepok, pasta stroberi, susu",
            imageResName = "img_pisang_strawberry"
        ),
        Product(
            id = "prod_7",
            name = "Keripik Singkong Original",
            category = "Singkong",
            subtitle = "Gurih Asin Klasik",
            weight = "200gr",
            price = 16500,
            rating = 4.9,
            soldCount = "3rb+",
            stock = 200,
            badge = null,
            description = "Rasa klasik sejak 1988. Singkong pilihan dengan bumbu bawang putih dan garam gurih alami tanpa pengawet buatan.",
            specification = "• Berat Bersih: 200 gram\n• Komposisi: Singkong, bawang putih, garam",
            imageResName = "img_singkong_original"
        )
    )

    val addresses = listOf(
        Address(
            id = "addr_1",
            recipientName = "Budi Santoso",
            label = "Kantor",
            phoneNumber = "0812-3456-7890",
            fullAddress = "Jl. Pramuka No. 45, RT 05/RW 02, Kel. Cijoho, Kec. Kuningan, Kab. Kuningan, Jawa Barat 11480",
            isPrimary = true
        ),
        Address(
            id = "addr_2",
            recipientName = "Siti Aminah",
            label = "Rumah",
            phoneNumber = "0813-9876-5432",
            fullAddress = "Perumahan Griya Asri Blok B2 No. 10, Kel. Cigadung, Kec. Cigugur, Kab. Kuningan, Jawa Barat 45552",
            isPrimary = false
        )
    )

    val notifications = listOf(
        NotificationItem(
            id = "notif_1",
            type = NotificationType.ORDER_SUCCESS,
            title = "Pesanan Berhasil!",
            message = "Pesanan kamu berhasil dibuat. Silakan cek detail pesanan untuk informasi selanjutnya.",
            time = "Baru saja",
            isRead = false
        ),
        NotificationItem(
            id = "notif_2",
            type = NotificationType.PAYMENT_SUCCESS,
            title = "Pembayaran Berhasil",
            message = "Pembayaran pesanan kamu telah berhasil dikonfirmasi.",
            time = "15 menit lalu",
            isRead = false
        ),
        NotificationItem(
            id = "notif_3",
            type = NotificationType.ORDER_SHIPPED,
            title = "Pesanan Sedang Dikirim",
            message = "Pesanan kamu sudah dikirim dan sedang dalam perjalanan menuju alamat tujuan.",
            time = "2 jam lalu",
            isRead = true
        ),
        NotificationItem(
            id = "notif_4",
            type = NotificationType.PROMO,
            title = "Promo Spesial Lela's Chips!",
            message = "Nikmati diskon spesial untuk berbagai produk keripik pilihan.",
            time = "Kemarin, 10:00",
            isRead = true
        )
    )
}