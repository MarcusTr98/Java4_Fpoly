<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Favorites by User</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body>
	<div class="container py-5">
		<h3>Fullname: ${user.fullname}</h3>
		
		<h5>Các video đã yêu thích</h5>
		<ul class="list-group">
			<c:forEach var="fav" items="${favorites}">
				<li class="list-group-item">${fav.video.title}</li>
			</c:forEach>
		</ul>
	</div>
</body>
</html>