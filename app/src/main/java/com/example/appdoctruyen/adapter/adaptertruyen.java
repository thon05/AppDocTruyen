package com.example.appdoctruyen.adapter;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.appdoctruyen.R;
import com.example.appdoctruyen.model.Truyen;
import com.squareup.picasso.Picasso;
import androidx.appcompat.widget.SearchView;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;

public class adaptertruyen extends BaseAdapter {

    private Context context;
    private ArrayList<Truyen> listtruyen;

    public adaptertruyen(Context context, ArrayList<Truyen> listtruyen) {
        this.context = context;
        this.listtruyen = listtruyen;
    }

    @Override
    public int getCount() {
        return listtruyen.size();
    }

    @Override
    public Object getItem(int position) {
        return listtruyen.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    public class ViewHolder {
        TextView txtTentruyen;
        ImageView imgtruyen;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        ViewHolder holder;

        if (convertView == null) {
            // tạo mới
            convertView = LayoutInflater.from(context).inflate(R.layout.new_truyen, parent, false);

            holder = new ViewHolder();
            holder.txtTentruyen = convertView.findViewById(R.id.textviewTenTruyen);
            holder.imgtruyen = convertView.findViewById(R.id.imgNewTruyen);

            convertView.setTag(holder);
        } else {
            // dùng lại view cũ
            holder = (ViewHolder) convertView.getTag();
        }

        // lấy dữ liệu
        Truyen truyen = listtruyen.get(position);
        holder.txtTentruyen.setText(truyen.getTenTruyen());

        // LOAD ẢNH BẰNG PICASSO
        String linkAnh = truyen.getAnh();

        if (linkAnh != null && !linkAnh.isEmpty()) {
            Picasso.get()
                    .load(linkAnh)
                    .placeholder(R.drawable.ic_baseline_cloud_download_24)
                    .error(R.drawable.ic_baseline_image_not_supported_24)
                    .into(holder.imgtruyen);
        } else {
            holder.imgtruyen.setImageResource(R.drawable.ic_baseline_image_not_supported_24);
        }

        return convertView;
    }

    public void filterList(ArrayList<Truyen> filteredList){
        listtruyen = filteredList;
        notifyDataSetChanged();
    }
}

