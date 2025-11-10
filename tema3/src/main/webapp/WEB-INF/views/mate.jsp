<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page session="false"%>
<%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt"
uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Operatii matematice</title>
</head>
<body>
<h1>Operații Matematice</h1>
    <div class="operation">
        <div class="expression">
            <c:out value="${a}" /> 
            <c:choose>
                <c:when test="${operatie == 'adunare'}">+</c:when>
                <c:when test="${operatie == 'scadere'}">-</c:when>
                <c:when test="${operatie == 'inmultire'}">×</c:when>
                <c:when test="${operatie == 'impartire'}">÷</c:when>
            </c:choose>
            <c:out value="${b}" />
        </div>
        <div class="result">
            <c:out value="${mesaj}" />
        </div>
    </div>
    <a href="index.html">Meniu</a>
</body>
</body>
</html>