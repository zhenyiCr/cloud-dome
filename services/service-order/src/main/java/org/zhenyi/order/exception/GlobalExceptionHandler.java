package org.zhenyi.order.exception;



import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.zhenyi.common.R;

import java.util.List;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 处理业务自定义异常
    @ExceptionHandler(BusinessException.class)
    public R handleBusinessException(BusinessException e) {
        return R.error(e.getCode(), e.getMessage());
    }

    // 处理参数校验异常（如@Valid注解触发的BindException）
    @ExceptionHandler(BindException.class)
    public R handleBindException(BindException e) {
        String errorMsg = e.getAllErrors().get(0).getDefaultMessage();
        return R.error(400, "参数校验失败：" + errorMsg);
    }

    // 兜底处理所有未捕获异常
    @ExceptionHandler(Exception.class)
    public R handleGlobalException(Exception e) {
        log.error("系统异常：", e); // 记录完整堆栈信息
        return R.error(500, "服务器内部错误");
    }
}