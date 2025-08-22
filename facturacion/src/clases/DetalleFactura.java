package clases;

public class DetalleFactura {

    private Producto producto;
    private int cantidad;
    private double precio;
    private double valor; // precio * cantidad

    public DetalleFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precio = producto.getPrecio();
        this.valor = this.precio * cantidad;
    }


    // Getters y setters

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }
    public double getValor() { return valor; }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        this.valor = precio * cantidad;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public int getIva() {
        return producto.getIva();
    }


}
