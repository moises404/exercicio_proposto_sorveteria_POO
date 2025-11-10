

import java.util.Locale;
import java.util.Scanner;
import entities.Employee;
import entities.IceCream;
import entities.Order;
import exeptions.DataExeption;
import exeptions.InfoExeption;

public class Main {

    // --- Armazenamento de Dados (Arrays Fixos Simplificados) ---
    // Usamos arrays para simular o armazenamento, limitando a 10 itens de cada
    private static Employee[] list_Employee = new Employee[10];
    private static IceCream[] list_IceCream = new IceCream[10];
    private static Order[] list_Order = new Order[10];
    
    // Contadores para rastrear o próximo índice vazio e o ID a ser usado
    private static int nextEmployeeIndex = 0;
    private static int nextIceCreamIndex = 0;
    private static int nextOrderIndex = 0;
    
    // Contadores para gerar IDs sequenciais
    private static int nextEmployeeId = 1;
    private static int nextIceCreamId = 1;
    private static int nextOrderId = 1;
    
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        
        Locale.setDefault(Locale.US);
        int choice = -1;
        
        do {
            showFirstMenu();
            
            // Tratamento de entrada para garantir que seja um inteiro
            if (sc.hasNextInt()) {
                choice = sc.nextInt();
                sc.nextLine(); // Consome a quebra de linha
            } else {
                System.out.println("❌ Entrada inválida. Por favor, digite um número.");
                sc.nextLine(); // Consome a entrada inválida
                choice = -1;
                continue;
            }
            
            // Processa a opção principal
            processarOpcaoPrincipal(choice);

        } while (choice != 0);
        
