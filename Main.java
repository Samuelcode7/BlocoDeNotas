import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BlocoDeNotas bloco = new BlocoDeNotas();

        int opcao;

        do {
            System.out.println("\n===== BLOCO DE NOTAS =====");
            System.out.println("1 - Adicionar anotação");
            System.out.println("2 - Editar anotação");
            System.out.println("3 - Buscar anotação");
            System.out.println("4 - Deletar anotação (lógica)");
            System.out.println("5 - Listar anotações");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine();

            try {
                switch (opcao) {

                    case 1:
                        System.out.print("Digite o texto: ");
                        String texto = sc.nextLine();
                        bloco.adicionar(texto);
                        System.out.println("Anotação adicionada!");
                        break;

                    case 2:
                        System.out.print("Índice da anotação: ");
                        int indiceEditar = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Novo texto: ");
                        String novoTexto = sc.nextLine();
                        bloco.editar(indiceEditar, novoTexto);
                        System.out.println("Anotação editada!");
                        break;

                    case 3:
                        System.out.print("Digite o termo de busca: ");
                        String termo = sc.nextLine();
                        List<Anotacao> resultado = bloco.buscar(termo);

                        if (resultado.isEmpty()) {
                            System.out.println("Nenhuma anotação encontrada.");
                        } else {
                            System.out.println("Resultados:");
                            for (Anotacao a : resultado) {
                                System.out.println(a);
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Índice da anotação: ");
                        int indiceRemover = sc.nextInt();
                        bloco.deletar(indiceRemover);
                        System.out.println("Anotação desativada!");
                        break;

                    case 5:
                        bloco.listar();
                        break;

                    case 0:
                        System.out.println("Encerrando...");
                        break;

                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());

            } catch (IndexOutOfBoundsException e) {
                System.out.println("Erro: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("Erro inesperado: " + e.getMessage());
            }

        } while (opcao != 0);

        sc.close();
    }
}
