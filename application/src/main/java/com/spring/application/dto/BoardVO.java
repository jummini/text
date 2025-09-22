package com.spring.application.dto;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class BoardVO {
    private int bno; //게시판번호
    private String title;
    private String writer;
    private String content;
    private Date regdate;//등록날짜
    private int viewcnt; //조회수
    private Date updatedate; //수정날짜

    private int replycnt; //댓글갯수
    
}
