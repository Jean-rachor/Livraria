package org.example;

public class Livro implements Publicacao {
    private String titulo;
    private String autor;
    private int totpag;
    private int pagatual;
    private boolean aberto;
    private Pessoa leitor;

    //metodo personalizado


    public String detalhes() {
        return "Livro{" + "titulo='" + titulo + '\'' +
                "\n autor='" + autor + '\'' +
                "\n totpag=" + totpag +
                "\n pagatual=" + pagatual +
                "\n aberto=" + aberto +
                "\n" +
                " leitor='" + leitor.getNome() + '\'' + "\n idade= " + leitor.getIdade() + "\n sexo= " + leitor.getSexo();
    }


    //metodo especiais


    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTotpag() {
        return totpag;
    }
    public void setTotpag(int totpag) {
        this.totpag = totpag;
    }

    public Pessoa getLeitor() {
        return leitor;
    }
    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

    public boolean isAberto() {
        return aberto;
    }
    public void setAberto(boolean aberto) {
        this.aberto = aberto;

    }

    public int getPagatual() {
        return pagatual;
    }
    public void setPagatual(int pagatual) {
        this.pagatual = pagatual;
    }

    //metodos construtores


    public Livro(String titulo, String autor, int totpag, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totpag = totpag;
        this.pagatual = 0;
        this.aberto = false;
        this.leitor = leitor;
    }

    @Override
    public void abrir() {
        this.setAberto(true);
    }

    @Override
    public void fechar() {
        this.setAberto(false);
    }

    @Override
    public void folhear(int p) {
        if (p > this.getTotpag()) {
            System.out.println("Não tem essas páginas");
        } else if (this.isAberto() == false) {
            System.out.println("Abra o livro");
        } else {
            this.setPagatual(p);
        }
    }

    @Override
    public void avancar() {
        this.setPagatual(this.getPagatual() + 1);
    }

    @Override
    public void voltar() {
        this.setPagatual(this.getPagatual() - 1);
    }
}
