package com.rabbit.dao;


import com.rabbit.dto.SysActionDto;

import java.util.List;

public interface SysActionDtoMapper {
    List<SysActionDto> findUiActions();

    List<SysActionDto> findApiActions();
}
