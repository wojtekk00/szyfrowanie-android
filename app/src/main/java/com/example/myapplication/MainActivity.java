package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    EditText editTextSlowo;
    EditText editTextKlucz;
    TextView textViewZaszyfrowane;
    Button buttonZaszyfruj;
    Button buttonWyslijSms;
    String slowo;
    int klucz;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        editTextSlowo = findViewById(R.id.editTextSlowo);
        editTextKlucz = findViewById(R.id.editTextKlucz);
        textViewZaszyfrowane = findViewById(R.id.textViewZaszyfrowane);

        buttonZaszyfruj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                slowo = editTextSlowo.getText().toString();
                String wynik = szyfrujCezarem(slowo, klucz);
                textViewZaszyfrowane.setText(wynik);
            }
        });
    }

    public static String szyfrujCezarem(String slowoDoSzyfrowania, int klucz){
        String zaszyfrowaneSlowo="";
        String alfabet = "abcdefghijklmnoprstuvwxyz";
        String alfabetPrzesuniety;
        klucz = klucz%26;
        if (klucz>0){
            alfabetPrzesuniety = alfabet.substring(klucz)+alfabet.substring(0, klucz);
        }
        else{
            alfabetPrzesuniety = alfabet.substring(alfabet.length()+klucz)+alfabet.substring(0, alfabet.length()+klucz);
        }
        for (int i=0; i<slowoDoSzyfrowania.length(); i++){
            if (slowoDoSzyfrowania.charAt(i) == ' '){
                zaszyfrowaneSlowo += ' ';
                continue;
            }
            int indeks = alfabet.indexOf(slowoDoSzyfrowania.charAt(i));
            zaszyfrowaneSlowo += alfabetPrzesuniety.charAt(indeks);
        }

        return zaszyfrowaneSlowo;
    }
}

