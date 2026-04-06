package com.re.session02.allsession2.Lesson5.service;

package com.re.session02.lesson5.service;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String handle(Exception ex, Model model) {

        if (ex.getMessage().startsWith("NV_NOT_FOUND")) {
            String code = ex.getMessage().split(":")[1];
            model.addAttribute("errorMessage",
                    "Nhân viên " + code + " không tồn tại trong hệ thống");
        } else {
            model.addAttribute("errorMessage", "Lỗi hệ thống");
        }

        return "error";
    }
}
