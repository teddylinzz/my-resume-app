package com.teddy.teddyresume

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import java.io.OutputStream

private const val PdfPageWidth = 595
private const val PdfPageHeight = 842
private const val PdfMargin = 48f

internal fun resumePdfFileName(profile: ResumeProfileData): String {
    val safeName = profile.name
        .trim()
        .ifEmpty { "Resume" }
        .replace(Regex("[^A-Za-z0-9\\u4E00-\\u9FFF]+"), "_")
        .trim('_')
        .ifEmpty { "Resume" }

    return "${safeName}_Resume.pdf"
}

internal fun exportResumePdf(
    context: Context,
    destination: Uri,
    profile: ResumeProfileData,
    copy: AppCopy
): Boolean {
    return runCatching {
        context.contentResolver.openOutputStream(destination)?.use { output ->
            writeResumePdf(output, profile, copy)
        } ?: error("Unable to open output stream.")
    }.isSuccess
}

private fun writeResumePdf(
    output: OutputStream,
    profile: ResumeProfileData,
    copy: AppCopy
) {
    val document = PdfDocument()
    val writer = ResumePdfWriter(document)

    try {
        writer.startPage()
        writer.drawHeader(profile)
        writer.drawSection(copy.professionalExperienceTitle)
        writer.drawBody(profile.summary)
        writer.drawGap(12f)

        writer.drawSection(copy.experienceSection)
        profile.experience.forEach { experience ->
            writer.drawExperience(experience)
        }

        writer.drawSection(copy.educationSection)
        writer.drawBody("${profile.education.school} | ${profile.education.degree}")
        writer.drawMeta(profile.education.period)
        writer.drawGap(12f)

        writer.drawSection(copy.technicalStackSection)
        writer.drawBody(profile.skills.joinToString("  |  "))

        writer.drawSection(copy.contactInfoSection)
        writer.drawBody(profile.email)
        writer.drawBody(profile.githubUrl)
        writer.drawBody(profile.linkedInUrl)

        writer.finishPage()
        document.writeTo(output)
    } finally {
        writer.closeOpenPage()
        document.close()
    }
}

private class ResumePdfWriter(
    private val document: PdfDocument
) {
    private var page: PdfDocument.Page? = null
    private lateinit var canvas: Canvas
    private var y = PdfMargin

    private val titlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(14, 73, 71)
        textSize = 28f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    private val subtitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(36, 130, 126)
        textSize = 13f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    private val sectionPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(14, 73, 71)
        textSize = 15f
        typeface = Typeface.create(Typeface.DEFAULT, Typeface.BOLD)
    }
    private val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(34, 34, 34)
        textSize = 11f
    }
    private val metaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        color = Color.rgb(100, 100, 100)
        textSize = 9.5f
    }

    fun startPage() {
        val pageInfo = PdfDocument.PageInfo.Builder(PdfPageWidth, PdfPageHeight, pageCount() + 1).create()
        val newPage = document.startPage(pageInfo)
        page = newPage
        canvas = newPage.canvas
        y = PdfMargin
    }

    fun finishPage() {
        page?.let(document::finishPage)
        page = null
    }

    fun closeOpenPage() {
        page?.let {
            document.finishPage(it)
            page = null
        }
    }

    fun drawHeader(profile: ResumeProfileData) {
        ensureSpace(96f)
        canvas.drawText(profile.name, PdfMargin, y, titlePaint)
        y += 22f
        canvas.drawText(profile.title.uppercase(), PdfMargin, y, subtitlePaint)
        y += 18f
        drawMeta("${profile.location} | ${profile.email}")
        drawMeta(profile.linkedInUrl)
        y += 18f
        drawDivider()
        y += 18f
    }

    fun drawSection(title: String) {
        ensureSpace(46f)
        y += 8f
        canvas.drawText(title.uppercase(), PdfMargin, y, sectionPaint)
        y += 10f
        drawDivider()
        y += 14f
    }

    fun drawExperience(experience: Experience) {
        ensureSpace(78f)
        canvas.drawText(experience.period.uppercase(), PdfMargin, y, metaPaint)
        y += 14f
        canvas.drawText(experience.role, PdfMargin, y, sectionPaint)
        y += 14f
        drawMeta("${experience.company} | ${experience.location}")
        y += 4f
        experience.highlights.forEach { highlight ->
            drawBody("• $highlight", firstLineIndent = 12f)
        }
        y += 12f
    }

    fun drawBody(text: String, firstLineIndent: Float = 0f) {
        val lineHeight = bodyPaint.textSize + 5f
        wrapText(text, bodyPaint, maxTextWidth()).forEachIndexed { index, line ->
            ensureSpace(lineHeight)
            val x = if (index == 0 && firstLineIndent > 0f) PdfMargin + firstLineIndent else PdfMargin
            canvas.drawText(line, x, y, bodyPaint)
            y += lineHeight
        }
    }

    fun drawMeta(text: String) {
        val lineHeight = metaPaint.textSize + 5f
        wrapText(text, metaPaint, maxTextWidth()).forEach { line ->
            ensureSpace(lineHeight)
            canvas.drawText(line, PdfMargin, y, metaPaint)
            y += lineHeight
        }
    }

    fun drawGap(height: Float) {
        ensureSpace(height)
        y += height
    }

    private fun drawDivider() {
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(210, 217, 215)
            strokeWidth = 1.5f
        }
        canvas.drawLine(PdfMargin, y, PdfPageWidth - PdfMargin, y, dividerPaint)
    }

    private fun ensureSpace(height: Float) {
        if (y + height <= PdfPageHeight - PdfMargin) return

        finishPage()
        startPage()
    }

    private fun pageCount(): Int = document.pages.size

    private fun maxTextWidth(): Float = PdfPageWidth - PdfMargin * 2
}

private fun wrapText(text: String, paint: Paint, maxWidth: Float): List<String> {
    if (paint.measureText(text) <= maxWidth) return listOf(text)

    val lines = mutableListOf<String>()
    var current = ""

    text.split(Regex("\\s+")).filter { it.isNotBlank() }.forEach { word ->
        val candidate = if (current.isEmpty()) word else "$current $word"
        when {
            paint.measureText(candidate) <= maxWidth -> current = candidate
            paint.measureText(word) > maxWidth -> {
                if (current.isNotEmpty()) {
                    lines += current
                    current = ""
                }
                lines += breakLongWord(word, paint, maxWidth)
            }
            else -> {
                lines += current
                current = word
            }
        }
    }

    if (current.isNotEmpty()) lines += current
    return lines.ifEmpty { listOf(text) }
}

private fun breakLongWord(word: String, paint: Paint, maxWidth: Float): List<String> {
    val lines = mutableListOf<String>()
    var current = ""

    word.forEach { character ->
        val candidate = current + character
        if (current.isNotEmpty() && paint.measureText(candidate) > maxWidth) {
            lines += current
            current = character.toString()
        } else {
            current = candidate
        }
    }

    if (current.isNotEmpty()) lines += current
    return lines
}
