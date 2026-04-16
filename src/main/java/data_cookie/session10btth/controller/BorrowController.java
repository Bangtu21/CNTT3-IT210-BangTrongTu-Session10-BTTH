package data_cookie.session10btth.controller;

import data_cookie.session10btth.model.dto.BorrowRequest;
import data_cookie.session10btth.model.entity.BorrowRecord;
import data_cookie.session10btth.model.entity.Device;
import data_cookie.session10btth.service.BorrowService;
import data_cookie.session10btth.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/borrow")
public class BorrowController {
    @Autowired
    private DeviceService deviceService;

    @Autowired
    private BorrowService borrowService;

    // ================= FORM =================
    @GetMapping("/{id}")
    public String form(@PathVariable("id") Integer id, Model model) {
        Device device = deviceService.getDeviceById(id);
        BorrowRequest req = new BorrowRequest();
        req.setDeviceId(id);

        // Nếu là LAB → set quantity = 1
        if ("LAB".equals(device.getType())) {
            req.setQuantity(1);
        }

        model.addAttribute("borrowRequest", req);
        model.addAttribute("device", device);

        return "borrow-form";
    }

    // ================= SUBMIT =================
    @PostMapping
    public String submit(
            @Valid @ModelAttribute("borrowRequest") BorrowRequest request,
            BindingResult result,
            Model model,
            RedirectAttributes redirect
    ) {

        Device device = deviceService.getDeviceById(request.getDeviceId());
        if ("LAB".equals(device.getType())) {
            request.setQuantity(1); // ép cứng
        }

        // ===== VALIDATE NGÀY =====
        if (request.getBorrowDate() != null &&
                request.getBorrowDate().isBefore(LocalDate.now())) {
            result.rejectValue("borrowDate", "", "Ngày mượn phải ở tương lai");
        }

        if (request.getReturnDate() != null &&
                request.getBorrowDate() != null &&
                request.getReturnDate().isBefore(request.getBorrowDate())) {
            result.rejectValue("returnDate", "", "Ngày trả phải sau ngày mượn");
        }

        // ===== VALIDATE SỐ LƯỢNG =====
        if (request.getQuantity() != null && device != null &&
                request.getQuantity() > device.getQuantity()) {
            result.rejectValue("quantity", "", "Vượt quá số lượng tồn kho");
        }

        // Validate email
        String emailRegex = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";

        if (request.getEmail() != null &&
                !request.getEmail().matches(emailRegex)) {

            result.rejectValue("email", "", "Email sai định dạng");
        }

        // ===== NẾU LỖI =====
        if (result.hasErrors()) {
            model.addAttribute("device", device); // QUAN TRỌNG
            return "borrow-form";
        }

        // ===== LƯU DỮ LIỆU =====
        BorrowRecord record = new BorrowRecord();
        record.setFullName(request.getFullName());
        record.setStudentCode(request.getStudentCode());
        record.setEmail(request.getEmail());
        record.setQuantity(request.getQuantity());
        record.setBorrowDate(request.getBorrowDate());
        record.setReturnDate(request.getReturnDate());
        record.setReason(request.getReason());
        record.setDeviceName(device.getName());
        record.setType(device.getType());

        borrowService.save(record);

        // ===== GIẢM TỒN KHO =====
        device.setQuantity(device.getQuantity() - request.getQuantity());

        // ===== SUCCESS =====
        redirect.addFlashAttribute("success", "Đăng ký thành công!");
        return "redirect:/";
    }
}
