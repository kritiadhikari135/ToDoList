package com.Ak.ToDoList.dto.response;

import lombok.Getter;
import lombok.AllArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ToDoResponseDto {
    private String taskName;
    private String Description;
    private String priority;
    private boolean completed;
}
