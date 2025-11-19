package com.example.appdoctruyen;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import com.example.appdoctruyen.adapter.adaptertruyen;
import com.example.appdoctruyen.data.DatabaseDocTruyen;
import com.example.appdoctruyen.model.Truyen;

import java.util.ArrayList;

public class ManTruyen extends AppCompatActivity {

    EditText edtTieuDe, edtNoiDung, edtAnh;
    Button btnupdate, btnDangBai;
    ListView listView;
    ArrayList<Truyen> TruyenArrayList;
    adaptertruyen adaptertruyen;
    DatabaseDocTruyen databaseDocTruyen;

    private int selectedPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_truyen);

        AnhXa();
        HienThi();

        // ADD
        btnDangBai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String tentruyen = edtTieuDe.getText().toString();
                String noidung = edtNoiDung.getText().toString();
                String img = edtAnh.getText().toString();

                Intent intent = getIntent();
                int id = intent.getIntExtra("Id", 0);

                if (tentruyen.equals("") || noidung.equals("") || img.equals("")) {
                    Toast.makeText(ManTruyen.this, "Yêu cầu nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                } else {
                    Truyen truyen = new Truyen(tentruyen, noidung, img, id);
                    databaseDocTruyen.addTruyen(truyen);

                    // Thêm truyện và Cập nhật ArrayList
                    TruyenArrayList.add(truyen);
                    adaptertruyen.notifyDataSetChanged();

                    // Xóa trắng EditText
                    edtTieuDe.setText("");
                    edtNoiDung.setText("");
                    edtAnh.setText("");

                    Toast.makeText(ManTruyen.this, "Thêm truyện thành công", Toast.LENGTH_SHORT).show();
                }
            }
        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                Truyen selectedTruyen = TruyenArrayList.get(position);

                edtTieuDe.setText(selectedTruyen.getTenTruyen());
                edtNoiDung.setText(selectedTruyen.getNoiDung());
                edtAnh.setText(selectedTruyen.getAnh());

                selectedPosition = position;
            }
        });
        // UPDATE
        btnupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedPosition != -1) {
                    // Lấy ID đã chọn
                    int idtruyen = TruyenArrayList.get(selectedPosition).getID();

                    // Tạo ContentValues để cập nhật
                    ContentValues values = new ContentValues();
                    values.put("tentruyen", edtTieuDe.getText().toString());
                    values.put("noidung", edtNoiDung.getText().toString());
                    values.put("anh", edtAnh.getText().toString());

                    // Cập nhật cơ sở dữ liệu
                    databaseDocTruyen.updateTruyen(idtruyen, values);

                    // Cập nhật ArrayList và Adapter
                    TruyenArrayList.get(selectedPosition).setTenTruyen(edtTieuDe.getText().toString());
                    TruyenArrayList.get(selectedPosition).setNoiDung(edtNoiDung.getText().toString());
                    TruyenArrayList.get(selectedPosition).setAnh(edtAnh.getText().toString());
                    adaptertruyen.notifyDataSetChanged();

                    // Xóa trắng EditText
                    edtTieuDe.setText("");
                    edtNoiDung.setText("");
                    edtAnh.setText("");

                    // Đặt lại vị trí
                    selectedPosition = -1;

                    Toast.makeText(ManTruyen.this, "Sửa truyện thành công", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(ManTruyen.this, "Chọn truyện muốn sửa", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // DELETE
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int iii, long l) {
                AlertDialog.Builder alertDialog = new AlertDialog.Builder(ManTruyen.this);
                alertDialog.setTitle("XÓA TRUYỆN");
                alertDialog.setMessage("Chắn chắn muốn xóa?");
                alertDialog.setPositiveButton("Không", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.cancel();
                    }
                });
                alertDialog.setNegativeButton("Có", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        int idtruyen = TruyenArrayList.get(iii).getID();
                        // Xóa trong SQL
                        databaseDocTruyen.deleteTruyen(idtruyen);
                        // Xóa trong ArrayList
                        TruyenArrayList.remove(iii);

                        adaptertruyen.notifyDataSetChanged();
                        Toast.makeText(ManTruyen.this, "Xóa truyện thành công", Toast.LENGTH_SHORT).show();
                    }
                });
                alertDialog.show();
                return true;
            }
        });
    }

    //ánh xạ
    public void AnhXa() {
        listView = findViewById(R.id.listviewAdmin);
        btnupdate = findViewById(R.id.btnupdate);
        btnDangBai = findViewById(R.id.dbdangbai);
        edtTieuDe = findViewById(R.id.dbtk);
        edtNoiDung = findViewById(R.id.dbmk);
        edtAnh = findViewById(R.id.dbemail);
    }
    // Gán tất cả DL từ cơ sở dữ liệu và hiển thị chúng trong ListView
    public void HienThi() {
        TruyenArrayList = new ArrayList<>();
        databaseDocTruyen = new DatabaseDocTruyen(this);
        Cursor cursor1 = databaseDocTruyen.getAllTruyen();

        while (cursor1.moveToNext()) {
            int id = cursor1.getInt(0);
            String tentruyen = cursor1.getString(1);
            String noidung = cursor1.getString(2);
            String anh = cursor1.getString(3);
            int id_tk = cursor1.getInt(4);
            TruyenArrayList.add(new Truyen(id, tentruyen, noidung, anh, id_tk));
        }

        adaptertruyen = new adaptertruyen(getApplicationContext(), TruyenArrayList);
        listView.setAdapter(adaptertruyen);

        cursor1.moveToFirst();
        cursor1.close();
    }
}