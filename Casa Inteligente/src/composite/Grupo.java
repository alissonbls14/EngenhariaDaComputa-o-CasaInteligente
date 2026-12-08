package composite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import observer.ObservadorCasa;

public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<ElementoCasa>();

    public Grupo(String nome) {
        this.nome = nome;
    }

    @Override
    public String nome() {
        return nome;
    }

    public void adicionar(ElementoCasa elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Não é possível adicionar um elemento nulo.");
        }
        if (elemento == this || contemGrupo(elemento, this)) {
            throw new IllegalArgumentException("Um grupo não pode ser adicionado dentro de si mesmo.");
        }
        filhos.add(elemento);
    }

    private boolean contemGrupo(ElementoCasa atual, Grupo procurado) {
        if (!(atual instanceof Grupo)) {
            return false;
        }
        Grupo grupo = (Grupo) atual;
        if (grupo == procurado) {
            return true;
        }
        for (ElementoCasa filho : grupo.filhos) {
            if (contemGrupo(filho, procurado)) {
                return true;
            }
        }
        return false;
    }

    public void remover(ElementoCasa elemento) {
        filhos.remove(elemento);
    }

    @Override
    public void ligar() {
        for (ElementoCasa filho : filhos) {
            filho.ligar();
        }
    }

    @Override
    public void desligar() {
        for (ElementoCasa filho : filhos) {
            filho.desligar();
        }
    }

    @Override
    public double consumoWatts() {
        double total = 0;
        for (ElementoCasa filho : filhos) {
            total += filho.consumoWatts();
        }
        return total;
    }

    @Override
    public void exibir(int nivel) {
        StringBuilder recuo = new StringBuilder();
        for (int i = 0; i < nivel * 2; i++) recuo.append(' ');
        System.out.printf("%s%s (%.0f W)%n", recuo, nome, consumoWatts());
        for (ElementoCasa filho : filhos) {
            filho.exibir(nivel + 1);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa observador) {
        for (ElementoCasa filho : filhos) {
            filho.inscreverEmTodos(observador);
        }
    }

    @Override
    public List<Dispositivo> obterDispositivos() {
        List<Dispositivo> todos = new ArrayList<Dispositivo>();
        for (ElementoCasa filho : filhos) {
            todos.addAll(filho.obterDispositivos());
        }
        return todos;
    }
}
