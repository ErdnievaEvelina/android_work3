package com.example.androidvk_3.data.datasource

import com.example.androidvk_3.R
import com.example.androidvk_3.data.dto.AppDto

class LocalAppDataSource {
    fun getApps(): List<AppDto> {
        return listOf(
            AppDto(
                id = 1,
                name = "СберБанк Онлайн – с Салютом",
                description = "Больше чем банк",
                category = "Финансы",
                iconRes = R.drawable.ic_sber,
                version = "14.5.0",
                size = "120 MB",
                downloads = "50M+"
            ),
            AppDto(
                id = 2,
                name = "Яндекс.Браузер — с Алисой",
                description = "Быстрый и безопасный браузер",
                category = "Инструменты",
                iconRes = R.drawable.ic_browers,
                version = "22.9.0",
                size = "85 MB",
                downloads = "100M+"
            ),
            AppDto(
                id = 3,
                name = "Почта Mail.ru",
                description = "Почтовый клиент для любых ящиков",
                category = "Инструменты",
                iconRes = R.drawable.ic_mail,
                version = "6.15.0",
                size = "45 MB",
                downloads = "30M+"
            ),
            AppDto(
                id = 4,
                name = "Яндекс Навигатор",
                description = "Парковки и заправки – по пути",
                category = "Транспорт",
                iconRes = R.drawable.ic_navigator,
                version = "10.2.0",
                size = "95 MB",
                downloads = "50M+"
            ),
            AppDto(
                id = 5,
                name = "Мой МТС",
                description = "Мой МТС — центр экосистемы МТС",
                category = "Инструменты",
                iconRes = R.drawable.ic_mtc,
                version = "8.4.1",
                size = "70 MB",
                downloads = "20M+"
            ),
            AppDto(
                id = 6,
                name = "Яндекс — с Алисой",
                description = "Яндекс — поиск всегда под рукой",
                category = "Инструменты",
                iconRes = R.drawable.ic_alice,
                version = "22.9.0",
                size = "60 MB",
                downloads = "100M+"
            )
        )
    }
}