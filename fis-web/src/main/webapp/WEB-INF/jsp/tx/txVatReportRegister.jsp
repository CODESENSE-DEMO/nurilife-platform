<%--
	부가세신고 등록/수정 (TB_TX_VAT_REPORT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty txVatReportVO.vatReportNo ? '등록' : '수정'}"/>
<title>부가세신고 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/tx/txVatReportList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/tx/deleteTxVatReport.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.vatReportNo.value == "") {
			alert("신고번호을(를) 입력하세요.");
			frm.vatReportNo.focus();
			return false;
		}
		if (frm.vatYy.value == "") {
			alert("신고연도을(를) 입력하세요.");
			frm.vatYy.focus();
			return false;
		}
		if (frm.reportDt.value != "" && !/^\d{8}$/.test(frm.reportDt.value)) {
			alert("신고일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reportDt.focus();
			return false;
		}
		if (frm.salesAmt.value != "" && isNaN(frm.salesAmt.value.replace(/,/g, ""))) {
			alert("매출금액은(는) 숫자만 입력 가능합니다.");
			frm.salesAmt.focus();
			return false;
		}
		if (frm.purchaseAmt.value != "" && isNaN(frm.purchaseAmt.value.replace(/,/g, ""))) {
			alert("매입금액은(는) 숫자만 입력 가능합니다.");
			frm.purchaseAmt.focus();
			return false;
		}
		if (frm.salesTaxAmt.value != "" && isNaN(frm.salesTaxAmt.value.replace(/,/g, ""))) {
			alert("매출세액금액은(는) 숫자만 입력 가능합니다.");
			frm.salesTaxAmt.focus();
			return false;
		}
		if (frm.purchaseTaxAmt.value != "" && isNaN(frm.purchaseTaxAmt.value.replace(/,/g, ""))) {
			alert("매입세액금액은(는) 숫자만 입력 가능합니다.");
			frm.purchaseTaxAmt.focus();
			return false;
		}
		if (frm.payTaxAmt.value != "" && isNaN(frm.payTaxAmt.value.replace(/,/g, ""))) {
			alert("납부세액금액은(는) 숫자만 입력 가능합니다.");
			frm.payTaxAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/tx/addTxVatReport.do' : '/tx/updateTxVatReport.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="txVatReportVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					부가세신고 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="vatReportNo">신고번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="vatReportNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="vatReportNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="vatReportNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="vatYy">신고연도</label></td>
					<td class="tbtd_content">
						<form:input path="vatYy" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="vatYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="vatTermCd">신고기수</label></td>
					<td class="tbtd_content">
						<form:input path="vatTermCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="vatTermCd" />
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
					<td class="tbtd_caption"><label for="salesAmt">매출금액</label></td>
					<td class="tbtd_content">
						<form:input path="salesAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="salesAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purchaseAmt">매입금액</label></td>
					<td class="tbtd_content">
						<form:input path="purchaseAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="purchaseAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="salesTaxAmt">매출세액금액</label></td>
					<td class="tbtd_content">
						<form:input path="salesTaxAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="salesTaxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purchaseTaxAmt">매입세액금액</label></td>
					<td class="tbtd_content">
						<form:input path="purchaseTaxAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="purchaseTaxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTaxAmt">납부세액금액</label></td>
					<td class="tbtd_content">
						<form:input path="payTaxAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="payTaxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxOfficeNm">관할세무서명</label></td>
					<td class="tbtd_content">
						<form:input path="taxOfficeNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="taxOfficeNm" />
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
					<td class="tbtd_content"><c:out value="${txVatReportVO.regId}"/> / <c:out value="${txVatReportVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${txVatReportVO.updId}"/> / <c:out value="${txVatReportVO.updDt}"/></td>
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
