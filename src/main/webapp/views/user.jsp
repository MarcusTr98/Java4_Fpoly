<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User CRUD</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
	rel="stylesheet"
	integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
	crossorigin="anonymous">
</head>
<body>
	<div class="container py-5">
		<h1 class="text-success">FORM QUẢN LÝ USER</h1>
		<i class="text-danger">${message }</i>

		<c:url var="path" value="/user" scope="request"></c:url>

		<form class="" action="${path}/index" method="post">
			<div class="row">
				<div class="mb-3 col-6">
					<label class="form-label">ID</label> <input
						class="form-control" name="id" value="${user.id }" required>
				</div>

				<div class="mb-3 col-6">
					<label class="form-label">Full-name</label> <input
						class="form-control" name="fullname" value="${user.fullname }"
						required>
				</div>

				<div class="mb-3 col-6">
					<label class="form-label">Password</label> <input
						class="form-control" name="password" value="${user.password }">
				</div>

				<div class="mb-3 col-6">
					<label class="form-label">Email</label> <input
						class="form-control" name="email" value="${user.email }" required
						placeholder="email@example.com">
				</div>

				<div class="mb-3 col-6">
					<label class="form-label">Phân quyền</label>
					<div class="form-check">
						<input class="form-check-input" type="radio" name="admin" id="1"
							value="true" ${user.admin ? 'checked' : ''}> <label
							class="form-check-label" for="1">Admin</label>
					</div>
					<div class="form-check">
						<input class="form-check-input" type="radio" name="admin" id="2"
							value="false" ${!user.admin ? 'checked' : ''}> <label
							class="form-check-label" for="2">User</label>
					</div>
				</div>
				<div class=" mb-3 col-6">
					<button class="btn btn-outline-success"
						formaction="${path }/create">Create</button>
					<button class="btn btn-outline-warning"
						formaction="${path }/update">Update</button>

					<button class="btn btn-outline-danger" formaction="${path }/delete">Delete</button>

					<button class="btn btn-outline-secondary"
						formaction="${path }/reset">Reset</button>
				</div>
			</div>
		</form>
		<hr>
		<div class="text-center">
			<h3>Danh Sách User</h3>
			<table class="table table-striped table-hover table-bordered mt-3">
				<thead>
					<tr>
						<th scope="col">No.</th>
						<th scope="col">ID</th>
						<th scope="col">Fullname</th>
						<th scope="col">Email</th>
						<th scope="col">Role</th>
						<th scope="col">Password</th>
						<th scope="col">Action</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="d" items="${list}" varStatus="stt">
						<tr>
							<th>${stt.count }</th>
							<td>${d.id }</td>
							<td>${d.fullname }</td>
							<td>${d.email }</td>
							<td>${d.admin?'Admin':'User' }</td>
							<td>${d.password }</td>
							<td><a class="btn btn-outline-primary"
								href="${path}/edit/${d.id}">Edit</a></td>
						</tr>
					</c:forEach>
				</tbody>
			</table>

		</div>
	</div>
</body>
</html>