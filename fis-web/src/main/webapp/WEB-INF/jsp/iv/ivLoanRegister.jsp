<%--
	대출자산 등록/수정 (TB_IV_LOAN)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ivLoanVO.loanNo ? '등록' : '수정'}"/>
<title>대출자산 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/iv/ivLoanList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/iv/deleteIvLoan.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.loanNo.value == "") {
			alert("대출번호을(를) 입력하세요.");
			frm.loanNo.focus();
			return false;
		}
		if (frm.borrowerNm.value == "") {
			alert("차주명을(를) 입력하세요.");
			frm.borrowerNm.focus();
			return false;
		}
		if (frm.execDt.value != "" && !/^\d{8}$/.test(frm.execDt.value)) {
			alert("실행일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.execDt.focus();
			return false;
		}
		if (frm.expireDt.value != "" && !/^\d{8}$/.test(frm.expireDt.value)) {
			alert("만기일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.expireDt.focus();
			return false;
		}
		if (frm.loanAmt.value != "" && isNaN(frm.loanAmt.value.replace(/,/g, ""))) {
			alert("대출금액은(는) 숫자만 입력 가능합니다.");
			frm.loanAmt.focus();
			return false;
		}
		if (frm.balanceAmt.value != "" && isNaN(frm.balanceAmt.value.replace(/,/g, ""))) {
			alert("잔액금액은(는) 숫자만 입력 가능합니다.");
			frm.balanceAmt.focus();
			return false;
		}
		if (frm.intRate.value != "" && isNaN(frm.intRate.value.replace(/,/g, ""))) {
			alert("이율은(는) 숫자만 입력 가능합니다.");
			frm.intRate.focus();
			return false;
		}
		if (frm.collateralAmt.value != "" && isNaN(frm.collateralAmt.value.replace(/,/g, ""))) {
			alert("담보금액은(는) 숫자만 입력 가능합니다.");
			frm.collateralAmt.focus();
			return false;
		}
		if (frm.overdueDays.value != "" && isNaN(frm.overdueDays.value.replace(/,/g, ""))) {
			alert("연체일수은(는) 숫자만 입력 가능합니다.");
			frm.overdueDays.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/iv/addIvLoan.do' : '/iv/updateIvLoan.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ivLoanVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					대출자산 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="loanNo">대출번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="loanNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="loanNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="loanNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="borrowerNm">차주명</label></td>
					<td class="tbtd_content">
						<form:input path="borrowerNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="borrowerNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="loanTypeCd">대출유형</label></td>
					<td class="tbtd_content">
						<form:input path="loanTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="loanTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="execDt">실행일자</label></td>
					<td class="tbtd_content">
						<form:input path="execDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="execDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expireDt">만기일자</label></td>
					<td class="tbtd_content">
						<form:input path="expireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="expireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="loanAmt">대출금액</label></td>
					<td class="tbtd_content">
						<form:input path="loanAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="loanAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="balanceAmt">잔액금액</label></td>
					<td class="tbtd_content">
						<form:input path="balanceAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="balanceAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="intRate">이율</label></td>
					<td class="tbtd_content">
						<form:input path="intRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="intRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="collateralAmt">담보금액</label></td>
					<td class="tbtd_content">
						<form:input path="collateralAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="collateralAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="overdueDays">연체일수</label></td>
					<td class="tbtd_content">
						<form:input path="overdueDays" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="overdueDays" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="refixYn">금리재산정여부</label></td>
					<td class="tbtd_content">
						<form:select path="refixYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="refixYn" />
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
					<td class="tbtd_content"><c:out value="${ivLoanVO.regId}"/> / <c:out value="${ivLoanVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ivLoanVO.updId}"/> / <c:out value="${ivLoanVO.updDt}"/></td>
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
