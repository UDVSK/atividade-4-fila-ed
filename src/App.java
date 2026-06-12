import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            exibirMenuPrincipal();
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    executarExercicio01();
                    break;
                case 2:
                    executarExercicio02();
                    break;
                case 3:
                    executarExercicio03(scanner);
                    break;
                case 4:
                    executarExercicio04(scanner);
                    break;
                case 5:
                    executarExercicio05(scanner);
                    break;
                case 0:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
                    break;
            }

            System.out.println();
        } while (opcao != 0);

        scanner.close();
    }

    private static void exibirMenuPrincipal() {
        System.out.println("=== Exercicios com Fila ===");
        System.out.println("1 - Fila com valores fixos");
        System.out.println("2 - Fila de nomes");
        System.out.println("3 - Remover 10 numeros da fila");
        System.out.println("4 - Fila de atendimento");
        System.out.println("5 - Fila de impressao");
        System.out.println("0 - Sair");
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);

            if (scanner.hasNextInt()) {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            }

            System.out.println("Entrada invalida. Digite um numero inteiro.");
            scanner.nextLine();
        }
    }

    private static void executarExercicio01() {
    Queue<Integer> fila = criarFilaValoresFixos();

    System.out.println("Fila completa: " + fila);

    fila.poll();

    System.out.println("Fila apos remover o primeiro elemento: " + fila);
}

private static void executarExercicio02() {
    Queue<String> fila = criarFilaNomes();

    System.out.println("Primeiro elemento: " + fila.peek());
    System.out.println("Quantidade de elementos: " + fila.size());
}

private static void executarExercicio03(Scanner scanner) {
    Queue<Integer> fila = new LinkedList<>();

    for (int i = 1; i <= 10; i++) {
        fila.add(i);
    }

    List<Integer> removidos = removerTodosElementos(fila);

    System.out.println("Elementos removidos:");
    for (Integer numero : removidos) {
        System.out.println(numero);
    }
}

private static void executarExercicio04(Scanner scanner) {
    Queue<String> fila = new LinkedList<>();
    int opcao;

    do {
        System.out.println("\n=== Fila de Atendimento ===");
        System.out.println("1 - Cadastrar cliente");
        System.out.println("2 - Atender cliente");
        System.out.println("3 - Mostrar proximo cliente");
        System.out.println("4 - Exibir fila");
        System.out.println("0 - Sair");

        opcao = lerInteiro(scanner, "Escolha uma opcao: ");

        switch (opcao) {
            case 1:
                System.out.print("Nome do cliente: ");
                fila.add(scanner.nextLine());
                break;

            case 2:
                if (!fila.isEmpty()) {
                    System.out.println("Atendido: " + fila.poll());
                } else {
                    System.out.println("Fila vazia.");
                }
                break;

            case 3:
                if (!fila.isEmpty()) {
                    System.out.println("Proximo cliente: " + fila.peek());
                } else {
                    System.out.println("Fila vazia.");
                }
                break;

            case 4:
                System.out.println("Fila: " + fila);
                break;
        }

    } while (opcao != 0);
}

private static void executarExercicio05(Scanner scanner) {
    Queue<String> fila = new LinkedList<>();
    int opcao;

    do {
        System.out.println("\n=== Fila de Impressao ===");
        System.out.println("1 - Adicionar documento");
        System.out.println("2 - Imprimir documento");
        System.out.println("3 - Mostrar proximo documento");
        System.out.println("4 - Exibir fila");
        System.out.println("0 - Sair");

        opcao = lerInteiro(scanner, "Escolha uma opcao: ");

        switch (opcao) {
            case 1:
                System.out.print("Nome do documento: ");
                adicionarDocumento(fila, scanner.nextLine());
                break;

            case 2:
                String impresso = imprimirDocumento(fila);
                if (impresso != null) {
                    System.out.println("Impresso: " + impresso);
                } else {
                    System.out.println("Nenhum documento na fila.");
                }
                break;

            case 3:
                String proximo = proximoDocumento(fila);
                if (proximo != null) {
                    System.out.println("Proximo documento: " + proximo);
                } else {
                    System.out.println("Nenhum documento na fila.");
                }
                break;

            case 4:
                System.out.println("Fila: " + fila);
                break;
        }

    } while (opcao != 0);
}

    public static Queue<Integer> criarFilaValoresFixos() {
    Queue<Integer> fila = new LinkedList<>();

    fila.add(10);
    fila.add(20);
    fila.add(30);
    fila.add(40);
    fila.add(50);

    return fila;
}

public static Queue<String> criarFilaNomes() {
    Queue<String> fila = new LinkedList<>();

    fila.add("Ana");
    fila.add("Carlos");
    fila.add("Pedro");
    fila.add("Juliana");

    return fila;
}

public static List<Integer> removerTodosElementos(Queue<Integer> fila) {
    List<Integer> removidos = new ArrayList<>();

    while (!fila.isEmpty()) {
        removidos.add(fila.poll());
    }

    return removidos;
}

public static List<String> atenderClientes(Queue<String> fila) {
    List<String> atendidos = new ArrayList<>();

    while (!fila.isEmpty()) {
        atendidos.add(fila.poll());
    }

    return atendidos;
}

public static void adicionarDocumento(Queue<String> fila, String documento) {
    fila.add(documento);
}

public static String imprimirDocumento(Queue<String> fila) {
    return fila.poll();
}

public static String proximoDocumento(Queue<String> fila) {
    return fila.peek();
}

}