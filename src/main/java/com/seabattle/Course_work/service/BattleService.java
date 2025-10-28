package com.seabattle.Course_work.service;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BattleService {


    private final SimpMessagingTemplate messagingTemplate;

    public void sendMessageToOpponent(String opponentSessionId, String message) {
        messagingTemplate.convertAndSendToUser(opponentSessionId, "/topic/game", message);
    }

    public void handleShot(String playerSessionId, String shotCoordinates) {
        String message = "Игрок с координатами " + shotCoordinates + " выстрелил!";
        sendMessageToOpponent(playerSessionId, message);
    }
}
