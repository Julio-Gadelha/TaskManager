public class Tarefa {
    public  String nome;
    public  boolean concluida;

    public Tarefa(String nome) {
        this.nome = nome;
        this.concluida = false;
    }

    public void mostrar(int indice) {
        String status;
        if (concluida) {
            status = "[Concluída]";
        } else {
            status = "[Pendente]";
        }

        System.out.println(indice + " - " + nome + " " + status);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }
}
