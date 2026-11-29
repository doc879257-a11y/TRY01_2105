package com.example.try01_2105

data class Order2105(
    val tenSanPham: String,
    val soLuong: Int,
    val donGia: Long,
    val laThanhVien: Boolean,
    val thanhTien: Long,
    val giamGia: Long,
    val thanhToan: Long,
    val maVoucher: String = "",
    val giamVoucher: Long = 0L
)