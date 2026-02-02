import java.util.Scanner;
import java.util.ArrayList;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ArrayList<String> lista = new ArrayList<>();
        while (true) {
            System.out.println("\nEscolha uma opção");
            System.out.println("1 - Cadastrar nome");
            System.out.println("2- Listar nomes cadastrados");
            System.out.println("3 - Atualizar um nome existente");
            System.out.println("4 - Remover um nome");
            System.out.println("5 - Sair do sistema");
            Scanner escolha = new Scanner(System.in);
            int opcao = escolha.nextInt();
            System.out.println();

            if (opcao == 1) {
                System.out.println("Digite o nome do aluno");
                Scanner cadastroNome = new Scanner(System.in);
                String nome = cadastroNome.nextLine();
                lista.add(nome);
                System.out.println("Cadastro realizado com sucesso");
            }
           else if (opcao == 2) {
                if (lista.isEmpty()) {
                    System.out.println("Sem alunos cadastrados\n");
                } else {
                    for (int i = 0; i < lista.size(); i++) {
                        System.out.println(i + " - " + lista.get(i));

                    }
                }
            }
            else if (opcao == 3) {
                System.out.println("Digite o ID do aluno que deseja editar");
                int id = escolha.nextInt();
                escolha.nextLine();
                if (id >= 0 && id < lista.size()){
                    System.out.println("Digite o novo nome:");
                    String novo = escolha.nextLine();
                    lista.set(id,novo);
                }else {
                    System.out.println("ID inválido");
                }
            }
            else if (opcao == 4){
                System.out.println("Digite o ID do aluno que deseja remover");
                int id = escolha.nextInt();
                escolha.nextLine();
                if (id >= 0 && id < lista.size()){
                    lista.remove(id);
                }else {
                System.out.println("ID inválido");

            }
            }
            else if (opcao == 5) {
                    break;
            }
            else {
                    System.out.println("Escolha uma opção valida");


            }
        }
    }
}
