package io.github.douglasdsouda.msavaliadorcredito.infra;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.github.douglasdsouda.msavaliadorcredito.model.DadosCliente;

@FeignClient(value = "ms-clientes", path = "/clientes")
// @FeignClient(name = "msclientes", url = "http://localhost:8080")
public interface ClienteResourceClient {

    @GetMapping
    public String status();

    @GetMapping(params = "cpf")
    public ResponseEntity<DadosCliente> dadosCliente(@RequestParam("cpf") String cpf);

}
