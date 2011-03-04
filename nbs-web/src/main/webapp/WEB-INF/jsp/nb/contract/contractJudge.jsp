<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>심사 결과</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>심사 결과 <c:if test="${simulateYn == 'Y'}">(미리보기 - 저장 안 됨)</c:if> - <c:out value="${contNo}"/></li></ul></div>
	<c:if test="${not empty result.message}"><div class="msg"><c:out value="${result.message}"/></div></c:if>
	<table class="detail">
		<tr><th>심사결과</th><td><c:out value="${result.resultCd}"/></td><th>심사등급</th><td><c:out value="${result.gradeCd}"/></td></tr>
		<tr><th>할증률</th><td><c:out value="${result.extraRate}"/>%</td><th>자동심사</th><td><c:out value="${result.autoJudgeYn}"/></td></tr>
	</table>
	<h4>사유</h4>
	<ul><c:forEach var="r" items="${result.reasons}"><li>[<c:out value="${r[0]}"/>] <c:out value="${r[1]}"/></li></c:forEach></ul>
	<h4>부담보</h4>
	<ul><c:forEach var="x" items="${result.exclusions}"><li><c:out value="${x[1]}"/> <c:out value="${x[2]}"/>년 <c:out value="${x[3]}"/></li></c:forEach></ul>
	<h4>요청서류</h4>
	<ul><c:forEach var="d" items="${result.requiredDocs}"><li><c:out value="${d[0]}"/> <c:out value="${d[1]}"/></li></c:forEach></ul>
	<a href="<c:url value='/nb/contract.do?cmd=detail&contNo=${contNo}'/>" class="btn">청약 상세</a>
</div>
</body>
</html>
