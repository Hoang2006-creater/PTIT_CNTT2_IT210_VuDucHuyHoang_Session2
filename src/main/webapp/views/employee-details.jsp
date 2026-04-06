<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 4/6/2026
  Time: 8:35 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Title</title>
</head>
<body>
<p>Mã: ${emp.code}</p>
<p>Tên: <c:out value="${emp.name}"/></p>
<p>Phòng: ${emp.dept}</p>

<p>Lương:
  <c:choose>
    <c:when test="${sessionScope.role == 'hr_manager'}">
      ${emp.salary}
    </c:when>
    <c:otherwise>***</c:otherwise>
  </c:choose>
</p>

<a href="<c:url value='/employees'/>">Quay lại</a>
</body>
</html>
