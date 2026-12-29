package com.lisan.ai.data.content

data class SubtitleCue(val startMs: Long, val endMs: Long, val text: String)

object Subtitles {
    fun parseSrt(raw: String): List<SubtitleCue> {
        val text = raw.replace("\r\n", "\n").replace('\r', '\n').removePrefix("\uFEFF")
        val blocks = text.split(Regex("\\n\\s*\\n"))
        val cues = mutableListOf<SubtitleCue>()
        for (block in blocks) {
            val lines = block.lines().map { it.trim() }.filter { it.isNotEmpty() }
            if (lines.isEmpty()) continue
            val timeIdx = lines.indexOfFirst { it.contains("-->") }
            if (timeIdx < 0) continue
            val times = lines[timeIdx].split("-->")
            if (times.size < 2) continue
            val start = parseTime(times[0].trim()) ?: continue
            val end = parseTime(times[1].trim().substringBefore(" ")) ?: continue
            val body = lines.drop(timeIdx + 1).joinToString("\n")
            if (body.isNotBlank()) cues.add(SubtitleCue(start, end, body))
        }
        return cues.sortedBy { it.startMs }
    }

    private fun parseTime(s: String): Long? {
        val clean = s.trim().replace(',', '.')
        val parts = clean.split(":")
        return try {
            when (parts.size) {
                3 -> {
                    val h = parts[0].toLong()
                    val m = parts[1].toLong()
                    val secMs = parts[2].toDouble()
                    (h * 60 + m) * 60 * 1000 + (secMs * 1000).toLong()
                }
                2 -> {
                    val m = parts[0].toLong()
                    val secMs = parts[1].toDouble()
                    m * 60 * 1000 + (secMs * 1000).toLong()
                }
                else -> null
            }
        } catch (e: Exception) {
            null
        }
    }

    fun cueAt(cues: List<SubtitleCue>, positionMs: Long): SubtitleCue? =
        cues.firstOrNull { positionMs >= it.startMs && positionMs < it.endMs }
}
