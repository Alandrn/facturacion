package clases;

import java.io.*;
import java.util.Date;

public class Datos {

    private int maxUsu = 50;
    private Usuario misUsuarios[] = new Usuario[maxUsu];
    private int conUsu = 0;

    private int maxCli = 100;
    private Cliente misClientes[] = new Cliente[maxCli];
    private int conCli = 0;

    private int maxProd = 500;
    private Producto misProductos[] = new Producto[maxProd];
    private int conProd = 0;

    private int maxProv = 100;
    private Proveedor misProveedores[] = new Proveedor[maxProv];
    private int conProv = 0;

    private int maxFacturas = 200;
    private Factura misFacturas[] = new Factura[maxFacturas];
    private int conFacturas = 0;


    public Datos(){
        cargarUsuarios();
        cargarClientes();
        cargarProductos();
        cargarProveedores();
    }

    public boolean validarUsuario(String usuario, String clave){

        for(int i = 0; i < conUsu; i++){
            if(misUsuarios[i].getIdUsuario().equalsIgnoreCase(usuario) && misUsuarios[i].getClave().equals(clave))
                return true;
        }
        return false;

    }

    private void cargarUsuarios(){
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        int pos;
        String aux, linea;
        String idUsuario, nombres, apellidos, clave;
        int perfil;

        try {
            archivo = new File("usuarios.txt");
            fr = new FileReader(archivo);
            br = new BufferedReader(fr);




            while((linea = br.readLine()) != null){
                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                idUsuario = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                nombres = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                apellidos = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                clave = aux;
                linea = linea.substring(pos + 1);
                perfil = Integer.valueOf(linea);

                Usuario miUsuario = new Usuario(idUsuario, nombres, apellidos, clave, perfil);
                misUsuarios[conUsu] = miUsuario;
                conUsu++;
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if(fr != null){
                try {
                    fr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void cargarClientes(){
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        int pos;
        String aux, linea;
        String idCliente, nombres, apellidos, direccion, telefono;
        int tipoId, ciudad;
        Date fechaNacimiento, fechaIngreso;

        try {
            archivo = new File("clientes.txt");
            fr = new FileReader(archivo);
            br = new BufferedReader(fr);

            while((linea = br.readLine()) != null){
                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                idCliente = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                tipoId = Integer.valueOf(aux);
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                nombres = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                apellidos = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                direccion = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                telefono = aux;
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                ciudad = Integer.valueOf(aux);
                linea = linea.substring(pos + 1);

                pos = linea.indexOf("|");
                aux = linea.substring(0, pos);
                fechaNacimiento = Utilidades.stringToDate(aux);
                linea = linea.substring(pos + 1);
                fechaIngreso = Utilidades.stringToDate(aux);


                Cliente miCliente = new Cliente(idCliente, tipoId, nombres, apellidos, direccion, telefono, ciudad, fechaNacimiento, fechaIngreso);
                misClientes[conCli] = miCliente;
                conCli++;
            }


        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if(fr != null){
                try {
                    fr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    private void cargarProveedores() {
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        String linea;

        try {
            archivo = new File("proveedores.txt");
            if (!archivo.exists()) {
                System.out.println("Archivo proveedores.txt no encontrado.");
                return;
            }

            fr = new FileReader(archivo);
            br = new BufferedReader(fr);

            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue; // Saltar líneas vacías
                }

                String[] partes = linea.split("\\|");

                if (partes.length != 7) {
                    System.out.println("Línea inválida en proveedores.txt: " + linea);
                    continue;
                }

                String clave = partes[0];
                String nombre = partes[1];
                String producto = partes[2];
                String domicilio = partes[3];
                String ciudad = partes[4];
                String correo = partes[5];
                String telefono = partes[6];

                Proveedor miProveedor = new Proveedor(clave, nombre, producto,
                        domicilio, ciudad, correo, telefono);

                misProveedores[conProv] = miProveedor;
                conProv++;
            }

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fr != null) {
                try {
                    fr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }


    private void cargarProductos(){
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;

        String linea;
        try {
            archivo = new File("productos.txt");
            fr = new FileReader(archivo);
            br = new BufferedReader(fr);

            while((linea = br.readLine()) != null){
                String[] partes = linea.split("\\|");

                if(partes.length == 6) {
                    // Línea con medida
                    String idProducto = partes[0];
                    String descripcion = partes[1];
                    double precio = Double.parseDouble(partes[2]);
                    int iva = Integer.parseInt(partes[3]);
                    String nota = partes[4];
                    String medida = partes[5];

                    Producto miProducto = new Producto(idProducto, descripcion, precio, iva, nota, medida);
                    misProductos[conProd] = miProducto;
                    conProd++;

                } else if(partes.length == 5) {
                    // Línea sin medida: asignamos medida vacía
                    String idProducto = partes[0];
                    String descripcion = partes[1];
                    double precio = Double.parseDouble(partes[2]);
                    int iva = Integer.parseInt(partes[3]);
                    String nota = partes[4];
                    String medida = "";

                    Producto miProducto = new Producto(idProducto, descripcion, precio, iva, nota, medida);
                    misProductos[conProd] = miProducto;
                    conProd++;

                } else {
                    System.out.println("Línea inválida en productos.txt: " + linea);
                    // Saltar línea inválida
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if(fr != null){
                try {
                    fr.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }





    public void cargarFacturas() {
        try {
            File fFacturas = new File("facturas.txt");
            File fDetalles = new File("detalles.txt");

            if (!fFacturas.exists() || !fDetalles.exists()) return;

            // 1. Leer facturas
            BufferedReader brFacturas = new BufferedReader(new FileReader(fFacturas));
            String linea;
            while ((linea = brFacturas.readLine()) != null) {
                String[] partes = linea.split(";");
                String idFactura = partes[0];
                String fecha = partes[1];
                String idCliente = partes[2];

                Cliente c = buscarClientePorId(idCliente);
                if (c != null) {
                    Factura f = new Factura(idFactura, fecha, c);
                    agregarFactura(f); // lo agregas al arreglo
                }
            }
            brFacturas.close();


            BufferedReader brDetalles = new BufferedReader(new FileReader(fDetalles));
            while ((linea = brDetalles.readLine()) != null) {
                String[] partes = linea.split(";");
                String idFactura = partes[0];
                String idProducto = partes[1];
                String descripcion = partes[2];
                double precio = Double.parseDouble(partes[3]);
                int cantidad = Integer.parseInt(partes[4]);

                Producto p = buscarProductoPorId(idProducto);
                if (p == null) {
                    p = new Producto(idProducto, descripcion, precio); // si no está cargado, lo creas al vuelo
                }

                DetalleFactura detalle = new DetalleFactura(p, cantidad);
                Factura f = buscarFacturaPorId(idFactura);
                if (f != null) {
                    f.agregarDetalle(detalle);
                }
            }
            brDetalles.close();

        } catch (IOException ex) {
            System.out.println("Error al cargar facturas: " + ex.getMessage());
        }
    }


    public int getNumeroUsuarios(){
        return conUsu;
    }

    public int getNumeroClientes(){
        return conCli;
    }

    public int getNumeroProductos(){
        return conProd;
    }

    public int getNumeroProveedores(){
        return conProv;
    }

    public Usuario[] getUsuarios(){
        return misUsuarios;
    }

    public Cliente[] getClientes(){
        return misClientes;
    }

    public Producto[] getProductos(){
        return misProductos;
    }

    public Proveedor[] getProveedores(){
        return misProveedores;
    }

    public Factura[] getFacturas() { return misFacturas; }

    public int posicionUsuario(String idUsuario){
        for(int i  = 0; i < conUsu; i++){
            if(misUsuarios[i].getIdUsuario().equals(idUsuario)) return i;
        }
        return -1;
    }

    public int posicionCliente(String idCliente){
        for(int i  = 0; i < conCli; i++){
            if(misClientes[i].getIdCliente().equals(idCliente)) return i;
        }
        return -1;
    }

    public int posicionProducto(String idProducto){
        for(int i  = 0; i < conProd; i++){
            if(misProductos[i].getIdProducto().equals(idProducto)) return i;
        }
        return -1;
    }

    public int posicionProveedor(String idProveedor){
        for(int i  = 0; i < conProv; i++){
            if(misProveedores[i].getClave().equals(idProveedor)) return i;
        }
        return -1;
    }

    public String nuevoUsuario(Usuario miUsuario){
        if(conUsu == maxUsu){
            return "Se ha alcanzado el numero maximo de usuarios";
        }

        misUsuarios[conUsu] = miUsuario;
        conUsu++;

        return "Usuario agregado con correctamente";
    }

    public String nuevoCliente(Cliente miCliente){
        if(conCli == maxCli){
            return "Se ha alcanzado el numero maximo de clientes";
        }

        misClientes[conCli] = miCliente;
        conCli++;

        return "Cliente agregado con correctamente";
    }

    public String nuevoProducto(Producto miProducto){
        if(conProd == maxProd){
            return "Se ha alcanzado el numero maximo de productos";
        }

        misProductos[conProd] = miProducto;
        conProd++;

        return "Producto agregado con correctamente";
    }

    public String nuevoProveedor(Proveedor miProveedor){
        if(conProv == maxProv){
            return "Se ha alcanzado el numero maximo de proveedores";
        }

        misProveedores[conProv] = miProveedor;
        conProv++;

        return "Proveedor agregado correctamente";
    }

    public String nuevaFactura(Factura factura){
        if(conFacturas == maxFacturas){
            return "Se ha alcanzado el máximo de facturas";
        }
        misFacturas[conFacturas] = factura;
        conFacturas++;
        return "Factura agregada correctamente";
    }

    public String modificarUsuario (Usuario miUsuario, int pos){
        misUsuarios[pos].setIdUsuario(miUsuario.getIdUsuario());
        misUsuarios[pos].setNombres(miUsuario.getNombres());
        misUsuarios[pos].setApellidos(miUsuario.getApellidos());
        misUsuarios[pos].setClave(miUsuario.getClave());
        misUsuarios[pos].setPerfil(miUsuario.getPerfil());

        return "Usuario Modificado correctamente";

    }

    public String modificarCliente (Cliente miCliente, int pos){
        misClientes[pos].setIdCliente(miCliente.getIdCliente());
        misClientes[pos].setTipoId(miCliente.getTipoId());
        misClientes[pos].setNombres(miCliente.getNombres());
        misClientes[pos].setApellidos(miCliente.getApellidos());
        misClientes[pos].setDireccion(miCliente.getDireccion());
        misClientes[pos].setTelefono(miCliente.getTelefono());
        misClientes[pos].setCiudad(miCliente.getCiudad());
        misClientes[pos].setFechaNacimiento(miCliente.getFechaNacimiento());
        misClientes[pos].setFechaIngreso(miCliente.getFechaIngreso());

        return "Cliente Modificado correctamente";

    }

    public String modificarProducto (Producto miProducto, int pos){
        misProductos[pos].setIdProducto(miProducto.getIdProducto());
        misProductos[pos].setDescripcion(miProducto.getDescripcion());
        misProductos[pos].setPrecio(miProducto.getPrecio());
        misProductos[pos].setIva(miProducto.getIva());
        misProductos[pos].setNota(miProducto.getNota());

        return "Producto Modificado correctamente";

    }

    public String modificarProveedor (Proveedor miProveedor, int pos){
        misProveedores[pos].setClave(miProveedor.getClave());
        misProveedores[pos].setNombre(miProveedor.getNombre());
        misProveedores[pos].setProducto(miProveedor.getProducto());
        misProveedores[pos].setDomicilio(miProveedor.getDomicilio());
        misProveedores[pos].setCiudad(miProveedor.getCiudad());
        misProveedores[pos].setCorreo(miProveedor.getCorreo());
        misProveedores[pos].setTelefono(miProveedor.getTelefono());

        return "Proveedor Modificado correctamente";

    }

    public String eliminarUsuario(int pos){
        for(int i = pos; i < conUsu - 1; i++){
            misUsuarios[i] = misUsuarios[i + 1];
        }
        conUsu--;
        return "Usuario eliminado correctamente";
    }

    public String eliminarCliente(int pos){
        for(int i = pos; i < conCli - 1; i++){
            misClientes[i] = misClientes[i + 1];
        }
        conCli--;
        return "Cliente eliminado correctamente";
    }

    public String eliminarProducto(int pos){
        for(int i = pos; i < conProd - 1; i++){
            misProductos[i] = misProductos[i + 1];
        }
        conProd--;
        return "Producto eliminado correctamente";
    }

    public String eliminarProveedor(int pos){
        for(int i = pos; i < conProv - 1; i++){
            misProveedores[i] = misProveedores[i + 1];
        }
        conProv--;
        return "Proveedor eliminado correctamente";
    }

    public void grabarTodo(){
        grabarUsuarios();
        grabarClientes();
        grabarProductos();
        grabarProveedores();
    }


    public void grabarUsuarios(){
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("usuarios.txt");
            pw = new PrintWriter(fw);

            for(int i = 0; i < conUsu; i++){
                pw.println(misUsuarios[i].toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void grabarClientes(){
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("clientes.txt");
            pw = new PrintWriter(fw);

            for(int i = 0; i < conCli; i++){
                pw.println(misClientes[i].toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void grabarProductos(){
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("productos.txt");
            pw = new PrintWriter(fw);

            for(int i = 0; i < conProd; i++){
                pw.println(misProductos[i].toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }


    public void grabarProveedores(){
        FileWriter fw = null;
        PrintWriter pw = null;

        try {
            fw = new FileWriter("proveedores.txt");
            pw = new PrintWriter(fw);

            for(int i = 0; i < conProv; i++){
                pw.println(misProveedores[i].toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                fw.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void grabarFactura(Factura f) {
        try {
            // Guardar factura principal
            FileWriter fwFacturas = new FileWriter("facturas.txt", true);
            BufferedWriter bwFacturas = new BufferedWriter(fwFacturas);
            bwFacturas.write(f.getIdFactura() + ";" + f.getFecha() + ";" + f.getCliente().getIdCliente());
            bwFacturas.newLine();
            bwFacturas.close();

            // Guardar detalles
            FileWriter fwDetalles = new FileWriter("detalles.txt", true);
            BufferedWriter bwDetalles = new BufferedWriter(fwDetalles);
            for (int i = 0; i < f.getConDetalles(); i++) {
                DetalleFactura d = f.getDetalle(i);
                bwDetalles.write(f.getIdFactura() + ";" + d.getProducto().getIdProducto() + ";" +
                        d.getProducto().getDescripcion() + ";" + d.getProducto().getPrecio() + ";" +
                        d.getCantidad());
                bwDetalles.newLine();
            }
            bwDetalles.close();

        } catch (IOException ex) {
            System.out.println("Error al guardar factura: " + ex.getMessage());
        }
    }

    public Cliente buscarClientePorId(String idCliente) {
        for (int i = 0; i < conCli; i++) {
            if (misClientes[i].getIdCliente().equals(idCliente)) {
                return misClientes[i];
            }
        }
        return null;
    }

    public Producto buscarProductoPorId(String idProducto) {
        for (int i = 0; i < conProd; i++) {
            if (misProductos[i].getIdProducto().equals(idProducto)) {
                return misProductos[i];
            }
        }
        return null;
    }

    public void agregarFactura(Factura factura) {
        if (conFacturas < misFacturas.length) {
            misFacturas[conFacturas] = factura;
            conFacturas++;
        } else {
            System.out.println("Error: Límite de facturas alcanzado.");
        }
    }

    public Factura buscarFacturaPorId(String idFactura) {
        for (int i = 0; i < conFacturas; i++) {
            if (misFacturas[i].getIdFactura().equals(idFactura)) {
                return misFacturas[i];
            }
        }
        return null;
    }

    public void mostrarFacturas() {
        for (int i = 0; i < conFacturas; i++) {
            Factura f = misFacturas[i];
            System.out.println("Factura: " + f.getIdFactura());
            System.out.println("Cliente: " + f.getCliente().getNombres());
            System.out.println("Total: $" + f.getTotal());
            System.out.println("-----");
        }
    }

    public Cliente getCliente(int indice) {
        if (indice >= 0 && indice < conCli) {
            return misClientes[indice];
        }
        return null;
    }

    public Producto getProducto(int indice) {
        if (indice >= 0 && indice < conProd) {
            return misProductos[indice];
        }
        return null; // índice inválido
    }

}
