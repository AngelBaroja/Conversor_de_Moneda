package com.example.conversor_de_moneda;

import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;

import com.example.conversor_de_moneda.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;
    private MainActivityViewModel mv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        mv= ViewModelProvider.AndroidViewModelFactory.getInstance(getApplication()).create(MainActivityViewModel.class);
        mv.getConversorMuteable().observe(this, new Observer<Conversor>() {
            @Override
            public void onChanged(Conversor conversor) {
                binding.rbDolar.setChecked(conversor.getRadioDolarMutable());
                binding.rbEuro.setChecked(conversor.getRadioEuroMutable());
                binding.etDolar.setText(conversor.getMontoDolarMutable());
                binding.etEuro.setText(conversor.getMontoEuroMutable());
                binding.etDolar.setEnabled(conversor.getActivadorDolarMutable());
                binding.etValor.setEnabled(true);
                binding.etValor.setText(conversor.getValorMuteable());
                binding.etEuro.setEnabled(conversor.getActivadorEuroMutable());
                binding.tvInformativo.setText(conversor.getInformativoMuteable());
            }
        }); /*
        mv.getRadioDolarMutable().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean seleccionado) {
                binding.rbDolar.setChecked(seleccionado);
            }
        });
        mv.getRadioEuroMutable().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean seleccionado) {
                binding.rbEuro.setChecked(seleccionado);
            }
        });
        mv.getDolarMutable().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String valorDolar) {
                binding.etDolar.setText(valorDolar);
            }
        });
        mv.getEuroMutable().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String valorEuro) {
                binding.etEuro.setText(valorEuro);
            }
        });
        mv.getActivadorDolarMutable().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean activador) {

                binding.etDolar.setEnabled(activador);
                binding.etValor.setEnabled(true);
            }
        });
        mv.getActivadorEuroMutable().observe(this, new Observer<Boolean>() {
            @Override
            public void onChanged(Boolean activador) {
                binding.etEuro.setEnabled(activador);
            }
        });
        mv.getInformativoMuteable().observe(this, new Observer<String>() {
            @Override
            public void onChanged(String s) {
                binding.tvInformativo.setText(s);
            }
        });*/
        binding.rbDolar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mv.dolarBotonRadio(true);
            }
        });
        binding.rbEuro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mv.euroBotonRadio(true);
            }
        });
        binding.bConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String dolar = binding.etDolar.getText().toString();
                String euro = binding.etEuro.getText().toString();
                String valor = binding.etValor.getText().toString();
                mv.convertir(dolar, euro, valor);
            }
        });

    }
}