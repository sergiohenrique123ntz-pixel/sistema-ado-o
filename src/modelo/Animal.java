package modelo;

import java.util.Objects;

public abstract class Animal {

    private final String codigo;
    private String nome;
    private int idade;
    private String adotante;

    protected Animal(String codigo, String nome, int idade) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("O código não pode ser vazio.");
        }
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }
        if (idade < 0) {
            throw new IllegalArgumentException("A idade não pode ser negativa.");
        }
        this.codigo = limpar(codigo).toUpperCase();
        this.nome = limpar(nome);
        this.idade = idade;
    }

    protected static String limpar(String texto) {
        return texto.trim().replace(';', ',');
    }

    public abstract String getTipo();
    public abstract String getDetalhe();
    public abstract String getRotuloDetalhe();

    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public int getIdade() { return idade; }
    public String getAdotante() { return adotante; }

    public boolean isAdotado() {
        return adotante != null;
    }

    public void setAdotante(String adotante) {
        if (adotante == null || adotante.isBlank()) {
            throw new IllegalArgumentException("O nome do adotante não pode ser vazio.");
        }
        this.adotante = limpar(adotante);
    }

    public String toLinhaArquivo() {
        return String.join(";", getTipo(), codigo, nome, String.valueOf(idade),
                adotante == null ? "" : adotante, getDetalhe());
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Animal)) return false;
        Animal outro = (Animal) obj;
        return Objects.equals(codigo, outro.codigo);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | %s | %d ano(s) | %s: %s | %s",
                getTipo(), codigo, nome, idade, getRotuloDetalhe(), getDetalhe(),
                isAdotado() ? "Adotado por " + adotante : "Disponível");
    }
}
