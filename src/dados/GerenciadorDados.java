package dados;

import java.util.ArrayList;
import java.util.List;
import model1.Docente; // Importa a classe Docente do seu pacote de modelo

/**
 * Classe central para gerenciar todos os dados da aplicação em memória.
 * Atua como um "banco de dados falso" usando listas estáticas.
 */
public class GerenciadorDados {

    // --- Lista de Docentes ---
    // A lista é 'static' para que seja única para toda a aplicação.
    // Ela é 'private' para que só possa ser acessada através dos métodos desta classe.
    private static final List<Docente> listaDeDocentes = new ArrayList<>();

    // --- Métodos para manipular a lista de Docentes ---

    /**
     * Adiciona um novo docente à lista de docentes.
     * @param docente O objeto Docente a ser adicionado.
     */
    public static void adicionarDocente(Docente docente) {
        listaDeDocentes.add(docente);
    }

    /**
     * Retorna uma cópia da lista de todos os docentes cadastrados.
     * @return Uma List<Docente> com todos os docentes.
     */
    public static List<Docente> getTodosOsDocentes() {
        // Retornamos uma nova lista para evitar que o código externo modifique a lista original diretamente.
        return new ArrayList<>(listaDeDocentes);
    }
    
    // --- (No futuro, adicionaremos aqui as listas e métodos para Cursos, Graus, etc.) ---
    
}
