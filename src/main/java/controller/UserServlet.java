package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import org.apache.commons.beanutils.BeanUtils;
import dao.UserDAO;
import dao.UserDAOImpl;
import entity.UserEntity;

@WebServlet({ "/user/index", // GET
		"/user/edit/*", // GET
		"/user/create", // POST
		"/user/update", // POST
		"/user/delete", // POST
		"/user/reset" // GET (hoặc POST)
})
public class UserServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private UserDAO userDAO;

	@Override
	public void init() throws ServletException {
		// Khởi tạo DAO khi servlet được tải
		this.userDAO = new UserDAOImpl();
	}

	// Xử lý các yêu cầu ĐỌC dữ liệu (GET).
	// Tải trang, hiển thị form edit, reset form

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		String message = "";
		UserEntity user = new UserEntity(); // Form bean

		if (path.contains("edit")) {
			String id = req.getPathInfo().substring(1);
			user = userDAO.findById(id);
			message = "Hiển thị thông tin user: " + id;

		} else if (path.contains("reset")) {
			message = "Form đã được reset";
			resp.sendRedirect(req.getContextPath()+"/user/index");
			return;
		}

		List<UserEntity> userList = userDAO.findAll();

		req.setAttribute("message", message);
		req.setAttribute("user", user);
		req.setAttribute("list", userList);
		req.getRequestDispatcher("/views/user.jsp").forward(req, resp);
	}

	// Xử lý các yêu cầu GHI/THAY ĐỔI dữ liệu (POST).
	// (Create, Update, Delete)
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();
		String message = "";
		UserEntity form = new UserEntity();

		if (path.contains("reset")) {
			resp.sendRedirect(req.getContextPath() + "/user/index");
			return;
		}

		try {
			BeanUtils.populate(form, req.getParameterMap());
		} catch (IllegalAccessException | InvocationTargetException e) {
			e.printStackTrace();
			message = "Lỗi: Không thể populate dữ liệu form.";
		}

		if (path.contains("create")) {
			userDAO.create(form);
			message = "Tạo user thành công: " + form.getId();
			form = new UserEntity();
		} else if (path.contains("update")) {
			userDAO.update(form);
			message = "Cập nhật user thành công: " + form.getId();
		} else if (path.contains("delete")) {
			String id = req.getParameter("id");
			userDAO.deleteById(id);
			message = "Xóa thành công user có id: " + id;
			form = new UserEntity();
		}

		List<UserEntity> userList = userDAO.findAll();

		req.setAttribute("message", message);
		req.setAttribute("user", form);
		req.setAttribute("list", userList);
		req.getRequestDispatcher("/views/user.jsp").forward(req, resp);
	}
}