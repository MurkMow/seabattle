package com.seabattle.Course_work.model;

import lombok.Data;

@Data
public class Message {

    private String action = "chat";
    private String sender;
    private String message;
    private String game_owner;


}
