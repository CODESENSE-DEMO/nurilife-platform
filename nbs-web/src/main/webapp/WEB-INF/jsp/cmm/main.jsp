<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>NBS 메인</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<h2>누리생명 신계약/심사 시스템</h2>
	<p><c:out value="${sessionScope.loginVO.userNm}"/>님 환영합니다. (<c:out value="${sessionScope.loginVO.branchCd}"/>)</p>
	<ul>
		<li><a href="<c:url value='/nb/contract.do?cmd=list'/>">청약 목록</a></li>
		<li><a href="<c:url value='/uw/judgeWaitList.do'/>">심사 대기 목록</a></li>
		<li><a href="<c:url value='/bt/runDailyClose.do'/>">일마감 배치 수동 실행</a></li>
	</ul>
</div>
</body>
</html>
