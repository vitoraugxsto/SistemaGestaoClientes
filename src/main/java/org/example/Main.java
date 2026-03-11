public static void main (String[] args){
    //Declarando o primeiro cliente
    Clientes cliente = new Clientes("Vitor", "1111111111", "11-1111-1111", "vitor@mail.com");
    // System.out.println(cliente.toString());

    //testando a alteração de email
    cliente.setEmail("vitao@mail.com");
    // System.out.println(cliente.toString());

    //Declarando o primeiro serviço
    Servicos servico = new Servicos("Formatação", 80);
    // System.out.println(servico.toString());

    //Criando a primeira OS de teste
    OrdemServico os = new OrdemServico(1, cliente, servico);

    System.out.println(os.toString());
}
