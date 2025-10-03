package graphQL.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		HttpSession session = request.getSession(false);
		String uri = request.getRequestURI();

		if (uri.startsWith("/admin")) {
			if (session == null || session.getAttribute("user") == null) {
				response.sendRedirect("/login");
				return false;
			}
			String role = ((graphQL.entity.User) session.getAttribute("user")).getRole();
			if (!"Admin".equals(role)) {
				response.sendRedirect("/login");
				return false;
			}
		}
		return true;
	}
}
