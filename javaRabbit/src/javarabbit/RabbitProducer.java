package javarabbit;

import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.MessageProperties;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.TimeoutException;

public class RabbitProducer {

    private RabbitConnection rabbitConnection;

    public RabbitProducer(RabbitConfig config)
            throws IOException, TimeoutException {

        rabbitConnection = new RabbitConnection(config);
    }

    public void send(String queue, String message)
            throws IOException, TimeoutException {

        Connection connection = rabbitConnection.getConnection();

        try (Channel channel = connection.createChannel()) {

            channel.queueDeclare(
                queue,
                true,
                false,
                false,
                null
            );

            channel.basicPublish(
                "",
                queue,
                MessageProperties.PERSISTENT_TEXT_PLAIN,
                message.getBytes(StandardCharsets.UTF_8)
            );
        }
    }

    public void close() throws IOException {
        rabbitConnection.close();
    }
}