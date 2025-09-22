package com.spring.application.command;

import com.spring.application.dto.PdsVO;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class PdsModifyCommand extends PdsRegistCommand {

    private int pno;
    private int[] deletFile;

    @Override
    public PdsVO toPdsVO(){
        PdsVO pds = super.toPdsVO();
        pds.setPno(this.pno);
    }

}
