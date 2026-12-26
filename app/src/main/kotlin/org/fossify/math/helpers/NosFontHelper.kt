package org.fossify.math.helpers

import android.content.Context
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import android.text.SpannableStringBuilder
import android.text.Spanned
import android.text.TextPaint
import android.text.style.MetricAffectingSpan
import android.text.style.RelativeSizeSpan
import androidx.core.content.res.ResourcesCompat
import org.fossify.math.R

object NosFontHelper {
    private var cachedDotFont: Typeface? = null
    private var cachedSansFont: Typeface? = null

    private val OPERATOR_CHARS = setOf('√', '%', '^', '÷', '×', '−', '-', '+', '(', ')', '!', '=', '/')

    fun getDotRoundedFont(context: Context): Typeface? {
        cachedDotFont?.let { return it }
        val appContext = context.applicationContext
        val tf = try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                Typeface.Builder(appContext.assets, "fonts/dot_matrix.ttf")
                    .setFontVariationSettings("'ROND' 100, 'wght' 500")
                    .build()
            } else {
                ResourcesCompat.getFont(appContext, R.font.dot_matrix)
            }
        } catch (_: Exception) {
            ResourcesCompat.getFont(appContext, R.font.dot_matrix)
        }
        cachedDotFont = tf
        return tf
    }

    fun getSansFont(context: Context): Typeface? {
        cachedSansFont?.let { return it }
        val tf = ResourcesCompat.getFont(context.applicationContext, R.font.nos_sans)
        cachedSansFont = tf
        return tf
    }

    /**
     * Renders digits/separators in true round-dot Doto (ROND=100, wght=500)
     * and math operators (√, %, ^, ÷, ×, −, +, etc.) in clean Space Grotesk
     * so fallback glyphs and checkerboard symbols never clash with the dots.
     */
    fun formatDisplay(context: Context, text: String): CharSequence {
        if (text.isEmpty()) return text
        val sansFont = getSansFont(context) ?: return text
        val dotFont = getDotRoundedFont(context) ?: return text
        val ssb = SpannableStringBuilder(text)
        var i = 0
        while (i < text.length) {
            val ch = text[i]
            if (ch in OPERATOR_CHARS) {
                val start = i
                while (i < text.length && text[i] in OPERATOR_CHARS) i++
                ssb.setSpan(NosTypefaceSpan(sansFont), start, i, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
                ssb.setSpan(RelativeSizeSpan(0.78f), start, i, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            } else {
                val start = i
                while (i < text.length && text[i] !in OPERATOR_CHARS) i++
                ssb.setSpan(NosTypefaceSpan(dotFont), start, i, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE)
            }
        }
        return ssb
    }

    private class NosTypefaceSpan(private val typeface: Typeface) : MetricAffectingSpan() {
        override fun updateDrawState(tp: TextPaint) = apply(tp)
        override fun updateMeasureState(tp: TextPaint) = apply(tp)
        private fun apply(paint: Paint) {
            paint.typeface = typeface
        }
    }
}
