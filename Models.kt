package com.mushiraw.yemetal.model

import kotlinx.serialization.Serializable

@Serializable
data class AppData(
    val appInfo: AppInfo,
    val modules: List<Module>,
    val redFlagsChecklist: List<ChecklistItem>,
    val digitalPledges: List<ChecklistItem>,
    val fiveLoveLanguages: List<LoveLanguage>
)

@Serializable
data class AppInfo(
    val title: String,
    val subtitle: String,
    val version: String,
    val language: String,
    val introduction: Introduction
)

@Serializable
data class Introduction(
    val greeting: String,
    val welcome: String,
    val purpose: String,
    val coreTheme: String
)

@Serializable
data class Module(
    val moduleId: String,
    val order: Int,
    val title: String,
    val subtitle: String,
    val lessons: List<Lesson>
)

@Serializable
data class Lesson(
    val lessonId: String,
    val title: String,
    val verses: List<String>,
    val body: String,
    val action: String,
    val question: String,
    val audience: List<String>
)

@Serializable
data class ChecklistItem(
    val id: String,
    val text: String
)

@Serializable
data class LoveLanguage(
    val id: String,
    val order: Int,
    val title_am: String,
    val title_en: String,
    val description: String,
    val premarital_examples: List<String>,
    val caution: String
)
