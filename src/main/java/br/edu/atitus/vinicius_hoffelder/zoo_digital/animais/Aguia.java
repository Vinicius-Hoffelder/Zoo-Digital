package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Voo;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Ave;

public final class Aguia extends Ave implements Voo, Predacao {
    public Aguia(String nome, Integer idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void comer() {
        this.comer("pequenos roedores");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está piando alto!");
    }

    @Override
    public void voar() {
        IO.println(this.getNome() + " está sobrevoando as montanhas!");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando sua presa do alto.");
    }
}
