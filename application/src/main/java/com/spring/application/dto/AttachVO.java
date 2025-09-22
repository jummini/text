package com.spring.application.dto;

import java.util.Date;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class AttachVO {
    private int ano; // 고유번호
    private String uploadPath; // 저장경로
    private String fileName; // 파일명
    private String fileType; // 파일형식
    private int pno; // 자료실 글번호
    private String attacher; // 등록자
    private Date regDate; // 등록일

}
