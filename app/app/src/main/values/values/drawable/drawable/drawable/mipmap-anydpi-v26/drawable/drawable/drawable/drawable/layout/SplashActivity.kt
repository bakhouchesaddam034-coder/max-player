package com.maxplayer.app

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.animation.OvershootInterpolator
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        val logo = findViewById<ImageView>(R.id.logoImage)
        val top = findViewById<TextView>(R.id.brandTop)
        val bottom = findViewById<TextView>(R.id.brandBottom)
        val tagline = findViewById<TextView>(R.id.tagline)

        // 1) الشعار يكبر مع ارتداد
        logo.scaleX = 0.3f
        logo.scaleY = 0.3f
        logo.alpha = 0f
        logo.animate()
            .scaleX(1f).scaleY(1f).alpha(1f)
            .setDuration(900)
            .setInterpolator(OvershootInterpolator(1.4f))
            .start()

        // 2) كلمة MAX تطلع من الأسفل
        top.translationY = 40f
        top.animate().alpha(1f).translationY(0f)
            .setStartDelay(600).setDuration(600).start()

        // 3) كلمة PLAYER تظهر
        bottom.animate().alpha(1f)
            .setStartDelay(900).setDuration(600).start()

        // 4) الشعار الفرعي
        tagline.animate().alpha(1f)
            .setStartDelay(1200).setDuration(600).start()

        // الانتقال للتطبيق بعد 3 ثوانٍ
        Handler(Looper.getMainLooper()).postDelayed({
            startActivity(Intent(this, MainActivity::class.java))
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
            finish()
        }, 3000)
    }
}
