package com.example.belajar.Toko.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.menu.MenuView;

import com.example.belajar.R;
import com.example.belajar.Toko.model.Pelanggan;

import org.jetbrains.annotations.Nullable;
import org.w3c.dom.Text;

import java.util.List;

public class PelangganAdapter extends ArrayAdapter<Pelanggan> {

    public PelangganAdapter(

            @NonNull Context context,

            @NonNull List<Pelanggan> data){
        super(context, 0, data);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View itemView = convertView;
        if (itemView == null) {
            itemView = LayoutInflater.from(getContext()).inflate(R.layout.item_pelanggan, parent, false);
        }

        Pelanggan pelanggan = getItem(position);
        if (pelanggan != null) {
            TextView txtInisial = itemView.findViewById(R.id.txtPelangganInisial);
            TextView txtNama = itemView.findViewById(R.id.txtPelanggaNama);
            TextView txtHP = itemView.findViewById(R.id.txtPelangganHP);
            TextView txtAlamat = itemView.findViewById(R.id.txtPelangganAlamat);
            TextView txtStatus = itemView.findViewById(R.id.txtPelangganStatus);

            txtInisial.setText(pelanggan.getInisial());
            txtNama.setText(pelanggan.getnama());
            txtHP.setText(pelanggan.getNo_HP());
            txtAlamat.setText(pelanggan.getAlamat());
            txtStatus.setText(pelanggan.getStatus());

            if ("Aktif".equalsIgnoreCase(pelanggan.getStatus())) {
                txtStatus.setBackgroundResource(R.drawable.baseline_square_24);
                txtStatus.setTextColor(getContext().getResources().getColor(R.color.Green));
            } else {
                txtStatus.setBackgroundResource(R.drawable.baseline_circle_24);
                txtStatus.setTextColor(getContext().getResources().getColor(R.color.black));
            }
        }

        return itemView;
    }


}
