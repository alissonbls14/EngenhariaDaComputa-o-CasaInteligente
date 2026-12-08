package command;
import java.util.ArrayList;
import java.util.List;

public class MacroComando implements Comando {
    private final String nome;
    private final List<Comando> comandos;

    public MacroComando(String nome, List<Comando> comandos) {
        this.nome = nome;
        this.comandos = new ArrayList<Comando>(comandos);
    }

    @Override
    public void executar() {
        for (Comando comando : comandos) {
            comando.executar();
        }
    }

    @Override
    public void desfazer() {
        for (int i = comandos.size() - 1; i >= 0; i--) {
            comandos.get(i).desfazer();
        }
    }

    @Override
    public String descricao() {
        return nome;
    }
}
