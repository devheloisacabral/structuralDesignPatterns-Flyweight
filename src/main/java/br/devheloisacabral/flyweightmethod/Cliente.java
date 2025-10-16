package br.devheloisacabral.flyweightmethod;

public class Cliente {

    private String numeroConta;
    private Agencia agencia;

    public Cliente(String numeroConta, Agencia agencia) {
        this.numeroConta = numeroConta;
        this.agencia = agencia;
    }

    public String obterCliente() {
        return "Cliente{" +
                "Conta='" + this.numeroConta + '\'' +
                ", Agencia='" + agencia.getCodigo() + '\'' +
                '}';
    }
}
