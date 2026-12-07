package servico;

import java.io.IOException;
import java.util.List;

import excecao.AdocaoException;
import modelo.Animal;

public interface SistemaAdocao {

    void cadastrar(Animal animal) throws AdocaoException;

    Animal pesquisarPorCodigo(String codigo) throws AdocaoException;

    List<Animal> pesquisarPorNome(String trecho);

    List<Animal> listarTodos();

    List<Animal> listarDisponiveis();

    void registrarAdocao(String codigo, String adotante) throws AdocaoException;

    void remover(String codigo) throws AdocaoException;

    void salvar() throws IOException;

    void carregar() throws IOException;
}
