package com.restaurante.notificacion_service.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;
import org.thymeleaf.exceptions.TemplateInputException;

import com.restaurante.notificacion_service.dto.PedidoResponse;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class CorreoService {
	 @Value("${spring.mail.username}")
	    private String from;

	    private final JavaMailSender javaMailSender;
	    private final TemplateEngine templateEngine;

	    public void enviarCorreo(String toCorreo,  String nombreusuario) {
	        try{
	            MimeMessage msg = javaMailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(msg, true);

	            helper.setFrom(from);
	            helper.setTo(toCorreo);
	            helper.setSubject("Bienvenido a nuestro sitio");

	            // create context
	            Context context = new Context();
	            context.setVariable("nombreusuario", nombreusuario);

	            // process template
	            String html = templateEngine.process("Bienvenido", context);

	            helper.setText(html, true);

	            javaMailSender.send(msg);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }


	    public void enviarCorreoRecuperacionContrasena(String toCorreo, Map<String, String> templateData) {
	        try {
	            MimeMessage msg = javaMailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(msg, true);

	            helper.setFrom(from);
	            helper.setTo(toCorreo);
	            helper.setSubject("Reestablece tu contraseña");

	            // create context
	            Context context = new Context();
	            context.setVariable("resetLink", templateData.get("resetLink"));
	            context.setVariable("expirationHours", templateData.get("expirationHours"));

	            // process template
	            String html = templateEngine.process("forgot-password", context);

	            helper.setText(html, true);

	            javaMailSender.send(msg);
	        } catch (TemplateInputException | MessagingException e) {
	            System.err.println("Error al analizar la plantilla del correo del pedido: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }

	    public void enviarCorreoConfirmacionPedido(String toEmail,  PedidoResponse pedidoResponse) {
	        try {
	            MimeMessage msg = javaMailSender.createMimeMessage();
	            MimeMessageHelper helper = new MimeMessageHelper(msg, true);

	            helper.setFrom(from);
	            helper.setTo(toEmail);
	            helper.setSubject("Confirmación de pedido");

	            // create context
	            Context context = new Context();
	            context.setVariable("nombreDestinatario", pedidoResponse.getNombreDestinatario());
	            context.setVariable("pedidoId", pedidoResponse.getPedidoId());
	            context.setVariable("fechaPedido", pedidoResponse.getFechaPedido());
	            context.setVariable("cantidadTotal", pedidoResponse.getCantidadTotal());
	            context.setVariable("direccionEnvio", pedidoResponse.getDireccionEnvio());
	            context.setVariable("items", pedidoResponse.getItems());

	            // process template
	            String html = templateEngine.process("order-confirmation", context);

	            helper.setText(html, true);

	            javaMailSender.send(msg);
	        } catch (TemplateInputException | MessagingException e) {
	            System.err.println("Error al analizar la plantilla del correo electrónico del pedido: " + e.getMessage());
	            e.printStackTrace();
	        }
	    }
}
