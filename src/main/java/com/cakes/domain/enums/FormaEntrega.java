package com.cakes.domain.enums;

public enum FormaEntrega {

    ENTREGA("enrega"), RETIRADA("retirada");

    private String formaEntrega;

    FormaEntrega(String formaEntrega) {
        this.formaEntrega = formaEntrega;
    }

    public String getFormaEntrega() {
        return formaEntrega;
    }

    public void setFormaEntrega(String formaEntrega) {
        this.formaEntrega = formaEntrega;
    }

}
