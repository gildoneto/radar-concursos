package br.com.davi.radarconcursos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name = "concursos")
public class Concurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe o nome do concurso.")
    private String nome;

    @NotBlank(message = "Informe o órgão.")
    private String orgao;

    @NotBlank(message = "Informe o cargo.")
    private String cargo;

    @NotBlank(message = "Informe a localidade.")
    private String localidade;

    @NotNull(message = "Informe o início das inscrições.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate inicioInscricoes;

    @NotNull(message = "Informe o fim das inscrições.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fimInscricoes;

    @NotNull(message = "Informe a data da prova.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataProva;

    private String linkEdital;

    public Concurso() {
    }

    public Concurso(
            String nome,
            String orgao,
            String cargo,
            String localidade,
            LocalDate inicioInscricoes,
            LocalDate fimInscricoes,
            LocalDate dataProva,
            String linkEdital) {
        this.nome = nome;
        this.orgao = orgao;
        this.cargo = cargo;
        this.localidade = localidade;
        this.inicioInscricoes = inicioInscricoes;
        this.fimInscricoes = fimInscricoes;
        this.dataProva = dataProva;
        this.linkEdital = linkEdital;
    }

    @AssertTrue(message = "O fim das inscrições deve ser posterior ao início, e a prova deve ocorrer depois das inscrições.")
    public boolean isPeriodoValido() {
        if (inicioInscricoes == null || fimInscricoes == null || dataProva == null) {
            return true;
        }

        return fimInscricoes.isAfter(inicioInscricoes)
                && dataProva.isAfter(fimInscricoes);
    }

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

    public String getOrgao() {
        return orgao;
    }

    public void setOrgao(String orgao) {
        this.orgao = orgao;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getLocalidade() {
        return localidade;
    }

    public void setLocalidade(String localidade) {
        this.localidade = localidade;
    }

    public LocalDate getInicioInscricoes() {
        return inicioInscricoes;
    }

    public void setInicioInscricoes(LocalDate inicioInscricoes) {
        this.inicioInscricoes = inicioInscricoes;
    }

    public LocalDate getFimInscricoes() {
        return fimInscricoes;
    }

    public void setFimInscricoes(LocalDate fimInscricoes) {
        this.fimInscricoes = fimInscricoes;
    }

    public LocalDate getDataProva() {
        return dataProva;
    }

    public void setDataProva(LocalDate dataProva) {
        this.dataProva = dataProva;
    }

    public String getLinkEdital() {
        return linkEdital;
    }

    public void setLinkEdital(String linkEdital) {
        this.linkEdital = linkEdital;
    }
}
