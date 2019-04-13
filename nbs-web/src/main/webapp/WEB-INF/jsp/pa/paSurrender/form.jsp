<%--
	해약 등록/수정 (TB_PA_SURRENDER)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty paSurrenderVO.contNo ? '등록' : '수정'}"/>
<title>해약 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pa/paSurrender/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pa/paSurrender/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("증권번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.reqDt.value != "" && !/^\d{8}$/.test(frm.reqDt.value)) {
			alert("신청일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reqDt.focus();
			return false;
		}
		if (frm.surrenderDt.value != "" && !/^\d{8}$/.test(frm.surrenderDt.value)) {
			alert("해약일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.surrenderDt.focus();
			return false;
		}
		if (frm.reserveAmt.value != "" && isNaN(frm.reserveAmt.value.replace(/,/g, ""))) {
			alert("책임준비금은(는) 숫자만 입력 가능합니다.");
			frm.reserveAmt.focus();
			return false;
		}
		if (frm.deductAmt.value != "" && isNaN(frm.deductAmt.value.replace(/,/g, ""))) {
			alert("해약공제액은(는) 숫자만 입력 가능합니다.");
			frm.deductAmt.focus();
			return false;
		}
		if (frm.loanBalance.value != "" && isNaN(frm.loanBalance.value.replace(/,/g, ""))) {
			alert("약관대출잔액은(는) 숫자만 입력 가능합니다.");
			frm.loanBalance.focus();
			return false;
		}
		if (frm.unpaidPremium.value != "" && isNaN(frm.unpaidPremium.value.replace(/,/g, ""))) {
			alert("미납보험료은(는) 숫자만 입력 가능합니다.");
			frm.unpaidPremium.focus();
			return false;
		}
		if (frm.surrenderAmt.value != "" && isNaN(frm.surrenderAmt.value.replace(/,/g, ""))) {
			alert("해약환급금은(는) 숫자만 입력 가능합니다.");
			frm.surrenderAmt.focus();
			return false;
		}
		if (frm.taxAmt.value != "" && isNaN(frm.taxAmt.value.replace(/,/g, ""))) {
			alert("원천징수세액은(는) 숫자만 입력 가능합니다.");
			frm.taxAmt.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("실지급액은(는) 숫자만 입력 가능합니다.");
			frm.payAmt.focus();
			return false;
		}
		if (frm.bankCd.value == "") {
			alert("은행코드을(를) 입력하세요.");
			frm.bankCd.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pa/paSurrender/regist.do' : '/pa/paSurrender/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="paSurrenderVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					해약 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">증권번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reqDt">신청일</label></td>
					<td class="tbtd_content">
						<form:input path="reqDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="reqDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="surrenderDt">해약일</label></td>
					<td class="tbtd_content">
						<form:input path="surrenderDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="surrenderDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reserveAmt">책임준비금</label></td>
					<td class="tbtd_content">
						<form:input path="reserveAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="reserveAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deductAmt">해약공제액</label></td>
					<td class="tbtd_content">
						<form:input path="deductAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="deductAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="loanBalance">약관대출잔액</label></td>
					<td class="tbtd_content">
						<form:input path="loanBalance" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="loanBalance" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unpaidPremium">미납보험료</label></td>
					<td class="tbtd_content">
						<form:input path="unpaidPremium" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="unpaidPremium" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="surrenderAmt">해약환급금</label></td>
					<td class="tbtd_content">
						<form:input path="surrenderAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="surrenderAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxAmt">원천징수세액</label></td>
					<td class="tbtd_content">
						<form:input path="taxAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="taxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">실지급액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bankCd">은행코드</label></td>
					<td class="tbtd_content">
						<form:input path="bankCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="bankCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctNo">계좌번호</label></td>
					<td class="tbtd_content">
						<form:input path="acctNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="acctNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">처리상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${paSurrenderVO.regId}"/> / <c:out value="${paSurrenderVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${paSurrenderVO.updId}"/> / <c:out value="${paSurrenderVO.updDt}"/></td>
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
