
package poly.edu.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class bai5 {

    @Autowired
    private HttpServletRequest request;

    @GetMapping("/bai5/form")
    public String form() {
        return "poly/bai5";
    }

    // Xử lý tính toán
    @PostMapping("/rectangle/calc")
    public String calc(Model model) {

        double chieuDai = Double.parseDouble(request.getParameter("chieudai"));
        double chieuRong = Double.parseDouble(request.getParameter("chieurong"));

        double dienTich = chieuDai * chieuRong;
        double chuVi = 2 * (chieuDai + chieuRong);

        String msg = "Diện tích = " + dienTich + " ; Chu vi = " + chuVi;
        model.addAttribute("message", msg);

        return "poly/bai5";
    }
}
