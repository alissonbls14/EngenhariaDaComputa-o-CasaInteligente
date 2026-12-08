package observer;
import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limite;
    private boolean acimaDoLimite;

    public AlertaConsumo(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
        this.acimaDoLimite = casa.consumoWatts() > limite;
    }

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        boolean agoraAcima = casa.consumoWatts() > limite;
        if (agoraAcima && !acimaDoLimite) {
            System.out.printf("ALERTA: consumo ultrapassou %.0f W! Atual: %.0f W%n",
                    limite, casa.consumoWatts());
        }
        acimaDoLimite = agoraAcima;
    }
}
