import Adapter.ControleUniversal;

public class MiRemoteApp {

    private ControleUniversal dispositivo;

    public MiRemoteApp(ControleUniversal dispositivo) {
        this.dispositivo = dispositivo;
    }

    public void assistir() {
        dispositivo.ligar();
        dispositivo.aumentatVolume();
        System.out.println("[CONTROLE]Assistindo...");
    }

    public void encerrar() {
        dispositivo.diminuirVolumer();
        dispositivo.desligar();
        System.out.println("[CONTROLE]Encerrando...");
    }
}