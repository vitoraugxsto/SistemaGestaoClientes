public class Clientes {

    private String nome;
    private String cpf;
    private String telefone;
    private String email;


    public Clientes (String nome, String cpf, String telefone, String email) {
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
        this.email = email;
    }

public String getNome(){
        return nome;
    }

public String getCpf(){
        return cpf;
    }
    public String getTelefone(){
        return telefone;
    }

    public String getEmail(){
        return email;
    }

    public void setNome (String novoNome){
        nome = novoNome;
    }
public void setTelefone(String novoTelefone){
         telefone = novoTelefone;
}
public void setEmail(String novoEmail){
         email = novoEmail;
}
    @Override
    public String toString() {
        return "Nome: " + nome + "\n" +
                "CPF: " + cpf + "\n" +
                "Telefone: " + telefone + "\n" +
                "Email: " + email;
    }
}

