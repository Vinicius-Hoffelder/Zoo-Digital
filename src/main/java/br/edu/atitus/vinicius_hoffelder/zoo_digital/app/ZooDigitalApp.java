package br.edu.atitus.vinicius_hoffelder.zoo_digital.app;

import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Aguia;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Avestruz;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Cachorro;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Camaleao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Cobra;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Gato;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Golfinho;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Iguana;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Jacare;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Macaco;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Morcego;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Pato;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.PeixeMorcego;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Pinguim;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Pirarucu;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Traira;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.animais.Tubarao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Corrida;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Nado;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Predacao;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.comportamentos.Voo;
import br.edu.atitus.vinicius_hoffelder.zoo_digital.especies.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ZooDigitalApp {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        List<Animal> animais = new ArrayList<>();
        boolean executando = true;

        while (executando) {
            exibirMenu();
            int opcao = lerInteiro("Escolha uma opção: ");

            switch (opcao) {
                case 1 -> cadastrarAnimal(animais);
                case 2 -> listarTodosAnimais(animais);
                case 3 -> listarAnimaisCorredores(animais);
                case 4 -> listarAnimaisNadadores(animais);
                case 5 -> listarAnimaisVoadores(animais);
                case 6 -> listarAnimaisPredadores(animais);
                case 7 -> IO.println("Total de animais cadastrados: " + Animal.getContador());
                case 0 -> {
                    IO.println("Encerrando o Zoo Digital.");
                    executando = false;
                }
                default -> IO.println("Opção inválida. Tente novamente.");
            }

            IO.println("");
        }
    }

    private static void exibirMenu() {
        IO.println("===== Zoo Digital =====");
        IO.println("1 - Cadastrar animal");
        IO.println("2 - Listar todos os animais");
        IO.println("3 - Listar animais corredores");
        IO.println("4 - Listar animais nadadores");
        IO.println("5 - Listar animais voadores");
        IO.println("6 - Listar animais predadores");
        IO.println("7 - Exibir total de animais");
        IO.println("0 - Sair");
    }

    private static void cadastrarAnimal(List<Animal> animais) {
        IO.println("Tipos disponíveis:");
        IO.println("1 - Cachorro");
        IO.println("2 - Gato");
        IO.println("3 - Golfinho");
        IO.println("4 - Pato");
        IO.println("5 - Pinguim");
        IO.println("6 - Peixe-morcego");
        IO.println("7 - Traíra");
        IO.println("8 - Macaco");
        IO.println("9 - Morcego");
        IO.println("10 - Águia");
        IO.println("11 - Avestruz");
        IO.println("12 - Tubarão");
        IO.println("13 - Pirarucu");
        IO.println("14 - Cobra");
        IO.println("15 - Jacaré");
        IO.println("16 - Iguana");
        IO.println("17 - Camaleão");

        int tipo = lerInteiro("Informe o número do animal: ");
        if (tipo < 1 || tipo > 17) {
            IO.println("Tipo inválido. Cadastro cancelado.");
            return;
        }

        String nome = lerTexto("Nome: ");
        int idade = lerInteiro("Idade: ");

        Animal animal = switch (tipo) {
            case 1 -> new Cachorro(nome, idade);
            case 2 -> new Gato(nome, idade);
            case 3 -> new Golfinho(nome, idade);
            case 4 -> new Pato(nome, idade, lerTexto("Cor das penas: "));
            case 5 -> new Pinguim(nome, idade, lerTexto("Cor das penas: "));
            case 6 -> new PeixeMorcego(nome, idade);
            case 7 -> new Traira(nome, idade);
            case 8 -> new Macaco(nome, idade);
            case 9 -> new Morcego(nome, idade);
            case 10 -> new Aguia(nome, idade, lerTexto("Cor das penas: "));
            case 11 -> new Avestruz(nome, idade, lerTexto("Cor das penas: "));
            case 12 -> new Tubarao(nome, idade);
            case 13 -> new Pirarucu(nome, idade);
            case 14 -> new Cobra(nome, idade);
            case 15 -> new Jacare(nome, idade);
            case 16 -> new Iguana(nome, idade);
            case 17 -> new Camaleao(nome, idade);
            default -> null;
        };

        animais.add(animal);
        IO.println("Animal cadastrado com sucesso: " + animal.getNome());
    }

    private static void listarTodosAnimais(List<Animal> animais) {
        if (animais.isEmpty()) {
            IO.println("Nenhum animal cadastrado.");
            return;
        }

        for (Animal animal : animais) {
            exibirDadosBasicos(animal);
            animal.emitirSom();
            animal.comer();
            IO.println("--------------------");
        }
    }

    private static void listarAnimaisCorredores(List<Animal> animais) {
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Corrida) {
                Corrida corredor = (Corrida) animal;
                exibirDadosBasicos(animal);
                corredor.correr();
                IO.println("--------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            IO.println("Nenhum animal corredor cadastrado.");
        }
    }

    private static void listarAnimaisNadadores(List<Animal> animais) {
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Nado) {
                Nado nadador = (Nado) animal;
                exibirDadosBasicos(animal);
                nadador.nadar();
                IO.println("--------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            IO.println("Nenhum animal nadador cadastrado.");
        }
    }

    private static void listarAnimaisVoadores(List<Animal> animais) {
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Voo) {
                Voo voador = (Voo) animal;
                exibirDadosBasicos(animal);
                voador.voar();
                IO.println("--------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            IO.println("Nenhum animal voador cadastrado.");
        }
    }

    private static void listarAnimaisPredadores(List<Animal> animais) {
        boolean encontrou = false;

        for (Animal animal : animais) {
            if (animal instanceof Predacao) {
                Predacao predador = (Predacao) animal;
                exibirDadosBasicos(animal);
                predador.cacar();
                IO.println("--------------------");
                encontrou = true;
            }
        }

        if (!encontrou) {
            IO.println("Nenhum animal predador cadastrado.");
        }
    }

    private static void exibirDadosBasicos(Animal animal) {
        IO.println("Nome: " + animal.getNome());
        IO.println("Idade: " + animal.getIdade() + " anos");
        IO.println("Espécie: " + animal.getClass().getSimpleName());
        IO.println("Grupo: " + animal.getEspecie());
    }

    private static String lerTexto(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = SCANNER.nextLine().trim();
            if (!valor.isBlank()) {
                return valor;
            }
            IO.println("Entrada inválida. Tente novamente.");
        }
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String valor = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException e) {
                IO.println("Digite um número inteiro válido.");
            }
        }
    }
}
