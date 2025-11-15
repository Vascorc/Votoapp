package com.example.votoinformado;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.votoinformado.models.Noticia;

import java.util.List;
public class NoticiasAdapter extends RecyclerView.Adapter<NoticiasAdapter.VH> {

    private List<Noticia> lista;

    public NoticiasAdapter(List<Noticia> lista) {
        this.lista = lista;
    }

    @NonNull
    @Override
    public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_noticia, parent, false);
        return new VH(v);
    }

    @Override
    public void onBindViewHolder(@NonNull VH holder, int position) {
        Noticia n = lista.get(position);

        holder.titulo.setText(n.getTitulo());
        holder.data.setText(n.getData());

        holder.itemView.setOnClickListener(v -> {
            Intent i = new Intent(v.getContext(), NoticiaDetalheActivity.class);
            i.putExtra("titulo", n.getTitulo());
            i.putExtra("data", n.getData());
            i.putExtra("descricao", n.getDescricao());
            i.putExtra("link", n.getLink());
            i.putExtra("imagemUrl", n.getImg());

            v.getContext().startActivity(i);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    static class VH extends RecyclerView.ViewHolder {

        TextView titulo, data;

        VH(View itemView) {
            super(itemView);
            titulo = itemView.findViewById(R.id.txtTitulo);
            data = itemView.findViewById(R.id.txtData);
        }
    }
}
