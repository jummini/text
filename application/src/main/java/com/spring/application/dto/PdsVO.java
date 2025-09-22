package com.spring.application.dto;

import java.util.Date;
import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PdsVO {
    private int pno;
    private String title;
    private String content;
    private String writer;
    private int viewcnt;
    private Date regDate;
    private Date updatedate;

    private List<AttachVO> attachList;

}
