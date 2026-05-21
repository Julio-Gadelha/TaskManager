import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Tarefa> tarefas = new ArrayList<>();

        int opcao;

        do {

            System.out.println("\n===== TASK MANAGER =====");
            System.out.println("1 - Criar tarefa");
            System.out.println("2 - Listar tarefas");
            System.out.println("3 - Marcar como concluída");
            System.out.println("4 - Remover tarefa");
            System.out.println("0 - Sair");

            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Digite o nome da tarefa: ");
                    String nome = sc.nextLine();

                    tarefas.add(new Tarefa(nome));

                    System.out.println("Tarefa adicionada!");
                    break;

                case 2:

                    if (tarefas.isEmpty()) {
                        System.out.println("Nenhuma tarefa cadastrada.");
                    } else {

                        for (int i = 0; i < tarefas.size(); i++) {
                            tarefas.get(i).mostrar(i);
                        }
                    }

                    break;

                case 3:

                    System.out.print("Digite o índice da tarefa: ");
                    int indice = sc.nextInt();

                    if (indice >= 0 && indice < tarefas.size()) {

                        tarefas.get(indice).concluida = true;

                        System.out.println("Tarefa concluída!");
                    } else {
                        System.out.println("Índice inválido!");
                    }

                    break;

                case 4:

                    System.out.print("Digite o índice da tarefa para remover: ");
                    int remover = sc.nextInt();

                    if (remover >= 0 && remover < tarefas.size()) {

                        tarefas.remove(remover);

                        System.out.println("Tarefa removida!");
                    } else {
                        System.out.println("Índice inválido!");
                    }

                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
