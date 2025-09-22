package com.spring.application.command;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class MemberModifyCommand extends MemberRegistCommand{

    private String oldPicture;
}