package vn.baothai.quanlychitieu_2415053122134.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import vn.baothai.quanlychitieu_2415053122134.databinding.ItemChiTieuBinding
import vn.baothai.quanlychitieu_2415053122134.helper.dinhDangTien
import vn.baothai.quanlychitieu_2415053122134.model.ChiTieu

class ChiTieuAdapter(
    private val ds: MutableList<ChiTieu>,
    private val onItemClick: (ChiTieu) -> Unit
) : RecyclerView.Adapter<ChiTieuAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemChiTieuBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemChiTieuBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount() = ds.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = ds[position]
        holder.binding.tvTen.text = item.tenKhoan
        holder.binding.tvSoTien.text = item.soTien.dinhDangTien()
        holder.binding.root.setOnClickListener { onItemClick(item) }
    }
}