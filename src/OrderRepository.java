/**
 * Abstracción de persistencia para almacenar y consultar pedidos.
 *
 * <p>Permite que {@link OrderService} dependa de un contrato estable en lugar de
 * una implementación concreta de almacenamiento (DIP).
 */
public interface OrderRepository {
    /**
     * Guarda un pedido en el repositorio. Si ya existe un pedido con el mismo
     * identificador, lo reemplaza.
     *
     * @param order pedido a almacenar
     */
    void save(Order order);

    /**
     * Busca un pedido por su identificador.
     *
     * @param id identificador del pedido
     * @return el pedido encontrado, o {@code null} si no existe en el repositorio
     */
    Order find(String id);
}
