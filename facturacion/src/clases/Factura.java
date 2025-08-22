package clases;

public class Factura {
    private String idFactura;
    private String fecha;
    private Cliente cliente;
    private DetalleFactura[] detalles;
    private int conDetalles;

    public Factura() {
        detalles = new DetalleFactura[50];
        conDetalles = 0;
    }

    public Factura(String idFactura, String fecha, Cliente cliente) {
        this();
        this.idFactura = idFactura;
        this.fecha = fecha;
        this.cliente = cliente;
    }

    // GETTERS Y SETTERS
    public String getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(String idFactura) {
        this.idFactura = idFactura;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public DetalleFactura[] getDetalles() {
        return detalles;
    }

    public DetalleFactura getDetalle(int index) {
        return detalles[index];
    }

    public int getConDetalles() {
        return conDetalles;
    }

    public void agregarDetalle(DetalleFactura d) {
        if (conDetalles < detalles.length) {
            detalles[conDetalles++] = d;
        }
    }

    public double getTotal() {
        double total = 0;
        for (int i = 0; i < conDetalles; i++) {
            DetalleFactura detalle = detalles[i];
            if (detalle != null) {

                total += detalle.getPrecio() * detalle.getCantidad();
            }
        }
        return total;
    }

    public void eliminarDetalle(int index) {
        if (index >= 0 && index < conDetalles) {
            for (int i = index; i < conDetalles - 1; i++) {
                detalles[i] = detalles[i + 1];
            }
            detalles[--conDetalles] = null;
        }
    }

}
