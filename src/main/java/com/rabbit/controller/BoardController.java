package com.rabbit.controller;

import com.rabbit.dto.board.GroupBoardDto;
import com.rabbit.dto.board.IndexBoardDto;
import com.rabbit.dto.board.PersonalBoardDto;
import com.rabbit.model.ResponseInfo;
import com.rabbit.service.Impl.BoardServiceImpl;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@Slf4j
@RestController
@RequestMapping("/board")
@Api(tags = "看板相关接口")
public class BoardController {

    @Resource
    private BoardServiceImpl boardService;

    @PostMapping("/personal")
    @ApiOperation(value = "个人")
    public ResponseInfo personal(@RequestParam Long projectId){
        PersonalBoardDto personalBoardDto = boardService.personal(projectId);
        return new ResponseInfo(true, personalBoardDto);
    }

    @PostMapping("/group")
    @ApiOperation(value = "组织")
    public ResponseInfo group(@RequestParam Long projectId){
        GroupBoardDto groupBoardDto = boardService.group(projectId);
        return new ResponseInfo(true, groupBoardDto);
    }

    @PostMapping("/index")
    @ApiOperation(value = "首页")
    public ResponseInfo index(@RequestParam Long projectId){
        IndexBoardDto indexBoardDto = boardService.index(projectId);
        return new ResponseInfo(true, indexBoardDto);
    }

}
