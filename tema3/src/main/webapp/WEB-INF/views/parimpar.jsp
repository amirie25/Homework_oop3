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
<title>Insert title here</title>
</head>
<body>
<h1>Verificare Par/Impar</h1>
    <div class="result ${rezultat}">
        Numărul <c:out value="${numar}" /> este <c:out value="${rezultat}" />.
    </div>
    <a href="index.html">Meniu</a>
</body>
</html>