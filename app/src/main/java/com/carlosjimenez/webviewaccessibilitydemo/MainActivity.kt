package com.carlosjimenez.webviewaccessibilitydemo

import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.findNavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import com.carlosjimenez.webviewaccessibilitydemo.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val onlineUrl = "https://apps.cdn.aws.bancsabadell.com/app/bsm-shell/v0/versions/0.56.0/bsm-auth"
    private val localUrl =
        "http://10.0.2.2:8080/index.html"


    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        setupWebView()


        binding.contentMain.demoWebView.loadUrl(onlineUrl   )

    }

    private fun setupWebView() {

        binding.contentMain.demoWebView.apply {

            settings.javaScriptEnabled = true

            settings.domStorageEnabled = true

            settings.loadsImagesAutomatically = true

            settings.mixedContentMode = WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE

            importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_YES

            isFocusable = true

            isFocusableInTouchMode = true

            webViewClient = WebViewClient()

        }

    }


}