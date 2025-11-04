public static void main (String[] args){
    Clientes cliente = new Clientes("Vitor", "49452101873", "1291870209", "vitor@mail.com");
    System.out.println(cliente.toString());

    cliente.setEmail("vitao@mail.com");
    System.out.println(cliente.toString());

    Servicos servico = new Servicos("Formatação", 80);
    System.out.println(servico.toString());

    OrdemServico os = new OrdemServico(1, cliente, servico);

    System.out.println(os.toString());
}