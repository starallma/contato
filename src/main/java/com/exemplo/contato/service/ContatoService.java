package com.exemplo.contato.service;

import com.exemplo.contato.exception.ContatoNaoEncontradoException;
import com.exemplo.contato.model.Contato;
import com.exemplo.contato.repository.ContatoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ContatoService {

    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository; // injeção via construtor
    }

    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNaoEncontradoException(id));
    }

    public Contato criar(Contato contato) {
        return repository.save(contato);
    }

    public Contato atualizar(Long id, Contato dados) {
        Contato existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setTelefone(dados.getTelefone());
        return repository.save(existente);
    }

    public void deletar(Long id) {
        buscarPorId(id); // valida se existe antes de deletar
        repository.deleteById(id);
    }

    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}