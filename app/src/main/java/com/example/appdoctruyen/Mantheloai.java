package com.example.appdoctruyen;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.appdoctruyen.data.DatabaseDocTruyen;

import java.util.ArrayList;

public class Mantheloai extends AppCompatActivity {
    // Khai báo biến giao diện
    EditText edt_theloai,edt_tentruyen,edt_mota,edt_id;
    Button bt_them,bt_sua,bt_xoa,bt_hienthi,bt_back;
    //Khai báo ListView
    ListView lv;
    ArrayList<String> mylist;
    ArrayAdapter<String> myadapter;
    SQLiteDatabase databasetheloai;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_man_the_loai);
        edt_theloai = findViewById(R.id.edt_theloai);
        edt_tentruyen = findViewById(R.id.edt_truyen);
        edt_mota = findViewById(R.id.edt_mota);
        edt_id= findViewById(R.id.edt_id);
        bt_them = findViewById(R.id.them);
        bt_sua = findViewById(R.id.sua);
        bt_xoa = findViewById(R.id.xoa);
        bt_hienthi = findViewById(R.id.search);
        bt_back= findViewById(R.id.bt_back);

        // Tạo listview
        lv = findViewById(R.id.list_view);
        mylist = new ArrayList<>();
        myadapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,mylist);
        lv.setAdapter(myadapter);

        //mở cơ sở dữ liệu
        databasetheloai = openOrCreateDatabase("quanlithloai.db",MODE_PRIVATE,null);
        //tạo table để chứa dữ liệu
        try{
            String sql = "CREATE TABLE  TABLE_THELOAI_TRUYEN(ID_THE_LOAI  TEXT PRIMARY KEY , TEN_THE_LOAI  TEXT, TEN_TRUYEN  TEXT, MO_TA TEXT)";
            databasetheloai.execSQL(sql);
        }catch (Exception e){
            Log.e("Eror","Table đã tồn tại");
        }


        bt_them.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = edt_id.getText().toString();
                String ten_the_loai = edt_theloai.getText().toString();
                String ten_truyen = edt_tentruyen.getText().toString();
                String mo_ta = edt_mota.getText().toString();
                ContentValues myvalues = new ContentValues();
                myvalues.put("ID_THE_LOAI",id);
                myvalues.put("TEN_THE_LOAI",ten_the_loai);
                myvalues.put("TEN_TRUYEN",ten_truyen);
                myvalues.put("MO_TA",mo_ta);
                String msg="";
                if(databasetheloai.insert("TABLE_THELOAI_TRUYEN",null,myvalues)==-1){
                    msg="Fail to insert";
                }else {
                    msg="Insert successfully";
                }
                Toast.makeText(Mantheloai.this,msg,Toast.LENGTH_SHORT).show();
            }
        });


        bt_xoa.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = edt_id.getText().toString();
                int n = databasetheloai.delete("TABLE_THELOAI_TRUYEN","ID_THE_LOAI = ?",new String[]{id});
                String msg = "";
                if(n==0){
                    msg= " No record to Delete";
                }else {
                    msg = n+"record is deleted";
                }
                Toast.makeText(Mantheloai.this,msg,Toast.LENGTH_SHORT).show();

            }
        });


        bt_sua.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String id = edt_id.getText().toString();
                String the_loai = edt_theloai.getText().toString();
                String ten_truyen = edt_tentruyen.getText().toString();
                String mo_ta = edt_mota.getText().toString();

                ContentValues myvalue = new ContentValues();
                myvalue.put("ten_the_loai", the_loai);
                myvalue.put("ten_truyen", ten_truyen);
                myvalue.put("mo_ta", mo_ta);

                // Sửa thể loại với ID giả sử là 1
               int n= databasetheloai.update("TABLE_THELOAI_TRUYEN",myvalue,"ID_THE_LOAI = ?",new String[]{id});
               String msg="";
               if(n==0){
                   msg="No record to UPDATE";
               }else {
                   msg= n+ "record is UPDATE";
               }
                Toast.makeText(Mantheloai.this, "Sửa thể loại thành công", Toast.LENGTH_SHORT).show();
            }
        });


        bt_hienthi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
            mylist.clear();
            Cursor c = databasetheloai.query("TABLE_THELOAI_TRUYEN",null,null,null,null,null,null);
            c.moveToNext();
            String data="";
            while (c.isAfterLast()== false){
                data = c.getString(0)+ " - "+c.getString(1)+ " - "+c.getString(2)+ " - "+c.getString(3);
                c.moveToNext();
                mylist.add(data);
            }
                c.close();
                myadapter.notifyDataSetChanged();
            }
        });


        bt_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }
}
