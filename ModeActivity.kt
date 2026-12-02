// Student Name: Ahmed Alnajjar | Student ID: 1301215200
package com.example.advancednavigationapp

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.PopupMenu
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.app.NavUtils
import com.example.advancednavigationapp.databinding.ActivityModeBinding
import com.google.android.material.tabs.TabLayoutMediator

class ModeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityModeBinding

    private val tabData by lazy {
        listOf(
            getString(R.string.tab_first) to "Welcome to the First tab. Swipe right to explore more.",
            getString(R.string.tab_second) to "You are on the Second tab. Pressing back returns to First.",
            getString(R.string.tab_third) to "You are on the Third tab. Pressing back returns to First."
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityModeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupToolbarUpButton()
        setupViewPagerAndTabs()
        setupModePopupMenu()
        setupCustomBackNavigation()
    }

    private fun setupToolbarUpButton() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                navigateToMainActivity()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun setupViewPagerAndTabs() {
        val adapter = ModePagerAdapter(tabData)
        binding.viewPager.adapter = adapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = tabData[position].first
        }.attach()
    }

    private fun setupModePopupMenu() {
        binding.btnSetMode.setOnClickListener { view ->
            val popup = PopupMenu(this, view)
            popup.menuInflater.inflate(R.menu.popup_mode_menu, popup.menu)
            popup.setOnMenuItemClickListener { menuItem ->
                when (menuItem.itemId) {
                    R.id.action_mode_light -> {
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
                        true
                    }
                    R.id.action_mode_night -> {
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
                        true
                    }
                    R.id.action_mode_system -> {
                        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM)
                        true
                    }
                    else -> false
                }
            }
            popup.show()
        }
    }

    private fun setupCustomBackNavigation() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                when (binding.viewPager.currentItem) {
                    1, 2 -> binding.viewPager.currentItem = 0
                    else -> navigateToMainActivity()
                }
            }
        })
    }

    private fun navigateToMainActivity() {
        val parentIntent = NavUtils.getParentActivityIntent(this)
        if (parentIntent != null) {
            NavUtils.navigateUpTo(this, parentIntent)
        } else {
            val intent = Intent(this, MainActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
            }
            startActivity(intent)
            finish()
        }
    }
}
