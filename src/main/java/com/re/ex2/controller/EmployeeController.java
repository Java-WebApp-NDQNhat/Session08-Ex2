package com.re.ex2.controller;

import com.re.ex2.dto.EmployeeDTO;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EmployeeController {
    @PostMapping("/hr/add/employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDTO employee,
            Model model,
            BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "employee-form";
        }

        // goi service...
        return "redirect:/hr/success";
    }
}


/*
*
* Phần 1 - Phân tích: Tại sao code đã có kiểm tra bindingResult.hasErrors() và
* return "employee-form" nhưng hệ thống vẫn quăng lỗi 400 Bad Request và hiển thị trang trắng?
*
* - vì BindingResult bắt buộc phải đứng ngay sau tham số của @Valid nên hiện tại quăng lỗi 400
* và hiển thị trang trắng.
* */


/*
SỬA

@Controller
public class EmployeeController {
    @PostMapping("/hr/add/employee")
    public String saveEmployee(
            @Valid @ModelAttribute("employee") EmployeeDTO employee,
            BindingResult bindingResult,
            Model model) {

        if (bindingResult.hasErrors()) {
            return "employee-form";
        }

        // goi service...
        return "redirect:/hr/success";
    }
}
* */
