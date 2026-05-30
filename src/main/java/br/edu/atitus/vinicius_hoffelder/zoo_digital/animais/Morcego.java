package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Voo;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Mamifero;

public final class Morcego extends Mamifero implements Voo, Predacao {
    public Morcego(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("insetos");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está emitindo ultrassons!");
    }

    @Override
    public void voar() {
        IO.println(this.getNome() + " está voando pela caverna!");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando insetos na escuridão.");
    }
}
