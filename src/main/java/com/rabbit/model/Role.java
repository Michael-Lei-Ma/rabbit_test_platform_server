package com.rabbit.model;

import com.rabbit.model.base.BaseEntity;
import lombok.Data;

@Data
public class Role extends BaseEntity<Long> {
    private static final long serialVersionUID = -3802292814767103648L;
    private String name;
    private String description;
}
