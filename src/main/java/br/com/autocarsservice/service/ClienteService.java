package br.com.autocarsservice.service;
import br.com.autocarsservice.model.Cliente;

import java.util.ArrayList;


public class ClienteService {

        ArrayList<Cliente> listaDeClientes = new ArrayList<>();

        public void adicionarCliente(Cliente cliente) {
            cliente.setId(proximoId);
            listaDeClientes.add(cliente);
            proximoId++;
        }

        private int proximoId = 1;

        public Cliente buscarClientePorId(int id){
            for (Cliente clienteAtual : listaDeClientes) {
                if (clienteAtual.getId() == id){
                    return clienteAtual;
                }
            }
            return null;
        }

        public int quantidadeClientes(){
            return listaDeClientes.size();

        }

        public void listarClientes(){
            for(Cliente clienteAtual : listaDeClientes){
                System.out.println("ID: " + clienteAtual.getId());
                System.out.println("Email: " + clienteAtual.getEmail());
                System.out.println("Nome: " + clienteAtual.getNome());
                System.out.println("Telefone: " + clienteAtual.getTelefone());
                System.out.println("===========================");

            }
        }
}
