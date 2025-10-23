
package model1;

import java.util.ArrayList;
import java.util.List;

public class Curso {
    private String nome;
    private int duracaoAnos; // Duração do curso em anos
    
    // --- Relacionamentos ---
    private Grau grau;
    private Ano anoLetivo; // Ano em que o curso está ativo
    
    // Um curso tem uma LISTA de unidades curriculares
    private List<UnidadeCurricular> unidadesCurriculares;
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getDuracaoAnos() {
        return duracaoAnos;
    }

    public void setDuracaoAnos(int duracaoAnos) {
        this.duracaoAnos = duracaoAnos;
    }

    public Grau getGrau() {
        return grau;
    }

    public void setGrau(Grau grau) {
        this.grau = grau;
    }

    public Ano getAnoLetivo() {
        return anoLetivo;
    }

    public void setAnoLetivo(Ano anoLetivo) {
        this.anoLetivo = anoLetivo;
    }

    public List<UnidadeCurricular> getUnidadesCurriculares() {
        return unidadesCurriculares;
    }

    // Este é um "construtor". Ele é executado quando criamos um novo curso.
    public void setUnidadesCurriculares(List<UnidadeCurricular> unidadesCurriculares) {
        this.unidadesCurriculares = unidadesCurriculares;
    }

    // A sua função aqui é inicializar a lista para que ela não fique nula.
    public Curso() {
        this.unidadesCurriculares = new ArrayList<>();
    }
}
