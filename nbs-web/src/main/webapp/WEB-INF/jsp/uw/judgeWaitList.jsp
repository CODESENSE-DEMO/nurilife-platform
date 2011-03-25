<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>심사 대기 목록</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>심사 대기 목록</li></ul></div>
	<table class="list">
		<tr><th>청약번호</th><th>상품</th><th>피보험자</th><th>가입금액</th><th>청약일</th><th>상태</th><th>심사결과</th></tr>
		<c:forEach var="r" items="${resultList}">
		<tr>
			<td><a href="<c:url value='/nb/contract.do?cmd=detail&contNo=${r.contNo}'/>"><c:out value="${r.contNo}"/></a></td>
			<td><c:out value="${r.prodNm}"/></td><td><c:out value="${r.insuredNm}"/></td>
			<td class="num"><fmt:formatNumber value="${r.sumAssured}"/></td><td><c:out value="${r.contDt}"/></td>
			<td><c:out value="${r.statCd}"/></td><td><c:out value="${r.uwResultCd}"/></td>
		</tr>
		</c:forEach>
	</table>
</div>
</body>
</html>
