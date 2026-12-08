# Casa Inteligente - Composite, Observer e Command

Projeto em Java 8 ou superior, sem bibliotecas externas.

## Compilar e executar

Dentro da pasta `casa-inteligente`:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

A saída produzida está em `saida.txt`.

## Organização

- `ElementoCasa`, `Dispositivo` e `Grupo`: Composite.
- `ObservadorCasa`, `PainelConsumo`, `LogEventos` e `AlertaConsumo`: Observer.
- `Comando`, `LigarComando`, `DesligarComando`, `AjustarTemperaturaComando`,
  `MacroComando` e `ControleRemoto`: Command.
- `Main`: montagem e execução do cenário de integração.
