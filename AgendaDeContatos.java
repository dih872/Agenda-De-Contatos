import java.util.Scanner;
import java.util.ArrayList;
public class AgendaDeContatos {
    public static void main(String[] args) {
        ArrayList<Contatos> contatos = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        int opcao;
        do{
            System.out.println("1.Adicionar contato");
            System.out.println("2.Listar contatos");
            System.out.println("3.Pesquisar contato");
            System.out.println("4.Remover contato");
            System.out.println("5.Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 
            

            switch(opcao){
                case 1:
                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Telefone: ");
                    String telefone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    contatos.add(new Contatos(nome, telefone, email));
                    System.out.println("Contato adicionado com sucesso.");
                    break;
                    case 2:
                    System.out.println("Lista de contatos:");
                    for (Contatos contato : contatos) {
                        contato.exibirContato();
                        System.out.println("-------------------");

                    }
                    break;
                    case 3:
                    System.out.print("Digite o nome do contato a ser pesquisado: ");
                    String nomePesquisa = scanner.nextLine();
                    boolean encontrado = false;
                    for (Contatos contato : contatos) {
                        if (contato.getNome().equalsIgnoreCase(nomePesquisa)) {
                            contato.exibirContato();
                            encontrado = true;
                            
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Contato não encontrado.");
                    }
                    break;
                    case 4:
                    System.out.println("Digite o nome do contato a ser removido: ");
                    String nomeRemover = scanner.nextLine();
                    boolean removido = false;
                    for (int i = 0; i < contatos.size(); i++) {
                        if (contatos.get(i).getNome().equalsIgnoreCase(nomeRemover)) {
                            contatos.remove(i);
                            removido = true;
                            System.out.println("Contato removido com sucesso.");
                            break;
                        }
                    }
                    if (!removido) {
                        System.out.println("Contato não encontrado.");
                    } 
                    case 5:
                    System.out.println("Saindo...");
                    break;
                    default:
                    System.out.println("Opção inválida. Tente novamente.");

            
            }
        }while (opcao !=5);
            
        }
        
    }


