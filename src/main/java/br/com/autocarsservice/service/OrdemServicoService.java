package br.com.autocarsservice.service;
import java.util.ArrayList;

import br.com.autocarsservice.model.Cliente;
import br.com.autocarsservice.model.OrdemServico;

public class OrdemServicoService {

    private ArrayList<OrdemServico> listaDeOrdens = new ArrayList<>();

    private int proximoId = 1;

    public void adicionarOrdem(OrdemServico ordemServico) {
        ordemServico.setId(proximoId);
        listaDeOrdens.add(ordemServico);
        proximoId++;
    }

    public void listarOrdens() {
        for (OrdemServico ordemAtual : listaDeOrdens) {
            System.out.println("ID: " + ordemAtual.getId());
            System.out.println("Status: " + ordemAtual.getStatus());
            System.out.println("Nome cliente : " + ordemAtual.getCliente().getNome());
            System.out.println("Veiculo : " + ordemAtual.getVeiculo().getModelo());
            System.out.println("Motivo da entrada: " + ordemAtual.getMotivoEntrada());
            System.out.println("===========================");
        }
    }
    public void atualizarStatus(){

    }


}