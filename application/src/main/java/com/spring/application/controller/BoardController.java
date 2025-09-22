package com.spring.application.controller;

import java.sql.SQLException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.spring.application.command.BoardModifyCommand;
import com.spring.application.command.BoardRegistCommand;
import com.spring.application.command.PageMaker;
import com.spring.application.dto.BoardVO;
import com.spring.application.dto.MemberVO;
import com.spring.application.service.BoardService;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;


@Controller
@RequestMapping("/board")
public class BoardController {

    @Autowired
    private BoardService service;

    @GetMapping("/main")
    public void main() {}

    @GetMapping("/list")
    public String list(@ModelAttribute PageMaker pageMaker, Model model) throws SQLException{
        String page ="board/list";

        model.addAttribute("boardList", service.getBoardList(pageMaker));
        return page;
    }

    @GetMapping("/registForm")
    public String registForm() throws Exception {
        String url = "board/regist";
        return url;
    }

    @PostMapping("/regist")
    public String regist(BoardRegistCommand command) throws Exception{
        String url = "/board/regist_success";

        BoardVO board = command.toBoardVO();

        service.regist(board);
        return url;
    }

    @RequestMapping("/detail")
    public String detail(int bno, HttpServletRequest request, Model model) throws SQLException{
        String url = "/board/detail";

        ServletContext ctx = request.getServletContext();
        HttpSession session = request.getSession();
        MemberVO loginUser = (MemberVO)session.getAttribute("loginUser");

        String key = "board:"+loginUser.getId()+bno;
        Object value = ctx.getAttribute(key);

        BoardVO board = null;
        if(value!=null){
            board = service.getBoard(bno);
        }else{
            board = service.read(bno);
            ctx.setAttribute(key, "");    
        }

        model.addAttribute("board", board);

        return url;
    }

    @RequestMapping("/modifyForm")
    public ModelAndView modifyForm(int bno, ModelAndView mnv) throws SQLException {
        String url="/board/modify";

        BoardVO board = service.getBoard(bno);

        mnv.addObject("board",board);
        mnv.setViewName(url);

        return mnv;
    }

    @PostMapping("/modify")
    public String modify(BoardModifyCommand command, Model model) throws Exception{
        String url = "redirect:/board/detail?bno="+command.getBno();

        service.modify(command.toBoardVO());
        model.addAttribute("bno", command.getBno());

        return url;
    }

    @GetMapping(value="/remove")
    public String remove(int bno) throws Exception{
        String url = "/board/remove_success";
        service.remove(bno);

        return url;
    }
    
}
