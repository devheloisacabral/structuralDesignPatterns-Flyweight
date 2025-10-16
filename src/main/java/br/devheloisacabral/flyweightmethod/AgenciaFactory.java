package br.devheloisacabral.flyweightmethod;

import java.util.HashMap;
import java.util.Map;

public class AgenciaFactory {
    private static Map<String, Agencia> agencias = new HashMap<>();

    public static Agencia getAgencia(String nome, String codigo) {
        Agencia agencia = agencias.get(codigo);
        if (agencia == null) {
            agencia = new Agencia(nome, codigo);
            agencias.put(nome, agencia);
        }
        return agencia;
    }

    public static int getTotalAgencias() {
        return agencias.size();
    }
}
