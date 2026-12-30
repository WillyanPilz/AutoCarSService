package br.com.autocarsservice;
import br.com.autocarsservice.model.Cliente;
import br.com.autocarsservice.model.OrdemServico;
import br.com.autocarsservice.model.Veiculo;
import br.com.autocarsservice.service.ClienteService;
import br.com.autocarsservice.service.OrdemServicoService;
import br.com.autocarsservice.service.VeiculoService;
import java.util.Scanner;
import br.com.autocarsservice.model.OrdemServico;

import java.io.PrintStream;

public class Main {
    public static void main(String [] args){

        Scanner scanner = new Scanner(System.in);

        ClienteService clienteService = new ClienteService();
        VeiculoService veiculoService = new VeiculoService();
        OrdemServicoService ordemServicoService = new OrdemServicoService();

        String opcao = "";

        while (!opcao.equals("0")) {

            System.out.println("\n========== AUTOCARSERVICE ==========");
            System.out.println("1 - Cadastrar cliente e veículo");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Listar veículos");
            System.out.println("4 - Adicionar veículo à fila de espera");
            System.out.println("5 - Listar fila de espera");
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
                        System.out.println("===========================");
                        clienteService.listarClientes();

                        break;


                    case "3":
                        System.out.println("Numero de Clientes: " + clienteService.quantidadeClientes());
                        System.out.println("===========================");
                        veiculoService.listarVeiculos();

                        break;

                    case "4": {
                        System.out.println("Adicionar veículo à fila de espera");

                        System.out.println("Digite o ID do cliente:");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.println("Digite a placa do veículo:");
                        String placa = scanner.nextLine();

                        Cliente clienteEscolhido = clienteService.buscarClientePorId(id);
                        Veiculo veiculoEscolhido = veiculoService.buscarVeiculoPorPlaca(placa);

                        if (clienteEscolhido != null && veiculoEscolhido != null) {
                            System.out.println("Qual o motivo da entrada? ");
                            String motivoEntrada = scanner.nextLine();
                            OrdemServico ordem = new OrdemServico(clienteEscolhido, veiculoEscolhido, motivoEntrada);
                            ordemServicoService.adicionarOrdem(ordem);

                        } else {
                            System.out.println("Cliente ou veiculo não encontrados");
                        }

                        break;
                    }



                    case "5":
                        ordemServicoService.listarOrdens();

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

