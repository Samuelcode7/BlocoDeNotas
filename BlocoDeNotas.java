import java.util.ArrayList;
import java.util.List;

public class BlocoDeNotas {

    private ArrayList<Anotacao> anotacoes;

    public BlocoDeNotas() {
        anotacoes = new ArrayList<>();
    }
    public void adicionar(String texto) {
        anotacoes.add(new Anotacao(texto));
    }
    public void editar(int indice, String novoTexto) {
        validarIndice(indice);
        anotacoes.get(indice).setTexto(novoTexto);
    }
    public List<Anotacao> buscar(String termo) {
        List<Anotacao> resultado = new ArrayList<>();

        for (Anotacao a : anotacoes) {
            if (a.isAtiva() && a.getTexto().toLowerCase().contains(termo.toLowerCase())) {
                resultado.add(a);
            }
        }
        return resultado;
    }
    public void deletar(int indice) {
        validarIndice(indice);
        anotacoes.get(indice).desativar();
    }

    public void listar() {
        for (int i = 0; i < anotacoes.size(); i++) {
            System.out.println(i + " - " + anotacoes.get(i));
        }
    }

    private void validarIndice(int indice) {
        if (indice < 0 || indice >= anotacoes.size()) {
            throw new IndexOutOfBoundsException("Índice inválido.");
        }
    }
}
