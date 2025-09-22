package com.spring.application.dao;

import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.spring.application.command.PageMaker;
import com.spring.application.dto.BoardVO;

@Repository
public class BoardDAOImpl implements BoardDAO{

    @Autowired
    private SqlSession session;

    @Override
    public void deleteBoard(int bno) throws SQLException {
        session.update("Board-Mapper.deleteBoard", bno);
        
    }

    @Override
    public void increaseViewCnt(int bno) throws SQLException {
        session.update("Board-Mapper.increaseViewCnt", bno);
        
    }

    @Override
    public void insertBoard(BoardVO board) throws SQLException {
        session.update("Board-Mapper.insertBoard", board);
        
    }

    @Override
    public BoardVO selectBoardByBno(int bno) throws SQLException {
        BoardVO board = session.selectOne("Board-Mapper.selectBoardByBno", bno);
        return board;
    }

    @Override
    public int selectBoardSeqNext() throws SQLException {
        int seq_num = session.selectOne("Board-Mapper.selectBoardSequenceNextValue");
        return seq_num;
    }

    @Override
    public List<BoardVO> selectSearchBoardList(PageMaker pageMaker) throws SQLException {
        int startRow = pageMaker.getStartRow();
        int endRow = startRow+pageMaker.getPerPageNum();

        Map<String, Object> dataParam = new HashMap<String, Object>();
        dataParam.put("startRow", startRow);
        dataParam.put("endRow", endRow);
        dataParam.put("searchType", pageMaker.getSearchType());
        dataParam.put("keyword", pageMaker.getKeyword());

        List<BoardVO> boardList = session.selectList("Board-Mapper.selectSearchBoardList", dataParam);
        return boardList;
    }

    @Override
    public int selectSearchBoardListCount(PageMaker pageMaker) throws SQLException {
        int count=session.selectOne("Board-Mapper.selectSearchBoardListCount",pageMaker);
        return count;
    }

    @Override
    public void updateBoard(BoardVO board) throws SQLException {
        session.update("Board-Mapper.updateBoard",board);
        
    }
    
}
