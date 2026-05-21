package com.library.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Comment {

    private int id;
    private String content;

    private int userId;
    private int cheatSheetId;

    private String userName;
    private String createdAt;
    
    private int commentCount;
}