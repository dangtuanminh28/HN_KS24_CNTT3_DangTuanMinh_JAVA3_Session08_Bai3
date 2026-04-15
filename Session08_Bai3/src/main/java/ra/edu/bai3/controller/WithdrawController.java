package ra.edu.bai3.controller;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ra.edu.bai3.model.dto.WithdrawDto;

@Controller
@RequestMapping("/withdraw")
public class WithdrawController {

    @GetMapping
    public String showForm(Model model) {
        model.addAttribute("withdrawDto", new WithdrawDto());
        return "withdraw-form";
    }

    @PostMapping("/process")
    public String processWithdraw(
            @Valid @ModelAttribute("withdrawDto") WithdrawDto withdrawDto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "withdraw-form";
        }

        redirectAttributes.addFlashAttribute("amount", withdrawDto.getWithdrawAmount());

        return "redirect:/withdraw/success";
    }

    @GetMapping("/success")
    public String showSuccess() {
        return "withdraw-success";
    }
}
