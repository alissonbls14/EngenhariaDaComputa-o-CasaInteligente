package command;
import java.util.ArrayDeque;
import java.util.Deque;

public class ControleRemoto {
    private final Comando[] botoes = new Comando[6];
    private final Deque<Comando> pilhaDesfazer = new ArrayDeque<Comando>();
    private final Deque<Comando> pilhaRefazer = new ArrayDeque<Comando>();

    public void definirBotao(int numero, Comando comando) {
        validarNumero(numero);
        botoes[numero] = comando;
    }

    public void pressionar(int numero) {
        validarNumero(numero);
        Comando comando = botoes[numero];
        if (comando == null) {
            System.out.println("Aviso: botão " + numero + " está vazio.");
            return;
        }
        comando.executar();
        pilhaDesfazer.push(comando);
        pilhaRefazer.clear();
        System.out.println("Comando executado: " + comando.descricao());
    }

    public void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            System.out.println("Aviso: não há nada para desfazer.");
            return;
        }
        Comando comando = pilhaDesfazer.pop();
        comando.desfazer();
        pilhaRefazer.push(comando);
        System.out.println("Desfeito: " + comando.descricao());
    }

    public void refazer() {
        if (pilhaRefazer.isEmpty()) {
            System.out.println("Aviso: não há nada para refazer.");
            return;
        }
        Comando comando = pilhaRefazer.pop();
        comando.executar();
        pilhaDesfazer.push(comando);
        System.out.println("Refeito: " + comando.descricao());
    }

    private void validarNumero(int numero) {
        if (numero < 0 || numero >= botoes.length) {
            throw new IllegalArgumentException("O botão deve estar entre 0 e 5.");
        }
    }
}
