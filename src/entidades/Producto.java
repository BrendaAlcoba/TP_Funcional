package entidades;


public class Producto {
    private String nombre;
    private String categoría;
    private double precio;
    private int stock;

    public Producto(){

    }

    public Producto(String nombre, String categoría, double precio,int stock) {
        this.nombre = nombre;
        this.categoría = categoría;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoría() {
        return categoría;
    }

    public void setCategoría(String categoría) {
        this.categoría = categoría;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    @Override
    public String toString() {
        return nombre + " $" + precio + " (" + categoría + ")";
    }
}
