package com.cantina.controlador;

import com.cantina.servico.RelatorioServico;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/relatorios")
@PreAuthorize("hasRole('GERENTE')")
public class RelatorioController {

    @Autowired
    private RelatorioServico relatorioServico;

    @GetMapping
    public String mostrarRelatorios(
            @RequestParam(required = false) String inicio,
            @RequestParam(required = false) String fim,
            Model model) {

        LocalDate dataInicio = (inicio != null && !inicio.isBlank())
                ? LocalDate.parse(inicio)
                : LocalDate.now().minusDays(30);

        LocalDate dataFim = (fim != null && !fim.isBlank())
                ? LocalDate.parse(fim)
                : LocalDate.now();

        model.addAttribute("vendasPorDia",        relatorioServico.totalVendasPorDia());
        model.addAttribute("vendasPorCliente",     relatorioServico.totalVendasPorCliente());
        model.addAttribute("produtosMaisVendidos", relatorioServico.produtosMaisVendidos(10));
        model.addAttribute("totalGeral",           relatorioServico.totalGeralNoIntervalo(dataInicio, dataFim));
        model.addAttribute("dataInicio",           dataInicio);
        model.addAttribute("dataFim",              dataFim);

        return "relatorios";
    }
}
