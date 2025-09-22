package com.spring.application.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class ReplyVO {
    private int rno;
    private int bno;
    private String replytext;
    private String replyer;
    private Date regdate;

    @JsonFormat(pattern = "yyyy-MM-dd", shape = JsonFormat.Shape.STRING)
    public Date getRegdate(){
        return this.regdate;
    }

    // getTime() 형태로 변환 : JAVASCRIPT쪽에서 Date()로 변환하기 위해
    // public long getRegdate(){
    //     return this.regdate.getTime();
    // }
    
}
