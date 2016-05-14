<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>일마감 결과</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>일마감 결과</li></ul></div>
	<table class="detail">
		<c:forEach var="e" items="${summary}"><tr><th><c:out value="${e.key}"/></th><td><c:out value="${e.value}"/></td></tr></c:forEach>
	</table>
</div>
</body>
</html>
