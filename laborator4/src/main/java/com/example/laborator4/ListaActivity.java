package com.example.laborator4;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class ListaActivity extends AppCompatActivity {


    private List<Medicament> lista;
    private ArrayAdapter<Medicament> adapter;
    private int idModificat = 0;
    private MedicamentAdapter adapterMedicament;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_lista);
    //listview
        ListView lvMedicamente = findViewById(R.id.idLv);
        lista = getIntent().getParcelableArrayListExtra("lista_key");

        if(lista==null){
            lista = new ArrayList<>();
        }
    //adapter
//       adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,lista);
//        lvMedicamente.setAdapter(adapter);
// custom adapter
        adapterMedicament = new MedicamentAdapter(lista,getApplicationContext(),R.layout.list_cadapter);
        lvMedicamente.setAdapter(adapterMedicament);

    //toast
//        lvMedicamente.setOnItemClickListener((parent,view,position,id)->{
//            Medicament medSelectat = lista.get(position);
//            Toast.makeText(ListaActivity.this,medSelectat.toString(), Toast.LENGTH_LONG).show();
//        });

       lvMedicamente.setOnItemClickListener(new AdapterView.OnItemClickListener(){
        @Override
           public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
            Intent intentModif = new Intent(getApplicationContext(),AdaugareActivitate.class);
            //trimitem obiectul apasat
            intentModif.putExtra("medicament", lista.get(i));
            //salvam pozitia randului apasat
            idModificat=i;
            //deschidem activitatea cerand un rezultat
            startActivityForResult(intentModif,209);
            Toast.makeText(getApplicationContext(), lista.get(i).toString(), Toast.LENGTH_SHORT).show();
        }
       });


    //long click stergere
        lvMedicamente.setOnItemLongClickListener((parent,view,position,id)->{
            lista.remove(position);
            adapterMedicament.notifyDataSetChanged();
            Toast.makeText(ListaActivity.this, "Medicament sters", Toast.LENGTH_SHORT).show();
            return true;
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            if (requestCode == 209 && data != null) {
                lista.set(idModificat, data.getParcelableExtra("medicament_key"));
                adapterMedicament.notifyDataSetChanged();
            }
        }
    }
}