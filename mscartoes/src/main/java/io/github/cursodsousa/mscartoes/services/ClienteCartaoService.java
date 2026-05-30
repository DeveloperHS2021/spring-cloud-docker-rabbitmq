package io.github.cursodsousa.mscartoes.services;

import java.util.List;

import org.springframework.stereotype.Service;

import io.github.cursodsousa.mscartoes.domain.ClienteCartao;
import io.github.cursodsousa.mscartoes.repository.ClienteCartaoRepository;

@Service
public class ClienteCartaoService {

    private final ClienteCartaoRepository repository;

    public ClienteCartaoService(ClienteCartaoRepository repository) {
        this.repository = repository;
    }

    public List<ClienteCartao> listCartoesByCpf(String cpf) {
        return repository.findByCpf(cpf);
    }

}
