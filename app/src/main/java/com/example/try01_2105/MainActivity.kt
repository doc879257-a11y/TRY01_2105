package com.example.try01_2105

import android.content.res.Configuration
import android.os.Bundle
import android.os.PersistableBundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.try01_2105.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (validate2105()) {
            binding.tvKetQua2105.text = "Dữ liệu hợp lệ"
        }
        binding.btnTinh2105.setOnClickListener {
            calculate2105()
        }
    }

    private fun validate2105(): Boolean {

        val ten = binding.edtTen2105.text.toString().trim()

        val soLuong = binding.edtSoLuong2105.text
            .toString().trim().toIntOrNull()

        val donGia = binding.edtDonGia2105.text
            .toString().trim().toLongOrNull()

        binding.edtTen2105.error = null
        binding.edtSoLuong2105.error = null
        binding.edtDonGia2105.error = null

        var hopLe = true

        if (ten.isEmpty()) {
            binding.edtTen2105.error = "Không được bỏ trống tên"
            hopLe = false
        }

        if (soLuong == null || soLuong !in 1..100) {
            binding.edtSoLuong2105.error =
                "Số lượng phải từ 1 đến 100"
            hopLe = false
        }

        if (donGia == null || donGia !in 1000L..10000000L) {
            binding.edtDonGia2105.error =
                "Đơn giá phải từ 1.000 đến 10.000.000"
            hopLe = false
        }

        if (!hopLe) {
            binding.tvKetQua2105.text = ""
        }

        return hopLe
    }

    private fun calculate2105() {

        if (!validate2105()) {
            return
        }

        val ten = binding.edtTen2105.text.toString().trim()

        val soLuong = binding.edtSoLuong2105.text
            .toString().trim().toInt()

        val donGia = binding.edtDonGia2105.text
            .toString().trim().toLong()

        val laThanhVien = binding.chkThanhVien2105.isChecked

        val thanhTien = soLuong * donGia

        val giamGia = if (laThanhVien) {
            thanhTien * 10 / 100
        } else {
            0L
        }

        val thanhToan = thanhTien - giamGia

        binding.tvKetQua2105.text = """
        Sản phẩm: $ten
        Số lượng: $soLuong
        Đơn giá: $donGia đ
        Thành tiền: $thanhTien đ
        Giảm giá: $giamGia đ
        Thanh toán: $thanhToan đ
    """.trimIndent()
    }

}