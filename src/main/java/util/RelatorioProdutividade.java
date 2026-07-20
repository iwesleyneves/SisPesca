package util;

import model.*;

import java.util.List;

public class RelatorioProdutividade {

    // 1. Relatório por Tanque/Criadouro (Aquele que já tínhamos, apenas atualizado)
    public static void gerarRelatorioCriadouro(Criadouro criadouro) {
        System.out.println("\n==================================================");
        System.out.println("RELATÓRIO DE CRIADOURO: " + criadouro.getCodigo());
        System.out.println("Cooperado Proprietário: " + criadouro.getCooperado().getNome() + " (CPF: " + criadouro.getCooperado().getCpf() + ")");
        System.out.println("Tipo: " + (criadouro instanceof Viveiro ? "Viveiro Escavado" : "Tanque-Rede"));
        System.out.println("Capacidade: " + criadouro.getCapacidade() + " | Espécie: " + criadouro.getEspecieSuportada());

        if (!criadouro.estaOcupado()) {
            System.out.println("Situação Atual: Sem lote ativo / Liberado");
            System.out.println("==================================================");
            return;
        }

        LotePeixe lote = criadouro.getLoteAtual();
        System.out.println("ID do Lote Ativo: " + lote.getIdLote());
        System.out.println("Quantidade de Peixes: " + lote.getQuantidadeAlevinos());

        if (!lote.getHistoricoBiometria().isEmpty()) {
            Biometria ultima = lote.getHistoricoBiometria().get(lote.getHistoricoBiometria().size() - 1);
            System.out.printf("Última Biometria -> Peso Médio: %.2f kg | Comprimento: %.1f cm\n", ultima.getPesoMedio(), ultima.getComprimentoMedio());
        }

        System.out.printf("Taxa de Conversão Alimentar (FCA): %.2f\n", lote.calcularTaxaConversaoAlimentar());
        System.out.println("==================================================");
    }

    // 2. Relatório Consolidade por Cooperado (Filtra todos os tanques dele)
    public static void gerarRelatorioCooperado(Cooperado cooperado, List<Criadouro> todosCriadouros) {
        System.out.println("\n==================================================");
        System.out.println("DADOS DE PRODUTIVIDADE DO COOPERADO: " + cooperado.getNome().toUpperCase());
        System.out.println("Propriedade: " + cooperado.getPropriedade() + " | CPF: " + cooperado.getCpf());
        System.out.println("--------------------------------------------------");

        int totalTanques = 0;
        int tanquesAtivos = 0;

        for (Criadouro c : todosCriadouros) {
            // Verifica se o criadouro pertence a este cooperado específico pelo CPF
            if (c.getCooperado().getCpf().equals(cooperado.getCpf())) {
                totalTanques++;
                System.out.printf("- Criadouro [%s] (%s): ", c.getCodigo(), (c instanceof Viveiro ? "Viveiro" : "Tanque-Rede"));
                if (c.estaOcupado()) {
                    tanquesAtivos++;
                    double fca = c.getLoteAtual().calcularTaxaConversaoAlimentar();
                    System.out.printf("OCUPADO | Lote: %s | FCA Atual: %.2f\n", c.getLoteAtual().getIdLote(), fca);
                } else {
                    System.out.println("LIVRE / DISPONÍVEL");
                }
            }
        }

        if (totalTanques == 0) {
            System.out.println("Este cooperado ainda não possui tanques ou viveiros vinculados.");
        } else {
            System.out.printf("\nResumo: %d estruturas cadastradas (%d ativas em produção).\n", totalTanques, tanquesAtivos);
        }
        System.out.println("==================================================");
    }

}
