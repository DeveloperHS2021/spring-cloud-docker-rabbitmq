package io.github.cursodsousa.mscartoes.infra.mqueue;

import java.util.Optional;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.cursodsousa.mscartoes.domain.Cartao;
import io.github.cursodsousa.mscartoes.domain.ClienteCartao;
import io.github.cursodsousa.mscartoes.domain.DadosSolicitacaoEmissaoCartao;
import io.github.cursodsousa.mscartoes.repository.CartaoRepository;
import io.github.cursodsousa.mscartoes.repository.ClienteCartaoRepository;

@Component
public class EmissaoCartaoSubscriber {

    private final CartaoRepository cartaoRepsitory;
    private final ClienteCartaoRepository clienteCartaoRepository;

    public EmissaoCartaoSubscriber(CartaoRepository cartaoRepsitory, ClienteCartaoRepository clienteCartaoRepository) {
        this.cartaoRepsitory = cartaoRepsitory;
        this.clienteCartaoRepository = clienteCartaoRepository;
    }

    @RabbitListener(queues = "${mq.queues.emissao-cartoes}")
    public void receberSolicitacaoEmissao(@Payload String payload) {

        try {
            var mapper = new ObjectMapper();
            DadosSolicitacaoEmissaoCartao dados = mapper.readValue(payload, DadosSolicitacaoEmissaoCartao.class);
            Optional<Cartao> cartao = cartaoRepsitory.findById(dados.getIdCartao());
            ClienteCartao clienteCartao = new ClienteCartao();
            clienteCartao.setCpf(dados.getCpf());
            clienteCartao.setCartao(cartao.get());
            clienteCartao.setLimite(dados.getLimiteLiberado());
            clienteCartaoRepository.save(clienteCartao);

        } catch (JsonProcessingException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}
