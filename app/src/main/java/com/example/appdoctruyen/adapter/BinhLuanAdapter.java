package com.example.appdoctruyen.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.appdoctruyen.R;
import com.example.appdoctruyen.model.BinhLuan;

import java.util.ArrayList;

public class BinhLuanAdapter extends ArrayAdapter<BinhLuan> {

    private Context mContext;
    private ArrayList<BinhLuan> binhLuanList;

    public BinhLuanAdapter(Context context, ArrayList<BinhLuan> list) {
        super(context, 0, list);
        mContext = context;
        binhLuanList = list;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Check if the existing view is being reused, otherwise inflate the view
        if (convertView == null) {
            convertView = LayoutInflater.from(mContext).inflate(R.layout.item_binh_luan, parent, false);
        }

        // Get the data item for this position
        BinhLuan binhLuan = getItem(position);

        // Lookup view for data population
        TextView txtUserName = convertView.findViewById(R.id.txtUserName);
        TextView txtContent = convertView.findViewById(R.id.txtContent);

        // Populate the data into the template view using the data object
        txtUserName.setText(binhLuan.getUserName());
        txtContent.setText(binhLuan.getContent());

        // Return the completed view to render on screen
        return convertView;
    }
}