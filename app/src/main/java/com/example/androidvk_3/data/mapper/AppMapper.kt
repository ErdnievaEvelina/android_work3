package com.example.androidvk_3.data.mapper


import com.example.androidvk_3.data.dto.AppDto
import com.example.androidvk_3.domain.model.App

class AppMapper {
    fun mapToDomain(dto: AppDto): App {
        return App(
            id = dto.id,
            name = dto.name,
            description = dto.description,
            category = dto.category,
            iconRes = dto.iconRes
        )
    }

    fun mapToDomainList(dtos: List<AppDto>): List<App> {
        return dtos.map { mapToDomain(it) }
    }

    fun mapToDto(domain: App): AppDto {
        return AppDto(
            id = domain.id,
            name = domain.name,
            description = domain.description,
            category = domain.category,
            iconRes = domain.iconRes,
            version = null,
            size = null,
            downloads = null
        )
    }
}