package com.spring.application.dto;

import java.util.List;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class MenuVO {
    private String mcode;
    private String mname;
    private String murl;
    private String micon;
    private String jText;
    private String upcode;
    private int mlevel;
    private int isNav;


    private List<MenuVO> subMenuList;
    
}
