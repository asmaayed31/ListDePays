package com.dsi.listdepays;

import android.content.Context;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class PaysAdapter extends ArrayAdapter<Pays> {
    private Context context;
    private List<Pays> listePays;

    public PaysAdapter(@NonNull Context context, @NonNull List<Pays> objects) {
        super(context, 0, objects);
        this.context = context;
        this.listePays = objects;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        LayoutInflater inflater = (LayoutInflater) context.getSystemService(context.LAYOUT_INFLATER_SERVICE);
        View rowView = inflater.inflate(R.layout.item_pays,parent,false);
        TextView nom = (TextView) rowView.findViewById(R.id.nomPays);
        TextView population = (TextView) rowView.findViewById(R.id.populationPays);
        ImageView idImage = (ImageView) rowView.findViewById(R.id.imageDrapeau);
        Pays pays = listePays.get(position);
        nom.setText(pays.getNom());
        population.setText(String.valueOf(pays.getPopulation()));
        idImage.setImageResource(pays.getImage());
        return rowView;
    }
}
