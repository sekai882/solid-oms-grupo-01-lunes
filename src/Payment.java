/**
 * Abstracción común para cualquier modalidad de pago sustituible en el sistema.
 *
 * <p>Contrato de comportamiento (LSP):
 * <ul>
 *   <li><b>Invariante:</b> toda subclase representa una modalidad de pago válida y
 *       sustituible polimórficamente sin requerir comprobaciones de tipo concreto
 *       ({@code instanceof}); el importe cobrado inmediatamente nunca es negativo ni
 *       excede el monto solicitado.</li>
 *   <li><b>Precondición:</b> {@code amountCents >= 0}. Si el monto es negativo, toda
 *       implementación debe lanzar {@link IllegalArgumentException}.</li>
 *   <li><b>Postcondición:</b> procesa el pedido según la modalidad de pago y devuelve el
 *       monto cobrado inmediatamente en centavos ({@code collected}), cumpliendo
 *       {@code 0 <= collected <= amountCents}. El valor {@code 0} es válido para
 *       modalidades diferidas y nunca se lanza {@link UnsupportedOperationException}
 *       para una modalidad válida.</li>
 * </ul>
 */
public abstract class Payment {
    /**
     * Procesa un monto según la modalidad de pago y devuelve el importe cobrado
     * inmediatamente en centavos.
     *
     * <p>Precondición: {@code amountCents >= 0}; si es negativo, lanza
     * {@link IllegalArgumentException}.
     * <p>Postcondición: devuelve un valor {@code collected} tal que
     * {@code 0 <= collected <= amountCents}, donde {@code 0} es un resultado válido
     * para pagos diferidos y nunca se lanza {@link UnsupportedOperationException}.
     *
     * @param amountCents monto en centavos a procesar (debe ser mayor o igual que 0)
     * @return monto cobrado inmediatamente en centavos, en el rango {@code [0, amountCents]}
     * @throws IllegalArgumentException si {@code amountCents < 0}
     */
    public abstract long pay(long amountCents);
}
