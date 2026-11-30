package vn.baothai.quanlychitieu_2415053122134.view

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import vn.baothai.quanlychitieu_2415053122134.adapter.ChiTieuAdapter
import vn.baothai.quanlychitieu_2415053122134.databinding.ActivityMainBinding
import vn.baothai.quanlychitieu_2415053122134.model.ChiTieu
import android.content.Intent
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: ChiTieuAdapter
    private val danhSach = mutableListOf(
        ChiTieu("Ăn sáng", 30000, "Ăn uống"),
        ChiTieu("Xăng xe", 80000, "Đi lại"),
        ChiTieu("Mua sách", 150000, "Học tập")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = ChiTieuAdapter(danhSach) { item ->
            val intent = Intent(this, ChiTietChiTieuActivity::class.java)
            intent.putExtra("chiTieu", item)
            startActivity(intent)
        }
        binding.rvChiTieu.layoutManager = LinearLayoutManager(this)
        binding.rvChiTieu.adapter = adapter
    }
}