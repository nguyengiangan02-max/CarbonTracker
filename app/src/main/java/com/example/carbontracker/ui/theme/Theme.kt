package com.example.carbontracker.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Green80,
    secondary = GreenGrey80,
    tertiary = EcoBlue80
)

private val LightColorScheme = lightColorScheme(
    primary = Green40,
    secondary = GreenGrey40,
    tertiary = EcoBlue40
)

@Composable
fun CarbonTrackerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(), // Tự động nhận diện chế độ của điện thoại
    dynamicColor: Boolean = true,  // đổi màu theo hình nền
    content: @Composable () -> Unit
) {
    // logic chọn màu thông minh
    val colorScheme = when {
        // màu động và chỉ android phiên bản >= 12 mới có ( có thể mawtj nhật màu app theo màu nền dt)
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            // lấy màu tuwf hình nền điện thoại ng dùng
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        // nếu ko có dynamic, kiểm tra có đang bật chế độ tối ko
        darkTheme -> DarkColorScheme
        // còn lại dùng chế độ sáng mặt định
        else -> LightColorScheme
    }
    // sử lí thanh trạng thái ( ngày h pin)
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            // Tô màu thanh trạng thái trùng với màu chính của App
            window.statusBarColor = colorScheme.primary.toArgb()
            // Chỉnh màu icon (Pin, Giờ) thành sáng hoặc tối để dễ nhìn
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}