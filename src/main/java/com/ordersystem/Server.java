package com.ordersystem;

import com.ordersystem.config.RestConfig;
import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.server.Uri;

import java.net.URI;

public class Server {
    public static void main (String[] args) {

        URI uri = URI.create("http://localhost:8080/");

        ResourceConfig config = new RestConfig();

        HttpServer server = GrizzlyHttpServerFactory.createHttpServer(uri, config);

        System.out.println("Server running at http://localhost:8080");
    }
}
