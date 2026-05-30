package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Ave;

public final class Avestruz extends Ave implements Corrida {
    public Avestruz(String nome, Integer idade, String corPenas) {
        super(nome, idade, corPenas);
    }

    @Override
    public void comer() {
        this.comer("sementes");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está resfolegando!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo pelo campo em alta velocidade!");
    }
}
