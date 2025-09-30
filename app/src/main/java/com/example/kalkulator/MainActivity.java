package com.example.kalkulator;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText liczba1, liczba2;
    TextView wynik;
    Button reset, plus, minus, mnozenie, dzielenie, potega, pierwiastek;

    @SuppressLint("MissingInflatedId")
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
        liczba1 = findViewById(R.id.liczba1);
        liczba2 = findViewById(R.id.liczba2);
        reset = findViewById(R.id.reset);
        wynik = findViewById(R.id.wynik);
        plus = findViewById(R.id.plus);
        minus = findViewById(R.id.minus);
        mnozenie = findViewById(R.id.mnozenie);
        dzielenie = findViewById(R.id.dzielenie);
        potega = findViewById(R.id.potega);
        pierwiastek = findViewById(R.id.pierwiastek);

        plus.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            String num2 = liczba2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Wprowadź obie liczby", Toast.LENGTH_SHORT).show();
                return;
            }
            try{
                double a = Double.parseDouble(num1);
                double b = Double.parseDouble(num2);
                double suma = a + b;
                wynik.setText("Wynik: " + suma);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
        reset.setOnClickListener(v ->{
            liczba1.setText("");
            liczba2.setText("");
            wynik.setText("Wynik: ");
        });
        minus.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            String num2 = liczba2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Wprowadź obie liczby", Toast.LENGTH_SHORT).show();
                return;
            }
            try{
                double a = Double.parseDouble(num1);
                double b = Double.parseDouble(num2);
                double roznica = a - b;
                wynik.setText("Wynik: " + roznica);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
        mnozenie.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            String num2 = liczba2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Wprowadź obie liczby", Toast.LENGTH_SHORT).show();
                return;
            }
            try{
                double a = Double.parseDouble(num1);
                double b = Double.parseDouble(num2);
                double iloczyn = a * b;
                wynik.setText("Wynik: " + iloczyn);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
        dzielenie.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            String num2 = liczba2.getText().toString();
            if (num1.isEmpty() || num2.isEmpty()) {
                Toast.makeText(getApplicationContext(), "Wprowadź obie liczby", Toast.LENGTH_SHORT).show();
                return;
            }
            try{
                double a = Double.parseDouble(num1);
                double b = Double.parseDouble(num2);
                double iloraz = a / b;
                wynik.setText("Wynik: " + iloraz);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
        potega.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            try{
                double a = Double.parseDouble(num1);
                double sum = a * a;
                wynik.setText("Wynik: " + sum);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
        pierwiastek.setOnClickListener(v ->{
            String num1 = liczba1.getText().toString();
            try {
                double a = Double.parseDouble(num1);
                double wynikPierwiastka = Math.sqrt(a);
                wynik.setText("Wynik: " + wynikPierwiastka);
            }catch (NumberFormatException e){
                Toast.makeText(getApplicationContext(), "Niepoprawny format liczby", Toast.LENGTH_SHORT).show();
            }
        });
    }
}