package com.du.post0924.domain;

import lombok.Data;

import java.util.Date;

@Data
public class Comment {

    private Long id;
    private Long postId;
    private String writer;
    private String content;
    private Date createdAt;
}
