package com.example.conversor_de_moneda;

import androidx.lifecycle.MutableLiveData;

public class Conversor {
    private String montoDolarMutable, montoEuroMutable, valorMuteable, informativoMuteable;
    private Boolean radioDolarMutable, radioEuroMutable, activadorDolarMutable, activadorEuroMutable;

    public Conversor(String montoDolarMutable, String montoEuroMutable, String valorMuteable, String informativoMuteable, Boolean radioDolarMutable, Boolean radioEuroMutable, Boolean activadorDolarMutable, Boolean activadorEuroMutable) {
        this.montoDolarMutable = montoDolarMutable;
        this.montoEuroMutable = montoEuroMutable;
        this.valorMuteable = valorMuteable;
        this.informativoMuteable = informativoMuteable;
        this.radioDolarMutable = radioDolarMutable;
        this.radioEuroMutable = radioEuroMutable;
        this.activadorDolarMutable = activadorDolarMutable;
        this.activadorEuroMutable = activadorEuroMutable;
    }

    public Conversor() {
    }

    public String getMontoDolarMutable() {
        return montoDolarMutable;
    }

    public void setMontoDolarMutable(String montoDolarMutable) {
        this.montoDolarMutable = montoDolarMutable;
    }

    public String getMontoEuroMutable() {
        return montoEuroMutable;
    }

    public void setMontoEuroMutable(String montoEuroMutable) {
        this.montoEuroMutable = montoEuroMutable;
    }

    public String getValorMuteable() {
        return valorMuteable;
    }

    public void setValorMuteable(String valorMuteable) {
        this.valorMuteable = valorMuteable;
    }

    public String getInformativoMuteable() {
        return informativoMuteable;
    }

    public void setInformativoMuteable(String informativoMuteable) {
        this.informativoMuteable = informativoMuteable;
    }

    public Boolean getRadioDolarMutable() {
        return radioDolarMutable;
    }

    public void setRadioDolarMutable(Boolean radioDolarMutable) {
        this.radioDolarMutable = radioDolarMutable;
    }

    public Boolean getRadioEuroMutable() {
        return radioEuroMutable;
    }

    public void setRadioEuroMutable(Boolean radioEuroMutable) {
        this.radioEuroMutable = radioEuroMutable;
    }

    public Boolean getActivadorDolarMutable() {
        return activadorDolarMutable;
    }

    public void setActivadorDolarMutable(Boolean activadorDolarMutable) {
        this.activadorDolarMutable = activadorDolarMutable;
    }

    public Boolean getActivadorEuroMutable() {
        return activadorEuroMutable;
    }

    public void setActivadorEuroMutable(Boolean activadorEuroMutable) {
        this.activadorEuroMutable = activadorEuroMutable;
    }
}
