package weatherView.domain.models

import com.example.mainView.R

enum class Symbols {
    celsius,
    precent,
    metresPerSecond;

    fun getStringID(): Int = when (this) {
        celsius -> R.string.celsius_symbol
        precent -> R.string.precent
        metresPerSecond -> R.string.metresPerSecond
    }
}