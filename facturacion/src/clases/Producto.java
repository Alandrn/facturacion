package clases;

public class Producto {

    private String idProducto, descripcion, nota, medida;
    private double precio;
    private int iva;

    public Producto(String idProducto, String descripcion, double precio, int iva, String nota, String medida){
        this.idProducto = idProducto;
        this.descripcion = descripcion;
        this.precio = precio;
        this.iva = iva;
        this.nota = nota;
        this.medida = medida;
    }

    public Producto(String idProducto, String descripcion, double precio) {
        this(idProducto, descripcion, precio, 0, "", "");
    }

    public String getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(String idProducto) {
        this.idProducto = idProducto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNota() {
        return nota;
    }

    public void setNota(String nota) {
        this.nota = nota;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getIva() {
        return iva;
    }

    public void setIva(int iva) {
        this.iva = iva;
    }

    public String getMedida() {
        return medida;
    }

    public void setMedida(String medida) {
        this.medida = medida;
    }

    public String getDescripcionParaComobo(){
        return descripcion;
    }


    @Override
    public String toString() {
        return  idProducto + '|' +
                descripcion + '|' +
                precio + '|' +
                iva + '|' +
                nota + '|' +
                medida;
    }

}
