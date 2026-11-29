package com.example.try01_2105
import android.widget.Toast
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
    private val danhSach = mutableListOf<Order2105>()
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
        binding.btnLuu2105.setOnClickListener {
            save2105()
        }
        binding.btnXoa2105.setOnClickListener {
            clear2105()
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

        val order = createOrder2105() ?: return

        showResult2105(order)
    }

    private fun createOrder2105(): Order2105? {

        if (!validate2105()) {
            return null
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

        return Order2105(
            ten,
            soLuong,
            donGia,
            laThanhVien,
            thanhTien,
            giamGia,
            thanhToan
        )
    }
    private fun showResult2105(order: Order2105) {

        binding.tvKetQua2105.text = """
        Sản phẩm: ${order.tenSanPham}
        Số lượng: ${order.soLuong}
        Đơn giá: ${order.donGia} đ
        Thành tiền: ${order.thanhTien} đ
        Giảm giá: ${order.giamGia} đ
        Thanh toán: ${order.thanhToan} đ
    """.trimIndent()
    }
    private fun showList2105() {

        val noiDung = StringBuilder()

        noiDung.append("Tổng số đơn: ${danhSach.size}\n\n")

        danhSach.forEachIndexed { index, order ->

            noiDung.append("${index + 1}. ${order.tenSanPham}\n")

            noiDung.append("Số lượng: ${order.soLuong}\n")

            noiDung.append("Thanh toán: ${order.thanhToan} đ\n")

            noiDung.append("--------------------\n")
        }

        binding.tvDanhSach2105.text = noiDung.toString()
    }
    private fun save2105() {

        val order = createOrder2105() ?: return

        danhSach.add(order)

        showResult2105(order)

        showList2105()

        Toast.makeText(
            this,
            "Lưu đơn hàng thành công",
            Toast.LENGTH_SHORT
        ).show()
    }
    private fun clear2105() {

        binding.edtTen2105.text.clear()

        binding.edtSoLuong2105.text.clear()

        binding.edtDonGia2105.text.clear()

        binding.chkThanhVien2105.isChecked = false

        binding.edtTen2105.error = null

        binding.edtSoLuong2105.error = null

        binding.edtDonGia2105.error = null

        binding.tvKetQua2105.text = ""

        binding.edtTen2105.requestFocus()
    }
}