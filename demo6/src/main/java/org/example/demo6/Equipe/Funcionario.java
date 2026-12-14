package org.example.demo6.Equipe;

import java.time.LocalDate;

public abstract class Funcionario {

    // Dados pessoais
    private int id;
    private String nome;
    private String cpf;
    private String telefone;
    private String email;
    private String logradouro;
    private String bairro;
    private String numero;
    private String CEP;
    private String cidade;
    private String estado;

    // Dados profissionais
    private String cargo;
    private String setor;
    private LocalDate dataDeAdmissao;
    private String acesso;


    // CONSTRUTOR PÚBLICO
    public Funcionario(int id, String nome, String cpf, LocalDate dataDeAdmissao, String email, String cargo,
                       String setor, String telefone, String cidade, String estado, String logradouro, String bairro,
                       String numero, String CEP, String acesso) {

        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataDeAdmissao = dataDeAdmissao;
        this.email = email;
        this.cargo = cargo;
        this.setor = setor;
        this.telefone = telefone;
        this.cidade = cidade;
        this.estado = estado;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.numero = numero;
        this.CEP = CEP;
        this.acesso = acesso;

    }

    // GETTERS E SETTERS PÚBLICOS

    public String getLogradouro() {return logradouro;}
    public String getCidade() {return cidade;}
    public String getEstado(){return estado;}
    public String getBairro(){return bairro;}
    public String getNumero(){return numero;}
    public String getCEP(){return CEP;}
    public int getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public LocalDate getDataDeAdmissao() { return dataDeAdmissao; }
    public String getEmail() { return email; }
    public String getCargo() { return cargo; }
    public String getSetor() { return setor; }
    public String getTelefone() { return telefone; }
    public String getAcesso(){return acesso;}

    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public void setDataDeAdmissao(LocalDate dataDeAdmissao) { this.dataDeAdmissao = dataDeAdmissao; }
    public void setEmail(String email) { this.email = email; }
    public void setCargo(String cargo) { this.cargo = cargo; }
    public void setSetor(String setor) { this.setor = setor; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public void setLogradouro(String logradouro){this.logradouro = logradouro;}
    public void setBairro(String bairro){this.bairro = bairro;}
    public void setNumero(String numero){this.numero = numero;}
    public void setCEP(String CEP){this.CEP = CEP;}
    public void setCidade(String cidade){this.cidade = cidade;}
    public void setEstado(String estado){this.estado = estado;}
    public void setAcesso(int Acesso){this.acesso = acesso;}

}
