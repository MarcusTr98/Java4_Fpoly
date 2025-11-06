<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>All Favorites</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container py-5">
		<h3>Báo cáo tất cả lượt Yêu thích</h3>
		
		<table class="table table-striped table-hover table-bordered mt-3">
			<thead>
				<tr>
					<th>Video Title</th>
					<th>Người thích</th>
					<th>Ngày thích</th>
				</tr>
			</thead>
			<tbody>
				<c:forEach var="fav" items="${allFavorites}">
					<tr>
						<td>${fav.video.title}</td>
						<td>${fav.user.fullname}</td>
						<td>${fav.likeDate}</td>
					</tr>
				</c:forEach>
			</tbody>
		</table>
	</div>
</body>
</html>