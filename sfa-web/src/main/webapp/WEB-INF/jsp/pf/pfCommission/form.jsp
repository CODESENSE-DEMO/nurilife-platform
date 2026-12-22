<%--
	모집수수료 등록/수정 (TB_PF_COMMISSION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pfCommissionVO.commNo ? '등록' : '수정'}"/>
<title>모집수수료 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pf/pfCommission/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pf/pfCommission/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.commNo.value == "") {
			alert("수수료번호을(를) 입력하세요.");
			frm.commNo.focus();
			return false;
		}
		if (frm.commYm.value == "") {
			alert("지급년월을(를) 입력하세요.");
			frm.commYm.focus();
			return false;
		}
		if (frm.basePremAmt.value != "" && isNaN(frm.basePremAmt.value.replace(/,/g, ""))) {
			alert("기준보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.basePremAmt.focus();
			return false;
		}
		if (frm.commRate.value != "" && isNaN(frm.commRate.value.replace(/,/g, ""))) {
			alert("지급률은(는) 숫자만 입력 가능합니다.");
			frm.commRate.focus();
			return false;
		}
		if (frm.commAmt.value != "" && isNaN(frm.commAmt.value.replace(/,/g, ""))) {
			alert("수수료금액은(는) 숫자만 입력 가능합니다.");
			frm.commAmt.focus();
			return false;
		}
		if (frm.payDt.value != "" && !/^\d{8}$/.test(frm.payDt.value)) {
			alert("지급일자은(는) YYYYMMDD 형식으로 입력하세요.");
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pf/pfCommission/regist.do' : '/pf/pfCommission/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pfCommissionVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					모집수수료 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="commNo">수수료번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="commNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="commNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="commNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="commYm">지급년월</label></td>
					<td class="tbtd_content">
						<form:input path="commYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="commYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCd">설계사코드</label></td>
					<td class="tbtd_content">
						<form:input path="agentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentNm">설계사명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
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
					<td class="tbtd_caption"><label for="commTypeCd">수수료유형</label></td>
					<td class="tbtd_content">
						<form:input path="commTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="commTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="basePremAmt">기준보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="basePremAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="basePremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="commRate">지급률</label></td>
					<td class="tbtd_content">
						<form:input path="commRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="commRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="commAmt">수수료금액</label></td>
					<td class="tbtd_content">
						<form:input path="commAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="commAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDt">지급일자</label></td>
					<td class="tbtd_content">
						<form:input path="payDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="clawbackYn">환수대상여부</label></td>
					<td class="tbtd_content">
						<form:select path="clawbackYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="clawbackYn" />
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
					<td class="tbtd_content"><c:out value="${pfCommissionVO.regId}"/> / <c:out value="${pfCommissionVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pfCommissionVO.updId}"/> / <c:out value="${pfCommissionVO.updDt}"/></td>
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
