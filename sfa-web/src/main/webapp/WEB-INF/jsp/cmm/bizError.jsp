<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>처리할 수 없습니다</title>
</head>
<body>
<div id="content_pop">
	<h2>처리할 수 없습니다</h2>
	<ul>
		<c:forEach var="msg" items="${exception.messages}"><li><c:out value="${msg}"/></li></c:forEach>
	</ul>
	<p><a href="javascript:history.back();">이전 화면</a></p>
</div>
</body>
</html>
