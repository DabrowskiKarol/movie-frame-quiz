package com.swipetalk.app

import android.app.Application
import com.swipetalk.app.data.SwipeTalkRepository

class SwipeTalkApplication : Application() {
    val repository: SwipeTalkRepository by lazy {
        SwipeTalkRepository(this)
    }
}
