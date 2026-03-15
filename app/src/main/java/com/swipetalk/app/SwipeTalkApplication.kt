package com.swipetalk.app

import android.app.Application
import com.swipetalk.app.store.SwipeTalkRepository

class SwipeTalkApplication : Application() {
    val repository: SwipeTalkRepository by lazy {
        SwipeTalkRepository(this)
    }
}
