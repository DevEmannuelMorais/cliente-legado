package br.com.estudo.form;

import org.apache.struts.action.ActionForm;

import java.util.Objects;

public class ClienteForm extends ActionForm {
    private Long id;
    private String nome;
    private String cpf;
    private String status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ClienteForm(Long id, String nome, String cpf, String status) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.status = status;
    }

    public ClienteForm() {
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ClienteForm that = (ClienteForm) o;
        return Objects.equals(id, that.id) && Objects.equals(nome, that.nome) && Objects.equals(cpf, that.cpf) && Objects.equals(status, that.status);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, cpf, status);
    }

    @Override
    public String toString() {
        return "ClienteForm{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cpf='" + cpf + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
