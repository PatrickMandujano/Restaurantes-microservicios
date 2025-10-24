package com.restaurante.pedido_service.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.restaurante.pedido_service.model.Pedido.EstadoPago;
import com.restaurante.pedido_service.model.Pedido.EstadoPedido;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "pedidos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Pedido {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "pedido_id")
	    private Integer pedidoId;

	    @Column(name = "user_id")
	    private Integer usuarioId;

	    @CreationTimestamp
	    @Column(name = "fecha_pedido", nullable = false)
	    private LocalDateTime fechaPedido;

	    @Column(name = "cantidad_total", nullable = false, precision = 10, scale = 2)
	    private BigDecimal cantidadTotal;

	    @Enumerated(EnumType.STRING)
	    @Column(name = "estado", nullable = false, length = 20)
	    private EstadoPedido estado;

	    @Enumerated(EnumType.STRING)
	    @Column(name = "estado_Pago", nullable = false, length = 20)
	    private EstadoPago estadoPago;

	    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
	    private List<PedidoItem> pedidoItems;

	    /*se utiliza para marcar un registro como eliminado lógicamente, 
	    en lugar de borrarlo físicamente de la base de datos. Esto permite "eliminar" un pedido de la vista del usuario o del sistema sin eliminar los datos del historial, que puede ser útil para auditorías, respaldos o para mantener la integridad de las relaciones con otras tablas*/ 
	    @Column(name = "esta_Eliminado", nullable = false)
	    private boolean estaEliminado = false;

	    @Column(name = "nombre_destinatario", length = 50)
	    private String nombreDestinatario;

	    @Column(name = "correo_contacto", length = 50)
	    private String correoContacto;

	    @Column(name = "direccion_Envio", length = 255)
	    private String direccionEnvio;

	    @Column(name = "telefono_ontacto", length = 20)
	    private String telefonoContacto;


	    public enum EstadoPedido {
	        PENDIENTE, PREPARANDO, LISTO, ENVIADA, CANCELADA
	    }

	    public enum EstadoPago {
	        PENDIENTE, PAGADO, FALLIDO, REEMBOLSADO
	    }
}
