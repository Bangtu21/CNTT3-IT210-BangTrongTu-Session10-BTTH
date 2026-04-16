package data_cookie.session10btth.controller;

import data_cookie.session10btth.service.DeviceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class DeviceController {
    @Autowired
    private DeviceService deviceService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("devices", deviceService.getAllDevices());
        return "home";
    }
}
