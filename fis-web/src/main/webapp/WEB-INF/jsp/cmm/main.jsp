<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>FIS 메인</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<h2>누리생명 회계·결산시스템</h2>
	<p><c:out value="${sessionScope.loginVO.userNm}"/>님 환영합니다.</p>
</div>
</body>
</html>
