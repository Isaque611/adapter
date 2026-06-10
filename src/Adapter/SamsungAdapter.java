package Adapter;

import Api.TvSamsungApi;

public class SamsungAdapter implements ControleUniversal {

    private TvSamsungApi samsung;

    public SamsungAdapter(TvSamsungApi samsung) {
        this.samsung = samsung;
    }

    @Override
    public void ligar() {
        samsung.ligarTv();
    }

    @Override
    public void desligar() {
        samsung.desligarTv();
    }

    @Override
    public void aumentatVolume() {
        samsung.aumentarSom();
    }

    @Override
    public void diminuirVolumer() {
        samsung.reduzirSom();
    }
}