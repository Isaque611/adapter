import Adapter.ArCondicionadoAdapter;
import Adapter.ControleUniversal;
import Adapter.LgAdapter;
import Adapter.SamsungAdapter;
import Api.ArCondicionadoApi;
import Api.TvLgApi;
import Api.TvSamsungApi;

public class Main {
    public static void main(String[] args) {

        // Controlando uma Samsung
        ControleUniversal samsung = new SamsungAdapter(new TvSamsungApi());
        MiRemoteApp app1 = new MiRemoteApp(samsung);
        app1.assistir();
        app1.encerrar();

        System.out.println();

        // Controlando uma LG
        ControleUniversal lg = new LgAdapter(new TvLgApi());
        MiRemoteApp app2 = new MiRemoteApp(lg);
        app2.assistir();
        app2.encerrar();

        System.out.println();

        // Controlando Ar-condicionado (DEIXEI O AR AQUI APENAS PARA MOSTRAR QUE FOI FEITO, JA QUE FOI IMPLEMENTADO O API E O ADAPTER)
       /* ControleUniversal ar = new ArCondicionadoAdapter(new ArCondicionadoApi());
        MiRemoteApp app3 = new MiRemoteApp(ar);
        app3.assistir();
        app3.encerrar();
        */
    }
}