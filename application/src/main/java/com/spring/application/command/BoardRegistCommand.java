package com.spring.application.command;

import com.josephoconnell.html.HTMLInputFilter;
import com.spring.application.dto.BoardVO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class BoardRegistCommand{

    private String title;
    private String content;
    private String writer;

    public BoardVO toBoardVO(){
        BoardVO board = new BoardVO();

        board.setContent(this.content);
        board.setWriter(this.writer);
        board.setTitle(HTMLInputFilter.htmlSpecialChars(this.title));

        return board;
    }
    
}
