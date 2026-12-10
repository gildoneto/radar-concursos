package br.com.davi.radarconcursos.controller;

import br.com.davi.radarconcursos.model.Concurso;
import br.com.davi.radarconcursos.service.ConcursoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class ConcursoController {

    private final ConcursoService service;

    public ConcursoController(ConcursoService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String listar(Model model) {
        model.addAttribute("concursos", service.listarTodos());
        return "concursos/lista";
    }

    @GetMapping("/concursos/novo")
    public String novo(Model model) {
        prepararFormulario(model, new Concurso(), false);
        return "concursos/formulario";
    }

    @PostMapping("/concursos")
    public String criar(
            @Valid @ModelAttribute("concurso") Concurso concurso,
            BindingResult resultado,
            Model model) {
        if (resultado.hasErrors()) {
            prepararFormulario(model, concurso, false);
            return "concursos/formulario";
        }

        service.salvar(concurso);
        return "redirect:/";
    }

    @GetMapping("/concursos/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        prepararFormulario(model, service.buscarPorId(id), true);
        return "concursos/formulario";
    }

    @PostMapping("/concursos/{id}/editar")
    public String atualizar(
            @PathVariable Long id,
            @Valid @ModelAttribute("concurso") Concurso concurso,
            BindingResult resultado,
            Model model) {
        if (resultado.hasErrors()) {
            concurso.setId(id);
            prepararFormulario(model, concurso, true);
            return "concursos/formulario";
        }

        concurso.setId(id);
        service.salvar(concurso);
        return "redirect:/";
    }

    @PostMapping("/concursos/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        service.excluir(id);
        return "redirect:/";
    }

    private void prepararFormulario(Model model, Concurso concurso, boolean modoEdicao) {
        model.addAttribute("concurso", concurso);
        model.addAttribute("modoEdicao", modoEdicao);
        model.addAttribute("acao", modoEdicao
                ? "/concursos/" + concurso.getId() + "/editar"
                : "/concursos");
    }
}
