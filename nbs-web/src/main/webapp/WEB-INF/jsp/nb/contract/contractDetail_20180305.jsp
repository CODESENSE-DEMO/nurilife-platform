<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>청약 상세</title>
<script type="text/javascript">
	function fn_cmd(cmd, confirmMsg) {
		if (confirmMsg && !confirm(confirmMsg)) {
			return;
		}
		document.cmdForm.cmd.value = cmd;
		document.cmdForm.submit();
	}
</script>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>청약 상세 - <c:out value="${contract.contNo}"/></li></ul></div>
	<c:if test="${not empty message}">
	<div class="msg"><c:out value="${message}"/></div>
	</c:if>
	<table class="detail">
		<tr><th>상품</th><td><c:out value="${contract.prodCd}"/></td><th>상태</th><td><c:out value="${contract.statCd}"/></td></tr>
		<tr><th>피보험자</th><td><c:out value="${contract.insuredNm}"/></td><th>주민번호</th><td><c:out value="${contract.juminNo}"/></td></tr>
		<tr><th>생년월일/성별</th><td><c:out value="${contract.birthDt}"/> / <c:out value="${contract.sexCd}"/></td><th>직업등급</th><td><c:out value="${contract.jobGrade}"/></td></tr>
		<tr><th>키/몸무게</th><td><c:out value="${contract.heightCm}"/>cm / <c:out value="${contract.weightKg}"/>kg</td><th>흡연</th><td><c:out value="${contract.smokeYn}"/></td></tr>
		<tr><th>가입금액</th><td><fmt:formatNumber value="${contract.sumAssured}"/></td><th>보험료</th><td><fmt:formatNumber value="${contract.premium}"/></td></tr>
		<tr><th>청약일</th><td><c:out value="${contract.contDt}"/></td><th>심사결과/등급/할증</th><td><c:out value="${contract.uwResultCd}"/> / <c:out value="${contract.uwGradeCd}"/> / <c:out value="${contract.extraRate}"/>%</td></tr>
	</table>

	<h4>특약</h4>
	<table class="list">
		<tr><th>순번</th><th>특약</th><th>유형</th><th>가입금액</th><th>보험료</th></tr>
		<c:forEach var="r" items="${riderList}">
		<tr><td><c:out value="${r.riderSeq}"/></td><td><c:out value="${r.riderNm}"/></td><td><c:out value="${r.riderTypeCd}"/></td>
			<td class="num"><fmt:formatNumber value="${r.riderSumAssured}"/></td><td class="num"><fmt:formatNumber value="${r.riderPremium}"/></td></tr>
		</c:forEach>
	</table>

	<h4>고지사항</h4>
	<table class="list">
		<tr><th>항목</th><th>해당</th><th>질병코드</th><th>질병명</th><th>진단일</th><th>입원일수</th><th>수술</th><th>투약</th></tr>
		<c:forEach var="d" items="${discList}">
		<tr><td><c:out value="${d.discItemCd}"/></td><td><c:out value="${d.answerYn}"/></td><td><c:out value="${d.diseaseCd}"/></td>
			<td><c:out value="${d.diseaseNm}"/></td><td><c:out value="${d.diagDt}"/></td><td><c:out value="${d.hospitalDays}"/></td>
			<td><c:out value="${d.surgeryYn}"/></td><td><c:out value="${d.medicineYn}"/></td></tr>
		</c:forEach>
	</table>

	<h4>상태이력</h4>
	<table class="list">
		<tr><th>순번</th><th>변경전</th><th>변경후</th><th>사유</th><th>처리자</th><th>일시</th></tr>
		<c:forEach var="h" items="${statHistList}">
		<tr><td><c:out value="${h.histSeq}"/></td><td><c:out value="${h.befStatCd}"/></td><td><c:out value="${h.aftStatCd}"/></td>
			<td><c:out value="${h.chgReasonCn}"/></td><td><c:out value="${h.chgUserId}"/></td><td><c:out value="${h.chgDt}"/></td></tr>
		</c:forEach>
	</table>

	<form name="cmdForm" method="post" action="<c:url value='/nb/contract.do'/>">
		<input type="hidden" name="cmd"/>
		<input type="hidden" name="contNo" value="<c:out value='${contract.contNo}'/>"/>
		<input type="text" name="reason" placeholder="사유" size="30"/>
		<a href="javascript:fn_cmd('simulate');" class="btn">심사 미리보기</a>
		<a href="javascript:fn_cmd('judge', '자동심사를 실행하시겠습니까?');" class="btn">자동심사</a>
		<a href="javascript:fn_cmd('approve', '승인하시겠습니까?');" class="btn">승인</a>
		<a href="javascript:fn_cmd('approveUw', '심사 승인하시겠습니까?');" class="btn">심사역 승인</a>
		<a href="javascript:fn_cmd('reject', '거절하시겠습니까?');" class="btn">거절</a>
		<a href="javascript:fn_cmd('withdraw', '청약철회 하시겠습니까?');" class="btn">청약철회</a>
		<a href="javascript:fn_cmd('recalc');" class="btn">보험료 재계산</a>
		<a href="<c:url value='/nb/contract.do?cmd=list'/>" class="btn">목록</a>
	</form>
</div>
</body>
</html>
