<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>월간 상품별 실적</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>월간 상품별 실적 (<c:out value="${param.baseYm}"/>)</li></ul></div>
	<table class="list">
		<tr>
			<th><a href="?sortColumn=PROD_CD">상품</a></th><th>분류</th><th><a href="?sortColumn=NEW_CNT DESC">신계약</a></th>
			<th><a href="?sortColumn=NEW_PREM DESC">신계약보험료</a></th><th>유지</th><th>거절</th><th>철회</th><th>실효</th>
			<th><a href="?sortColumn=CLAIM_PAY_AMT DESC">보험금</a></th>
		</tr>
		<c:forEach var="r" items="${resultList}">
		<tr><td><c:out value="${r.prodCd}"/> <c:out value="${r.prodNm}"/></td><td><c:out value="${r.catNm}"/></td>
			<td class="num"><c:out value="${r.newCnt}"/></td><td class="num"><fmt:formatNumber value="${r.newPrem}"/></td>
			<td class="num"><c:out value="${r.inForceCnt}"/></td><td class="num"><c:out value="${r.rejectCnt}"/></td>
			<td class="num"><c:out value="${r.withdrawCnt}"/></td><td class="num"><c:out value="${r.lapseCnt}"/></td>
			<td class="num"><fmt:formatNumber value="${r.claimPayAmt}"/></td></tr>
		</c:forEach>
	</table>
</div>
</body>
</html>
