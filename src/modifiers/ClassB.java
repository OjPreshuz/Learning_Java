package modifiers;

public class ClassB {
    public static void main(String[] args) {
        AccessModifiers md = new AccessModifiers();
        md.publicMethod(); // Accessible
        md.protectedMethod();
        md.defaultMethod();
    }
}
