package app.product.session02.controller;

import app.product.session02.model.entity.Employee;
import app.product.session02.service.EmployeeService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeService service;

	@GetMapping("/employees")
	public String list(Model model, HttpSession session) {
		if (session.getAttribute("loggedUser") == null) {
			return "redirect:/login";
		}

		model.addAttribute("employees", service.getAll());
		model.addAttribute("totalTech", service.totalSalaryTech());
		return "employees";
	}

	@GetMapping("/employees/{code}")
	public String detail(@PathVariable String code, Model model, HttpSession session) {
		if (session.getAttribute("loggedUser") == null) {
			return "redirect:/login";
		}

		Employee emp = service.findByCode(code);
		if (emp == null) {
			throw new RuntimeException("NOT_FOUND_" + code);
		}

		model.addAttribute("emp", emp);
		return "employee-detail";
	}
}
