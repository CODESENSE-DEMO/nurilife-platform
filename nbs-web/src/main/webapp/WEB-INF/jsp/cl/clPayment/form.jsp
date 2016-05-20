<%--
	보험금지급 등록/수정 (TB_CL_PAYMENT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty clPaymentVO.claimNo ? '등록' : '수정'}"/>
<title>보험금지급 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cl/clPayment/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cl/clPayment/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.claimNo.value == "") {
			alert("청구번호을(를) 입력하세요.");
			frm.claimNo.focus();
			return false;
		}
		if (frm.paySeq.value == "") {
			alert("지급순번을(를) 입력하세요.");
			frm.paySeq.focus();
			return false;
		}
		if (frm.paySeq.value != "" && isNaN(frm.paySeq.value.replace(/,/g, ""))) {
			alert("지급순번은(는) 숫자만 입력 가능합니다.");
			frm.paySeq.focus();
			return false;
		}
		if (frm.riderCd.value == "") {
			alert("지급특약을(를) 입력하세요.");
			frm.riderCd.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("지급금액은(는) 숫자만 입력 가능합니다.");
			frm.payAmt.focus();
			return false;
		}
		if (frm.deductAmt.value != "" && isNaN(frm.deductAmt.value.replace(/,/g, ""))) {
			alert("공제금액은(는) 숫자만 입력 가능합니다.");
			frm.deductAmt.focus();
			return false;
		}
		if (frm.payDt.value != "" && !/^\d{8}$/.test(frm.payDt.value)) {
			alert("지급일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.payDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cl/clPayment/regist.do' : '/cl/clPayment/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="clPaymentVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험금지급 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="claimNo">청구번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="claimNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="claimNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="claimNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="paySeq">지급순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="paySeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="paySeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="paySeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="riderCd">지급특약</label></td>
					<td class="tbtd_content">
						<form:input path="riderCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="riderCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTypeCd">지급유형</label></td>
					<td class="tbtd_content">
						<form:input path="payTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">지급금액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deductAmt">공제금액</label></td>
					<td class="tbtd_content">
						<form:input path="deductAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="deductAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDt">지급일</label></td>
					<td class="tbtd_content">
						<form:input path="payDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDt" />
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
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${clPaymentVO.regId}"/> / <c:out value="${clPaymentVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${clPaymentVO.updId}"/> / <c:out value="${clPaymentVO.updDt}"/></td>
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
