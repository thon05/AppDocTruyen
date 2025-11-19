package com.example.appdoctruyen;

import androidx.appcompat.app.AppCompatActivity;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.appdoctruyen.data.DatabaseDocTruyen;
import com.example.appdoctruyen.model.TaiKhoan;

public class ManDangKy extends AppCompatActivity {
    private EditText edtDKTaiKhoan, edtDKMatKhau, edtDKEmail;
    private Button btnDKDangKy, btnDKDangNhap;
    private DatabaseDocTruyen databaseDocTruyen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_dang_ky);

        AnhXa();
        databaseDocTruyen = new DatabaseDocTruyen(this);

        btnDKDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnDKDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String taikhoan = edtDKTaiKhoan.getText().toString().trim();
                String matkhau = edtDKMatKhau.getText().toString().trim();
                String email = edtDKEmail.getText().toString().trim();

                // Kiểm tra xem thông tin đã đủ chưa
                if (taikhoan.isEmpty() || matkhau.isEmpty() || email.isEmpty()) {
                    Toast.makeText(ManDangKy.this, "Bạn chưa nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                    Log.e("Thông báo:", "Bạn chưa nhập đầy đủ thông tin");
                } else {
                    // Kiểm tra xem tài khoản đã tồn tại chưa
                    if (isTaiKhoanExists(taikhoan)) {
                        Toast.makeText(ManDangKy.this, "Tài khoản đã tồn tại", Toast.LENGTH_SHORT).show();
                        Log.e("Thông báo:", "Tài khoản đã tồn tại");
                    } else {
                        // Thực hiện đăng ký tài khoản mới
                        TaiKhoan taiKhoan1 = new TaiKhoan(taikhoan, matkhau, email, 1);
                        databaseDocTruyen.addTaiKhoan(taiKhoan1);
                        Toast.makeText(ManDangKy.this, "Đăng ký thành công", Toast.LENGTH_SHORT).show();
                        Log.i("Thông báo:", "Đăng ký thành công");
                        finish(); // Kết thúc activity sau khi đăng ký thành công
                    }
                }
            }
        });
    }
    // ánh xạ
    private void AnhXa() {
        edtDKEmail = findViewById(R.id.dkEmail);
        edtDKMatKhau = findViewById(R.id.dkMatKhau);
        edtDKTaiKhoan = findViewById(R.id.dkTaiKhoan);
        btnDKDangKy = findViewById(R.id.dkDangKy);
        btnDKDangNhap = findViewById(R.id.dkDangNhap);
    }
    // Kiểm tra xem tài khoản đã tồn tại trong cơ sở dữ liệu chưa
    private boolean isTaiKhoanExists(String tentaikhoan) {
        Cursor cursor = databaseDocTruyen.getTaiKhoanByTentaikhoan(tentaikhoan);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

}