import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;

public class ModeloProdutos extends AbstractTableModel {

    private final String[] colunas = {"ID", "Nome", "Preço"};
    private final ArrayList<Object[]> produtos;

    public ModeloProdutos(ArrayList<Object[]> produtos) {
        this.produtos = produtos;
    }

    @Override
    public int getRowCount() {
        return produtos.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int row, int column) {
        return produtos.get(row)[column];
    }
}