package command;
import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final int novaTemperatura;
    private int temperaturaAnterior;

    public AjustarTemperaturaComando(ArCondicionado ar, int graus) {
        this.ar = ar;
        this.novaTemperatura = graus;
    }

    @Override
    public void executar() {
        temperaturaAnterior = ar.getTemperatura();
        ar.setTemperatura(novaTemperatura);
        System.out.println("Temperatura do ar ajustada para " + novaTemperatura + " °C.");
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(temperaturaAnterior);
        System.out.println("Temperatura do ar restaurada para " + temperaturaAnterior + " °C.");
    }

    @Override
    public String descricao() {
        return "Ajustar ar para " + novaTemperatura + " °C";
    }
}
