package com.example.appdoctruyen.adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.appdoctruyen.R;
import com.example.appdoctruyen.model.TaiKhoan;

import java.util.ArrayList;

public class adaptertaikhoan extends ArrayAdapter<TaiKhoan> {
    Activity activity;
    int layout;
    ArrayList<TaiKhoan> arrayList;

    public adaptertaikhoan(Activity activity, int layout, ArrayList<TaiKhoan> arrayList) {
        super(activity, layout, arrayList);
        this.activity = activity;
        this.layout = layout;
        this.arrayList = arrayList;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {

        // Lớp để chuyển đổi XML layout thành View đối tượng.
        LayoutInflater layoutInflater = activity.getLayoutInflater();

        convertView = layoutInflater.inflate(layout, null);

        TaiKhoan taiKhoan = arrayList.get(position);

        // ánh xạ
        TextView tk = convertView.findViewById(R.id.txtTK);
        tk.setText(taiKhoan.getmTenTaiKhoan());

        TextView gmail = convertView.findViewById(R.id.txtGmail);
        gmail.setText(taiKhoan.getmEmail());

        TextView tvPhanQuyen = convertView.findViewById(R.id.tvPhanQuyen); // Thêm TextView cho phân quyền
        tvPhanQuyen.setText(taiKhoan.getmPhanQuyen() == 1 ? "Người dùng" : "Quản trị"); // Hiển thị phân quyền

        return convertView;
    }
}