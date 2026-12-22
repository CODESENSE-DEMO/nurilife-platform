<%--
	세금계산서 등록/수정 (TB_TX_TAX_INVOICE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty txTaxInvoiceVO.invoiceNo ? '등록' : '수정'}"/>
<title>세금계산서 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/tx/txTaxInvoiceList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/tx/deleteTxTaxInvoice.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.invoiceNo.value == "") {
			alert("계산서번호을(를) 입력하세요.");
			frm.invoiceNo.focus();
			return false;
		}
		if (frm.writeDt.value != "" && !/^\d{8}$/.test(frm.writeDt.value)) {
			alert("작성일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.writeDt.focus();
			return false;
		}
		if (frm.sendDt.value != "" && !/^\d{8}$/.test(frm.sendDt.value)) {
			alert("전송일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.sendDt.focus();
			return false;
		}
		if (frm.supplierBizNo.value == "") {
			alert("공급자사업자번호을(를) 입력하세요.");
			frm.supplierBizNo.focus();
			return false;
		}
		if (frm.supplyAmt.value != "" && isNaN(frm.supplyAmt.value.replace(/,/g, ""))) {
			alert("공급금액은(는) 숫자만 입력 가능합니다.");
			frm.supplyAmt.focus();
			return false;
		}
		if (frm.taxAmt.value != "" && isNaN(frm.taxAmt.value.replace(/,/g, ""))) {
			alert("세액금액은(는) 숫자만 입력 가능합니다.");
			frm.taxAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/tx/addTxTaxInvoice.do' : '/tx/updateTxTaxInvoice.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="txTaxInvoiceVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					세금계산서 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="invoiceNo">계산서번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="invoiceNo" cssClass="essentiality" maxlength="24" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="invoiceNo" cssClass="txt" maxlength="24" />
						</c:if>
						&nbsp;<form:errors path="invoiceNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="writeDt">작성일자</label></td>
					<td class="tbtd_content">
						<form:input path="writeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="writeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sendDt">전송일자</label></td>
					<td class="tbtd_content">
						<form:input path="sendDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="sendDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="supplierBizNo">공급자사업자번호</label></td>
					<td class="tbtd_content">
						<form:input path="supplierBizNo" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="supplierBizNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="buyerBizNo">매입자사업자번호</label></td>
					<td class="tbtd_content">
						<form:input path="buyerBizNo" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="buyerBizNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="buyerNm">매입자명</label></td>
					<td class="tbtd_content">
						<form:input path="buyerNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="buyerNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="supplyAmt">공급금액</label></td>
					<td class="tbtd_content">
						<form:input path="supplyAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="supplyAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxAmt">세액금액</label></td>
					<td class="tbtd_content">
						<form:input path="taxAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="taxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="invoiceTypeCd">계산서유형</label></td>
					<td class="tbtd_content">
						<form:input path="invoiceTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="invoiceTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ntsAprvNo">국세청승인번호</label></td>
					<td class="tbtd_content">
						<form:input path="ntsAprvNo" maxlength="24" cssClass="txt"/>
						&nbsp;<form:errors path="ntsAprvNo" />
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
					<td class="tbtd_content"><c:out value="${txTaxInvoiceVO.regId}"/> / <c:out value="${txTaxInvoiceVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${txTaxInvoiceVO.updId}"/> / <c:out value="${txTaxInvoiceVO.updDt}"/></td>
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
