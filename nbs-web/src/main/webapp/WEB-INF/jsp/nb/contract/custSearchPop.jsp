<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>고객 조회</title>
</head>
<body>
<table class="list">
	<tr><th>고객번호</th><th>고객명</th><th>생년월일</th><th>성별</th></tr>
	<c:forEach var="c" items="${custList}">
	<tr><td><c:out value="${c.custNo}"/></td><td><c:out value="${c.custNm}"/></td><td><c:out value="${c.birthDt}"/></td><td><c:out value="${c.sexCd}"/></td></tr>
	</c:forEach>
</table>
</body>
</html>
