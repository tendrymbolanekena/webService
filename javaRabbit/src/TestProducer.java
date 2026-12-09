import javarabbit.*;

public class TestProducer {

    public static void main(String[] args) {

        RabbitConfig config = new RabbitConfig(
            "localhost",
            5672,
            "guest",
            "guest"
        );

        try {
            RabbitProducer producer = new RabbitProducer(config);

            producer.send(
                "commandes",
                "{\"id\":101,\"client\":\"Tendry\"}"
            );

            System.out.println("Message envoyé !");

            producer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}