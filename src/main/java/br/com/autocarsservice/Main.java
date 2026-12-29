package br.com.autocarsservice;
import br.com.autocarsservice.model.Cliente;
import br.com.autocarsservice.model.Veiculo;
import br.com.autocarsservice.service.ClienteService;
import br.com.autocarsservice.service.VeiculoService;
import java.util.Scanner;

import java.io.PrintStream;

public class Main {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        ClienteService clienteService = new ClienteService();
        VeiculoService veiculoService = new VeiculoService();

        String opcao = "";

        while (!opcao.equals("0")) {

            System.out.println("\n========== AUTOCARSERVICE ==========");
            System.out.println("1 - Cadastrar cliente e veículo");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Listar veículos");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção:");

            opcao = scanner.next();
            scanner.nextLine();


                switch (opcao) {
                    case "1":

                        Cliente cliente = new Cliente();
                        Veiculo veiculo = new Veiculo();

                        System.out.println("Digite o e-mail do cliente: ");
                        cliente.setEmail(scanner.nextLine());
                        System.out.println("Digite o telefone do cliente: ");
                        cliente.setTelefone(scanner.nextLine());
                        System.out.println("Digite o nome do cliente: ");
                        cliente.setNome(scanner.nextLine());


                        System.out.println("Digite o ano do carro: ");
                        veiculo.setAno(scanner.nextInt());
                        scanner.nextLine();
                        System.out.println("Digite o modelo do carro : ");
                        veiculo.setModelo(scanner.nextLine());
                        System.out.println("Digite a marca do carro : ");
                        veiculo.setMarca(scanner.nextLine());
                        System.out.println("Digite a placa do carro : ");
                        veiculo.setPlaca(scanner.nextLine());

                        veiculo.setCliente(cliente);

                        clienteService.adicionarCliente(cliente);
                        veiculoService.adicionarVeiculo(veiculo);

                        break;


                    case "2":
                        System.out.println("Numero de Clientes: " + clienteService.quantidadeClientes());
                        clienteService.listarClientes();

                        break;


                    case "3":
                        System.out.println("Numero de Clientes: " + clienteService.quantidadeClientes());
                        veiculoService.listarVeiculos();

                        break;

                    case "0":
                        System.out.println("Saindo.... ");
                        break;

                    default:
                        System.out.println("Opção inválida");
                }
        }
    }
}

