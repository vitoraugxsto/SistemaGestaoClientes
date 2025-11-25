public class OrdemServico {
 private int numero;
 private Clientes cliente;
 private Servicos servico;


public OrdemServico(int numero, Clientes cliente, Servicos servico){
    this.numero = numero;
    this.cliente = cliente;
    this.servico = servico;

}

@Override
    public String toString() {
        return "Número da OS: " + numero + "\n\n" +
                "Cliente:\n" + cliente + "\n\n" +
                "\n" + servico;


    }


}
