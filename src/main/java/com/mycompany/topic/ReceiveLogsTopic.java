/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.topic;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.DeliverCallback;

/**
 *
 * @author marco
 */
public class ReceiveLogsTopic {
    
    private static final String EXCHANGE_NAME = "topic_logs";

    public static void main(String[] args) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        
        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        // EXCHANGE: Debe ser el mismo nombre y tipo que el del productor
        channel.exchangeDeclare(EXCHANGE_NAME, "topic");

        // COLA: Creamos una cola temporal exclusiva para este consumidor
        String queueName = channel.queueDeclare().getQueue();

        // BINDING KEY: Aquí definimos qué mensajes queremos filtrar.
        // Usaremos "escuela.#" para recibir TODO lo que empiece con 'escuela'
        String bindingKey = "escuela.#";

        // BINDING: Conexión entre Exchange y Cola usando la llave (Pattern)
        channel.queueBind(queueName, EXCHANGE_NAME, bindingKey);

        System.out.println(" [*] CONSUMIDOR esperando mensajes con patrón: " + bindingKey);

        // Definimos qué hacer cuando llegue un mensaje (CONSUMIDOR procesa información)
        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String message = new String(delivery.getBody(), "UTF-8");
            String routingKey = delivery.getEnvelope().getRoutingKey();
            
            System.out.println(" [CONSUMIDOR] Recibido!");
            System.out.println(" -> Key origen: " + routingKey);
            System.out.println(" -> Contenido: " + message);
            System.out.println("--------------------------------------");
        };

        // Empezamos a escuchar la cola
        channel.basicConsume(queueName, true, deliverCallback, consumerTag -> { });
    }
    
    
}
