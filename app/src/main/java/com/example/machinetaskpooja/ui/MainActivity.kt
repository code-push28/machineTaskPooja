package com.example.machinetaskpooja.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.machinetaskpooja.R
import com.example.machinetaskpooja.databinding.ActivityMainBinding
import com.example.machinetaskpooja.ui.list.ListFragment
import com.example.machinetaskpooja.ui.login.LoginFragment
import com.example.machinetaskpooja.ui.map.MapFragment
import dagger.hilt.android.AndroidEntryPoint
import dagger.hilt.android.WithFragmentBindings

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val mapFragment = MapFragment()
    private val listFragment = ListFragment()
    private val loginFragment = LoginFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
       setContentView(binding.root)

       setupInitialFragment()
       setupBottomNav()

    }

    private fun setupInitialFragment() {
        switchFragment(mapFragment)
        binding.tvTitle.text = "Map"
    }

    private fun setupBottomNav() {

        binding.customBottomNav.navMap.setOnClickListener {
            switchFragment(mapFragment)
            binding.tvTitle.text = "Map"
            updateSelection(0)
        }

        binding.customBottomNav.navList.setOnClickListener {
            switchFragment(listFragment)
            binding.tvTitle.text = "List"
            updateSelection(1)
        }

        binding.customBottomNav.navLogin.setOnClickListener {
            switchFragment(loginFragment)
            binding.tvTitle.text = "Login"
            updateSelection(2)
        }
    }

    private fun updateSelection(selected: Int) {

        val selectedColor = ContextCompat.getColor(this, R.color.selectedColor)
        val unselectedColor = ContextCompat.getColor(this, R.color.unselectedColor)


        binding.customBottomNav.iconMap.setColorFilter(unselectedColor)
        binding.customBottomNav.txtMap.setTextColor(unselectedColor)

        binding.customBottomNav.iconList.setColorFilter(unselectedColor)
        binding.customBottomNav.txtList.setTextColor(unselectedColor)

        binding.customBottomNav.iconLogin.setColorFilter(unselectedColor)
        binding.customBottomNav.txtLogin.setTextColor(unselectedColor)


        when (selected) {
            0 -> {
                binding.customBottomNav.iconMap.setColorFilter(selectedColor)
                binding.customBottomNav.txtMap.setTextColor(selectedColor)
            }
            1 -> {
                binding.customBottomNav.iconList.setColorFilter(selectedColor)
                binding.customBottomNav.txtList.setTextColor(selectedColor)
            }
            2 -> {
                binding.customBottomNav.iconLogin.setColorFilter(selectedColor)
                binding.customBottomNav.txtLogin.setTextColor(selectedColor)
            }
        }
    }



    private fun switchFragment(fragment: Fragment) {

        val transaction = supportFragmentManager.beginTransaction()


        supportFragmentManager.fragments.forEach {
            transaction.hide(it)
        }


        if (!fragment.isAdded) {
            transaction.add(R.id.fragmentContainer, fragment)
        } else {
            transaction.show(fragment)
        }

        transaction.commit()
    }
}