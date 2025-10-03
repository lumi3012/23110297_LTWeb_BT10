package graphQL.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import graphQL.entity.User;
import graphQL.service.UserService;
import jakarta.servlet.http.HttpSession;

@Controller
public class GraphQLController {

	@Autowired
	private UserService userService;


	@GetMapping("/")
	public String home() {
	return "login.html";
	}


	@PostMapping("/doLogin")
	public String doLogin(@RequestParam String username, @RequestParam String password, HttpSession session) {
	User u = userService.findAll().stream()
	.filter(x -> x.getUsername().equals(username) && x.getPassword().equals(password))
	.findFirst().orElse(null);
	if (u != null) {
	session.setAttribute("user", u);
	if ("Admin".equals(u.getRole())) return "redirect:/admin/home";
	else return "redirect:/user/home";
	}
	return "redirect:/login?error";
	}


	@GetMapping("/admin/home")
	public String adminHome() {
	return "admin_home.html";
	}


	@GetMapping("/user/home")
	public String userHome() {
	return "user_home.html";
	}


	@GetMapping("/login")
	public String loginPage() {
	return "login.html";
	}


	@GetMapping("/logout")
	public String logout(HttpSession session) {
	session.invalidate();
	return "redirect:/login";
	}
}
