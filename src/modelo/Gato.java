package modelo;

public class Gato extends Animal {

    private String pelagem;

    public Gato(String codigo, String nome, int idade, String pelagem) {
        super(codigo, nome, idade);
        if (pelagem == null || pelagem.isBlank()) {
            throw new IllegalArgumentException("A pelagem não pode ser vazia.");
        }
        this.pelagem = limpar(pelagem);
    }

    @Override
    public String getTipo() { return "GATO"; }

    @Override
    public String getDetalhe() { return pelagem; }

    @Override
    public String getRotuloDetalhe() { return "Pelagem"; }
}
