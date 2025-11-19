package com.example.appdoctruyen;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;

public class ManNoiDungTruyen extends AppCompatActivity {

    TextView txtTenTruyen, txtNoidung;
    EditText binhluan;
    Button gui, sua, xoa;
    ListView lv;
    ArrayList<String> listcmt;
    ArrayList<Integer> listcmtIds; // Store IDs of comments
    ArrayAdapter<String> myAdapter;
    SQLiteDatabase myDatabase;
    int selectedCommentId = -1; // ID of selected comment
    int idd, phanq; // User ID and role
    String tentaikhoan; // User account name
    int idTruyen; // Story ID

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_noi_dung_truyen);

        // Initialize views
        txtNoidung = findViewById(R.id.NoiDung);
        txtTenTruyen = findViewById(R.id.TenTruyen);
        binhluan = findViewById(R.id.binhluan);
        gui = findViewById(R.id.btngui);
        xoa = findViewById(R.id.btnxoa);
        sua = findViewById(R.id.btnsua);
        lv = findViewById(R.id.lv);

        // Get data from Intent
        Intent intent = getIntent();
        String tenTruyen = intent.getStringExtra("tentruyen");
        String noidung = intent.getStringExtra("noidung");
        phanq = intent.getIntExtra("phanq", 0); // User role
        idd = intent.getIntExtra("idd", 0); // User ID
        tentaikhoan = intent.getStringExtra("tentaikhoan"); // User account name
        idTruyen = intent.getIntExtra("ID", 0); // Story ID

        // Set story name and content
        txtTenTruyen.setText(tenTruyen);
        txtNoidung.setText(noidung);

        // Enable scrolling for TextView
        txtNoidung.setMovementMethod(new ScrollingMovementMethod());

        // Initialize comment list and adapter
        listcmt = new ArrayList<>();
        listcmtIds = new ArrayList<>(); // Initialize ID list
        myAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listcmt);
        lv.setAdapter(myAdapter);

        // Open or create database
        myDatabase = openOrCreateDatabase("phanbinhluan.db", MODE_PRIVATE, null);

        // Create table if not exists
        myDatabase.execSQL("CREATE TABLE IF NOT EXISTS binhluan (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "noidung TEXT NOT NULL, " +
                "user_id INTEGER NOT NULL, " +
                "idtruyen INTEGER NOT NULL" +
                ");");

        // Check if column "ten_tk" exists, if not add it
        if (!checkColumnExists("binhluan", "ten_tk")) {
            myDatabase.execSQL("ALTER TABLE binhluan ADD COLUMN ten_tk TEXT;");
        }

        // Handle "Send" button click
        gui.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String cmt = binhluan.getText().toString().trim();
                if (cmt.isEmpty()) {
                    Toast.makeText(ManNoiDungTruyen.this, "Vui lòng nhập nội dung bình luận", Toast.LENGTH_SHORT).show();
                    return;
                }

                ContentValues values = new ContentValues();
                values.put("noidung", cmt);
                values.put("user_id", idd); // Save User ID
                values.put("idtruyen", idTruyen); // Save Story ID
                values.put("ten_tk",tentaikhoan);
                long result = myDatabase.insert("binhluan", null, values);
                if (result != -1) {
                    Toast.makeText(ManNoiDungTruyen.this, "Thêm bình luận thành công", Toast.LENGTH_SHORT).show();
                    loadData();
                    binhluan.setText("");
                } else {
                    Toast.makeText(ManNoiDungTruyen.this, "Thêm bình luận thất bại", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Handle list item click
        // Handle list item click
        lv.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long id) {
                selectedCommentId = listcmtIds.get(position); // Get comment ID
                String selectedComment = listcmt.get(position);

                // Display comment content for editing
                binhluan.setText(selectedComment);

                // Set selectedCommentId to the ID of the selected comment
                selectedCommentId = listcmtIds.get(position);
            }
        });


        // Handle "Edit" button click
        // Handle "Edit" button click
        // Handle "Edit" button click
        sua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectedCommentId != -1) {
                    String updatedComment = binhluan.getText().toString().trim();
                    if (updatedComment.isEmpty()) {
                        Toast.makeText(ManNoiDungTruyen.this, "Vui lòng nhập nội dung bình luận mới", Toast.LENGTH_SHORT).show();
                        return;
                    }

                    ContentValues values = new ContentValues();
                    values.put("noidung", updatedComment);

                    // Sửa bình luận: admin có thể sửa tất cả, người dùng chỉ có thể sửa của họ
                    int updatedRows;
                    if (phanq == 2) { // Admin
                        updatedRows = myDatabase.update("binhluan", values, "id = ?", new String[]{String.valueOf(selectedCommentId)});
                    } else { // Người dùng
                        updatedRows = myDatabase.update("binhluan", values, "id = ? AND user_id = ?", new String[]{String.valueOf(selectedCommentId), String.valueOf(idd)});
                    }
                    if (updatedRows > 0) {
                        Toast.makeText(ManNoiDungTruyen.this, "Sửa bình luận thành công", Toast.LENGTH_SHORT).show();
                        loadData();
                        binhluan.setText("");
                        selectedCommentId = -1;
                    } else {
                        Toast.makeText(ManNoiDungTruyen.this, phanq == 2 ? "Sửa bình luận thất bại" : "Bạn chỉ có thể sửa bình luận của mình", Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Toast.makeText(ManNoiDungTruyen.this, "Vui lòng chọn bình luận để sửa", Toast.LENGTH_SHORT).show();
                }
            }
        });



        // Handle "Delete" button click
        xoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (selectedCommentId != -1) {
                    AlertDialog.Builder builder = new AlertDialog.Builder(ManNoiDungTruyen.this);
                    builder.setTitle("Xác nhận");
                    builder.setMessage("Bạn có muốn xóa bình luận này không?");
                    builder.setPositiveButton("Có", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialog, int which) {

                            // Delete comment: admin can delete all, users can only delete their own
                            int deletedRows;
                            if (phanq == 2) { // Admin
                                deletedRows = myDatabase.delete("binhluan", "id = ?", new String[]{String.valueOf(selectedCommentId)});
                            } else { // User
                                deletedRows = myDatabase.delete("binhluan", "id = ? AND user_id = ?", new String[]{String.valueOf(selectedCommentId), String.valueOf(idd)});
                            }
                            if (deletedRows > 0) {
                                Toast.makeText(ManNoiDungTruyen.this, "Xóa bình luận thành công", Toast.LENGTH_SHORT).show();
                                loadData();
                                binhluan.setText("");
                                selectedCommentId = -1;
                            } else {
                                Toast.makeText(ManNoiDungTruyen.this, phanq == 2 ? "Xóa bình luận thất bại" : "Bạn chỉ có thể xóa bình luận của mình", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
                    builder.setNegativeButton("Không", null);
                    builder.show();
                } else {
                    Toast.makeText(ManNoiDungTruyen.this, "Vui lòng chọn bình luận để xóa", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Load data initially when activity starts
        loadData();
    }

    // Method to load comment list from database and display in ListView
    private void loadData() {
        listcmt.clear();
        listcmtIds.clear();
        Cursor cursor = myDatabase.rawQuery("SELECT id, noidung, ten_tk FROM binhluan WHERE idtruyen = ?", new String[]{String.valueOf(idTruyen)});
        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndex("id")); // Column "id" is id
                String comment = cursor.getString(cursor.getColumnIndex("noidung")); // Column "noidung" is noidung
                String username = cursor.getString(cursor.getColumnIndex("ten_tk")); // Column "ten_tk" is ten_tk
                String displayComment = username + ": " + comment; // Combine username and comment
                listcmt.add(displayComment);
                listcmtIds.add(id); // Add comment ID to list
            } while (cursor.moveToNext());
        }
        cursor.close();
        myAdapter.notifyDataSetChanged();
    }

    // Method to check if a column exists in a table
    private boolean checkColumnExists(String tableName, String columnName) {
        String query = "PRAGMA table_info(" + tableName + ");";
        Cursor cursor = myDatabase.rawQuery(query, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String name = cursor.getString(cursor.getColumnIndex("name"));
                if (name.equals(columnName)) {
                    cursor.close();
                    return true;
                }
            }
            cursor.close();
        }
        return false;
    }
}
