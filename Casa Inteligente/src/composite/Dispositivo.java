package composite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import observer.ObservadorCasa;

public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potencia;
    private boolean ligado;
    private final List<ObservadorCasa> observadores = new ArrayList<ObservadorCasa>();

    public Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
        this.ligado = false;
    }

    @Override
    public String nome() {
        return nome;
    }

    public double potencia() {
        return potencia;
    }

    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void ligar() {
        if (!ligado) {
            ligado = true;
            notificarObservadores();
        }
    }

    @Override
    public void desligar() {
        if (ligado) {
            ligado = false;
            notificarObservadores();
        }
    }

    @Override
    public double consumoWatts() {
        return ligado ? potencia : 0.0;
    }

    public void inscrever(ObservadorCasa observador) {
        if (observador != null && !observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void cancelar(ObservadorCasa observador) {
        observadores.remove(observador);
    }

    private void notificarObservadores() {
        List<ObservadorCasa> copia = new ArrayList<ObservadorCasa>(observadores);
        for (ObservadorCasa observador : copia) {
            observador.dispositivoMudou(this);
        }
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa observador) {
        inscrever(observador);
    }

    @Override
    public List<Dispositivo> obterDispositivos() {
        return Collections.singletonList(this);
    }

    @Override
    public void exibir(int nivel) {
        String recuo = repetirEspacos(nivel * 2);
        System.out.println(recuo + nome + " [" + (ligado ? "ligado" : "desligado") + "]");
    }

    protected String repetirEspacos(int quantidade) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < quantidade; i++) {
            sb.append(' ');
        }
        return sb.toString();
    }
}
