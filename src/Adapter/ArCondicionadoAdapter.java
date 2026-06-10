package Adapter;
import Adapter.ControleUniversal;
import Api.ArCondicionadoApi;

public class ArCondicionadoAdapter implements ControleUniversal {

    private ArCondicionadoApi ar;

    public ArCondicionadoAdapter(ArCondicionadoApi ar) {
        this.ar = ar;
    }

    @Override
    public void ligar() {
        ar.ligar();
    }

    @Override
    public void desligar() {
        ar.desligar();
    }

    @Override
    public void aumentatVolume() {
        ar.aumentarTemperatura();
    }

    @Override
    public void diminuirVolumer() {
        ar.diminuirTemperatura();
    }
}