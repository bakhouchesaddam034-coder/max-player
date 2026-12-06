package com.maxplayer.app.parser

import com.maxplayer.app.model.Channel

object M3UParser {

    private val attrRegex = Regex("([A-Za-z0-9-]+)=\"([^\"]*)\"")

    fun parse(text: String): List<Channel> {
        val result = mutableListOf<Channel>()
        var name: String? = null
        var group = "Autres"
        var logo: String? = null

        for (raw in text.lineSequence()) {
            val line = raw.trim()
            when {
                line.startsWith("#EXTINF") -> {
                    val attrs = attrRegex.findAll(line)
                        .associate { it.groupValues[1].lowercase() to it.groupValues[2] }
                    group = attrs["group-title"]?.takeIf { it.isNotBlank() } ?: "Autres"
                    logo = attrs["tvg-logo"]?.takeIf { it.isNotBlank() }
                    name = line.substringAfterLast(',').trim().ifBlank { "Sans nom" }
                }
                line.isNotEmpty() && !line.startsWith("#") -> {
                    name?.let { result += Channel(it, group, logo, line) }
                    name = null
                }
            }
        }
        return result
    }
}
