package io.github.douglasdsouda.msavaliadorcredito.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import feign.FeignException.FeignClientException;
import io.github.douglasdsouda.msavaliadorcredito.ex.DadosClienteNotFoundException;
import io.github.douglasdsouda.msavaliadorcredito.ex.ErroComunicaoMicroservicesException;
import io.github.douglasdsouda.msavaliadorcredito.ex.ErroSolicitacaoCartaoException;
import io.github.douglasdsouda.msavaliadorcredito.infra.CartoesResourceClient;
import io.github.douglasdsouda.msavaliadorcredito.infra.ClienteResourceClient;
import io.github.douglasdsouda.msavaliadorcredito.infra.mqueues.SolicitacaoEmissaoCartaoPublisher;
import io.github.douglasdsouda.msavaliadorcredito.model.DadosCliente;
import io.github.douglasdsouda.msavaliadorcredito.model.DadosSolicitacaoEmissaoCartao;
import io.github.douglasdsouda.msavaliadorcredito.model.ProtocoloSolicitacaoCartao;
import io.github.douglasdsouda.msavaliadorcredito.model.RetornoAvaliacaoCliente;
import io.github.douglasdsouda.msavaliadorcredito.model.SituacaoCliente;
import io.github.douglasdsouda.msavaliadorcredito.model.Cartao;
import io.github.douglasdsouda.msavaliadorcredito.model.CartaoAprovado;
import io.github.douglasdsouda.msavaliadorcredito.model.CartaoCliente;

import org.springframework.http.HttpStatus;

@Service
public class AvaliadorCreditoService {

    private final ClienteResourceClient clienteClient;
    private final CartoesResourceClient cartoesClient;
    private final SolicitacaoEmissaoCartaoPublisher emissaoCartoesPublisher;

    public AvaliadorCreditoService(ClienteResourceClient clienteClient, CartoesResourceClient cartoesClient,
            SolicitacaoEmissaoCartaoPublisher emissaoCartoesPublisher) {
        this.clienteClient = clienteClient;
        this.cartoesClient = cartoesClient;
        this.emissaoCartoesPublisher = emissaoCartoesPublisher;
    }

    public SituacaoCliente obterSituacaoCliente(String cpf)
            throws DadosClienteNotFoundException, ErroComunicaoMicroservicesException {
        try {
            ResponseEntity<DadosCliente> dadosClienteResponse = clienteClient.dadosCliente(cpf);
            ResponseEntity<List<CartaoCliente>> cartoesResponse = cartoesClient.getCartoesByCliente(cpf);

            return new SituacaoCliente(dadosClienteResponse.getBody(), cartoesResponse.getBody());

        } catch (FeignClientException e) {
            int status = e.status();
            if (HttpStatus.NOT_FOUND.value() == status) {
                throw new DadosClienteNotFoundException();
            }
            throw new ErroComunicaoMicroservicesException(e.getMessage(), status);
        }

    }

    public RetornoAvaliacaoCliente realizarAvaliacao(String cpf, Long renda) throws DadosClienteNotFoundException,
            ErroComunicaoMicroservicesException {

        try {
            ResponseEntity<DadosCliente> dadosClienteResponse = clienteClient.dadosCliente(cpf);
            ResponseEntity<List<Cartao>> cartoesResponse = cartoesClient.getCartoesRendaAte(renda);

            List<Cartao> cartoes = cartoesResponse.getBody();

            var listaCartoesAprovados = cartoes.stream().map(cartao -> {

                DadosCliente dadosCliente = dadosClienteResponse.getBody();

                BigDecimal limiteBasico = cartao.getLimiteBasico();
                BigDecimal rendaBD = BigDecimal.valueOf(renda);
                BigDecimal idadeBD = BigDecimal.valueOf(dadosCliente.getIdade());

                var fator = idadeBD.divide(BigDecimal.valueOf(10));
                BigDecimal limiteAprovado = fator.multiply(limiteBasico);

                CartaoAprovado aprovado = new CartaoAprovado();
                aprovado.setCartao(cartao.getBandeira());
                aprovado.setBandeira(cartao.getBandeira());
                aprovado.setLimiteAprovado(limiteAprovado);

                return aprovado;

            }).collect(Collectors.toList());

            return new RetornoAvaliacaoCliente(listaCartoesAprovados);

        } catch (FeignClientException e) {
            int status = e.status();
            if (HttpStatus.NOT_FOUND.value() == status) {
                throw new DadosClienteNotFoundException();
            }
            throw new ErroComunicaoMicroservicesException(e.getMessage(), status);
        }

    }

    public ProtocoloSolicitacaoCartao solicitarEmissaoCartao(DadosSolicitacaoEmissaoCartao dados) {

        try {
            emissaoCartoesPublisher.solicitarCartao(dados);
            var protocolo = UUID.randomUUID().toString();
            return new ProtocoloSolicitacaoCartao(protocolo);

        } catch (Exception e) {

            throw new ErroSolicitacaoCartaoException(e.getMessage());

        }
    }

}
