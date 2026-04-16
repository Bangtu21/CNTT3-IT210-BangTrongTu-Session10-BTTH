package data_cookie.session10btth.controller;

import data_cookie.session10btth.service.BorrowService;
import data_cookie.session10btth.service.DeviceService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @Autowired
    private BorrowService borrowService;

    @Autowired
    private DeviceService deviceService;

    @GetMapping("/admin")
    public String admin(Model model, HttpSession session) {

        String role = (String) session.getAttribute("role");

        if (role == null || !role.equals("ADMIN")) {
            return "redirect:/login";
        }

        model.addAttribute("devices", deviceService.getAllDevices());
        model.addAttribute("requests", borrowService.getAll());

        return "admin";
    }
}
