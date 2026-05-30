package br.edu.atitus.vinicius_hoffelder.zoo_digital.animais;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Camuflagem;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Escalada;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Reptil;

public final class Camaleao extends Reptil implements Escalada, Camuflagem, Predacao {
    public Camaleao(String nome, Integer idade) {
        super(nome, idade, true);
    }

    @Override
    public void comer() {
        this.comer("insetos");
    }

    @Override
    public void emitirSom() {
        IO.println(this.getNome() + " está estalando a língua!");
    }

    @Override
    public void escalar() {
        IO.println(this.getNome() + " está escalando calmamente um galho.");
    }

    @Override
    public void camuflar() {
        IO.println(this.getNome() + " está mudando de cor para se camuflar.");
    }

    @Override
    public void cacar() {
        IO.println(this.getNome() + " está caçando insetos com a língua.");
    }
}
