package br.com.jrogerio;

import java.lang.annotation.*;

@Documented //Faz a anotação aparecer na documentação gerada pelo Javadoc.
@Target({ElementType.FIELD,  ElementType.TYPE}) //Define onde a anotação pode ser usada.
@Retention(RetentionPolicy.RUNTIME) //Define até quando a anotação existirá.
public @interface Tabela {

    String nome();
}
