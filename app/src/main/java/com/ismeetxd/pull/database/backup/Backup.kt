package com.ismeetxd.pull.database.backup

import com.ismeetxd.pull.database.objects.CommandTemplate
import com.ismeetxd.pull.database.objects.DownloadedVideoInfo
import com.ismeetxd.pull.database.objects.OptionShortcut
import kotlinx.serialization.Serializable

@Serializable
data class Backup(
    val templates: List<CommandTemplate>? = null,
    val shortcuts: List<OptionShortcut>? = null,
    val downloadHistory: List<DownloadedVideoInfo>? = null,
)
