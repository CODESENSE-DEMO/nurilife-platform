<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>청약 목록</title>
<script type="text/javascript">
	function fn_search() {
		document.searchForm.cmd.value = "search";
		document.searchForm.submit();
	}
	function fn_detail(contNo) {
		location.href = "<c:url value='/nb/contract.do'/>?cmd=detail&contNo=" + contNo;
	}
	function fn_regist() {
		location.href = "<c:url value='/nb/contract.do'/>?cmd=registForm";
	}
</script>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>청약 목록 / 통합조회</li></ul></div>
	<form name="searchForm" method="post" action="<c:url value='/nb/contract.do'/>">
		<input type="hidden" name="cmd" value="search"/>
		<table class="search">
			<tr>
				<th>피보험자명</th><td><input type="text" name="insuredNm" value="<c:out value='${param.insuredNm}'/>"/></td>
				<th>상품코드</th><td><input type="text" name="prodCd" value="<c:out value='${param.prodCd}'/>" size="6"/></td>
				<th>상태</th>
				<td>
					<select name="statCd">
						<option value="">전체</option>
						<option value="10">접수</option><option value="20">심사중</option><option value="30">심사완료</option>
						<option value="40">성립</option><option value="50">반송</option><option value="60">청약철회</option><option value="90">거절</option>
					</select>
				</td>
			</tr>
			<tr>
				<th>청약일</th><td colspan="3"><input type="text" name="fromDt" size="8"/> ~ <input type="text" name="toDt" size="8"/></td>
				<th>설계사</th><td><input type="text" name="agentCd" size="8"/></td>
			</tr>
		</table>
		<a href="javascript:fn_search();" class="btn">조회</a>
		<a href="javascript:fn_regist();" class="btn">청약 등록</a>
	</form>
	<p>총 <c:out value="${totCnt}"/>건</p>
	<table class="list">
		<tr><th>청약번호</th><th>상품</th><th>피보험자</th><th>가입금액</th><th>청약일</th><th>상태</th><th>심사결과</th><th>설계사</th></tr>
		<c:forEach var="r" items="${resultList}">
		<tr>
			<td><a href="javascript:fn_detail('<c:out value="${r.contNo}"/>');"><c:out value="${r.contNo}"/></a></td>
			<td><c:out value="${r.prodCd}"/> <c:out value="${r.prodNm}"/></td>
			<td><c:out value="${r.insuredNm}"/></td>
			<td class="num"><fmt:formatNumber value="${r.sumAssured}"/></td>
			<td><c:out value="${r.contDt}"/></td>
			<td><c:out value="${r.statCd}"/></td>
			<td><c:out value="${r.uwResultCd}"/></td>
			<td><c:out value="${r.agentCd}"/></td>
		</tr>
		</c:forEach>
	</table>
</div>
</body>
</html>
