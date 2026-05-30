package br.edu.atitus.vinicius_hoffelder.zoo_digital.app;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Cachorro;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Gato;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Golfinho;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Nado;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Voo;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Animal;

import java.util.ArrayList;
import java.util.List;

public class Main {
    void main() {
        IO.println("Zoo Digital");

        IO.println("Números de Animais no Início: " + Animal.getContador());

        Animal toto = new Cachorro("Totó", 5);
        Animal ariel = new Gato("Ariel", 8);
        Animal flipper = new Golfinho("Flipper", 20);

        List<Animal> animais = new ArrayList<>();
        animais.add(toto);
        animais.add(ariel);
        animais.add(flipper);

        listarAnimais(animais);

        IO.println("Números de Animais no Final: " + Animal.getContador());
    }

    void listarAnimais(List<Animal> animais) {
        for (Animal animal : animais) {
            IO.println(animal.toString());
            animal.comer();
            animal.emitirSom();

            if (animal instanceof Corrida) {
                Corrida animalCorredor = (Corrida) animal;
                animalCorredor.correr();
            }
            if (animal instanceof Nado) {
                Nado animalNadador = (Nado) animal;
                animalNadador.nadar();
            }
            if (animal instanceof Voo) {
                Voo animalVoador = (Voo) animal;
                animalVoador.voar();
            }
        }
    }
}
