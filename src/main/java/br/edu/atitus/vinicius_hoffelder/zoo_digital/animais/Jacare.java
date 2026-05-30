package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Nado;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Reptil;

public final class Jacare extends Reptil implements Corrida, Nado, Predacao {
    public Jacare(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("peixes e aves");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está rugindo baixo!");
    }

    @Override
    public void correr() {
        IO.println(this.getNome() + " está correndo pela margem do rio!");
    }

    @Override
    public void nadar() {
        IO.println(this.getNome() + " está nadando entre as plantas aquáticas!");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando na beira da água.");
    }
}
