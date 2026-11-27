package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class ImageAdapter extends BaseAdapter {
   List<Imagini> imagini;
    private Context ctx;
    private int resLayout;


    public ImageAdapter(List<Imagini> imagini, Context ctx, int resLayout) {
        this.imagini = imagini;
        this.ctx = ctx;
        this.resLayout = resLayout;
    }

    @Override
    public int getCount() {
        return this.imagini.size();
    }

    @Override
    public Object getItem(int position) {
        return imagini.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
        View v = inflater.inflate(resLayout,parent,false);

        TextView descriere = v.findViewById(R.id.tvDescriere);
        ImageView poze = v.findViewById(R.id.ivImagine);

        Imagini img = (Imagini) getItem(position);


        descriere.setText(img.getText());
        poze.setImageBitmap(img.getImagine());

        return v;

    }
}
