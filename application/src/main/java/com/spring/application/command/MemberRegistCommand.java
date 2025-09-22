package com.spring.application.command;

import java.util.Date;

import org.springframework.web.multipart.MultipartFile;

import com.spring.application.dto.MemberVO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class MemberRegistCommand {

    private String id; // 아이디
    private String pwd; // 패스워드
    private String name; // 이름
    private String[] phone; // 전화번호
    private String email; // 이메일
    private MultipartFile picture; // 사진파일 경로/파일명
    private String authorities; // 권한
    private String address; //주소

    public MemberVO toMemberVO() {
       
        MemberVO member = MemberVO.builder()
                .address(address)
                .email(email)
                .id(id)
                .name(name)
                .enabled(1)
                .pwd(pwd)
                .regDate(new Date())
                .authorities(authorities)
                .build();
                
        String phoneTemp = "";
        for (String p : phone) {
            phoneTemp += p;
        }
        member.setPhone(phoneTemp);

        return member;
    }

}