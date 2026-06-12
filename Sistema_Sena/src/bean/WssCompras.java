/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bean;

import java.util.Date;
/**
 *
 * @authoru 07498610108
 */
public class WssCompras {
   private int id;
   private int fornecedor_id;
   private Date data_compra;
   private String numero_pedido;
   private String nota_fiscal;
   private double valor_total;
   private String forma_pagamento;
   private String status_pagamento;
   private String status_recebimento;
   private String observacoes;
   private double desconto; 
   private double valor_frete;
   private Date data_previsao_entrega;
   private Date data_recebimento;
   private String usuario_comprador;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getFornecedor_id() {
        return fornecedor_id;
    }

    public void setFornecedor_id(int fornecedor_id) {
        this.fornecedor_id = fornecedor_id;
    }

    public Date getData_compra() {
        return data_compra;
    }

    public void setData_compra(Date data_compra) {
        this.data_compra = data_compra;
    }

    public String getNumero_pedido() {
        return numero_pedido;
    }

    public void setNumero_pedido(String numero_pedido) {
        this.numero_pedido = numero_pedido;
    }

    public String getNota_fiscal() {
        return nota_fiscal;
    }

    public void setNota_fiscal(String nota_fiscal) {
        this.nota_fiscal = nota_fiscal;
    }

    public double getValor_total() {
        return valor_total;
    }

    public void setValor_total(double valor_total) {
        this.valor_total = valor_total;
    }

    public String getForma_pagamento() {
        return forma_pagamento;
    }

    public void setForma_pagamento(String forma_pagamento) {
        this.forma_pagamento = forma_pagamento;
    }

    public String getStatus_pagamento() {
        return status_pagamento;
    }

    public void setStatus_pagamento(String status_pagamento) {
        this.status_pagamento = status_pagamento;
    }

    public String getStatus_recebimento() {
        return status_recebimento;
    }

    public void setStatus_recebimento(String status_recebimento) {
        this.status_recebimento = status_recebimento;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        this.desconto = desconto;
    }

    public double getValor_frete() {
        return valor_frete;
    }

    public void setValor_frete(double valor_frete) {
        this.valor_frete = valor_frete;
    }

    public Date getData_previsao_entrega() {
        return data_previsao_entrega;
    }

    public void setData_previsao_entrega(Date data_previsao_entrega) {
        this.data_previsao_entrega = data_previsao_entrega;
    }

    public Date getData_recebimento() {
        return data_recebimento;
    }

    public void setData_recebimento(Date data_recebimento) {
        this.data_recebimento = data_recebimento;
    }

    public String getUsuario_comprador() {
        return usuario_comprador;
    }

    public void setUsuario_comprador(String usuario_comprador) {
        this.usuario_comprador = usuario_comprador;
    }
                   
                   
           
}
