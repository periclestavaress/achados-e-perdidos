package br.edu.poo.m0030.api;

import java.io.IOException;

public class TesteViaCep {

    public static void main(String[] args)
            throws IOException, InterruptedException {

        String endereco = ViaCepService.consultarEndereco("01001000");

        System.out.println("Endereço encontrado: " + endereco);
    }
}