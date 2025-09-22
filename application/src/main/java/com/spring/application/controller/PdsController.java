package com.spring.application.controller;

import java.io.File;
import java.net.http.HttpHeaders;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.jersey.JerseyProperties.Servlet;
import org.springframework.boot.autoconfigure.web.ServerProperties.Tomcat.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.util.UriUtils;

import com.josephoconnell.html.HTMLInputFilter;
import com.spring.application.command.PageMaker;
import com.spring.application.command.PdsRegistCommand;
import com.spring.application.dto.AttachVO;
import com.spring.application.dto.MemberVO;
import com.spring.application.dto.PdsVO;
import com.spring.application.service.PdsService;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/pds")
public class PdsController {

	@Autowired
	private PdsService pdsService;

    @Value("${savedPath.pds}")
    String fileUploadPath;

	@GetMapping("/list")
	public ModelAndView list(@ModelAttribute PageMaker pageMaker, ModelAndView mnv) throws Exception {
		String url = "/pds/list";

		List<PdsVO> pdsList = pdsService.searchList(pageMaker);

		mnv.addObject("pdsList", pdsList);
		mnv.setViewName(url);
		return mnv;
	}

	@GetMapping("/registForm")
	public String registForm() throws Exception {
		String url = "/pds/regist";
		return url;
	}

    @PostMapping(value = "/regist", produces = "/text/plain;charset=utf-8")
    public ModelAndView regist(PdsRegistCommand regCommand, ModelAndView mnv) throws Exception{
        String url = "/pds/regist_success";

        List<MultipartFile> multiFiles = regCommand.getUploadFile();

        List<AttachVO> attachList = savefileToAttaches(multiFiles, savePath);


        PdsVO pds = regCommand.toPdsVO();
        pds.setTitle(HTMLInputFilter.htmlSpecialChars(pds.getTitle()));
        pds.setAttachList(attachList);

        pdsService.regist(pds);

        mnv.setViewName(url);
        return mnv;
    }

    private List<AttachVO> savefileToAttaches(List<MultipartFile> multiFiles, String savePath) throws Exception {
        List<AttachVO> attachList = null;

        if(multiFiles == null)
        return null;

        attachList = new ArrayList<AttachVO>();
        for (MultipartFile multi : multiFiles) {
            String uuid = UUID.randomUUID().toString().replace("-", "");
            String fileName = uuid +"$$" + multi.getOriginalFilename();

            File target = new File(savePath, fileName);
            target.mkdirs();
            multi.transferTo(target);
        }

        AttachVO attach = new AttachVO();
        attach.setUploadPath(savePath);
        attach.setFileName(fileName);
        attach.setFileType(fileName.substring(fileName.lastIndexOf('.') +1 ).toUpperCase());


        return attachList;
    }

    @GetMapping("/detail")
    public ModelAndView detail(int pno, HttpServletRequest request, ModelAndView mnv) throws Exception{
        String url = "/pds/detail";

        PdsVO pds = pdsService.getPds(pno);

        //조회수
        ServletContext ctx = request.getServletContext();
        HttpSession session = request.getSession();
        MemberVO loginUser = (MemberVO)session.getAttribute("loginUser");
        String key = "pds: "+loginUser.getId()+pno;

        Object value = ctx.getAttribute(key);
        if(value == null )
        pdsService.increaseViewCnt(pno);
        ctx.setAttribute(key,"");
        


        mnv.addObject("pds", pds);
        mnv.setViewName(url);

        return mnv;
    }
    @GetMapping("/getFile")
    @ResponseBody
    public ResponseEntity<Resource> getFile(int ano, ModelAndView mnv) throws Exception {

        AttachVO attach = pdsService.getAttachByAno(ano);

        String filename = attach.getFileName();
        String filePath = attach.getUploadPath() + File.separator + filename;

        Resource resource = new UrlResource(Paths.get(filePath).toUri());

        return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION,
        "attahment; filename=\"" +
        UriUtils.encode(filename.split("\\$\\$")[1], "UTF-8")+ "\"")
        .body(resource);
    }

    @GetMapping("/modifyForm")
    public ModelAndView modifyForm(int pno, ModelAndView mnv) throws Exception {
        String url = "/pds/modify";
         PdsVO pds = pdsService.getPds(pno);

         mnv.addObject("pds", pds);
         mnv.setViewName(url);
         return mnv;
    }
}