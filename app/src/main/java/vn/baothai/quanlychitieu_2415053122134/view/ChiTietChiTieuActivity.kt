package vn.baothai.quanlychitieu_2415053122134.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import vn.baothai.quanlychitieu_2415053122134.databinding.ActivityChiTietChiTieuBinding
import vn.baothai.quanlychitieu_2415053122134.helper.dinhDangTien
import vn.baothai.quanlychitieu_2415053122134.model.ChiTieu

class ChiTietChiTieuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val binding = ActivityChiTietChiTieuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val item = IntentCompat.getParcelableExtra(intent, "chiTieu", ChiTieu::class.java)
        if (item != null) {
            binding.tvTen.text = item.tenKhoan
            binding.tvSoTien.text = item.soTien.dinhDangTien()
            binding.tvLoai.text = item.loai
        }
    }
}