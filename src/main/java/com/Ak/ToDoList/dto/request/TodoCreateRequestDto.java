package com.Ak.ToDoList.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class TodoCreateRequestDto {
    private String taskName;
    private String Description;
    private String priority;
    private boolean completed;
}
