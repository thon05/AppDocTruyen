package com.example.appdoctruyen.adapter;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.appdoctruyen.MainActivity;
import com.example.appdoctruyen.R;
import com.example.appdoctruyen.model.chuyenmuc;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

//BaseAdapter
public class adapterchuyenmuc extends ArrayAdapter<chuyenmuc> {

    private Activity context;
    private int layout;
    private ArrayList<chuyenmuc> listchuyenmuc;

    public adapterchuyenmuc(Activity context1, int layout, ArrayList<chuyenmuc> listchuyenmuc) {
        super(context1, layout, listchuyenmuc);
        this.context = context1;
        this.layout = layout;
        this.listchuyenmuc = listchuyenmuc;
    }


    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = context.getLayoutInflater();

        convertView = inflater.inflate(layout, null);

        chuyenmuc cm = listchuyenmuc.get(position);

        ImageView img = convertView.findViewById(R.id.imageviewchuyenmmuc);
        img.setImageResource(cm.getHinhanhchuyenmuc());

        TextView txt = convertView.findViewById(R.id.textviewchuyenmuc);
        txt.setText(cm.getTenchuyenmuc());

        return convertView;
    }

}
