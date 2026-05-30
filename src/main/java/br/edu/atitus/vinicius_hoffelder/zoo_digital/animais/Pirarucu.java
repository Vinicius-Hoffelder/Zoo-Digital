package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Nado;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Peixe;

public final class Pirarucu extends Peixe implements Nado, Predacao {
    public Pirarucu(String nome, Integer idade) {
        super(nome, idade, "Doce");
    }

    @Override
    public void comer() {
        this.comer("peixes pequenos");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está subindo para respirar!");
    }

    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando nas águas calmas do rio!");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando perto da superfície.");
    }
}
