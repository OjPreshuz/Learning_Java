package methods;

public class Encapsulation {
    public int length;
    public int width;
    public int height;

    public void setDimensions(int l, int w, int h) {
        length = l;
        width = w;
        height = h;
        System.out.println("Dimensions set: " + length + " x " + width + " x " + height);
    }
}
 