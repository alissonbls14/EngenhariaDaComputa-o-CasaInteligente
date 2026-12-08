package command;
import java.util.ArrayList;
import java.util.List;

import composite.Dispositivo;
import composite.ElementoCasa;

public class LigarComando implements Comando {
    private final ElementoCasa alvo;
    private List<Boolean> estadoAnterior = new ArrayList<Boolean>();

    public LigarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        guardarEstado();
        alvo.ligar();
    }

    private void guardarEstado() {
        estadoAnterior.clear();
        for (Dispositivo d : alvo.obterDispositivos()) {
            estadoAnterior.add(d.estaLigado());
        }
    }

    @Override
    public void desfazer() {
        restaurarEstado();
    }

    private void restaurarEstado() {
        List<Dispositivo> dispositivos = alvo.obterDispositivos();
        for (int i = 0; i < dispositivos.size(); i++) {
            if (estadoAnterior.get(i)) dispositivos.get(i).ligar();
            else dispositivos.get(i).desligar();
        }
    }

    @Override
    public String descricao() {
        return "Ligar " + alvo.nome();
    }
}
