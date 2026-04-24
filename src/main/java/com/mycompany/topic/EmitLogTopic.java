/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.topic;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

/**
 *
 * @author marco
 */
public class EmitLogTopic {
    
    private static final String EXCHANGE_NAME = "topic_logs";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost"); 

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            // EXCHANGE: El "Cerebro" que decide el destino
            channel.exchangeDeclare(EXCHANGE_NAME, "topic");

            // ROUTING KEY: Describe el mensaje (ej: origen.severidad)
            String routingKey = "escuela.sistemas.error";
            String mensaje = "Error crítico en el servidor de base de datos";

            channel.basicPublish(EXCHANGE_NAME, routingKey, null, mensaje.getBytes("UTF-8"));
            
            System.out.println(" [PRODUCTOR] Enviado: '" + routingKey + "':'" + mensaje + "'");

            System.out.println("Hello World")
        }
    }
}
