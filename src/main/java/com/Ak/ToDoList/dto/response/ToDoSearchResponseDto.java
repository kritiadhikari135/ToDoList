package com.Ak.ToDoList.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ToDoSearchResponseDto {
    private String taskName;
    private String Description;
    private String priority;
    private boolean completed;
}
