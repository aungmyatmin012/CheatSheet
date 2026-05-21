package com.library.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CheatSheet {
	
	private int id;
    private String title;
    private String content;
    private int userId;
    private int categoryId;
    private String status;
    private String creator;
    private String categoryName;
    private String createdAt;
    private int views;
    private int commentCount;
    private String updatedAt;
    private String rejectedReason;
    private String reviewedAt;
    private String visibility;
	
    

    
}
