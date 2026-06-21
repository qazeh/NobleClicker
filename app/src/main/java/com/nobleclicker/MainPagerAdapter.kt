package com.nobleclicker

import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.nobleclicker.ui.PermissionsFragment
import com.nobleclicker.ui.ConfigFragment
import com.nobleclicker.ui.ButtonsFragment
import com.nobleclicker.ui.SettingsFragment

class MainPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int) = when (position) {
        0 -> PermissionsFragment()
        1 -> ConfigFragment()
        2 -> ButtonsFragment()
        3 -> SettingsFragment()
        else -> PermissionsFragment()
    }
}
