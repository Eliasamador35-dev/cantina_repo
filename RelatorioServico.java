package com.cantina.servico;

import com.cantina.modelo.ItemVenda;
import com.cantina.modelo.Venda;
import com.cantina.repositorio.VendaRepositorio;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RelatorioServico {

    @Autowired
    private VendaRepositorio vendaRepositorio;

    // Agrupa as vendas finalizadas por dia e soma o total de cada dia.
    public Map<LocalDate, Double> totalVendasPorDia() {
        List<Venda> vendas = vendaRepositorio.findByEstado("FINALIZADA");

        return vendas.stream()
                .collect(Collectors.groupingBy(
                        v -> v.getDataHora().toLocalDate(),
                        TreeMap::new,
                        Collectors.summingDouble(Venda::getValorTotal)
                ));
    }

    // Agrupa as vendas finalizadas por nome do cliente e soma os totais.
    public Map<String, Double> totalVendasPorCliente() {
        List<Venda> vendas = vendaRepositorio.findByEstado("FINALIZADA");

        return vendas.stream()
                .filter(v -> v.getNomeCliente() != null)
                .collect(Collectors.groupingBy(
                        Venda::getNomeCliente,
                        TreeMap::new,
                        Collectors.summingDouble(Venda::getValorTotal)
                ));
    }

    // Percorre todos os itens das vendas finalizadas e devolve um ranking
    // decrescente por quantidade total vendida, limitado ao número pedido.
    public List<Map.Entry<String, Integer>> produtosMaisVendidos(int limite) {
        List<Venda> vendas = vendaRepositorio.findByEstado("FINALIZADA");

        Map<String, Integer> contagem = new HashMap<>();

        for (Venda venda : vendas) {
            for (ItemVenda item : venda.getItens()) {
                String nomeProduto = item.getProduto().getNome();
                contagem.merge(nomeProduto, item.getQuantidade(), Integer::sum);
            }
        }

        return contagem.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(limite)
                .collect(Collectors.toList());
    }

    // Soma o total de vendas finalizadas dentro de um intervalo de datas.
    // Usado no bloco de resumo financeiro no topo da página de relatórios.
    public double totalGeralNoIntervalo(LocalDate inicio, LocalDate fim) {
        return vendaRepositorio.findByEstado("FINALIZADA").stream()
                .filter(v -> {
                    LocalDate data = v.getDataHora().toLocalDate();
                    return !data.isBefore(inicio) && !data.isAfter(fim);
                })
                .mapToDouble(Venda::getValorTotal)
                .sum();
    }
}
