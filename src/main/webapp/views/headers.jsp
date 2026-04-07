<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<div>
    <h3>HR Portal</h3>

    <c:if test="${not empty sessionScope.loggedUser}">
        Xin chào: <c:out value="${sessionScope.loggedUser}"/>

        <a href="<c:url value='/employees'/>">Nhân viên</a>

        <c:if test="${sessionScope.role == 'hr_manager'}">
            | Quản lý hệ thống
        </c:if>

        | <a href="<c:url value='/logout'/>">Đăng xuất</a>
    </c:if>
</div>
<hr/>