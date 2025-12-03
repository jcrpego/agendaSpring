package com.example.demo.controller;

import com.example.demo.model.Agendamento;
import com.example.demo.repository.AgendamentoRepository;
import com.example.demo.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/agendamentos")
public class AgendamentoController {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @GetMapping
    public String listar(@RequestParam(defaultValue = "0") int page,
                         @RequestParam(required = false) String servico,
                         Model model) {

        PageRequest pageable = PageRequest.of(page, 5);

        Page<Agendamento> agendamentos = (servico != null && !servico.isEmpty())
                ? agendamentoRepository.findByServicoContaining(servico, pageable)
                : agendamentoRepository.findAll(pageable);

        model.addAttribute("agendamentos", agendamentos);
        model.addAttribute("servico", servico);

        return "agendamentos/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("agendamento", new Agendamento());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "agendamentos/form";
    }

    @PostMapping
    public String salvar(@ModelAttribute Agendamento agendamento) {
        agendamentoRepository.save(agendamento);
        return "redirect:/agendamentos";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {

        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Agendamento não encontrado: " + id));

        model.addAttribute("agendamento", agendamento);
        model.addAttribute("clientes", clienteRepository.findAll());

        return "agendamentos/form";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id) {
        agendamentoRepository.deleteById(id);
        return "redirect:/agendamentos";
    }
}


