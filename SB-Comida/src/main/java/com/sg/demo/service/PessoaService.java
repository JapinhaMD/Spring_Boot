package com.sg.demo.service;
import com.sg.demo.model.Pessoa;
import com.sg.demo.repository.PessoaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PessoaService {

    private final PessoaRepository pessoaRepository;

    public PessoaService(PessoaRepository pessoaRepository) {
        this.pessoaRepository = pessoaRepository;
    }


    // Método para obter todas as pessoas
    public List<Pessoa> getAllPessoas() {
        return pessoaRepository.findAll();
    }

    //Criar nova pessoa
    public Pessoa createPessoa(Pessoa pessoa) {
        return pessoaRepository.save(pessoa);
    }


    // Deletar pessoa
    public void deletePessoa(Long id) {
        Pessoa pessoa = pessoaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found with id " + id));
        pessoaRepository.deleteById(id);
    }

}
