<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<html>
<head><title>Add Product</title></head>
<body>
<h2>Add Product</h2>

<form:form method="post" action="${pageContext.request.contextPath}/products/add" modelAttribute="product">
  <div>ID: <form:input path="id"/></div>
  <div>Name: <form:input path="pName"/></div>
  <div>Price: <form:input path="price"/></div>
  <div><input type="submit" value="Save"/></div>
</form:form>

<p><a href="${pageContext.request.contextPath}/products">Back</a></p>
</body>
</html>
