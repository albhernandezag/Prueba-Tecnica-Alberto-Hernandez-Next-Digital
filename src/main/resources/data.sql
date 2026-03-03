INSERT INTO cajeros (id, banco, es_propio, comision) VALUES (1, 'NextDigital', true, 0.00);
INSERT INTO cajeros (id, banco, es_propio, comision) VALUES (2, 'Santander', false, 2.00);

INSERT INTO clientes (id, nombre, apellidos, dni) VALUES (1, 'Alberto', 'Hernández', '12345678A');

INSERT INTO cuentas (id, iban, saldo, cliente_id) VALUES (1, 'ES9121000418450200051332', 1000.00, 1);

INSERT INTO tarjetas (id, numero, pin, activa, pin_cambiado, tipo, limite, limite_credito, cuenta_id)
VALUES (1, '1234567890', '1234', false, false, 'DEBITO', 600.00, 0.00, 1);

INSERT INTO tarjetas (id, numero, pin, activa, pin_cambiado, tipo, limite, limite_credito, cuenta_id)
VALUES (2, '0987654321', '5678', false, false, 'CREDITO', 600.00, 1000.00, 1);