<%--
	해약환급금조회 등록/수정 (TB_MY_SIMULATION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty mySimulationVO.simulNo ? '등록' : '수정'}"/>
<title>해약환급금조회 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/my/mySimulation/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/my/mySimulation/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.simulNo.value == "") {
			alert("조회번호을(를) 입력하세요.");
			frm.simulNo.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("계약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.paidPremAmt.value != "" && isNaN(frm.paidPremAmt.value.replace(/,/g, ""))) {
			alert("기납입보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.paidPremAmt.focus();
			return false;
		}
		if (frm.reserveAmt.value != "" && isNaN(frm.reserveAmt.value.replace(/,/g, ""))) {
			alert("적립금액은(는) 숫자만 입력 가능합니다.");
			frm.reserveAmt.focus();
			return false;
		}
		if (frm.surrenderAmt.value != "" && isNaN(frm.surrenderAmt.value.replace(/,/g, ""))) {
			alert("해약환급금액은(는) 숫자만 입력 가능합니다.");
			frm.surrenderAmt.focus();
			return false;
		}
		if (frm.loanAmt.value != "" && isNaN(frm.loanAmt.value.replace(/,/g, ""))) {
			alert("대출원리금액은(는) 숫자만 입력 가능합니다.");
			frm.loanAmt.focus();
			return false;
		}
		if (frm.netAmt.value != "" && isNaN(frm.netAmt.value.replace(/,/g, ""))) {
			alert("실수령금액은(는) 숫자만 입력 가능합니다.");
			frm.netAmt.focus();
			return false;
		}
		if (frm.returnRate.value != "" && isNaN(frm.returnRate.value.replace(/,/g, ""))) {
			alert("환급률은(는) 숫자만 입력 가능합니다.");
			frm.returnRate.focus();
			return false;
		}
		return true;
	}

	/* 글 등록 function */
	function fn_egov_save() {
		frm = document.detailForm;
		if (!fn_egov_validate(frm)) {
			return;
		}
		if (!confirm("<c:out value='${registerFlag}'/>하시겠습니까?")) {
			return;
		}
		frm.action = "<c:url value="${registerFlag == '등록' ? '/my/mySimulation/regist.do' : '/my/mySimulation/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="mySimulationVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					해약환급금조회 <c:out value="${registerFlag}"/>
				</li>
			</ul>
		</div>
		<!-- // 타이틀 -->
		<div id="table">
			<table width="100%" border="1" cellpadding="0" cellspacing="0" style="bordercolor:#D3E2EC; bordercolordark:#FFFFFF; BORDER-TOP:#C2D0DB 2px solid; BORDER-LEFT:#ffffff 1px solid; BORDER-RIGHT:#ffffff 1px solid; BORDER-BOTTOM:#C2D0DB 1px solid; border-collapse: collapse;">
				<colgroup>
					<col width="150"/>
					<col width="?"/>
				</colgroup>
				<tr>
					<td class="tbtd_caption"><label for="simulNo">조회번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="simulNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="simulNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="simulNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">계약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNm">회원명</label></td>
					<td class="tbtd_content">
						<form:input path="memberNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="memberNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">기준일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="paidPremAmt">기납입보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="paidPremAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="paidPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reserveAmt">적립금액</label></td>
					<td class="tbtd_content">
						<form:input path="reserveAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="reserveAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="surrenderAmt">해약환급금액</label></td>
					<td class="tbtd_content">
						<form:input path="surrenderAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="surrenderAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="loanAmt">대출원리금액</label></td>
					<td class="tbtd_content">
						<form:input path="loanAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="loanAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="netAmt">실수령금액</label></td>
					<td class="tbtd_content">
						<form:input path="netAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="netAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="returnRate">환급률</label></td>
					<td class="tbtd_content">
						<form:input path="returnRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="returnRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="procUserId">처리자</label></td>
					<td class="tbtd_content">
						<form:input path="procUserId" maxlength="20" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="procUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rmkCn">비고</label></td>
					<td class="tbtd_content">
						<form:textarea path="rmkCn" rows="5" cols="58" />
						&nbsp;<form:errors path="rmkCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${mySimulationVO.regId}"/> / <c:out value="${mySimulationVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${mySimulationVO.updId}"/> / <c:out value="${mySimulationVO.updDt}"/></td>
				</tr>
				</c:if>
			</table>
		</div>
		<div id="sysbtn">
			<ul>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_selectList();">목록</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_save();"><c:out value='${registerFlag}'/></a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				<c:if test="${registerFlag == '수정'}">
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_delete();">삭제</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				</c:if>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:document.detailForm.reset();">취소</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
			</ul>
		</div>
	</div>
	<!-- 검색조건 유지 -->
	<input type="hidden" name="searchCondition" value="<c:out value='${searchVO.searchCondition}'/>"/>
	<input type="hidden" name="searchKeyword" value="<c:out value='${searchVO.searchKeyword}'/>"/>
	<input type="hidden" name="pageIndex" value="<c:out value='${searchVO.pageIndex}'/>"/>
</form:form>
</body>
</html>
