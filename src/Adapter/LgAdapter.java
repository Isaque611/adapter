package Adapter;

import Api.TvLgApi;

public class LgAdapter implements ControleUniversal {

    public final TvLgApi tv;

    public LgAdapter(TvLgApi tv) {
        this.tv = tv;
    }

    @Override
    public void ligar() {
    tv.ligarTv();

    }

    @Override
    public void desligar() {
    tv.desligarTv();
    }

    @Override
    public void aumentatVolume() {
    tv.aumentarSom();
    }

    @Override
    public void diminuirVolumer() {
    tv.reduzirSom();
    }
}
