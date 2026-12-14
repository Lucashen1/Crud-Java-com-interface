package org.example.demo6.Equipe;

import java.time.LocalDate;

public class Gerente extends Funcionario {

    private int pessoasResponsaveis;

    public Gerente(int id, String nome, String cpf, LocalDate dataDeAdmissao, String email, String cargo,
                   String setor, String telefone, String cidade, String estado, String logradouro, String bairro,
                   String numero, String CEP, String acesso) {
        super(id, nome, cpf, dataDeAdmissao, email, cargo, setor, telefone, cidade, estado, logradouro, bairro, numero, CEP, acesso);

        this.pessoasResponsaveis = pessoasResponsaveis;
    }

    public int getPessoasResponsaveis(){
        return pessoasResponsaveis;
    }

    public void setPessoasResponsaveis(int pessoasResponsaveis){

        this.pessoasResponsaveis = pessoasResponsaveis;
    }
}
