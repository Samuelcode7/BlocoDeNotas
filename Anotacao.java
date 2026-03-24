import java.time.LocalDate;

public class Anotacao {
    private static int contador = 0;

    private int id;
    private String texto;
    private LocalDate dataCriacao;
    private boolean ativa;

    public Anotacao(String texto) {
        setTexto(texto);
        this.id = ++contador;
        this.dataCriacao = LocalDate.now();
        this.ativa = true;
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void setTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Texto não pode ser vazio.");
        }
        this.texto = texto;
    }

    public void desativar() {
        this.ativa = false;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Texto: " + texto +
                " | Data: " + dataCriacao +
                " | Ativa: " + ativa;
    }
}
