package modelo;

public class Cachorro extends Animal {

    private String porte;

    public Cachorro(String codigo, String nome, int idade, String porte) {
        super(codigo, nome, idade);
        if (porte == null || porte.isBlank()) {
            throw new IllegalArgumentException("O porte não pode ser vazio.");
        }
        this.porte = limpar(porte);
    }

    @Override
    public String getTipo() { return "CACHORRO"; }

    @Override
    public String getDetalhe() { return porte; }

    @Override
    public String getRotuloDetalhe() { return "Porte"; }
}
