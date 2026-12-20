package com.aprendiendospringboot.tienda.dto;

import com.aprendiendospringboot.tienda.model.Detalle_pedido;
import com.aprendiendospringboot.tienda.model.Pedido;

public class VentaRequest {

    private Pedido pedido;
    private Detalle_pedido detalle;

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Detalle_pedido getDetalle() {
        return detalle;
    }

    public void setDetalle(Detalle_pedido detalle) {
        this.detalle = detalle;
    }
}

