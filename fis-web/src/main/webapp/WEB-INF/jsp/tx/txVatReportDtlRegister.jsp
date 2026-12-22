<%--
	부가세신고 상세 등록/수정 (TB_TX_VAT_REPORT_DTL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty txVatReportDtlVO.vatReportNo ? '등록' : '수정'}"/>
<title>부가세신고 상세 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/tx/txVatReportDtlList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/tx/deleteTxVatReportDtl.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.vatReportNo.value == "") {
			alert("신고번호을(를) 입력하세요.");
			frm.vatReportNo.focus();
			return false;
		}
		if (frm.dtlSeq.value == "") {
			alert("상세순번을(를) 입력하세요.");
			frm.dtlSeq.focus();
			return false;
		}
		if (frm.dtlSeq.value != "" && isNaN(frm.dtlSeq.value.replace(/,/g, ""))) {
			alert("상세순번은(는) 숫자만 입력 가능합니다.");
			frm.dtlSeq.focus();
			return false;
		}
		if (frm.taxOfficeNm.value == "") {
			alert("관할세무서명을(를) 입력하세요.");
			frm.taxOfficeNm.focus();
			return false;
		}
		if (frm.salesAmt.value != "" && isNaN(frm.salesAmt.value.replace(/,/g, ""))) {
			alert("매출금액은(는) 숫자만 입력 가능합니다.");
			frm.salesAmt.focus();
			return false;
		}
		if (frm.itemQty.value != "" && isNaN(frm.itemQty.value.replace(/,/g, ""))) {
			alert("수량은(는) 숫자만 입력 가능합니다.");
			frm.itemQty.focus();
			return false;
		}
		if (frm.unitAmt.value != "" && isNaN(frm.unitAmt.value.replace(/,/g, ""))) {
			alert("단위금액은(는) 숫자만 입력 가능합니다.");
			frm.unitAmt.focus();
			return false;
		}
		if (frm.dtlAmt.value != "" && isNaN(frm.dtlAmt.value.replace(/,/g, ""))) {
			alert("상세금액은(는) 숫자만 입력 가능합니다.");
			frm.dtlAmt.focus();
			return false;
		}
		if (frm.sortOrdr.value != "" && isNaN(frm.sortOrdr.value.replace(/,/g, ""))) {
			alert("정렬순서은(는) 숫자만 입력 가능합니다.");
			frm.sortOrdr.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/tx/addTxVatReportDtl.do' : '/tx/updateTxVatReportDtl.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="txVatReportDtlVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					부가세신고 상세 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="dtlSeq">상세순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="dtlSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="dtlSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="dtlSeq" />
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
					<td class="tbtd_caption"><label for="salesAmt">매출금액</label></td>
					<td class="tbtd_content">
						<form:input path="salesAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="salesAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="itemCd">항목코드</label></td>
					<td class="tbtd_content">
						<form:input path="itemCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="itemCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="itemNm">항목명</label></td>
					<td class="tbtd_content">
						<form:input path="itemNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="itemNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="itemTypeCd">항목유형</label></td>
					<td class="tbtd_content">
						<form:input path="itemTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="itemTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="itemQty">수량</label></td>
					<td class="tbtd_content">
						<form:input path="itemQty" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="itemQty" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unitAmt">단위금액</label></td>
					<td class="tbtd_content">
						<form:input path="unitAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="unitAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dtlAmt">상세금액</label></td>
					<td class="tbtd_content">
						<form:input path="dtlAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="dtlAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mgmtNo">관리번호</label></td>
					<td class="tbtd_content">
						<form:input path="mgmtNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="mgmtNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sortOrdr">정렬순서</label></td>
					<td class="tbtd_content">
						<form:input path="sortOrdr" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="sortOrdr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dtlRmkCn">상세비고</label></td>
					<td class="tbtd_content">
						<form:textarea path="dtlRmkCn" rows="5" cols="58" />
						&nbsp;<form:errors path="dtlRmkCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${txVatReportDtlVO.regId}"/> / <c:out value="${txVatReportDtlVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${txVatReportDtlVO.updId}"/> / <c:out value="${txVatReportDtlVO.updDt}"/></td>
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
