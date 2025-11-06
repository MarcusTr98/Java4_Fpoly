package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import dao.FavoriteDAO;
import dao.FavoriteDAOImpl;
import dao.UserDAO;
import dao.UserDAOImpl;
import entity.FavoriteEntity;
import entity.UserEntity;

@WebServlet({ "/report/favorites-by-user", "/report/all-favorites" })
public class FavoriteReportServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private FavoriteDAO favoriteDAO;
	private UserDAO userDAO;

	@Override
	public void init() throws ServletException {
		this.favoriteDAO = new FavoriteDAOImpl();
		this.userDAO = new UserDAOImpl();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String path = req.getServletPath();

		if (path.equals("/report/favorites-by-user")) {
			this.doFavoritesByUser(req, resp);
		} else if (path.equals("/report/all-favorites")) {
			this.doAllFavorites(req, resp);
		}
	}

	// Xử lý logic cho Bài 3
	protected void doFavoritesByUser(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		// Giả định chọn user 'u002' (Trần Bảo) để demo
		String userId = "u002";

		UserEntity user = userDAO.findById(userId);
		List<FavoriteEntity> favorites = favoriteDAO.findByUserId(userId);

		req.setAttribute("user", user);
		req.setAttribute("favorites", favorites);
		req.getRequestDispatcher("/views/favorites-by-user.jsp").forward(req, resp);
	}

	// Xử lý logic cho Bài 4
	protected void doAllFavorites(HttpServletRequest req, HttpServletResponse resp)
			throws ServletException, IOException {
		List<FavoriteEntity> allFavorites = favoriteDAO.findAll();

		req.setAttribute("allFavorites", allFavorites);
		req.getRequestDispatcher("/views/all-favorites.jsp").forward(req, resp);
	}
}