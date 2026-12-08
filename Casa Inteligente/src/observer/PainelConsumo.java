package observer;
import composite.Dispositivo;
import composite.ElementoCasa;

public class PainelConsumo implements ObservadorCasa {
    private final ElementoCasa casa;

    public PainelConsumo(ElementoCasa casa) {
        this.casa = casa;
    }

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        System.out.printf("Painel: consumo total = %.0f W%n", casa.consumoWatts());
    }
}
