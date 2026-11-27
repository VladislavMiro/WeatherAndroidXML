package mainView.presentation

import android.graphics.Color
import android.os.Bundle
import android.view.WindowInsets
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.mainView.R
import com.example.mainView.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setupActivity()
    }

    private fun setupActivity() {
        ignoreBottomInsets()
        setupNavController()
    }

    private fun setupNavController() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.fragmentContainer) as NavHostFragment

        val navController = navHostFragment.navController

        binding.tabBar.setupWithNavController(navController)
    }

    private fun ignoreBottomInsets() {
        val mainView = binding.main

        ViewCompat.setOnApplyWindowInsetsListener(mainView) { view, windowInsets ->
            val statusBar = WindowInsetsCompat.Type.statusBars()
            val insets = windowInsets.getInsets(statusBar)

            view.updatePadding(
                left = insets.left,
                top = insets.top,
                right = insets.right,
                bottom = 0
            )

            windowInsets
        }
    }

}