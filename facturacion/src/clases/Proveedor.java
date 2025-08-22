package clases;

public class Proveedor {
    private String clave;
    private String nombre;
    private String producto;
    private String domicilio;
    private String ciudad;
    private String correo;
    private String telefono;

    public Proveedor(String clave, String nombre, String producto, String domicilio,
                     String ciudad, String correo, String telefono) {
        this.clave = clave;
        this.nombre = nombre;
        this.producto = producto;
        this.domicilio = domicilio;
        this.ciudad = ciudad;
        this.correo = correo;
        this.telefono = telefono;
    }

    // Getters y setters
    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return clave + '|'
                + nombre + '|'
                + producto + '|'
                + domicilio + '|'
                + ciudad + '|'
                + correo + '|'
                + telefono;
    }
}

