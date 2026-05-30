package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Nado;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Peixe;

public final class Tubarao extends Peixe implements Nado, Predacao {
    public Tubarao(String nome, Integer idade) {
        super(nome, idade, "Salgada");
    }

    @Override
    public void comer() {
        this.comer("peixes menores");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está borbulhando ameaçadoramente!");
    }

    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando em círculos no mar!");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando uma presa no oceano.");
    }
}
