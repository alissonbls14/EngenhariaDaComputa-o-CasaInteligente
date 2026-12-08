package command;
import java.util.ArrayList;
import java.util.List;

import composite.Dispositivo;
import composite.ElementoCasa;

public class DesligarComando implements Comando {
    private final ElementoCasa alvo;
    private final List<Boolean> estadoAnterior = new ArrayList<Boolean>();

    public DesligarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        estadoAnterior.clear();
        for (Dispositivo d : alvo.obterDispositivos()) {
            estadoAnterior.add(d.estaLigado());
        }
        alvo.desligar();
    }

    @Override
    public void desfazer() {
        List<Dispositivo> dispositivos = alvo.obterDispositivos();
        for (int i = 0; i < dispositivos.size(); i++) {
            if (estadoAnterior.get(i)) dispositivos.get(i).ligar();
            else dispositivos.get(i).desligar();
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + alvo.nome();
    }
}
