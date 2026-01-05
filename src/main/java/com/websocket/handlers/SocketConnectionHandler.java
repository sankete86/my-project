package com.websocket.handlers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.WebSocketMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/*** Socket configuration class
 *
 * In the Handler file we have taken the methods afterConnectionEstablished, afterConnectionClosed, and handleMessage. Functions for managing the connections also log the ID of the session which can be useful for confirming whether the user has made a successful connection or not.
 * In handleMessage we are iterating over the list of connections and one by one we will send the message to all the connections except the one session who is sending the message.
 */
public class SocketConnectionHandler extends TextWebSocketHandler {
    private static final Logger logger = LoggerFactory.getLogger(SocketConnectionHandler.class);    //List to store the session
    List<WebSocketSession> webSocketSessions = Collections.synchronizedList(new ArrayList<>());
    //method to create session
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        try {
            super.afterConnectionEstablished(session);
            logger.info(session.getId() + " Connected");
            //adding session into list
            webSocketSessions.add(session);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        super.afterConnectionClosed(session, status);
        logger.info(session.getId() + " Dis-Connected");
        webSocketSessions.remove(session);
    }

    @Override
    public void handleMessage(WebSocketSession session, WebSocketMessage<?> message) throws Exception {
        super.handleMessage(session, message);
        // Iterate through the list and pass the message to
        // all the sessions Ignore the session in the list
        // which wants to send the message.
        for (WebSocketSession webSocketSession : webSocketSessions) {

            if (session == webSocketSession) {
                // It came inside meaning this is already sending messages.....So skip this loop using continue
                continue;
            }
            // sendMessage is used to send the message to
            // the session
            webSocketSession.sendMessage(message);

        }
    }
}
