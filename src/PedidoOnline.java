/**
 * Clase PedidoOnline - Entidad principal del sistema.
 * Representa un pedido realizado por un cliente
 * dentro de la tienda online.
 *
 * @author Jonathan Tobon
 * Ingenieria de Software - Estructura de Datos
 */
public class PedidoOnline {

    private String codigoPedido;
    private String nombreCliente;
    private String producto;
    private String estado;

    // Constructor
    public PedidoOnline(String codigoPedido,
                        String nombreCliente,
                        String producto,
                        String estado) {

        this.codigoPedido = codigoPedido;
        this.nombreCliente = nombreCliente;
        this.producto = producto;
        this.estado = estado;
    }

    // Getters y Setters
    public String getCodigoPedido() {
        return codigoPedido;
    }

    public void setCodigoPedido(String codigoPedido) {
        this.codigoPedido = codigoPedido;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Metodo toString
    @Override
    public String toString() {
        return "PedidoOnline{" +
                "codigoPedido='" + codigoPedido + '\'' +
                ", nombreCliente='" + nombreCliente + '\'' +
                ", producto='" + producto + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }

    // Metodo equals
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof PedidoOnline)) {
            return false;
        }

        PedidoOnline otro = (PedidoOnline) obj;

        return this.codigoPedido.equals(otro.codigoPedido);
    }
}