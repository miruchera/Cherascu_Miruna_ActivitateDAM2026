package com.example.laborator4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class MedicamentAdapter extends BaseAdapter {
    private List<Medicament> medicamente;
    private Context ctx;
    private int resLayout;
    public MedicamentAdapter(List<Medicament> _medicamente, Context _ctx, int _resLayout){
        this.medicamente = _medicamente;
        this.ctx = _ctx;
        this.resLayout = _resLayout;
    }


    @Override
    public int getCount(){
        return this.medicamente.size();
    }
    @Override
    public Object getItem(int position){
       return medicamente.get(position);
    }
    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        LayoutInflater inflater = LayoutInflater.from(ctx);
          View v = inflater.inflate(resLayout,parent,false);

        TextView denumireMed=v.findViewById(R.id.denumireMed);
        TextView efecteMed=v.findViewById(R.id.efecteMed);
        TextView administrareMed=v.findViewById(R.id.administrareMed);
        TextView culoareMed=v.findViewById(R.id.culoareMed);
        TextView ratingMed=v.findViewById(R.id.ratingMed);
        TextView retetaMed=v.findViewById(R.id.retetaMed);

        Medicament med = (Medicament) getItem(position);

        denumireMed.setText(med.getDenumire());
        efecteMed.setText(med.isAreEfecteSecundare()?"Da":"Nu");
        administrareMed.setText(med.getModAdministrare());
        culoareMed.setText(med.getCuloare());
        ratingMed.setText(String.valueOf(med.getRating()));
        retetaMed.setText(med.isNecesitaReteta()?"Da":"Nu");

        return v;
    }
}



//inflater: incarca resursa vizuala se pune intr un view
//luam obiectele de tip medicament si mapam
//parcelable- serializare care consuma mai putine resurse
//class X implements Parcelable si folosim add parcelable implementation: metodele writeToParcel
//si describeContents si Creator. obiectele sunt serializabile acum si pot fi transmise prin bundle