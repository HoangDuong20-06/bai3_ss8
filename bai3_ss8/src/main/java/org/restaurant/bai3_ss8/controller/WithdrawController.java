package org.restaurant.bai3_ss8.controller;

import jakarta.validation.Valid;
import org.restaurant.bai3_ss8.dto.WithdrawRequestDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WithdrawController {

    @GetMapping("/withdraw")
    public String showForm(Model model) {
        model.addAttribute("withdrawDto", new WithdrawRequestDto());
        return "withdraw-form";
    }

    @PostMapping("/withdraw")
    public String withdraw(
            @Valid @ModelAttribute WithdrawRequestDto withdrawDto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "withdraw-form";
        }
        model.addAttribute("message", "Rút tiền thành công!");
        return "success";
    }
}
