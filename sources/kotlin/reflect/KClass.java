package kotlin.reflect;

/* compiled from: KClass.kt */
public interface KClass extends KDeclarationContainer, KAnnotatedElement {
    String getSimpleName();

    boolean isInstance(Object obj);
}
