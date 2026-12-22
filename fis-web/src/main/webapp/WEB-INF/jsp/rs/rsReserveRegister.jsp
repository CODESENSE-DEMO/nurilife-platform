<%--
	책임준비금 등록/수정 (TB_RS_RESERVE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rsReserveVO.reserveNo ? '등록' : '수정'}"/>
<title>책임준비금 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rs/rsReserveList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rs/deleteRsReserve.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.reserveNo.value == "") {
			alert("산출번호을(를) 입력하세요.");
			frm.reserveNo.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.contCnt.value != "" && isNaN(frm.contCnt.value.replace(/,/g, ""))) {
			alert("계약건수은(는) 숫자만 입력 가능합니다.");
			frm.contCnt.focus();
			return false;
		}
		if (frm.netPremAmt.value != "" && isNaN(frm.netPremAmt.value.replace(/,/g, ""))) {
			alert("순보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.netPremAmt.focus();
			return false;
		}
		if (frm.reserveAmt.value != "" && isNaN(frm.reserveAmt.value.replace(/,/g, ""))) {
			alert("적립금액은(는) 숫자만 입력 가능합니다.");
			frm.reserveAmt.focus();
			return false;
		}
		if (frm.befReserveAmt.value != "" && isNaN(frm.befReserveAmt.value.replace(/,/g, ""))) {
			alert("전기적립금액은(는) 숫자만 입력 가능합니다.");
			frm.befReserveAmt.focus();
			return false;
		}
		if (frm.intRate.value != "" && isNaN(frm.intRate.value.replace(/,/g, ""))) {
			alert("적용이율은(는) 숫자만 입력 가능합니다.");
			frm.intRate.focus();
			return false;
		}
		if (frm.procUserId.value == "") {
			alert("처리자을(를) 입력하세요.");
			frm.procUserId.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rs/addRsReserve.do' : '/rs/updateRsReserve.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rsReserveVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					책임준비금 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="reserveNo">산출번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="reserveNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="reserveNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="reserveNo" />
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
					<td class="tbtd_caption"><label for="prodCatCd">상품분류</label></td>
					<td class="tbtd_content">
						<form:input path="prodCatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="prodCatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reserveTypeCd">준비금유형</label></td>
					<td class="tbtd_content">
						<form:input path="reserveTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="reserveTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contCnt">계약건수</label></td>
					<td class="tbtd_content">
						<form:input path="contCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="contCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="netPremAmt">순보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="netPremAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="netPremAmt" />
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
					<td class="tbtd_caption"><label for="befReserveAmt">전기적립금액</label></td>
					<td class="tbtd_content">
						<form:input path="befReserveAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="befReserveAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="intRate">적용이율</label></td>
					<td class="tbtd_content">
						<form:input path="intRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="intRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="verifyYn">검증여부</label></td>
					<td class="tbtd_content">
						<form:select path="verifyYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="verifyYn" />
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
					<td class="tbtd_content"><c:out value="${rsReserveVO.regId}"/> / <c:out value="${rsReserveVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rsReserveVO.updId}"/> / <c:out value="${rsReserveVO.updDt}"/></td>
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
