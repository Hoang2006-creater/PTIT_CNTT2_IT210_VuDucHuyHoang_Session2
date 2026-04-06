package com.re.session02.allsession2.Lesson3.controller;

import jakarta.servlet.ServletContext;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class OrderController {

    @GetMapping("/orders")
    public String orders(HttpSession session,
                         HttpServletRequest request,
                         ServletContext application,
                         Model model) {

        if (session.getAttribute("loggedUser") == null) {
            return "redirect:/login";
        }

        // fake data
        List<Order> list = new ArrayList<>();
        list.add(new Order("ORD01", "Laptop", 15000000, new Date()));
        list.add(new Order("ORD02", "Chuột", 200000, new Date()));
        list.add(new Order("ORD03", "Bàn phím", 500000, new Date()));

        model.addAttribute("orders", list);

        synchronized (application) {
            Integer count = (Integer) application.getAttribute("totalViewCount");
            if (count == null) count = 0;
            application.setAttribute("totalViewCount", count + 1);
        }

        return "orders";
    }
}
