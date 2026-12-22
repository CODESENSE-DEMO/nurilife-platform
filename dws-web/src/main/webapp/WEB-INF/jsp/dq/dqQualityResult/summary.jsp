<%--
	품질점검결과 현황 (TB_DQ_QUALITY_RESULT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>품질점검결과 현황</title>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>품질점검결과 상태별 현황</li></ul></div>
	<form name="searchForm" method="get" action="<c:url value='/dq/dqQualityResult/summary.do'/>">
		<label for="searchStartDt">점검일자</label>
		<input type="text" id="searchStartDt" name="searchStartDt" maxlength="8" class="txt" value="<c:out value='${searchVO.searchStartDt}'/>"/> ~
		<input type="text" id="searchEndDt" name="searchEndDt" maxlength="8" class="txt" value="<c:out value='${searchVO.searchEndDt}'/>"/>
		<input type="submit" value="조회" class="btn"/>
	</form>
	<div id="table">
		<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="품질점검결과 상태별 현황">
			<tr><th>상태</th><th>건수</th><th>금액</th><th>최초일자</th><th>최종일자</th></tr>
			<c:set var="totCnt" value="0"/>
			<c:forEach var="row" items="${summaryList}">
			<c:set var="totCnt" value="${totCnt + row.cnt}"/>
			<tr>
				<td class="listtd"><c:out value="${stateNames[row.statCd]}"/></td>
				<td class="listtd"><fmt:formatNumber value="${row.cnt}" pattern="#,##0"/></td>
				<td class="listtd"><fmt:formatNumber value="${row.amt}" pattern="#,##0"/></td>
				<td class="listtd"><c:out value="${row.minDt}"/></td>
				<td class="listtd"><c:out value="${row.maxDt}"/></td>
			</tr>
			</c:forEach>
			<tr><th>합계</th><th><fmt:formatNumber value="${totCnt}" pattern="#,##0"/></th><th colspan="3">&nbsp;</th></tr>
		</table>
	</div>
</div>
</body>
</html>
