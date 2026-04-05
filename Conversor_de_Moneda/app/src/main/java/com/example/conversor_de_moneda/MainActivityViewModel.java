package com.example.conversor_de_moneda;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

public class MainActivityViewModel extends AndroidViewModel {
    private MutableLiveData<Conversor> conversorMuteable;
    private  Conversor conversor;
    /*
    private MutableLiveData<String> montoDolarMutable;
    private MutableLiveData<String> montoEuroMutable;
    private MutableLiveData<Boolean> radioDolarMutable;
    private MutableLiveData<Boolean> radioEuroMutable;
    private MutableLiveData<Boolean> activadorDolarMutable;
    private MutableLiveData<Boolean> activadorEuroMutable;
    private MutableLiveData<String> valorMuteable;
    private MutableLiveData<String> informativoMuteable;*/

    public MainActivityViewModel(@NonNull Application application) {
        super(application);
    }

    public MutableLiveData<Conversor> getConversorMuteable() {
        if (conversorMuteable == null) {
            conversorMuteable = new MutableLiveData<>();
            conversor = new Conversor();
            conversor.setActivadorDolarMutable(false);
            conversor.setActivadorEuroMutable(false);
            conversor.setValorMuteable("");
            conversor.setMontoDolarMutable("");
            conversor.setMontoEuroMutable("");
            conversor.setRadioDolarMutable(false);
            conversor.setRadioEuroMutable(false);
            conversor.setInformativoMuteable("Eliga una opcion para realizar la conversion\"");
            conversorMuteable.setValue(conversor);
        }
        return conversorMuteable;
    }
    /*
    public LiveData<String> getDolarMutable(){
        if (montoDolarMutable == null) {
            montoDolarMutable = new MutableLiveData<>();
        }
        return montoDolarMutable;
    }
    public LiveData<String> getEuroMutable(){
        if (montoEuroMutable == null) {
            montoEuroMutable = new MutableLiveData<>();
        }
        return montoEuroMutable;
    }
    public LiveData<Boolean> getRadioDolarMutable(){
        if (radioDolarMutable == null) {
            radioDolarMutable = new MutableLiveData<>();
        }
        return radioDolarMutable;
    }
    public LiveData<Boolean> getRadioEuroMutable(){
        if (radioEuroMutable == null) {
            radioEuroMutable = new MutableLiveData<>();
        }
        return radioEuroMutable;
    }
    public MutableLiveData<Boolean> getActivadorDolarMutable() {
        if (activadorDolarMutable == null) {
            activadorDolarMutable = new MutableLiveData<>();
        }
        return activadorDolarMutable;
    }
    public MutableLiveData<Boolean> getActivadorEuroMutable() {
        if (activadorEuroMutable == null) {
            activadorEuroMutable = new MutableLiveData<>();
        }
        return activadorEuroMutable;
    }
    public MutableLiveData<String> getValorMuteable() {
        if (valorMuteable == null) {
            valorMuteable = new MutableLiveData<>();
        }
        return valorMuteable;
    }
    public LiveData<String> getInformativoMuteable(){
        if (informativoMuteable == null) {
            informativoMuteable = new MutableLiveData<>();
            informativoMuteable.setValue("Eliga una opcion para realizar la conversion");
        }
        return informativoMuteable;
    }*/
    public void dolarBotonRadio(boolean dolar){
        //ACtivo el radioButtonDolar y Desactivo su EditText
        conversor.setRadioDolarMutable(true);
        conversor.setActivadorDolarMutable(false);
        conversor.setMontoDolarMutable("");
        conversor.setMontoEuroMutable("");
        conversor.setValorMuteable("");
        //Desactivo el radioButtonEuro y Activo su EditText
        conversor.setRadioEuroMutable(false);
        conversor.setActivadorEuroMutable(true);
        //Informo
        conversor.setInformativoMuteable("Convercion a Dolar");
        //Lo paso
        conversorMuteable.setValue(conversor);
        /*
        radioDolarMutable.setValue(true);
        activadorDolarMutable.setValue(false);
        montoDolarMutable.setValue("");

        radioEuroMutable.setValue(false);
        activadorEuroMutable.setValue(true);

        informativoMuteable.setValue("Convercion a Dolar");*/
    }
    public void euroBotonRadio(boolean dolar){
        //Desactivo el radioButtonDolar y Activo su EditText
        conversor.setRadioDolarMutable(false);
        conversor.setActivadorDolarMutable(true);

        //Activo el radioButtonEuro y Desactivo su EditText
        conversor.setRadioEuroMutable(true);
        conversor.setActivadorEuroMutable(false);
        conversor.setMontoEuroMutable("");
        conversor.setMontoDolarMutable("");
        conversor.setValorMuteable("");
        //Informo
        conversor.setInformativoMuteable("Convercion a Euro");
        //Lo paso
        conversorMuteable.setValue(conversor);
        /*
        //Desactivo el radioButtonDolar y Activo su EditText
        radioDolarMutable.setValue(false);
        activadorDolarMutable.setValue(true);

        //Activo el radioButtonEuro y Desactivo su EditText
        radioEuroMutable.setValue(true);
        activadorEuroMutable.setValue(false);
        montoEuroMutable.setValue("");
        //Informo
        informativoMuteable.setValue("Convercion a Euro");*/
    }

    public void convertir(String dolar, String euro,String valor){
        if (conversor.getRadioDolarMutable()) {
            conversor.setValorMuteable(valor);
            if (euro.equals("")){
                conversor.setInformativoMuteable("Debe ingresar un monto en EUROS");
                conversorMuteable.setValue(conversor);
                return;
            }

            conversor.setMontoEuroMutable(euro);
            if (valor.equals("")) {
                String resultado =String.valueOf(Double.parseDouble(euro) * 0.5);
                conversor.setMontoDolarMutable(resultado);
                conversor.setInformativoMuteable("Euro : € "+euro+"\nTasa : 0.5\nDolar : U$D "+resultado);
            }else {
                String resultado2 =String.valueOf(Double.parseDouble(euro) * Double.parseDouble(valor));
                conversor.setMontoDolarMutable(resultado2);
                conversor.setInformativoMuteable("Euro : € "+euro+"\nTasa : "+valor+"\nDolar : U$D "+resultado2);
            }

            conversorMuteable.setValue(conversor);

        }else {
            conversor.setValorMuteable(valor);
            if (dolar.equals("")){
                conversor.setInformativoMuteable("Debe ingresar un monto en Dolares");
                conversorMuteable.setValue(conversor);
                return;
            }

            conversor.setMontoDolarMutable(dolar);;
            if (valor.equals("")) {
                String resultado =String.valueOf(Double.parseDouble(dolar) * 2);
                conversor.setMontoEuroMutable(resultado);
                conversor.setInformativoMuteable("Dolar : U$D "+dolar+"\nTasa : 2\nEuro : € "+resultado);
            }else {
                String resultado2 =String.valueOf(Double.parseDouble(dolar) * Double.parseDouble(valor));
                conversor.setMontoEuroMutable(resultado2);
                conversor.setInformativoMuteable("Dolar : U$D "+dolar+"\nTasa : "+valor+"\nEuro : € "+resultado2);
            }

            conversorMuteable.setValue(conversor);

        }
    }

}
