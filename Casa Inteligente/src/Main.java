import java.util.Arrays;

import command.AjustarTemperaturaComando;
import command.Comando;
import command.ControleRemoto;
import command.DesligarComando;
import command.LigarComando;
import command.MacroComando;
import composite.ArCondicionado;
import composite.ElementoCasa;
import composite.Grupo;
import composite.Lampada;
import composite.Televisao;
import observer.AlertaConsumo;
import observer.LogEventos;
import observer.PainelConsumo;

public class Main {
    private static void mostrarConsumo(String etapa, ElementoCasa casa) {
        System.out.printf("%-34s %.0f W%n", etapa, casa.consumoWatts());
    }

    public static void main(String[] args) {
        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo andarSuperior = new Grupo("Andar superior");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo quarto = new Grupo("Quarto");

        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado ar = new ArCondicionado("Ar do quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(ar);

        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        andarSuperior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(andarSuperior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000);
        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));

        MacroComando boaNoite = new MacroComando("Cena Boa noite", Arrays.<Comando>asList(
                new DesligarComando(terreo),
                new DesligarComando(lampadaQuarto),
                new AjustarTemperaturaComando(ar, 22),
                new LigarComando(ar)
        ));
        controle.definirBotao(2, boaNoite);
        controle.definirBotao(3, new AjustarTemperaturaComando(ar, 18));

        System.out.println("=== CASA INTELIGENTE ===");
        mostrarConsumo("1. Início:", casa);

        controle.pressionar(0);
        mostrarConsumo("2. pressionar(0):", casa);

        controle.pressionar(1);
        mostrarConsumo("3. pressionar(1):", casa);

        controle.pressionar(2);
        mostrarConsumo("4. pressionar(2):", casa);
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " °C");

        controle.desfazer();
        mostrarConsumo("5. desfazer():", casa);
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " °C");

        controle.refazer();
        mostrarConsumo("6. refazer():", casa);

        controle.pressionar(3);
        mostrarConsumo("7. pressionar(3):", casa);
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " °C");

        controle.desfazer();
        mostrarConsumo("8. desfazer():", casa);
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " °C");

        controle.desfazer();
        mostrarConsumo("9. desfazer():", casa);
        System.out.println("Temperatura do ar: " + ar.getTemperatura() + " °C");

        controle.desfazer();
        mostrarConsumo("10a. desfazer():", casa);
        controle.desfazer();
        mostrarConsumo("10b. desfazer():", casa);

        controle.desfazer();
        mostrarConsumo("11. desfazer() sem histórico:", casa);

        System.out.println("\\n=== ÁRVORE FINAL ===");
        casa.exibir(0);
        log.imprimir();
    }
}
