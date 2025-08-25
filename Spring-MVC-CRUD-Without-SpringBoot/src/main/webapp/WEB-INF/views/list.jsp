<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
  <title>Products</title>
</head>
<body>
<h2>All Products</h2>

<p><a href="${pageContext.request.contextPath}/products/add">Add New</a></p>

<table border="1" cellpadding="6" cellspacing="0">
  <tr>
    <th>ID</th><th>Name</th><th>Price</th><th>Actions</th>
  </tr>
  <c:forEach var="p" items="${products}">
    <tr>
      <td><c:out value="${p.id}"/></td>
      <td><c:out value="${p.pName}"/></td>
      <td><c:out value="${p.price}"/></td>
      <td>
        <a href="${pageContext.request.contextPath}/products/edit/${p.id}">Edit</a> |
        <a href="${pageContext.request.contextPath}/products/delete/${p.id}"
           onclick="return confirm('Delete product ${p.id}?')">Delete</a>
      </td>
    </tr>
  </c:forEach>
</table>
</body>
</html>