package com.spring.application.service;

import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.spring.application.command.PageMaker;
import com.spring.application.dao.BoardDAO;
import com.spring.application.dao.ReplyDAO;
import com.spring.application.dto.BoardVO;

@Service
public class BoardServiceImpl implements BoardService {

    @Autowired
    private BoardDAO boardDAO;

    @Autowired
    private ReplyDAO replyDAO;

    @Override
    public BoardVO getBoard(int bno) throws SQLException {
        BoardVO board = boardDAO.selectBoardByBno(bno);
        return board;
    }

    @Override
    public BoardVO read(int bno) throws SQLException {
        BoardVO board = boardDAO.selectBoardByBno(bno);
        boardDAO.increaseViewCnt(bno);
        return board;
    }

    @Override
    public List<BoardVO> getBoardList(PageMaker pageMaker) throws SQLException {
        List<BoardVO> boardList = boardDAO.selectSearchBoardList(pageMaker);

        // reply 개수 세팅...
        for (BoardVO board : boardList) {
            int replycnt = replyDAO.countReply(board.getBno());
            board.setReplycnt(replycnt);
        }

        // 전체 board 개수
        int totalCount = boardDAO.selectSearchBoardListCount(pageMaker);
        // pageMaker 생성
        pageMaker.setTotalCount(totalCount);

        return boardList;
    }

    @Override
    public void modify(BoardVO board) throws SQLException {
        boardDAO.updateBoard(board);
    }

    @Override
    @Transactional
    public void regist(BoardVO board) throws SQLException {
        int bno = boardDAO.selectBoardSeqNext();
        board.setBno(bno);
        boardDAO.insertBoard(board);
    }

    @Override
    public void remove(int bno) throws SQLException {
        boardDAO.deleteBoard(bno);
    }

}
