package vn.baothai.quanlychitieu_2415053122134.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import vn.baothai.quanlychitieu_2415053122134.databinding.ActivityThemChiTieuBinding

class ThemChiTieuActivity : AppCompatActivity() {

    private lateinit var binding: ActivityThemChiTieuBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityThemChiTieuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLuu.setOnClickListener {
            luuChiTieu()
        }
    }

    private fun luuChiTieu() {
    }
}