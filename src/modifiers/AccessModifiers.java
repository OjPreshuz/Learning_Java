package modifiers;

public class AccessModifiers {
    public int publicVariable = 10; // Public variable
    private int privateVariable = 20; // Private variable
    int defaultVariable = 30; // Default (package-private) variable
    protected int protectedVariable = 40; // Protected variable

public void publicMethod() {
    System.out.println("This is a public method.");
}
private void privateMethod() {
    System.out.println("This is a private method.");
}
protected void protectedMethod() {
    System.out.println("This is a protected method.");
}
void defaultMethod() {
    System.out.println("This is a default (package-private) method.");
}
}