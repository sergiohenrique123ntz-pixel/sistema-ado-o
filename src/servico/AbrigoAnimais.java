package servico;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import excecao.AdocaoException;
import modelo.Animal;
import modelo.Cachorro;
import modelo.Gato;

public class AbrigoAnimais implements SistemaAdocao {

    private final List<Animal> animais = new ArrayList<>();
    private final String caminhoArquivo;

    public AbrigoAnimais(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
    }

    @Override
    public void cadastrar(Animal animal) throws AdocaoException {
        if (animais.contains(animal)) {
            throw new AdocaoException("Já existe um animal cadastrado com o código " + animal.getCodigo() + ".");
        }
        animais.add(animal);
    }

    @Override
    public Animal pesquisarPorCodigo(String codigo) throws AdocaoException {
        String chave = codigo.trim().toUpperCase();
        for (Animal a : animais) {
            if (a.getCodigo().equals(chave)) {
                return a;
            }
        }
        throw new AdocaoException("Nenhum animal encontrado com o código " + chave + ".");
    }

    @Override
    public List<Animal> pesquisarPorNome(String trecho) {
        String busca = trecho.trim().toLowerCase();
        List<Animal> resultado = new ArrayList<>();
        for (Animal a : animais) {
            if (a.getNome().toLowerCase().contains(busca)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    @Override
    public List<Animal> listarTodos() {
        return new ArrayList<>(animais);
    }

    @Override
    public List<Animal> listarDisponiveis() {
        List<Animal> resultado = new ArrayList<>();
        for (Animal a : animais) {
            if (!a.isAdotado()) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    @Override
    public void registrarAdocao(String codigo, String adotante) throws AdocaoException {
        Animal animal = pesquisarPorCodigo(codigo);
        if (animal.isAdotado()) {
            throw new AdocaoException(animal.getNome() + " já foi adotado por " + animal.getAdotante() + ".");
        }
        if (adotante == null || adotante.isBlank()) {
            throw new AdocaoException("Informe o nome do adotante.");
        }
        animal.setAdotante(adotante);
    }

    @Override
    public void remover(String codigo) throws AdocaoException {
        Animal animal = pesquisarPorCodigo(codigo);
        animais.remove(animal);
    }

    @Override
    public void salvar() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo, StandardCharsets.UTF_8))) {
            for (Animal a : animais) {
                bw.write(a.toLinhaArquivo());
                bw.newLine();
            }
        }
    }

    @Override
    public void carregar() throws IOException {
        File arquivo = new File(caminhoArquivo);
        if (!arquivo.exists()) {
            return;
        }
        animais.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(arquivo, StandardCharsets.UTF_8))) {
            String linha;
            int numeroLinha = 0;
            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                if (linha.isBlank()) {
                    continue;
                }
                try {
                    Animal animal = converterLinha(linha);
                    if (animais.contains(animal)) {
                        System.err.println("Aviso: linha " + numeroLinha + " ignorada (código repetido).");
                    } else {
                        animais.add(animal);
                    }
                } catch (IllegalArgumentException e) {
                    System.err.println("Aviso: linha " + numeroLinha + " ignorada (" + e.getMessage() + ").");
                }
            }
        }
    }

    private Animal converterLinha(String linha) {
        String[] p = linha.split(";", -1);
        if (p.length < 6) {
            throw new IllegalArgumentException("formato inválido");
        }
        String tipo = p[0].trim().toUpperCase();
        int idade = Integer.parseInt(p[3].trim());

        Animal animal;
        if (tipo.equals("CACHORRO")) {
            animal = new Cachorro(p[1], p[2], idade, p[5]);
        } else if (tipo.equals("GATO")) {
            animal = new Gato(p[1], p[2], idade, p[5]);
        } else {
            throw new IllegalArgumentException("tipo desconhecido: " + tipo);
        }
        if (!p[4].isBlank()) {
            animal.setAdotante(p[4]);
        }
        return animal;
    }
}
