<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>보험금 지급 계산</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>보험금 지급 계산 - <c:out value="${claimNo}"/></li></ul></div>
	<c:if test="${not empty total}"><div class="msg">지급 결정 금액 : <fmt:formatNumber value="${total}"/>원</div></c:if>
	<table class="list">
		<tr><th>특약</th><th>지급액</th><th>공제액</th><th>사유</th></tr>
		<c:forEach var="r" items="${resultList}">
		<tr><td><c:out value="${r.riderCd}"/> <c:out value="${r.riderNm}"/></td><td class="num"><fmt:formatNumber value="${r.payAmt}"/></td>
			<td class="num"><fmt:formatNumber value="${r.deductAmt}"/></td><td><c:out value="${r.reason}"/></td></tr>
		</c:forEach>
	</table>
	<a href="<c:url value='/cl/claimPay/pay.do?claimNo=${claimNo}'/>" class="btn">지급 결정</a>
</div>
</body>
</html>
