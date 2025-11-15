package com.example.votoinformado;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;

import androidx.appcompat.app.AppCompatActivity;

public class NoticiaDetalheActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_noticia_detalhe);

        TextView txtTitulo = findViewById(R.id.txtTituloDetalhe);
        TextView txtData = findViewById(R.id.txtDataDetalhe);
        TextView txtDescricao = findViewById(R.id.txtDescricaoDetalhe);
        ImageView img = findViewById(R.id.imgNoticiaDetalhe);

        txtTitulo.setText(getIntent().getStringExtra("titulo"));
        txtData.setText(getIntent().getStringExtra("data"));
        txtDescricao.setText(getIntent().getStringExtra("descricao"));
        String imagemUrl = getIntent().getStringExtra("imagemUrl");

        if(imagemUrl != null && !imagemUrl.isEmpty()){
            Glide.with(this)
                    .load(imagemUrl)
                    .into(img);
        }



    }
}
