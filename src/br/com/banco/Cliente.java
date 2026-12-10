
public class Cliente {

    private int id;
    private String nome;
    private String cpf;
    
    public Cliente(int id, String nome, String cpf) {
    }

    public int getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCpf() {
        return this.cpf;
    }

    public String descrever() {
        return "Cliente Nro: " + this.id + " - " + this.nome + " - CPF: " + this.cpf + ")";
    }
}