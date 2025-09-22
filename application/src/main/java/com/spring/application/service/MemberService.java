package com.spring.application.service;

import java.sql.SQLException;
import java.util.List;

import org.apache.ibatis.javassist.NotFoundException;

import com.spring.application.command.PageMaker;
import com.spring.application.dto.MemberVO;
import com.spring.application.exception.InvalidPasswordException;
import com.spring.application.exception.NotFoundIDException;

public interface MemberService {

	// 회원목록
	List<MemberVO> list(PageMaker pageMaker) throws SQLException;

	// 회원조회
	MemberVO getMember(String id) throws SQLException;

	// 회원등록
	void regist(MemberVO member) throws SQLException;

	// 회원수정
	void modify(MemberVO member) throws SQLException;

	// 회원삭제
	void remove(String id) throws SQLException;

	// 로그인
	MemberVO login(String id, String pwd) throws SQLException, NotFoundIDException, InvalidPasswordException;
}