package com.spring.application.dto;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class MemberVO {
    private String id;  //아이디
	private String pwd; //패스워드
	private String name="---"; //이름
	private String phone; //전화번호
	private String email;  //이메일
	private String picture; // 사진파일 경로/파일명
	private Date regDate; // 등록일
	private String authorities; // 권한
	private int enabled;   // 사용여부
	private String register;//등록자
	private String address;//주소
    
}