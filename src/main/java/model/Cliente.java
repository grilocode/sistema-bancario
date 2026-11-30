package model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class Cliente {

    private final UUID id;
    private final String nome;
    private final String cpf;
    private String telefone;
    private String email;
    private final LocalDate dataNascimento;
    private final LocalDateTime dataCadastro;

    private final List<ContaBancaria> contas = new ArrayList<>();

    public Cliente(UUID id, String nome, String cpf, String telefone, String email, LocalDate dataNascimento) {
        this(id, nome, cpf, telefone, email, dataNascimento, LocalDateTime.now());
    }

    public Cliente(UUID id, String nome, String cpf, String telefone, String email, LocalDate dataNascimento, LocalDateTime dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
        this.dataNascimento = dataNascimento;
        this.dataCadastro = dataCadastro;
    }

    public UUID getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public LocalDateTime getDataCadastro() {
        return dataCadastro;
    }

    public void adicionarConta(ContaBancaria conta) {
        contas.add(conta);
    }

    public List<ContaBancaria> consultarContas() {
        return Collections.unmodifiableList(contas);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(id, cliente.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Cliente {\n" +
                "  ID: " + id + "\n" +
                "  Nome: " + nome + "\n" +
                "  CPF: " + cpf + "\n" +
                "  Telefone: " + telefone + "\n" +
                "  E-mail: " + email + "\n" +
                "  Data de nascimento: " + dataNascimento + "\n" +
                "  Data de cadastro: " + dataCadastro + "\n" +
                "}";
    }
}