package vn.baothai.quanlychitieu_2415053122134.model

import android.os.Parcel
import android.os.Parcelable

data class ChiTieu(
    val tenKhoan: String,
    val soTien: Long,
    val loai: String
) : Parcelable {

    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readLong(),
        parcel.readString() ?: ""
    )

    fun moTa() = "$tenKhoan - $soTien - $loai"

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(tenKhoan)
        parcel.writeLong(soTien)
        parcel.writeString(loai)
    }

    override fun describeContents() = 0

    companion object CREATOR : Parcelable.Creator<ChiTieu> {
        override fun createFromParcel(parcel: Parcel) = ChiTieu(parcel)
        override fun newArray(size: Int): Array<ChiTieu?> = arrayOfNulls(size)
    }
}