package view;

import java.util.Scanner;

import dao.PetDAO;
import model.Pet;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PetDAO dao = new PetDAO();

        int opcao;

        do {

            System.out.println("===== MENU🐶PET =====");
            System.out.println("1 - Inserir Pet");
            System.out.println("2 - Mostrar Pets");
            System.out.println("3 - Pesquisar Pet");
            System.out.println("4 - Remover Pet");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

            case 1:

                Pet pet = new Pet();

                System.out.print("ID: ");
                pet.setIdPet(sc.nextInt());
                sc.nextLine();

                System.out.print("Nome: ");
                pet.setNome(sc.nextLine());

                System.out.print("Espécie: ");
                pet.setEspecie(sc.nextLine());

                System.out.print("Raça: ");
                pet.setRaca(sc.nextLine());
                
                System.out.print("Idade: ");
                pet.setIdade(sc.nextInt());
                dao.inserir(pet);
                break;
            case 2:
                dao.listar();
                break;
            case 3:
                System.out.print("Digite o ID do pet: ");
                int idBusca = sc.nextInt();
                dao.buscar(idBusca);
                break;
            case 4:
                System.out.print("Digite o ID do pet que deseja remover: ");
                int idRemover = sc.nextInt();
                dao.remover(idRemover);
                break;
            case 0:
                System.out.println("Programa encerrado.");
                break;
            default:
                System.out.println("Opção inválida");
            }
        } while (opcao != 0);
        sc.close();
    }
}