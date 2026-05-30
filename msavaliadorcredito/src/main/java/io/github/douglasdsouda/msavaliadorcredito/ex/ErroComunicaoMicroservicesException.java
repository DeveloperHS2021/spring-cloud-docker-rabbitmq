package io.github.douglasdsouda.msavaliadorcredito.ex;

import com.fasterxml.jackson.annotation.JsonGetter;

public class ErroComunicaoMicroservicesException extends RuntimeException {

    private Integer status;

    public ErroComunicaoMicroservicesException(String msg, Integer status) {
        super(msg);
        this.status = status;
    }

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

}
