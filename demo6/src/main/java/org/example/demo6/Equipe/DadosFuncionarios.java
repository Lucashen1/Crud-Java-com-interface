package org.example.demo6.Equipe;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class DadosFuncionarios {

    public static List<Funcionario> listaTotal = new ArrayList<>();
    public static List<Gerente> listaGerente = new ArrayList<>();
    public static List<Supervisor> listaSupervisor = new ArrayList<>();
    public static List<Estagiario> listaEstagiario = new ArrayList<>();

    public int achaUltimoNumero(List<Funcionario> listaTotal){

        int numMaior = 0;
        for(Funcionario funcionario : listaTotal){

            if(funcionario.getId() > numMaior){

                numMaior = funcionario.getId();
            }

        }

        return numMaior+1;
    }

}
