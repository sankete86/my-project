package com.websocket.configuration;

import com.websocket.handlers.SocketConnectionHandler;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

/***
 * // This is the configuration class for WebSocket
 * // connections. It enables WebSocket and registers the
 * // SocketConnectionHandler class as the handler for the
 * // "/hello" endpoint. It also sets the allowed origins to
 * // "*" so that other domains can also access the socket.
 */
@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {


    /**
     * @param registry
     *     // Overriding a method which register the socket
     *     // handlers into a Registry
     */
    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(new SocketConnectionHandler(),"/hello").setAllowedOrigins("*");
    }
}
