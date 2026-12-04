package one.digitalinnovation.gof.model;

import java.math.BigDecimal;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @ManyToOne
    private Cliente cliente;

    private String descricaoProduto;
    private BigDecimal valorProduto;
    private String modalidadeFrete;
    private BigDecimal valorFrete;
    private BigDecimal valorTotal;


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public String getDescricaoProduto() { return descricaoProduto; }
    public void setDescricaoProduto(String descricaoProduto) { this.descricaoProduto = descricaoProduto; }
    public BigDecimal getValorProduto() { return valorProduto; }
    public void setValorProduto(BigDecimal valorProduto) { this.valorProduto = valorProduto; }
    public String getModalidadeFrete() { return modalidadeFrete; }
    public void setModalidadeFrete(String modalidadeFrete) { this.modalidadeFrete = modalidadeFrete; }
    public BigDecimal getValorFrete() { return valorFrete; }
    public void setValorFrete(BigDecimal valorFrete) { this.valorFrete = valorFrete; }
    public BigDecimal getValorTotal() { return valorTotal; }
    public void setValorTotal(BigDecimal valorTotal) { this.valorTotal = valorTotal; }
}