package br.com.autocarsservice.model;

public class OrdemServico {

    private int id;
    private Cliente cliente;
    private Veiculo veiculo;
    private String motivoEntrada;
    private String status;

    public OrdemServico(Cliente cliente, Veiculo veiculo, String motivoEntrada){

        this.cliente = cliente;
        this.veiculo = veiculo;
        this.motivoEntrada = motivoEntrada;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Veiculo getVeiculo() {
        return veiculo;
    }

    public String getMotivoEntrada() {
        return motivoEntrada;
    }

    public String getStatus() {
        return status;
    }


    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }
}
