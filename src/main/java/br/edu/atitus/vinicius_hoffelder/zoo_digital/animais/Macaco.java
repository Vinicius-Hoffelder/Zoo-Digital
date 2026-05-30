package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Escalada;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Mamifero;

public final class Macaco extends Mamifero implements Corrida, Escalada {
    public Macaco(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("frutas");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está guinchando!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo entre as árvores!");
    }

    @Override
    public void escalar() {
        IO.println(this.getNome() + " está escalando um tronco com agilidade!");
    }
}
