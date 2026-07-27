package util;

import model.*;

import java.util.List;

// Utilitário responsável pela formatação e exibição dos relatórios de produtividade.
public class RelatorioProdutividade {

    // Imprime no terminal o relatório detalhado de um criadouro específico.
    public static void gerarRelatorioCriadouro(Criadouro criadouro) {
        // Exibe cabeçalho e informações gerais do criadouro e proprietário
        System.out.println("\n==================================================");
        System.out.println("RELATÓRIO DE CRIADOURO: " + criadouro.getCodigo());
        System.out.println("Cooperado Proprietário: " + criadouro.getCooperado().getNome() + " (CPF: " + criadouro.getCooperado().getCpf() + ")");
        System.out.println("Tipo: " + (criadouro instanceof Viveiro ? "Viveiro Escavado" : "Tanque-Rede"));
        System.out.println("Capacidade: " + criadouro.getCapacidade() + " | Espécie: " + criadouro.getEspecieSuportada());

        // Caso não haja lote alocado, exibe a situação de liberado e encerra
        if (!criadouro.estaOcupado()) {
            System.out.println("Situação Atual: Sem lote ativo / Liberado");
            System.out.println("==================================================");
            return;
        }

        // Exibe os detalhes do lote ativo
        LotePeixe lote = criadouro.getLoteAtual();
        System.out.println("ID do Lote Ativo: " + lote.getIdLote());
        System.out.println("Quantidade de Peixes: " + lote.getQuantidadeAlevinos());

        // Exibe os dados da biometria mais recente, se houver
        if (!lote.getHistoricoBiometria().isEmpty()) {
            Biometria ultima = lote.getHistoricoBiometria().get(lote.getHistoricoBiometria().size() - 1);
            System.out.printf("Última Biometria -> Peso Médio: %.2f kg | Comprimento: %.1f cm\n", ultima.getPesoMedio(), ultima.getComprimentoMedio());
        }

        // Exibe o cálculo da Taxa de Conversão Alimentar (FCA)
        System.out.printf("Taxa de Conversão Alimentar (FCA): %.2f\n", lote.calcularTaxaConversaoAlimentar());
        System.out.println("==================================================");
    }

    // Imprime no terminal a consolidação de produtividade de todos os criadouros de um cooperado.
    public static void gerarRelatorioCooperado(Cooperado cooperado, List<Criadouro> todosCriadouros) {
        // Exibe o cabeçalho do relatório do cooperado
        System.out.println("\n==================================================");
        System.out.println("DADOS DE PRODUTIVIDADE DO COOPERADO: " + cooperado.getNome().toUpperCase());
        System.out.println("Propriedade: " + cooperado.getPropriedade() + " | CPF: " + cooperado.getCpf());
        System.out.println("--------------------------------------------------");

        int totalTanques = 0;
        int tanquesAtivos = 0;

        // Filtra os criadouros associados ao CPF do cooperado
        for (Criadouro c : todosCriadouros) {
            if (c.getCooperado().getCpf().equals(cooperado.getCpf())) {
                totalTanques++;
                System.out.printf("- Criadouro [%s] (%s): ", c.getCodigo(), (c instanceof Viveiro ? "Viveiro" : "Tanque-Rede"));
                // Verifica o status de produção do criadouro
                if (c.estaOcupado()) {
                    tanquesAtivos++;
                    double fca = c.getLoteAtual().calcularTaxaConversaoAlimentar();
                    System.out.printf("OCUPADO | Lote: %s | FCA Atual: %.2f\n", c.getLoteAtual().getIdLote(), fca);
                } else {
                    System.out.println("LIVRE / DISPONÍVEL");
                }
            }
        }

        // Exibe o resumo quantitativo de estruturas ativas
        if (totalTanques == 0) {
            System.out.println("Este cooperado ainda não possui tanques ou viveiros vinculados.");
        } else {
            System.out.printf("\nResumo: %d estruturas cadastradas (%d ativas em produção).\n", totalTanques, tanquesAtivos);
        }
        System.out.println("==================================================");
    }

}
