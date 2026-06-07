package com.rabbit.service;

import com.rabbit.dto.board.GroupBoardDto;
import com.rabbit.dto.board.IndexBoardDto;
import com.rabbit.dto.board.PersonalBoardDto;


public interface BoardService {
    /**
     * 个人看板
     */
    PersonalBoardDto personal(Long projectId);

    /**
     * 组织看板
     */
    GroupBoardDto group(Long projectId);

    /**
     * 首页
     */
    IndexBoardDto index(Long projectId);
}
