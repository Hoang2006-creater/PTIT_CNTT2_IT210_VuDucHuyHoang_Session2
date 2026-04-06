<%--
  Created by IntelliJ IDEA.
  User: Admin
  Date: 4/6/2026
  Time: 8:34 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
  <title>Title</title>
</head>
<body>
<table border="1">
  <tr>
    <th>STT</th><th>Tên</th><th>Phòng</th>
    <th>Lương</th><th>Ngày</th><th>Trạng thái</th><th></th>
  </tr>

  <c:forEach var="e" items="${employees}" varStatus="st">
    <tr>
      <td>${st.count}</td>
      <td><c:out value="${e.name}"/></td>
      <td>${e.dept}</td>

      <td>
        <fmt:formatNumber value="${e.salary}" type="currency" currencyCode="VND"/>
      </td>

      <td>
        <fmt:formatDate value="${e.joinDate}" pattern="dd/MM/yyyy"/>
      </td>

      <td>
        <c:choose>
          <c:when test="${e.status == 'Đang làm'}"><span style="color:green;">${e.status}</span></c:when>
          <c:when test="${e.status == 'Nghỉ phép'}"><span style="color:orange;">${e.status}</span></c:when>
          <c:otherwise><span style="color:blue;">${e.status}</span></c:otherwise>
        </c:choose>
      </td>

      <td>
        <a href="<c:url value='/employees/${e.code}'/>">Chi tiết</a>
      </td>
    </tr>
  </c:forEach>
</table>

<p>
  Tổng lương phòng Kỹ thuật:
  <fmt:formatNumber value="${techTotal}" type="currency" currencyCode="VND"/>
</p>
</body>
</html>
