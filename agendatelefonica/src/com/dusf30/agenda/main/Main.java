package com.dusf30.agenda.main;

import com.dusf30.agenda.service.AgendaService;
import com.dusf30.agenda.exception.EntradaErradaException;
import com.dusf30.agenda.exception.NomeInvalidoException;
import com.dusf30.agenda.exception.TelefoneInvalidoException;
import com.dusf30.agenda.model.Contato;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        var agendaService = new AgendaService();

        while (true) {
            System.out.println("\n=========== AGENDA ===========\n[1] - Inserir contato\n[2] - Buscar contato pelo nome" +
                    "\n[3] - Atualizar contato\n[4] - Remover contato" +
                    "\n[5] - Sair\n\nEscolha uma opção:");
            try {

                int opc = scan.nextInt();
                scan.nextLine();

                if (opc != 1 && opc != 2 && opc != 3 && opc != 4 && opc != 5) {
                    throw new EntradaErradaException("\n[!] Opção inválida!");
                }

                switch (opc) {
                    case 1:
                        System.out.println("-----------------------------\n" +
                                "ADICIONAR CONTATO\n" +
                                "-----------------------------");
                        try {
                            System.out.println("\n[?] Qual o nome do contato?");
                            String nome = scan.nextLine();

                            if (!nome.matches("^[a-zA-Z\\s]+$")) {
                                throw new NomeInvalidoException("\n[!] Nome inválido!");
                            }

                            System.out.println("\n[?] Qual o telefone do contato?");
                            String telefone = scan.nextLine();

                            if (!telefone.matches("^\\d+$")) {
                                throw new TelefoneInvalidoException("\n[!] Telefone inválido!");
                            }

                            agendaService.addContato(nome, telefone);

                            System.out.println("\n[✓] Contato adicionado!");

                        } catch (NomeInvalidoException | TelefoneInvalidoException e) {
                            System.out.println(e.getMessage());
                        }

                        continue;


                    case 2:
                        System.out.println("-----------------------------\n" +
                                "BUSCAR CONTATO\n" +
                                "-----------------------------");
                        if (agendaService.estaVazia()) {
                            System.out.println("\n[i] Nenhum contato cadastrado.");
                            continue;
                        }
                        System.out.println("\n[?] Qual o nome do contato?");
                        try {
                            String nomeBuscado = scan.nextLine();
                            agendaService.buscarContato(nomeBuscado);
                        } catch (NomeInvalidoException e) {
                            System.out.println(e.getMessage());
                        }


                        continue;

                    case 3:
                        System.out.println("-----------------------------\n" +
                                "ATUALIZAR CONTATO\n" +
                                "-----------------------------");
                        if (agendaService.estaVazia()) {
                            System.out.println("\n[i] Nenhum contato cadastrado.");
                        }
                        System.out.println("\n[?] Qual o nome do contato você deseja atualizar?");
                        try {
                            String nomeBuscado = scan.nextLine();
                            List<Contato> encontrados = agendaService.buscarContato(nomeBuscado);

                            System.out.println("\n[?] Qual contato você deseja atualizar?");
                            int escolha = scan.nextInt() - 1;
                            scan.nextLine();

                            if (!(escolha >= 0 && escolha < encontrados.size())) {
                                throw new EntradaErradaException("\n[!] Opção inválido!");
                            }

                            Contato selecionado = encontrados.get(escolha);
                            System.out.println("\n[?] Qual o novo telefone?");
                            String novoTelefone = scan.nextLine();

                            agendaService.atualizarContato(selecionado, novoTelefone);

                            System.out.println("\n[✓] Contato atualizado!");

                        } catch (NomeInvalidoException | TelefoneInvalidoException e) {
                            System.out.println(e.getMessage());
                        }


                        continue;

                    case 4:
                        System.out.println("-----------------------------\n" +
                                "REMOVER CONTATO\n" +
                                "-----------------------------");
                        if (agendaService.estaVazia()) {
                            System.out.println("\n[i] Nenhum contato cadastrado.");
                        }
                        System.out.println("\n[?] Qual o nome do contato você deseja remover?");
                        try {
                            String nomeBuscado = scan.nextLine();
                            List<Contato> encontrados = agendaService.buscarContato(nomeBuscado);

                            System.out.println("\n[?] Qual contato você deseja remover?");
                            int escolha = scan.nextInt() - 1;

                            if (!(escolha >= 0 && escolha < encontrados.size())) {
                                throw new EntradaErradaException("\n[!] Opção inválida!");
                            }

                            Contato selecionado = encontrados.get(escolha);

                            agendaService.removerContato(selecionado);

                            System.out.println("\n[✓] Contato removido!");


                        } catch (NomeInvalidoException e) {
                            System.out.println(e.getMessage());

                        }


                        continue;

                    case 5:
                        System.out.println("-----------------------------\n" +
                                "PROGRAMA FINALIZADO!\n" +
                                "-----------------------------");
                }

                break;
            } catch (InputMismatchException e) {
                System.out.println("\n[!] Opção inválida!");
                scan.nextLine();
            } catch (EntradaErradaException e) {
                System.out.println(e.getMessage());
            }

        }
    }
}