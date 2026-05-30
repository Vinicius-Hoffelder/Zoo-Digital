package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Escalada;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Reptil;

public final class Iguana extends Reptil implements Corrida, Escalada {
    public Iguana(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("folhas");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está bufando baixinho!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo sobre as pedras quentes!");
    }

    @Override
    public void escalar() {
        IO.println(this.getNome() + " está escalando um galho ensolarado!");
    }
}
