package com.example.laborator4;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class ActivitateImagini extends AppCompatActivity {

    private List<Bitmap> imagini = new ArrayList<>();
    private List<Imagini> lista = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_activitate_imagini);

        ListView lvImagini = findViewById(R.id.idLvImagini);


        List<String> linkuriImg = new ArrayList<>();
        linkuriImg.add("https://www.rompharm.ro/img/produse/dexainj400.png");
        linkuriImg.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcR8vtfVb24TmzF1IWMANsRWIDQ8_siCm-bZQp3kjEQodQ&s=10");
        linkuriImg.add("https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTe4snUsKIlAJdQ9Pdcgod9T-wPg4U6N_3FmNkzgJZNIA&s=10");
        linkuriImg.add("https://comenzi.farmaciatei.ro/medicamente-otc/sistemul-respirator/analgezice/nurofen-express-forte-400-mg-20-capsule-moi-reckitt-benckiser-p337396");
        linkuriImg.add("https://www.drmax.ro/medrol-32mg-tb-20-ph-upjohn");

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        executor.execute(new Runnable() {
            @Override
            public void run() {
                for (String link : linkuriImg) {
                    HttpURLConnection con = null;
                    try {
                        URL url = new URL(link);
                        con = (HttpURLConnection) url.openConnection();
                        InputStream is = con.getInputStream();
                        imagini.add(BitmapFactory.decodeStream(is));
                    } catch (Exception e) {
                        e.printStackTrace();
                        imagini.add(null);
                    }
                }


                handler.post(new Runnable() {
                    @Override
                    public void run() {
                        lista = new ArrayList<>();
                        lista.add(new Imagini("Dexametazona - solutie injectabila", imagini.get(0), "https://www.rompharm.ro/ro/dexa-inj"));
                        lista.add(new Imagini("Strepsils - pastile pentru gat", imagini.get(1), "https://www.strepsils.ro/"));
                        lista.add(new Imagini("Dexametazona - informatii generale", imagini.get(2), "https://ro.wikipedia.org/wiki/Dexametazon%C4%83"));
                        lista.add(new Imagini("Nurofen Forte - antiinflamator", imagini.get(3), "https://www.nurofen.ro/"));
                        lista.add(new Imagini("Paracetamol - analgezic si antipiretic", imagini.get(4), "https://ro.wikipedia.org/wiki/Paracetamol"));


                        ImageAdapter adapter = new ImageAdapter(lista, getApplicationContext(), R.layout.image_adapter);
                        lvImagini.setAdapter(adapter);
                    }
                });
            }
        });

        // Click pe item -> deschide activitatea cu WebView
        lvImagini.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(getApplicationContext(), WebViewActivity.class);
                intent.putExtra("link_web", lista.get(position).getLink());
                startActivity(intent);
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}