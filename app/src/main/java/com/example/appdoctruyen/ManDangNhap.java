package com.example.appdoctruyen;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.appdoctruyen.data.DatabaseDocTruyen;

public class ManDangNhap extends AppCompatActivity {
    private EditText edtTaiKhoan, edtMatKhau;
    private Button btnDangNhap, btnDangKy;
    private DatabaseDocTruyen databaseDocTruyen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_dang_nhap);
        AnhXa();

        databaseDocTruyen = new DatabaseDocTruyen(this);

        btnDangKy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ManDangNhap.this, ManDangKy.class);
                startActivity(intent);
            }
        });

        btnDangNhap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tentaikhoan = edtTaiKhoan.getText().toString().trim();
                String matkhau = edtMatKhau.getText().toString().trim();

                if (tentaikhoan.isEmpty() || matkhau.isEmpty()) {
                    Toast.makeText(ManDangNhap.this, "Vui lòng nhập tài khoản và mật khẩu", Toast.LENGTH_SHORT).show();
                } else {
                    checkLogin(tentaikhoan, matkhau);
                }
            }
        });
    }
    private void AnhXa() {
        edtTaiKhoan = findViewById(R.id.taikhoan);
        edtMatKhau = findViewById(R.id.matkhau);
        btnDangNhap = findViewById(R.id.dangnhap);
        btnDangKy = findViewById(R.id.dangky);
    }
    private void checkLogin(String tentaikhoan, String matkhau) {
        SQLiteDatabase db = databaseDocTruyen.getReadableDatabase();

        // Truy vấn tài khoản và mật khẩu
        Cursor cursor = db.rawQuery("SELECT * FROM " + DatabaseDocTruyen.TABLE_TAIKHOAN +
                        " WHERE " + DatabaseDocTruyen.TEN_TAI_KHOAN + " = ? AND " + DatabaseDocTruyen.MAT_KHAU + " = ?",
                new String[]{tentaikhoan, matkhau});

        if (cursor.moveToFirst()) {
            // Truy cập dữ liệu với chỉ số cột cố định
            int idd = cursor.getInt(0);
            String tentk = cursor.getString(1);
            String email = cursor.getString(3);
            int phanquyen = cursor.getInt(4);

            Intent intent = new Intent(ManDangNhap.this, MainActivity.class);
            intent.putExtra("idd", idd);
            intent.putExtra("tentaikhoan", tentk);
            intent.putExtra("email", email);
            intent.putExtra("phanq", phanquyen);
            startActivity(intent);

            Log.e("Đăng nhập:", "Thành công");
        } else {
            Toast.makeText(ManDangNhap.this, "Sai tài khoản hoặc mật khẩu", Toast.LENGTH_SHORT).show();
            Log.e("Đăng nhập:", "Không thành công");
        }

        cursor.close();
        db.close();
    }
}