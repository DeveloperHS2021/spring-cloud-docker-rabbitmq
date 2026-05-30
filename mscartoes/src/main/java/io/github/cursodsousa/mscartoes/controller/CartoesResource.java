package io.github.cursodsousa.mscartoes.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.cursodsousa.mscartoes.domain.Cartao;
import io.github.cursodsousa.mscartoes.domain.CartaoRequest;
import io.github.cursodsousa.mscartoes.domain.CartoesPorClienteResponse;
import io.github.cursodsousa.mscartoes.domain.ClienteCartao;
import io.github.cursodsousa.mscartoes.services.CartaoService;
import io.github.cursodsousa.mscartoes.services.ClienteCartaoService;

import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("cartoes")
public class CartoesResource {

    private static final Logger log = LoggerFactory.getLogger(CartoesResource.class);

    private final CartaoService cartaoService;
    private final ClienteCartaoService clienteCartaoService;

    public CartoesResource(CartaoService cartaoService, ClienteCartaoService clienteCartaoService) {
        this.cartaoService = cartaoService;
        this.clienteCartaoService = clienteCartaoService;
    }

    @GetMapping
    public String status() {
        log.info("Obtendo o status do microservice de cartoes - " + LocalDateTime.now());
        return "ok";
    }

    @PostMapping
    public ResponseEntity cadastrar(@RequestBody CartaoRequest request) {

        Cartao cartao = request.toModel();
        cartaoService.save(cartao);

        return ResponseEntity.status(HttpStatus.CREATED).build();

    }

    @GetMapping(params = "renda")
    public ResponseEntity<List<Cartao>> getCartoesRendaAte(Long renda) {
        List<Cartao> list = cartaoService.getCartoesRendaMenorIgual(renda);
        return ResponseEntity.ok(list);
    }

    @GetMapping(params = "cpf")
    public ResponseEntity<List<CartoesPorClienteResponse>> getCartoesByCliente(@RequestParam("cpf") String cpf) {

        List<ClienteCartao> lista = clienteCartaoService.listCartoesByCpf(cpf);
        List<CartoesPorClienteResponse> resulList = lista.stream()
                .map(CartoesPorClienteResponse::fromModel)
                .collect(Collectors.toList());

        return ResponseEntity.ok(resulList);

    }

}
