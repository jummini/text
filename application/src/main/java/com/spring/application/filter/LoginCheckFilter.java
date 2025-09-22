package com.spring.application.filter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

import org.springframework.stereotype.Component;

import com.spring.application.dto.MemberVO;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.annotation.WebInitParam;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebFilter(urlPatterns = "/*",initParams = {@WebInitParam(name = "exclude", value = "/bootstrap,/js,/common")})
public class LoginCheckFilter implements Filter {

    private List<String> exURLs = new ArrayList<String>();

    @Override
    public void destroy() {
        // System.out.println("필터 종료");
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest httpReq = (HttpServletRequest) request;
        HttpServletResponse httpResp = (HttpServletResponse) response;

        //제외할 url 확인
        String reqUrl = httpReq.getRequestURI().replace(httpReq.getContextPath(), "");

        if(excludeCheck(reqUrl)){
            chain.doFilter(request, response);
            return;
        }

        //login check
        HttpSession session = httpReq.getSession();
        MemberVO loginUser = (MemberVO) session.getAttribute("loginUser");

        if(loginUser != null) {
            chain.doFilter(request, response);
            return;
        }

        String contextPath = httpReq.getContextPath();
        String retUrl = httpReq.getRequestURI().replace(contextPath, "");

        String queryString = httpReq.getQueryString();
        if (queryString != null) {
            retUrl += "?" + queryString;

        }
        String url = httpReq.getContextPath() +"/common/loginForm?retUrl="+retUrl;
        httpResp.sendRedirect(url);

    }

    @Override
    public void init(FilterConfig fConfig) throws ServletException {
        String paramExURLs = fConfig.getInitParameter("exclude");
        StringTokenizer token = new StringTokenizer(paramExURLs, ",");

        while (token.hasMoreTokens()) {
            exURLs.add(token.nextToken().trim());
        }
    }
    private boolean excludeCheck(String url) {
        boolean result = false;
        result = result || url.length() <= 1; // ROOT 경로 요청시
        for (String exURL : exURLs) {
            result = result || (url.indexOf(exURL) == 0); //bootstrap, /js, /common 포함
        }
        return result;
    }
}