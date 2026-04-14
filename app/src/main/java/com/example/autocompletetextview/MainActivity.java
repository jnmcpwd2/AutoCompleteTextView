package com.example.autocompletetextview;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.MultiAutoCompleteTextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private AutoCompleteTextView autoCompleteCountry, autoCompleteName;
    private MultiAutoCompleteTextView multiAutoComplete;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        autoCompleteCountry = findViewById(R.id.autoCompleteCountry);
        autoCompleteName = findViewById(R.id.autoCompleteName);
        multiAutoComplete = findViewById(R.id.multiAutoComplete);
        btnConfirm = findViewById(R.id.btnConfirm);

        String[] countries = getResources().getStringArray(R.array.countries_array);
        ArrayAdapter<String> countryAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, countries);

        autoCompleteCountry.setAdapter(countryAdapter);
        multiAutoComplete.setAdapter(countryAdapter);

        multiAutoComplete.setTokenizer(new MultiAutoCompleteTextView.CommaTokenizer());

        String[] names = getResources().getStringArray(R.array.names_array);
        ArrayAdapter<String> nameAdapter = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, names);

        autoCompleteName.setAdapter(nameAdapter);

        autoCompleteCountry.setOnItemClickListener((parent, view, position, id) -> {
            String selected = parent.getItemAtPosition(position).toString();
            Toast.makeText(this, "Kraj: " + selected, Toast.LENGTH_SHORT).show();
        });

        autoCompleteName.setOnItemClickListener((parent, view, position, id) -> {
            String selected = parent.getItemAtPosition(position).toString();
            Toast.makeText(this, "Imię: " + selected, Toast.LENGTH_SHORT).show();
        });

        btnConfirm.setOnClickListener(v -> {
            String kraj = autoCompleteCountry.getText().toString();
            String imie = autoCompleteName.getText().toString();
            String wiele = multiAutoComplete.getText().toString();

            Toast.makeText(this, "Kraj: " + kraj + "\nImię: " + imie + "\nWiele: " + wiele, Toast.LENGTH_LONG).show();}
        );
    }
}