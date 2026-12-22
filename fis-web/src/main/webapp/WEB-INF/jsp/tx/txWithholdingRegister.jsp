<%--
	원천세 등록/수정 (TB_TX_WITHHOLDING)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty txWithholdingVO.withholdNo ? '등록' : '수정'}"/>
<title>원천세 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/tx/txWithholdingList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/tx/deleteTxWithholding.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.withholdNo.value == "") {
			alert("원천번호을(를) 입력하세요.");
			frm.withholdNo.focus();
			return false;
		}
		if (frm.payYm.value == "") {
			alert("지급년월을(를) 입력하세요.");
			frm.payYm.focus();
			return false;
		}
		if (frm.incomeAmt.value != "" && isNaN(frm.incomeAmt.value.replace(/,/g, ""))) {
			alert("지급소득금액은(는) 숫자만 입력 가능합니다.");
			frm.incomeAmt.focus();
			return false;
		}
		if (frm.taxRate.value != "" && isNaN(frm.taxRate.value.replace(/,/g, ""))) {
			alert("세율은(는) 숫자만 입력 가능합니다.");
			frm.taxRate.focus();
			return false;
		}
		if (frm.incomeTaxAmt.value != "" && isNaN(frm.incomeTaxAmt.value.replace(/,/g, ""))) {
			alert("소득세금액은(는) 숫자만 입력 가능합니다.");
			frm.incomeTaxAmt.focus();
			return false;
		}
		if (frm.localTaxAmt.value != "" && isNaN(frm.localTaxAmt.value.replace(/,/g, ""))) {
			alert("지방소득세금액은(는) 숫자만 입력 가능합니다.");
			frm.localTaxAmt.focus();
			return false;
		}
		if (frm.reportDt.value != "" && !/^\d{8}$/.test(frm.reportDt.value)) {
			alert("신고일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reportDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/tx/addTxWithholding.do' : '/tx/updateTxWithholding.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="txWithholdingVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					원천세 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="withholdNo">원천번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="withholdNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="withholdNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="withholdNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payYm">지급년월</label></td>
					<td class="tbtd_content">
						<form:input path="payYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="payYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="incomeTypeCd">소득구분</label></td>
					<td class="tbtd_content">
						<form:input path="incomeTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="incomeTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="earnerNo">소득자번호</label></td>
					<td class="tbtd_content">
						<form:input path="earnerNo" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="earnerNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="earnerNm">소득자명</label></td>
					<td class="tbtd_content">
						<form:input path="earnerNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="earnerNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="incomeAmt">지급소득금액</label></td>
					<td class="tbtd_content">
						<form:input path="incomeAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="incomeAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxRate">세율</label></td>
					<td class="tbtd_content">
						<form:input path="taxRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="taxRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="incomeTaxAmt">소득세금액</label></td>
					<td class="tbtd_content">
						<form:input path="incomeTaxAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="incomeTaxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="localTaxAmt">지방소득세금액</label></td>
					<td class="tbtd_content">
						<form:input path="localTaxAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="localTaxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reportDt">신고일자</label></td>
					<td class="tbtd_content">
						<form:input path="reportDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="reportDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="residentYn">거주자여부</label></td>
					<td class="tbtd_content">
						<form:select path="residentYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="residentYn" />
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
					<td class="tbtd_content"><c:out value="${txWithholdingVO.regId}"/> / <c:out value="${txWithholdingVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${txWithholdingVO.updId}"/> / <c:out value="${txWithholdingVO.updDt}"/></td>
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
