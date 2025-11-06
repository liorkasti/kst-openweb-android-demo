package com.example.kst_openweb_android_demo

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import spotIm.common.api.callbacks.SpotCallback
import spotIm.common.api.exceptions.SpotException
import spotIm.sdk.OpenWeb

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        // Initialize the OpenWeb SDK
        OpenWeb.manager.spotId = "sp_eCIlROSD"

        // Load PreConversation fragment
        loadPreConversationFragment()
    }

    private fun loadPreConversationFragment() {
//        getPreConversationFragment(
        getConversationFragment(
            object : SpotCallback<Fragment> {
                override fun onSuccess(fragment: Fragment) {
                    supportFragmentManager
                        .beginTransaction()
                        .replace(R.id.fragment_container, fragment)
                        .commit()
                }

                override fun onFailure(exception: SpotException) {
                    // Handle errors
                    exception.printStackTrace()
                }
            }
        )
    }
}
