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
import androidx.core.widget.doAfterTextChanged
import com.google.android.material.dialog.MaterialAlertDialogBuilder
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
        binding.btnVoucher2105.setOnClickListener {
            calculate2105()
        }
        binding.edtTen2105.doAfterTextChanged {
            resetResult2105()
        }

        binding.edtSoLuong2105.doAfterTextChanged {
            resetResult2105()
        }

        binding.edtDonGia2105.doAfterTextChanged {
            resetResult2105()
        }

        binding.edtVoucher2105.doAfterTextChanged {
            resetResult2105()
        }

        binding.chkThanhVien2105.setOnCheckedChangeListener { _, _ ->
            resetResult2105()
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

        binding.edtVoucher2105.error = null

        if (!validate2105()) {

            binding.tvVoucher2105.text =
                "Chưa áp dụng Voucher"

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

        val tienSauGiam = thanhTien - giamGia

        val maVoucher = binding.edtVoucher2105.text
            .toString().trim().uppercase()

        val giamVoucher = voucher2105(
            maVoucher,
            tienSauGiam
        )

        if (giamVoucher == null) {

            binding.tvKetQua2105.text = ""

            return null
        }

        val thanhToan = tienSauGiam - giamVoucher

        return Order2105(
            tenSanPham = ten,
            soLuong = soLuong,
            donGia = donGia,
            laThanhVien = laThanhVien,
            thanhTien = thanhTien,
            giamGia = giamGia,
            thanhToan = thanhToan,
            maVoucher = maVoucher,
            giamVoucher = giamVoucher
        )
    }

    private fun showResult2105(order: Order2105) {

        binding.tvKetQua2105.text = """
        Sản phẩm: ${order.tenSanPham}
        Số lượng: ${order.soLuong}
        Đơn giá: ${order.donGia} đ
        Thành tiền: ${order.thanhTien} đ
        Giảm thành viên: ${order.giamGia} đ
        Voucher: ${order.maVoucher.ifEmpty { "Không có" }}
        Giảm Voucher: ${order.giamVoucher} đ
        Thanh toán: ${order.thanhToan} đ
    """.trimIndent()
    }

    private fun showList2105() {

        val noiDung = StringBuilder()

        noiDung.append("Tổng số đơn: ${danhSach.size}\n\n")

        danhSach.forEachIndexed { index, order ->

            noiDung.append("${index + 1}. ${order.tenSanPham}\n")

            noiDung.append("Số lượng: ${order.soLuong}\n")

            noiDung.append("Voucher: ${order.maVoucher.ifEmpty { "Không có" }}\n")

            noiDung.append("Thanh toán: ${order.thanhToan} đ\n")

            noiDung.append("--------------------\n")
        }

        binding.tvDanhSach2105.text = noiDung.toString()

        val tongTien = danhSach.sumOf { it.thanhToan }

        binding.tvTong2105.text = "Tổng tiền: $tongTien đ"
    }


    private fun save2105() {

        val order = createOrder2105() ?: return

        showResult2105(order)

        val noiDung = """
        Sản phẩm: ${order.tenSanPham}
        Số lượng: ${order.soLuong}
        Voucher: ${order.maVoucher.ifEmpty { "Không có" }}
        Thanh toán: ${order.thanhToan} đ

        Bạn có muốn lưu đơn hàng này không?
    """.trimIndent()

        MaterialAlertDialogBuilder(this)

            .setTitle("Xác nhận đơn hàng")

            .setMessage(noiDung)

            .setPositiveButton("Xác nhận") { dialog, _ ->

                danhSach.add(order)

                showList2105()

                Toast.makeText(
                    this,
                    "Lưu đơn hàng thành công",
                    Toast.LENGTH_SHORT
                ).show()

                dialog.dismiss()
            }

            .setNegativeButton("Hủy bỏ") { dialog, _ ->

                dialog.dismiss()
            }

            .setCancelable(false)

            .show()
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
        binding.edtVoucher2105.text.clear()

        binding.edtVoucher2105.error = null

        binding.tvVoucher2105.text = "Chưa áp dụng Voucher"
    }

    private fun voucher2105(
        ma: String,
        tienSauGiam: Long
    ): Long? {

        binding.edtVoucher2105.error = null

        return when (ma) {

            "" -> {
                binding.tvVoucher2105.text = "Không sử dụng Voucher"
                0L
            }

            "SALE20" -> {

                if (tienSauGiam >= 200000L) {

                    binding.tvVoucher2105.text =
                        "Áp dụng SALE20 thành công"

                    20000L

                } else {

                    binding.edtVoucher2105.error =
                        "Đơn hàng chưa đủ 200.000 đ"

                    binding.tvVoucher2105.text =
                        "Voucher không đủ điều kiện"

                    null
                }
            }

            "SALE50" -> {

                if (tienSauGiam >= 500000L) {

                    binding.tvVoucher2105.text =
                        "Áp dụng SALE50 thành công"

                    50000L

                } else {

                    binding.edtVoucher2105.error =
                        "Đơn hàng chưa đủ 500.000 đ"

                    binding.tvVoucher2105.text =
                        "Voucher không đủ điều kiện"

                    null
                }
            }

            else -> {

                binding.edtVoucher2105.error = "Mã Voucher không hợp lệ"

                binding.tvVoucher2105.text = "Áp dụng Voucher thất bại"

                null
            }
        }
    }
    private fun resetResult2105() {

        binding.tvKetQua2105.text = ""

        binding.tvVoucher2105.text = "Chưa áp dụng Voucher"

        binding.edtVoucher2105.error = null
    }

}