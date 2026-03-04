package com.dusf30.agenda.service;

import com.dusf30.agenda.exception.NomeInvalidoException;
import com.dusf30.agenda.exception.TelefoneInvalidoException;
import com.dusf30.agenda.model.Contato;

import java.util.ArrayList;
import java.util.List;

public class AgendaService {
    private List<Contato> listaContatos = new ArrayList<>();

    public void setListaContatos(List<Contato> listaContatos) {
        this.listaContatos = listaContatos;
    }

    public List<Contato> getListaContatos() {
        return listaContatos;
    }

    public void addContato(String nome, String telefone) {
        if (nome == null || !nome.matches("^[a-zA-Z\\s]+$")) {
            throw new NomeInvalidoException("\n[!] Nome inválido!");
        }
        if (telefone == null || !telefone.matches("^\\d+$") || telefone.length() != 8) {
            throw new TelefoneInvalidoException("\n[!] Telefone inválido!");
        }

        for (Contato c : listaContatos) {
            if (c.getTelefone().equals(telefone)) {
                throw new TelefoneInvalidoException("\n[!] Telefone já cadastrado!");
            }
        }

        Contato contato = new Contato(nome, telefone);
        listaContatos.add(contato);

    }

    public List<Contato> buscarContato(String nomeBuscado) {
        if (nomeBuscado == null || !nomeBuscado.matches("^[a-zA-Z\\s]+$")) {
            throw new NomeInvalidoException("\n[!] Nome inválido!");
        }

        if (listaContatos.isEmpty()) {
            System.out.println("\n[i] Nenhum contato cadastrado.");

        }

        List<Contato> encontrados = new ArrayList<>();

        System.out.println("----- CONTATOS ENCONTRADOS -----");

        for (Contato c : listaContatos) {

            if (c.getNome().equalsIgnoreCase(nomeBuscado)) {
                encontrados.add(c);
                System.out.println("\n[" + encontrados.size() + "] " + c);
            }
        }

        if (encontrados.isEmpty()) {
            throw new NomeInvalidoException("\n[!] Contato não encontrado!");
        }

        return encontrados;
    }


    public void atualizarContato(Contato contato, String novoTelefone) {
        if (novoTelefone == null || !novoTelefone.matches("^\\d+$")
                || novoTelefone.length() != 8) {
            throw new TelefoneInvalidoException("\n[!] Telefone inválido!");
        }

        for (Contato c : listaContatos) {
            if (c.getTelefone().equalsIgnoreCase(novoTelefone)) {
                throw new TelefoneInvalidoException("\n[!] Telefone já cadastrado!");
            }
        }

        contato.setTelefone(novoTelefone);


    }

    public void removerContato(Contato contato) {
        listaContatos.remove(contato);

    }

    public boolean estaVazia() {
        return listaContatos.isEmpty();
    }

}


