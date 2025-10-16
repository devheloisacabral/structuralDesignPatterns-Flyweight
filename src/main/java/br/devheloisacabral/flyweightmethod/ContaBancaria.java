package br.devheloisacabral.flyweightmethod;

import java.util.ArrayList;
import java.util.List;

public class ContaBancaria {

    private List<Cliente> clientes = new ArrayList<>();

    public void consultarCliente(String nomeCliente, String agencia, String numeroConta) {
        Agencia agenciaCliente = AgenciaFactory.getAgencia(nomeCliente, agencia);
        Cliente cliente = new Cliente(numeroConta, agenciaCliente);
        clientes.add(cliente);
    }

    public List<String> obterClientes() {
        List<String> saida = new ArrayList<String>();
        for (Cliente cliente : this.clientes) {
            saida.add(cliente.obterCliente());
        }
        return saida;
    }
}
