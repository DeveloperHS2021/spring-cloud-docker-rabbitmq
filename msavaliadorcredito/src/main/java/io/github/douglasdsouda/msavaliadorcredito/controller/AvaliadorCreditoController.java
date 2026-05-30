package io.github.douglasdsouda.msavaliadorcredito.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.douglasdsouda.msavaliadorcredito.ex.DadosClienteNotFoundException;
import io.github.douglasdsouda.msavaliadorcredito.ex.ErroComunicaoMicroservicesException;
import io.github.douglasdsouda.msavaliadorcredito.ex.ErroSolicitacaoCartaoException;
import io.github.douglasdsouda.msavaliadorcredito.model.DadosAvaliacao;
import io.github.douglasdsouda.msavaliadorcredito.model.DadosSolicitacaoEmissaoCartao;
import io.github.douglasdsouda.msavaliadorcredito.model.ProtocoloSolicitacaoCartao;
import io.github.douglasdsouda.msavaliadorcredito.model.RetornoAvaliacaoCliente;
import io.github.douglasdsouda.msavaliadorcredito.model.SituacaoCliente;
import io.github.douglasdsouda.msavaliadorcredito.services.AvaliadorCreditoService;

import org.springframework.aop.framework.ProxyConfig;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/avaliacoes-credito")
public class AvaliadorCreditoController {

    private final AvaliadorCreditoService avaliadorCreditoService;

    public AvaliadorCreditoController(AvaliadorCreditoService avaliadorCreditoService) {
        this.avaliadorCreditoService = avaliadorCreditoService;
    }

    @GetMapping
    public String status() {
        return "Ok.";
    }

    @GetMapping(value = "situacao-cliente", params = "cpf")
    public ResponseEntity consultaSituacaoCliente(@RequestParam("cpf") String cpf) {

        try {
            SituacaoCliente situacaoCliente = avaliadorCreditoService.obterSituacaoCliente(cpf);
            return ResponseEntity.ok(situacaoCliente);
        } catch (DadosClienteNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (ErroComunicaoMicroservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }

    }

    @PostMapping
    public ResponseEntity realizaAvalaiacao(@RequestBody DadosAvaliacao dados) {
        try {
            RetornoAvaliacaoCliente retornoAvaliacaoCliente = avaliadorCreditoService.realizarAvaliacao(dados.getCpf(),
                    dados.getRenda());

            return ResponseEntity.ok(retornoAvaliacaoCliente);

        } catch (DadosClienteNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (ErroComunicaoMicroservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }

    }

    @PostMapping(value = "solicitacoes-cartao")
    public ResponseEntity solicitarCartao(@RequestBody DadosSolicitacaoEmissaoCartao dados) {

        try {

            ProtocoloSolicitacaoCartao protocolo = avaliadorCreditoService.solicitarEmissaoCartao(dados);

            return ResponseEntity.ok(protocolo);

        } catch (ErroSolicitacaoCartaoException e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }

    }

}
