<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>청약 입력</title>
<script type="text/javascript" src="<c:url value='/js/jquery-1.12.4.min.js'/>"></script>
<script type="text/javascript">
	function fn_calc() {
		var f = document.contForm;
		$.post("<c:url value='/nb/contract.do'/>", {
			cmd: "calcPremium", prodCd: f.prodCd.value, sexCd: f.sexCd.value, birthDt: f.birthDt.value,
			contDt: f.contDt.value, sumAssured: f.sumAssured.value, payCycleCd: f.payCycleCd.value,
			payTermYy: f.payTermYy.value, insTermYy: f.insTermYy.value, channelCd: f.channelCd.value
		}, function (res) {
			f.premium.value = res.finalPremium;
			document.getElementById("calcMsg").innerText = "보험나이 " + res.insAge + "세 / " + res.msg;
		}, "json");
	}
</script>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>청약 <c:out value="${mode == 'regist' ? '등록' : '수정'}"/></li></ul></div>
	<c:if test="${not empty message}"><div class="msg"><c:out value="${message}"/></div></c:if>
	<form name="contForm" method="post" action="<c:url value='/nb/contract.do'/>">
		<input type="hidden" name="cmd" value="<c:out value='${mode}'/>"/>
		<input type="hidden" name="contNo" value="<c:out value='${contract.contNo}'/>"/>
		<table class="detail">
			<tr><th>상품코드</th><td><input type="text" name="prodCd" value="<c:out value='${contract.prodCd}'/>"/></td>
				<th>청약일</th><td><input type="text" name="contDt" value="<c:out value='${contract.contDt}'/>"/></td></tr>
			<tr><th>피보험자명</th><td><input type="text" name="insuredNm" value="<c:out value='${contract.insuredNm}'/>"/></td>
				<th>주민번호</th><td><input type="text" name="juminNo" value="<c:out value='${contract.juminNo}'/>"/></td></tr>
			<tr><th>생년월일</th><td><input type="text" name="birthDt" value="<c:out value='${contract.birthDt}'/>"/></td>
				<th>성별</th><td><input type="text" name="sexCd" value="<c:out value='${contract.sexCd}'/>"/></td></tr>
			<tr><th>직업코드</th><td><input type="text" name="jobCd" value="<c:out value='${contract.jobCd}'/>"/></td>
				<th>키/몸무게</th><td><input type="text" name="heightCm" size="4" value="<c:out value='${contract.heightCm}'/>"/> / <input type="text" name="weightKg" size="4" value="<c:out value='${contract.weightKg}'/>"/></td></tr>
			<tr><th>가입금액</th><td><input type="text" name="sumAssured" value="<c:out value='${contract.sumAssured}'/>"/></td>
				<th>보험료</th><td><input type="text" name="premium" value="<c:out value='${contract.premium}'/>" readonly="readonly"/> <a href="javascript:fn_calc();">계산</a> <span id="calcMsg"></span></td></tr>
			<tr><th>납입주기</th><td><input type="text" name="payCycleCd" value="<c:out value='${contract.payCycleCd}'/>"/></td>
				<th>납입/보험기간</th><td><input type="text" name="payTermYy" size="3" value="<c:out value='${contract.payTermYy}'/>"/> / <input type="text" name="insTermYy" size="3" value="<c:out value='${contract.insTermYy}'/>"/></td></tr>
			<tr><th>채널</th><td><input type="text" name="channelCd" value="<c:out value='${contract.channelCd}'/>"/></td>
				<th>설계사/지점</th><td><input type="text" name="agentCd" value="<c:out value='${contract.agentCd}'/>"/> / <input type="text" name="branchCd" value="<c:out value='${contract.branchCd}'/>"/></td></tr>
		</table>
		<input type="submit" value="저장" class="btn"/>
	</form>
</div>
</body>
</html>
