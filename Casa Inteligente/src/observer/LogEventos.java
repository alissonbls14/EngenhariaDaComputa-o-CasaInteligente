package observer;
import java.util.ArrayList;
import java.util.List;

import composite.Dispositivo;

public class LogEventos implements ObservadorCasa {
    private final List<String> eventos = new ArrayList<String>();

    @Override
    public void dispositivoMudou(Dispositivo dispositivo) {
        eventos.add(dispositivo.nome() + ": " + (dispositivo.estaLigado() ? "ligado" : "desligado"));
    }

    public void imprimir() {
        System.out.println("\\n=== LOG DE EVENTOS ===");
        if (eventos.isEmpty()) {
            System.out.println("(nenhum evento)");
            return;
        }
        for (String evento : eventos) {
            System.out.println(evento);
        }
    }
}
