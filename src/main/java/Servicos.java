public class Servicos {
   private String titulo;
   private double preco;

    public Servicos(String titulo, double preco){
        this.titulo = titulo;
        this.preco = preco;
    }

    public String getTitulo(){
        return titulo;
    }

    public String setTitulo(){
        return titulo;
    }

    public double getPreco(){
        return preco;
    }

    public double setPreco(){
        return preco;
    }

@Override
public String toString(){
    return "Serviço: " + titulo + "\n" +
            "Preço: " + preco;

}

}

