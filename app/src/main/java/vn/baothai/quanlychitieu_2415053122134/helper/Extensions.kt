package vn.baothai.quanlychitieu_2415053122134.helper

import java.util.Locale

fun Long.dinhDangTien(): String =
    String.format(Locale.US, "%,d", this).replace(',', '.') + " đ"