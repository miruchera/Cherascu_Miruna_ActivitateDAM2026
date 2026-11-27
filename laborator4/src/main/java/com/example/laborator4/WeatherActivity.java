package com.example.laborator4;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

public class WeatherActivity extends AppCompatActivity {

    private EditText etVreme;
    private static String api_key = "zpka_e05257f68fce4841a52502cbea04515b_6864fa42";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_weather);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etVreme = findViewById(R.id.etVreme);
        Spinner spZile = findViewById(R.id.spZile);
        Button btnCautaOras = findViewById(R.id.btnKey);
        TextView tv = findViewById(R.id.tvCod);

        String[] optiuni = {"1 zi", "5 zile"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, optiuni);
        spZile.setAdapter(adapter);

        Executor executor = Executors.newSingleThreadExecutor();
        Handler handler = new Handler(Looper.getMainLooper());

        btnCautaOras.setOnClickListener(v -> {
            String oras = etVreme.getText().toString();
            String optiune = spZile.getSelectedItem().toString();
            String metoda = optiune.equals("1 zi") ? "1day" : "5day";

            executor.execute(new Runnable() {
                @Override
                public void run() {
                    try {
                        String link = "https://dataservice.accuweather.com/locations/v1/cities/search?apikey=" + api_key + "&q=" + oras;
                        URL url = new URL(link);
                        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                        StringBuilder builder = new StringBuilder();
                        String linie;
                        while ((linie = reader.readLine()) != null) {
                            builder.append(linie);
                        }
                        reader.close();

                        JSONArray vector = new JSONArray(builder.toString());
                        JSONObject obiect = vector.getJSONObject(0);
                        String cheieOras = obiect.getString("Key");

                        String linkVreme = "https://dataservice.accuweather.com/forecasts/v1/daily/" + metoda + "/" + cheieOras + "?apikey=" + api_key + "&metric=true";
                        URL urlVreme = new URL(linkVreme);
                        HttpURLConnection connVreme = (HttpURLConnection) urlVreme.openConnection();
                        BufferedReader readerVreme = new BufferedReader(new InputStreamReader(connVreme.getInputStream()));
                        StringBuilder builderVreme = new StringBuilder();
                        while ((linie = readerVreme.readLine()) != null) {
                            builderVreme.append(linie);
                        }
                        readerVreme.close();

                        JSONObject jsonVreme = new JSONObject(builderVreme.toString());
                        JSONArray dailyForecasts = jsonVreme.getJSONArray("DailyForecasts");
                        StringBuilder rezultat = new StringBuilder();

                        for (int i = 0; i < dailyForecasts.length(); i++) {
                            JSONObject zi = dailyForecasts.getJSONObject(i);
                            JSONObject temp = zi.getJSONObject("Temperature");
                            double min = temp.getJSONObject("Minimum").getDouble("Value");
                            double max = temp.getJSONObject("Maximum").getDouble("Value");

                            rezultat.append("Ziua ").append(i + 1)
                                    .append(" -> Min: ").append(min).append(" C, Max: ").append(max).append(" C\n");
                        }

                        String textFinal = rezultat.toString();
                        handler.post(new Runnable() {
                            @Override
                            public void run() {
                                tv.setText(textFinal);
                            }
                        });
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
        });
    }
}