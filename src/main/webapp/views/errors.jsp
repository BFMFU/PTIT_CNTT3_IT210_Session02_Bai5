
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ include file="headers.jsp" %>
<h2>Lỗi</h2>

<p style="color:red">
  <c:out value="${errorMessage}"/>
</p>
<%@ include file="footer.jsp" %>