        System.out.println("✅ Programa encerrado. Volte sempre!");
        sc.close();
    }
    
    // --- Métodos de Exibição de Menu ---
    
    private static void showFirstMenu() {
        System.out.println("\n--- MENU PRINCIPAL - Sorveteria Sorriso Feliz :D ---");
        System.out.println("1 - Gerenciar Funcionários (CRUD)");
        System.out.println("2 - Gerenciar Sorvetes (CRUD)");
        System.out.println("3 - Gerenciar Pedidos (CRUD)");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }
    
    private static void showSecondMenu(String ent) {
        System.out.println("\n--- CRUD DE " + ent.toUpperCase() + " ---");
        System.out.println("1 - Criar Novo (CREATE)");
        System.out.println("2 - Listar Todos (READ)");
        System.out.println("3 - Atualizar (UPDATE) [Simplificado]");
        System.out.println("4 - Remover (DELETE)");
        System.out.println("9 - Voltar ao Menu Principal");
        System.out.print("Escolha uma opção: ");
    }
    
    // --- Lógica de Processamento Principal ---

    private static void processarOpcaoPrincipal(int choice) {
        int crudChoice = -1;
        
        switch (choice) {
            case 1: // Funcionários
                do {
                    showSecondMenu("Funcionário");
                    if (sc.hasNextInt()) {
                        crudChoice = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("❌ Opção inválida.");
                        sc.nextLine();
                        crudChoice = -1;
                        continue;
                    }
                    processarCRUD_Employee(crudChoice);
                } while (crudChoice != 9);
                break;
                
            case 2: // Sorvetes
                do {
                    showSecondMenu("Sorvete");
                    if (sc.hasNextInt()) {
                        crudChoice = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("❌ Opção inválida.");
                        sc.nextLine();
                        crudChoice = -1;
                        continue;
                    }
                    processarCRUD_IceCream(crudChoice);
                } while (crudChoice != 9);
                break;
                
            case 3: // Pedidos
                 do {
                    showSecondMenu("Pedido");
                    if (sc.hasNextInt()) {
                        crudChoice = sc.nextInt();
                        sc.nextLine();
                    } else {
                        System.out.println("❌ Opção inválida.");
                        sc.nextLine();
                        crudChoice = -1;
                        continue;
                    }
                    processarCRUD_Order(crudChoice);
                } while (crudChoice != 9);
                break;
                
            case 0:
                break; // Sair
                
            default:
                System.out.println("Opção do Menu Principal inválida.");
        }
    }

    // --- Lógica de CRUD para Funcionário ---
    
    private static void processarCRUD_Employee(int choice) {
        try {
            switch (choice) {
                case 1: // CREATE
                    if (nextEmployeeIndex >= list_Employee.length) {
                        System.out.println("⚠️ Limite máximo de funcionários atingido.");
                        break;
                    }
                    System.out.println("\n--- CRIAR FUNCIONÁRIO ---");
                    System.out.print("Nome: ");
                    String name = sc.nextLine();
                    System.out.print("Idade: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Cargo: ");
                    String role = sc.nextLine();

                    // Usa o construtor, que chama setters e pode lançar exceções (tratamento de exceções)
                    Employee newEmp = new Employee(nextEmployeeId, name, age, role); 
                    list_Employee[nextEmployeeIndex++] = newEmp;
                    nextEmployeeId++;
                    System.out.println("✅ Funcionário criado com ID " + newEmp.getId() + ".");
                    break;
                    
                case 2: // READ (Listar Todos)
                    System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
                    boolean foundEmp = false;
                    for (int i = 0; i < nextEmployeeIndex; i++) {
                        System.out.println("ID: " + list_Employee[i].getId() + 
                                           " | Nome: " + list_Employee[i].getName() + 
                                           " | Idade: " + list_Employee[i].getAge() +
                                           " | Cargo: " + list_Employee[i].getRole());
                        foundEmp = true;
                    }
                    if (!foundEmp) System.out.println("Nenhum funcionário cadastrado.");
                    break;

                case 3: // UPDATE (Simplificado: apenas cargo)
                    System.out.print("ID do Funcionário para atualizar: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    
                    for (int i = 0; i < nextEmployeeIndex; i++) {
                        if (list_Employee[i].getId() == updateId) {
                            System.out.print("Novo Cargo: ");
                            String newRole = sc.nextLine();
                            list_Employee[i].setRole(newRole);
                            System.out.println("✅ Funcionário ID " + updateId + " atualizado.");
                            return;
                        }
                    }
                    System.out.println("❌ Funcionário com ID " + updateId + " não encontrado.");
                    break;
                    
                case 4: // DELETE
                    System.out.print("ID do Funcionário para remover: ");
                    int deleteId = sc.nextInt();
                    sc.nextLine();
                    
                    for (int i = 0; i < nextEmployeeIndex; i++) {
                        if (list_Employee[i].getId() == deleteId) {
                            // Move o último elemento para o slot do removido (simples array delete)
                            list_Employee[i] = list_Employee[nextEmployeeIndex - 1];
                            list_Employee[nextEmployeeIndex - 1] = null;
                            nextEmployeeIndex--;
                            System.out.println("✅ Funcionário ID " + deleteId + " removido.");
                            return;
                        }
                    }
                    System.out.println("❌ Funcionário com ID " + deleteId + " não encontrado.");
                    break;
                
                case 9: // Voltar
                    break;
                    
                default:
                    System.out.println("Opção de CRUD inválida.");
            }
        } catch (DataExeption | InfoExeption e) {
            System.out.println("🚫 Erro de Validação de Dados: " + e.getMessage());
        } catch (java.util.InputMismatchException e) {
             System.out.println("❌ Erro: Entrada de dados com tipo incorreto (esperado número).");
             sc.nextLine(); // Limpa o buffer
        } catch (Exception e) {
            System.out.println("🚨 Erro inesperado: " + e.getMessage());
        }
    }
    
    // --- Lógica de CRUD para Sorvete ---

    private static void processarCRUD_IceCream(int choice) {
        // Implementação simplificada para Sorvete
         try {
            switch (choice) {
                case 1: // CREATE
                    if (nextIceCreamIndex >= list_IceCream.length) {
                        System.out.println("⚠️ Limite máximo de sorvetes atingido.");
                        break;
                    }
                    System.out.println("\n--- CRIAR SORVETE ---");
                    System.out.print("Nome/Descrição: ");
                    String name = sc.nextLine();
                    System.out.print("Quantidade (Estoque): ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Sabor: ");
                    String flavor = sc.nextLine();

                    // Instanciação: Supondo que o construtor do IceCream não lance exceções por enquanto
                    IceCream newIce = new IceCream(nextIceCreamId, name, quantity, flavor); 
                    list_IceCream[nextIceCreamIndex++] = newIce;
                    nextIceCreamId++;
                    System.out.println("✅ Sorvete criado com ID " + newIce.getId_Product() + ".");
                    break;
                case 2: // READ (Listar Todos)
                    System.out.println("\n--- LISTA DE SORVETES ---");
                    boolean foundIce = false;
                    for (int i = 0; i < nextIceCreamIndex; i++) {
                        System.out.println("ID: " + list_IceCream[i].getId_Product() + 
                                           " | Nome: " + list_IceCream[i].getName() + 
                                           " | Estoque: " + list_IceCream[i].getQuantity() +
                                           " | Sabor: " + list_IceCream[i].getFlavor());
                        foundIce = true;
                    }
                    if (!foundIce) System.out.println("Nenhum sorvete cadastrado.");
                    break;
                // Os casos 3 (UPDATE) e 4 (DELETE) teriam lógica similar ao Employee
                case 9:
                    break;
                default:
                    System.out.println("Opção de CRUD inválida.");
            }
        } catch (java.util.InputMismatchException e) {
             System.out.println("❌ Erro: Entrada de dados com tipo incorreto (esperado número).");
             sc.nextLine(); 
        } catch (Exception e) {
            System.out.println("🚨 Erro inesperado: " + e.getMessage());
        }
    }

    // --- Lógica de CRUD para Pedido ---

    private static void processarCRUD_Order(int choice) {
        // Pedidos são complexos, pois precisam de Sorvetes e Clientes. Implementação apenas para listar.
        switch (choice) {
            case 2: // READ (Listar Todos)
                System.out.println("\n--- LISTA DE PEDIDOS ---");
                boolean foundOrder = false;
                for (int i = 0; i < nextOrderIndex; i++) {
                    // Nota: 'Order' herda de 'IceCream' atualmente, o que é um erro de modelagem (Pedido não é um Sorvete).
                    // Mas para fins de teste:
                    System.out.println("ID Pedido: " + list_Order[i].getId_Order() + 
                                       " | Valor Total: " + list_Order[i].getValueOrder() + 
                                       " | Itens: " + (list_Order[i].getCompletedOrder() != null ? list_Order[i].getCompletedOrder().length : 0));
                    foundOrder = true;
                }
                if (!foundOrder) System.out.println("Nenhum pedido cadastrado.");
                break;
            case 9:
                break;
            default:
                System.out.println("💡 Funcionalidade de Pedidos em desenvolvimento.");
        }
    }
}