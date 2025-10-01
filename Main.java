public class Main {
    public static void main(String[] args) {
        Renderer vector = new VectorRenderer();
        Shape circle1 = new Circle(5, 5, 10, vector);
        circle1.draw();

        Renderer raster = new RasterRenderer();
        Shape circle2 = new Circle(10, 10, 20, raster);
        circle2.draw();
    }
}