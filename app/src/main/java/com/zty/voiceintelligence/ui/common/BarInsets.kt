package com.zty.voiceintelligence.ui.common

import android.view.View
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * 全屏沉浸式布局下的安全区处理工具
 * header 用状态栏高度做顶部内边距，让渐变底色自然延伸到状态栏；
 * 底部输入栏用导航栏高度做底部内边距，避免被手势条覆盖。
 */
fun View.applyStatusBarInset() {
    val left = paddingLeft
    val top = paddingTop
    val right = paddingRight
    val bottom = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.statusBars())
        view.setPadding(left, top + bars.top, right, bottom)
        insets
    }
    ViewCompat.requestApplyInsets(this)
}

fun View.applyNavigationBarInset() {
    val left = paddingLeft
    val top = paddingTop
    val right = paddingRight
    val bottom = paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(this) { view, insets ->
        val bars = insets.getInsets(WindowInsetsCompat.Type.navigationBars())
        view.setPadding(left, top, right, bottom + bars.bottom)
        insets
    }
    ViewCompat.requestApplyInsets(this)
}