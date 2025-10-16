package br.devheloisacabral.flyweightmethod;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


public class ContaBancariaTest {

    @Test
    void deveRetornarClientes() {
        ContaBancaria contaBancaria = new ContaBancaria();
        contaBancaria.consultarCliente("Heloisa", "4049", "585093");
        contaBancaria.consultarCliente("Maria", "4049", "596752");


        List<String> saida = Arrays.asList (
                "Cliente{Conta='585093', Agencia='4049'}",
                "Cliente{Conta='596752', Agencia='4049'}");

        assertEquals(saida, contaBancaria.obterClientes());
    }
}
