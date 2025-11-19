package com.example.appdoctruyen;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import com.example.appdoctruyen.adapter.adaptertaikhoan;
import com.example.appdoctruyen.data.DatabaseDocTruyen;
import com.example.appdoctruyen.model.TaiKhoan;

import java.util.ArrayList;

public class ManTaiKhoan extends AppCompatActivity {
    private EditText dbtk, dbmk, dbemail;
    private Button btnupdate, btninsert, btnthoat;
    private ListView listView;
    private Spinner spinnerPhanQuyen;
    private ArrayList<TaiKhoan> arrayList;
    private adaptertaikhoan adaptertaikhoan;
    private DatabaseDocTruyen databaseDocTruyen;

    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_tai_khoan);

        AnhXa();
        HienThi();

        // Cách 1: Tạo ArrayList chứa các phân quyền
//        ArrayList<String> phanQuyenList = new ArrayList<>();
//        phanQuyenList.add("Người dùng");
//        phanQuyenList.add("Quản trị");
//        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, phanQuyenList);

        // Cách 2: Tạo adapter cho Spinner phân quyền
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.phan_quyen_array, android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPhanQuyen.setAdapter(adapter);

        btnthoat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });

        // INSERT
        btninsert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String taikhoan = dbtk.getText().toString().trim();
                String matkhau = dbmk.getText().toString().trim();
                String email = dbemail.getText().toString().trim();
                int phanquyen = spinnerPhanQuyen.getSelectedItemPosition() + 1; // Chọn phân quyền từ Spinner

                if (taikhoan.isEmpty() || matkhau.isEmpty() || email.isEmpty()) {
                    Toast.makeText(ManTaiKhoan.this, "Bạn chưa nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                    Log.e("Thông báo:", "Bạn chưa nhập đầy đủ thông tin");
                } else {
                    // Kiểm tra xem tài khoản đã tồn tại chưa
                    if (isTaiKhoanExists(taikhoan)) {
                        Toast.makeText(ManTaiKhoan.this, "Tài khoản đã tồn tại", Toast.LENGTH_SHORT).show();
                        Log.e("Thông báo:", "Tài khoản đã tồn tại");
                    } else {
                        // Thực hiện thêm tài khoản mới
                        TaiKhoan taiKhoan1 = new TaiKhoan(taikhoan, matkhau, email, phanquyen);
                        databaseDocTruyen.addTaiKhoan(taiKhoan1);
                        HienThi(); // Cập nhật danh sách tài khoản

                        // Xóa trắng EditText
                        dbtk.setText("");
                        dbmk.setText("");
                        dbemail.setText("");

                        Toast.makeText(ManTaiKhoan.this, "Thêm tài khoản thành công", Toast.LENGTH_SHORT).show();
                        Log.i("Thông báo:", "Thêm tài khoản thành công");
                    }
                }
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                TaiKhoan taiKhoan = arrayList.get(i);

                dbtk.setText(taiKhoan.getmTenTaiKhoan());
                dbmk.setText(taiKhoan.getmMatKhau());
                dbemail.setText(taiKhoan.getmEmail());
                spinnerPhanQuyen.setSelection(taiKhoan.getmPhanQuyen() - 1); // Đặt phân quyền vào Spinner

                selectedPosition = i;
            }
        });
        // UPDATE
        btnupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectedPosition != -1) {
                    // Lấy ID của tài khoản đã chọn
                    int itemid = arrayList.get(selectedPosition).getmId();

                    // Tạo ContentValues để cập nhật
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(DatabaseDocTruyen.TEN_TAI_KHOAN, dbtk.getText().toString().trim());
                    contentValues.put(DatabaseDocTruyen.MAT_KHAU, dbmk.getText().toString().trim());
                    contentValues.put(DatabaseDocTruyen.EMAIL, dbemail.getText().toString().trim());
                    contentValues.put(DatabaseDocTruyen.PHAN_QUYEN, spinnerPhanQuyen.getSelectedItemPosition() + 1); // Chọn phân quyền từ Spinner

                    // Cập nhật cơ sở dữ liệu
                    databaseDocTruyen.updateTaiKhoan(itemid, contentValues);

                    // Cập nhật ArrayList và Adapter
                    arrayList.get(selectedPosition).setmTenTaiKhoan(dbtk.getText().toString().trim());
                    arrayList.get(selectedPosition).setmMatKhau(dbmk.getText().toString().trim());
                    arrayList.get(selectedPosition).setmEmail(dbemail.getText().toString().trim());
                    arrayList.get(selectedPosition).setmPhanQuyen(spinnerPhanQuyen.getSelectedItemPosition() + 1); // Cập nhật phân quyền
                    adaptertaikhoan.notifyDataSetChanged();

                    // Xóa trắng EditText
                    dbtk.setText("");
                    dbmk.setText("");
                    dbemail.setText("");

                    // Đặt lại vị trí
                    selectedPosition = -1;

                    Toast.makeText(ManTaiKhoan.this, "Sửa tài khoản thành công", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ManTaiKhoan.this, "Chọn mục để sửa", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // DELETE
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int iii, long l) {
                AlertDialog.Builder alertdialog = new AlertDialog.Builder(ManTaiKhoan.this);
                alertdialog.setTitle("XÓA TÀI KHOẢN");
                alertdialog.setMessage("Chắc chắn muốn xóa?");
                alertdialog.setPositiveButton("Không", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                });
                alertdialog.setNegativeButton("Có", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        // Xóa tài khoản khỏi cơ sở dữ liệu
                        int index = arrayList.get(iii).getmId();
                        databaseDocTruyen.deleteTaiKhoan(index);

                        // Xóa tài khoản khỏi ArrayList
                        arrayList.remove(iii);

                        adaptertaikhoan.notifyDataSetChanged();
                        Toast.makeText(ManTaiKhoan.this, "Xóa tài khoản thành công", Toast.LENGTH_SHORT).show();
                    }
                });
                alertdialog.show();
                return true;
            }
        });
    }

    // Ánh xạ các View
    private void AnhXa() {
        dbtk = findViewById(R.id.dbtk);
        dbmk = findViewById(R.id.dbmk);
        dbemail = findViewById(R.id.dbemail);
        btnthoat = findViewById(R.id.btnthoat);
        btnupdate = findViewById(R.id.btnupdate);
        btninsert = findViewById(R.id.btninsert);
        listView = findViewById(R.id.listviewAdmin);
        spinnerPhanQuyen = findViewById(R.id.spinnerPhanQuyen); // Ánh xạ Spinner
    }

    // Tải tất cả tài khoản từ cơ sở dữ liệu và hiển thị chúng trong ListView
    private void HienThi() {
        databaseDocTruyen = new DatabaseDocTruyen(this);
        arrayList = new ArrayList<>();
        Cursor cursor = databaseDocTruyen.getAllTaiKhoan();

        while (cursor.moveToNext()) {
            int idTK = cursor.getInt(0); // ID
            String tk = cursor.getString(1); // Tên tài khoản
            String mk = cursor.getString(2); // Mật khẩu
            String gmail = cursor.getString(3); // Email
            int pq = cursor.getInt(4); // Phân quyền
            arrayList.add(new TaiKhoan(idTK, tk, mk, gmail, pq));
        }
        adaptertaikhoan = new adaptertaikhoan(this, R.layout.new_taikhoan, arrayList); // Đảm bảo item_taikhoan là layout của từng item
        listView.setAdapter(adaptertaikhoan);

        cursor.close(); // Đóng Cursor để giải phóng tài nguyên
    }

    // Kiểm tra xem tài khoản đã tồn tại trong cơ sở dữ liệu chưa
    private boolean isTaiKhoanExists(String tentaikhoan) {
        Cursor cursor = databaseDocTruyen.getTaiKhoanByTentaikhoan(tentaikhoan);
        boolean exists = cursor.getCount() > 0;
        cursor.close();
        return exists;
    }

}