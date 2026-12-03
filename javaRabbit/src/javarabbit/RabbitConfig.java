package javarabbit;

public class RabbitConfig {

    private String host = "localhost";
    private int port = 5672;
    private String username = "guest";
    private String password = "guest";

    public RabbitConfig() {}

    public RabbitConfig(String host, int port,
                        String username, String password) {
        this.host = host;
        this.port = port;
        this.username = username;
        this.password = password;
    }

    public String getHost() {
        return host;
    }

    public int getPort() {
        return port;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}