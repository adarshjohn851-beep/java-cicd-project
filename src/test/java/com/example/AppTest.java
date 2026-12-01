package com.example;

import com.sun.net.httpserver.HttpServer;
import org.junit.jupiter.api.Test;
import java.net.HttpURLConnection;
import java.net.URL;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AppTest {

    private final App calculator = new App();

    @Test
    void testAdd() {
        assertEquals(15.0, calculator.add(10, 5));
    }

    @Test
    void testSubtract() {
        assertEquals(5.0, calculator.subtract(10, 5));
    }

    @Test
    void testMultiply() {
        assertEquals(50.0, calculator.multiply(10, 5));
    }

    @Test
    void testDivide() {
        assertEquals(2.0, calculator.divide(10, 5));
    }

    @Test
    void testDivideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(10, 0));
    }

    @Test
    void testHttpServer() throws Exception {
        HttpServer server = App.startServer(0);
        try {
            int port = server.getAddress().getPort();
            HttpURLConnection conn = (HttpURLConnection) new URL("http://localhost:" + port + "/").openConnection();
            assertEquals(200, conn.getResponseCode());
        } finally {
            server.stop(0);
        }
    }
}