// package com.gdg.spring_study.dto.PostResponseDto.java
package com.gdg.spring_study.dto;

import com.gdg.spring_study.domain.Comment;
import com.gdg.spring_study.domain.Post;

import java.time.LocalDateTime;

public record PostResponseDto(
        Long id,
        String title,
        String content,
        String author,
        LocalDateTime createdDate,
        int likeCount
) {
    // 엔티티를 DTO로 변환하는 생성자
    public PostResponseDto(Post post) {
        this(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getAuthor(),
                post.getCreatedDate(),
                post.getLikeCount()
        );


    }
    public record CommentResponseDto(Long id, String content, String author) {
        public CommentResponseDto(Comment comment) {
            this(comment.getId(), comment.getContent(), comment.getAuthor());
        }
    }
}

