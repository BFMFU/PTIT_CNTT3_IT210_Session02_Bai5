<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<%@ include file="headers.jsp" %>

<h3>Chi tiết nhân viên</h3>

<p>Mã: ${emp.code}</p>
<p>Tên: <c:out value="${emp.name}"/></p>
<p>Phòng: ${emp.department}</p>

<p>
    Lương:
    <c:choose>
        <c:when test="${sessionScope.role == 'hr_manager'}">
            ${emp.salary}
        </c:when>
        <c:otherwise>
            ***
        </c:otherwise>
    </c:choose>
</p>

<a href="<c:url value='/employees'/>">Quay lại</a>

<%@ include file="footer.jsp" %>
