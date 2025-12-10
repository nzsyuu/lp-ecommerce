package projeto.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation personalizada para armazenar informações do autor.
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE) // Aplica-se a classes
public @interface InfoAutor {
    String nome();
    String data();
}