package br.com.jrogerio;

public class Main {
    public static void main(String[] args) {
        Class <?> classe = Cliente.class;

        if (classe.isAnnotationPresent(Tabela.class)) {
            Tabela tabela = classe.getAnnotation(Tabela.class);

            System.out.println("Nome da tabela: " + tabela.nome());
        } else {
            System.out.println("A classe não possui a annotation @Tabela");
        }
    }
}