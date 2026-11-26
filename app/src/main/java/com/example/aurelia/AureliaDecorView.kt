
package com.example.aurelia

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.util.AttributeSet
import android.view.View

class AureliaDecorView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : View(context, attrs) {

    private val burgundy = 0xFF690D28.toInt()
    private val pink = 0xFFB94B75.toInt()
    private val palePink = 0xFFFFE2EB.toInt()

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.STROKE
        strokeWidth = 3f
        strokeCap = Paint.Cap.ROUND
        strokeJoin = Paint.Join.ROUND
        color = burgundy
    }

    private val fillPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        style = Paint.Style.FILL
        color = burgundy
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)

        val sx = width / 1000f
        val sy = height / 1800f

        canvas.save()
        canvas.scale(sx, sy)

        drawBackground(canvas)
        drawTopWaves(canvas)
        drawHangingLights(canvas)
        drawChefHat(canvas)

        drawCrossedCutlery(canvas)

        drawServingCloche(canvas)
        drawHeart(canvas)
        drawForkAndKnife(canvas)

        drawBottomWaves(canvas)
        drawGetStartedButton(canvas)

        canvas.restore()
    }

    private fun drawBackground(canvas: Canvas) {
        canvas.drawColor(0xFFFFF0F3.toInt())
    }

    private fun drawTopWaves(canvas: Canvas) {
        paint.color = pink
        paint.strokeWidth = 3f

        val path = Path().apply {
            moveTo(0f, 0f)
            cubicTo(180f, 80f, 250f, 110f, 430f, 50f)
            cubicTo(650f, -20f, 800f, 20f, 1000f, 0f)
        }

        canvas.drawPath(path, paint)
    }

    private fun drawHangingLights(canvas: Canvas) {
        paint.color = burgundy
        paint.strokeWidth = 4f

        // First hanging lamp
        canvas.drawLine(100f, 0f, 100f, 180f, paint)
        canvas.drawLine(190f, 0f, 190f, 95f, paint)

        drawLamp(canvas, 100f, 180f, 120f)
        drawLamp(canvas, 190f, 95f, 85f)
    }

    private fun drawLamp(
        canvas: Canvas,
        x: Float,
        y: Float,
        size: Float
    ) {
        paint.color = burgundy
        paint.strokeWidth = 4f

        canvas.drawOval(
            RectF(
                x - size / 2,
                y - size / 2,
                x + size / 2,
                y + size / 2
            ),
            paint
        )

        val path = Path().apply {
            moveTo(x - size * 0.55f, y)
            cubicTo(
                x - size * 0.35f,
                y - size * 0.8f,
                x + size * 0.35f,
                y - size * 0.8f,
                x + size * 0.55f,
                y
            )
            lineTo(x + size * 0.65f, y + size * 0.15f)
            lineTo(x - size * 0.65f, y + size * 0.15f)
            close()
        }

        canvas.drawPath(path, paint)
    }

    private fun drawChefHat(canvas: Canvas) {
        canvas.save()
        canvas.translate(820f, 170f)

        paint.color = pink
        paint.strokeWidth = 4f

        val hat = Path().apply {
            moveTo(-90f, 20f)
            cubicTo(-130f, -30f, -80f, -90f, -30f, -65f)
            cubicTo(-20f, -125f, 50f, -125f, 65f, -60f)
            cubicTo(120f, -65f, 135f, 5f, 85f, 30f)
            lineTo(85f, 80f)
            cubicTo(25f, 55f, -30f, 65f, -85f, 80f)
            close()
        }

        canvas.drawPath(hat, paint)

        canvas.restore()
    }

    private fun drawCrossedCutlery(canvas: Canvas) {
        canvas.save()
        canvas.translate(500f, 1050f)

        paint.color = burgundy
        paint.strokeWidth = 8f

        // Spoon handle
        canvas.drawLine(-55f, -40f, 55f, 70f, paint)

        // Fork handle
        canvas.drawLine(55f, -40f, -55f, 70f, paint)

        // Spoon head
        canvas.drawOval(
            RectF(-90f, -90f, -45f, -35f),
            fillPaint
        )

        // Fork head
        canvas.drawLine(35f, -65f, 75f, -100f, paint)
        canvas.drawLine(45f, -55f, 85f, -90f, paint)
        canvas.drawLine(55f, -45f, 95f, -80f, paint)

        canvas.restore()
    }

    private fun drawServingCloche(canvas: Canvas) {
        canvas.save()
        canvas.translate(150f, 1280f)

        paint.color = pink
        paint.strokeWidth = 6f

        // Steam
        val steam = Path().apply {
            moveTo(-30f, -150f)
            cubicTo(-65f, -190f, -15f, -215f, -35f, -245f)

            moveTo(10f, -155f)
            cubicTo(-20f, -195f, 30f, -220f, 10f, -250f)

            moveTo(50f, -150f)
            cubicTo(20f, -190f, 70f, -215f, 50f, -245f)
        }

        canvas.drawPath(steam, paint)

        // Dome
        canvas.drawArc(
            RectF(-100f, -140f, 100f, 40f),
            180f,
            180f,
            false,
            paint
        )

        // Plate
        canvas.drawLine(-130f, 45f, 130f, 45f, paint)

        // Cloche knob
        canvas.drawCircle(0f, -145f, 15f, paint)

        canvas.restore()
    }

    private fun drawHeart(canvas: Canvas) {
        canvas.save()
        canvas.translate(760f, 1290f)

        paint.color = pink
        paint.strokeWidth = 4f

        val heart = Path().apply {
            moveTo(0f, 70f)
            cubicTo(-120f, 0f, -80f, -90f, -25f, -45f)
            cubicTo(0f, -20f, 25f, -45f, 25f, -45f)
            cubicTo(100f, -100f, 120f, 10f, 0f, 70f)
        }

        canvas.drawPath(heart, paint)

        canvas.restore()
    }

    private fun drawForkAndKnife(canvas: Canvas) {
        canvas.save()
        canvas.translate(870f, 1240f)

        paint.color = pink
        paint.strokeWidth = 5f

        // Fork
        canvas.drawLine(-40f, -80f, 30f, 180f, paint)
        canvas.drawLine(-70f, -150f, -40f, -80f, paint)
        canvas.drawLine(-45f, -160f, -25f, -80f, paint)
        canvas.drawLine(-20f, -165f, -10f, -80f, paint)

        // Knife
        canvas.drawLine(70f, -170f, 45f, 180f, paint)
        canvas.drawLine(70f, -170f, 100f, -70f, paint)

        canvas.restore()
    }

    private fun drawBottomWaves(canvas: Canvas) {
        paint.color = pink
        paint.strokeWidth = 4f

        val wave1 = Path().apply {
            moveTo(0f, 1390f)
            cubicTo(200f, 1320f, 280f, 1490f, 450f, 1400f)
            cubicTo(650f, 1320f, 750f, 1450f, 1000f, 1370f)
        }

        val wave2 = Path().apply {
            moveTo(0f, 1530f)
            cubicTo(200f, 1650f, 350f, 1450f, 500f, 1550f)
            cubicTo(700f, 1670f, 850f, 1510f, 1000f, 1600f)
        }

        canvas.drawPath(wave1, paint)
        canvas.drawPath(wave2, paint)

        // Decorative bubbles
        fillPaint.color = 0xFFFFC4D6.toInt()

        canvas.drawCircle(300f, 1460f, 22f, fillPaint)
        canvas.drawCircle(450f, 1510f, 13f, fillPaint)
        canvas.drawCircle(700f, 1450f, 16f, fillPaint)
        canvas.drawCircle(760f, 1490f, 10f, fillPaint)
        canvas.drawCircle(250f, 1550f, 15f, fillPaint)
    }

    private fun drawGetStartedButton(canvas: Canvas) {
        val rect = RectF(
            170f,
            1510f,
            830f,
            1640f
        )

        // Shadow
        fillPaint.color = 0x55720B2A
        canvas.drawRoundRect(
            RectF(
                rect.left + 5f,
                rect.top + 12f,
                rect.right + 5f,
                rect.bottom + 12f
            ),
            70f,
            70f,
            fillPaint
        )

        // Main burgundy button
        fillPaint.color = burgundy
        canvas.drawRoundRect(
            rect,
            70f,
            70f,
            fillPaint
        )

        // Border
        paint.color = 0xFFFFD9E5.toInt()
        paint.strokeWidth = 4f

        canvas.drawRoundRect(
            rect,
            70f,
            70f,
            paint
        )

        // Button text
        val textPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = 0xFFFFFFFF.toInt()
            textSize = 48f
            textAlign = Paint.Align.CENTER
            typeface = android.graphics.Typeface.create(
                "sans-serif-medium",
                android.graphics.Typeface.NORMAL
            )
        }

        canvas.drawText(
            "Get Started",
            465f,
            1590f,
            textPaint
        )

        // Arrow
        paint.color = 0xFFFFFFFF.toInt()
        paint.strokeWidth = 7f

        canvas.drawLine(710f, 1575f, 770f, 1575f, paint)
        canvas.drawLine(745f, 1550f, 770f, 1575f, paint)
        canvas.drawLine(745f, 1600f, 770f, 1575f, paint)
    }
}
