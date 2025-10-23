package view;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model1.Docente;

/**
 * Modelo de tabela customizado para exibir objetos Docente em uma JTable.
 */
public class DocenteTableModel extends AbstractTableModel {

    private List<Docente> dados = new ArrayList<>();
    private String[] colunas = {"Nome", "Email", "Morada", "Telefone", "Área Científica", "Grau Acadêmico"};

    public DocenteTableModel() {
    }

    public DocenteTableModel(List<Docente> dados) {
        this.dados = dados;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public int getRowCount() {
        return dados.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Docente docente = dados.get(rowIndex);
        switch (columnIndex) {
            case 0: return docente.getNome();
            case 1: return docente.getEmail();
            case 2: return docente.getMorada();
            case 3: return docente.getTelefone();
            case 4: return docente.getAreaCientifica();
            case 5: return docente.getGrauAcademico();
            default: return null;
        }
    }

    /**
     * Define os dados que serão exibidos na tabela e notifica a JTable sobre a mudança.
     * @param dados A nova lista de Docentes.
     */
    public void setDados(List<Docente> dados) {
        this.dados = dados;
        fireTableDataChanged(); // Notifica a JTable que os dados mudaram
    }
    
    /**
     * Retorna o objeto Docente em uma linha específica.
     * @param rowIndex O índice da linha.
     * @return O objeto Docente correspondente à linha.
     */
    public Docente getDocente(int rowIndex) {
        return dados.get(rowIndex);
    }
}
