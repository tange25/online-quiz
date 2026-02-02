package com.zhao.quiz.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> {
        private Integer code;//状态码
        private String msg;//提示信息
        private T data;//数据




}
