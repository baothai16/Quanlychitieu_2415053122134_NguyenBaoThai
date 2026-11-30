package vn.baothai.quanlychitieu_2415053122134.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import vn.baothai.quanlychitieu_2415053122134.databinding.ActivityThemChiTieuBinding
import android.widget.Toast
import vn.baothai.quanlychitieu_2415053122134.model.ChiTieu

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
        val ten = binding.edtTenKhoan.text.toString().trim()
        val soTien = binding.edtSoTien.text.toString().trim().toLongOrNull()
        val ghiChu = binding.edtGhiChu.text.toString()

        if (ten.isEmpty()) {
            Toast.makeText(this, "Tên khoản chi không được để trống", Toast.LENGTH_SHORT).show()
            return
        }
        if (soTien == null || soTien < 1000 || soTien > 50000000) {
            Toast.makeText(this, "Số tiền phải từ 1.000 đến 50.000.000", Toast.LENGTH_SHORT).show()
            return
        }
        if (ghiChu.length > 100) {
            Toast.makeText(this, "Ghi chú tối đa 100 ký tự", Toast.LENGTH_SHORT).show()
            return
        }
        val ketQua = Intent()
        ketQua.putExtra("chiTieu", ChiTieu(ten, soTien, "Khác"))
        setResult(RESULT_OK, ketQua)
        finish()
    }
}