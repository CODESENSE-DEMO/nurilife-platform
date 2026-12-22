<%--
	회계전표 등록/수정 (TB_GL_SLIP)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty glSlipVO.slipNo ? '등록' : '수정'}"/>
<title>회계전표 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/gl/glSlipList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/gl/deleteGlSlip.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.slipNo.value == "") {
			alert("전표번호을(를) 입력하세요.");
			frm.slipNo.focus();
			return false;
		}
		if (frm.slipDt.value != "" && !/^\d{8}$/.test(frm.slipDt.value)) {
			alert("전표일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.slipDt.focus();
			return false;
		}
		if (frm.acctUnitCd.value == "") {
			alert("회계단위을(를) 입력하세요.");
			frm.acctUnitCd.focus();
			return false;
		}
		if (frm.debitAmt.value != "" && isNaN(frm.debitAmt.value.replace(/,/g, ""))) {
			alert("차변금액은(는) 숫자만 입력 가능합니다.");
			frm.debitAmt.focus();
			return false;
		}
		if (frm.creditAmt.value != "" && isNaN(frm.creditAmt.value.replace(/,/g, ""))) {
			alert("대변금액은(는) 숫자만 입력 가능합니다.");
			frm.creditAmt.focus();
			return false;
		}
		if (frm.exchRate.value != "" && isNaN(frm.exchRate.value.replace(/,/g, ""))) {
			alert("환율은(는) 숫자만 입력 가능합니다.");
			frm.exchRate.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/gl/addGlSlip.do' : '/gl/updateGlSlip.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="glSlipVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					회계전표 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="slipNo">전표번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="slipNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="slipNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="slipNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="slipDt">전표일자</label></td>
					<td class="tbtd_content">
						<form:input path="slipDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="slipDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="slipTypeCd">전표유형</label></td>
					<td class="tbtd_content">
						<form:input path="slipTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="slipTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctUnitCd">회계단위</label></td>
					<td class="tbtd_content">
						<form:input path="acctUnitCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="acctUnitCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deptCd">발의부서</label></td>
					<td class="tbtd_content">
						<form:input path="deptCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="deptCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="slipNm">전표제목</label></td>
					<td class="tbtd_content">
						<form:input path="slipNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="slipNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="debitAmt">차변금액</label></td>
					<td class="tbtd_content">
						<form:input path="debitAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="debitAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="creditAmt">대변금액</label></td>
					<td class="tbtd_content">
						<form:input path="creditAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="creditAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="currCd">통화코드</label></td>
					<td class="tbtd_content">
						<form:input path="currCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="currCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exchRate">환율</label></td>
					<td class="tbtd_content">
						<form:input path="exchRate" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="exchRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="revSlipYn">역분개여부</label></td>
					<td class="tbtd_content">
						<form:select path="revSlipYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="revSlipYn" />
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
					<td class="tbtd_content"><c:out value="${glSlipVO.regId}"/> / <c:out value="${glSlipVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${glSlipVO.updId}"/> / <c:out value="${glSlipVO.updDt}"/></td>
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
