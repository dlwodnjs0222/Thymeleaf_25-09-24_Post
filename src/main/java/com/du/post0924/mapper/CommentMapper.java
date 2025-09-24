package com.du.post0924.mapper;

import com.du.post0924.domain.Comment;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CommentMapper {

    @Select("select * from comment where post_id = #{post_id} order by created_at asc")
    List<com.du.post0924.domain.Comment> findByPostId(Long post_id);

    @Insert("insert into comment(post_id, writer, content) values (#{postId}, #{writer}, #{content})")
    void insert(Comment comment);
}
