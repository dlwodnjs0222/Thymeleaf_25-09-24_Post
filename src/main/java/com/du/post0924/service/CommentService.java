package com.du.post0924.service;


import com.du.post0924.domain.Comment;
import com.du.post0924.mapper.CommentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;

    public List<Comment> getCommentsByPostId(Long post_id) {
        return commentMapper.findByPostId(post_id);
    }

    public void addComment(Comment comment) {
        commentMapper.insert(comment);
    }
}
