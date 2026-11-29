import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.math.BigDecimal; // Big decimal pra valores precisos

public class ModeloPedido extends AbstractTableModel {

    private final String[] colunas = {"Produto", "Quantidade", "Preço", "Total"};
    private final ArrayList<Object[]> produtos = new ArrayList<>();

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

    // Alguns Métodos que eu usei em outras classe

    public void adicionarProduto(String nome, int quantidade, BigDecimal preco) { // Adiciona produto no carrinho
        BigDecimal total = preco.multiply(BigDecimal.valueOf(quantidade));
        produtos.add(new Object[]{nome,quantidade,preco,total});
        fireTableRowsInserted(produtos.size() - 1, produtos.size() - 1);
    }

    public BigDecimal calcularTotal() { // Pega o valor total no Carrinho
        BigDecimal total = BigDecimal.ZERO;
        for (Object[] produto : produtos) {total = total.add((BigDecimal) produto[3]);}
        return total;
    }
}