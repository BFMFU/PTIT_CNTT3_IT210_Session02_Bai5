package app.product.session02.controller;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

	@GetMapping("/login")
	public String loginPage() {
		return "login";
	}

	@PostMapping("/login")
	public String login(@RequestParam String username,
	                    @RequestParam String password,
	                    HttpSession session,
	                    Model model) {

		if (username.equals("hr_manager") && password.equals("hr123")) {
			session.setAttribute("loggedUser", username);
			session.setAttribute("role", "hr_manager");
			return "redirect:/employees";
		}

		if (username.equals("hr_staff") && password.equals("staff456")) {
			session.setAttribute("loggedUser", username);
			session.setAttribute("role", "hr_staff");
			return "redirect:/employees";
		}

		model.addAttribute("errorMessage", "Sai tài khoản hoặc mật khẩu");
		return "login";
	}

	@GetMapping("/logout")
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/login";
	}
}
