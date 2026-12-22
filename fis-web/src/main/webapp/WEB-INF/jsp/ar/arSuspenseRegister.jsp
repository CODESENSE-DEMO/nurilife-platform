<%--
	가수금 등록/수정 (TB_AR_SUSPENSE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty arSuspenseVO.suspNo ? '등록' : '수정'}"/>
<title>가수금 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ar/arSuspenseList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ar/deleteArSuspense.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.suspNo.value == "") {
			alert("가수번호을(를) 입력하세요.");
			frm.suspNo.focus();
			return false;
		}
		if (frm.depositDt.value != "" && !/^\d{8}$/.test(frm.depositDt.value)) {
			alert("입금일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.depositDt.focus();
			return false;
		}
		if (frm.bankCd.value == "") {
			alert("은행코드을(를) 입력하세요.");
			frm.bankCd.focus();
			return false;
		}
		if (frm.depositAmt.value != "" && isNaN(frm.depositAmt.value.replace(/,/g, ""))) {
			alert("입금금액은(는) 숫자만 입력 가능합니다.");
			frm.depositAmt.focus();
			return false;
		}
		if (frm.clearAmt.value != "" && isNaN(frm.clearAmt.value.replace(/,/g, ""))) {
			alert("정리금액은(는) 숫자만 입력 가능합니다.");
			frm.clearAmt.focus();
			return false;
		}
		if (frm.clearDueDt.value != "" && !/^\d{8}$/.test(frm.clearDueDt.value)) {
			alert("정리기한일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.clearDueDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ar/addArSuspense.do' : '/ar/updateArSuspense.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="arSuspenseVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					가수금 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="suspNo">가수번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="suspNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="suspNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="suspNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="depositDt">입금일자</label></td>
					<td class="tbtd_content">
						<form:input path="depositDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="depositDt" />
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
					<td class="tbtd_caption"><label for="depositorNm">입금자명</label></td>
					<td class="tbtd_content">
						<form:input path="depositorNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="depositorNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="depositAmt">입금금액</label></td>
					<td class="tbtd_content">
						<form:input path="depositAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="depositAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="clearAmt">정리금액</label></td>
					<td class="tbtd_content">
						<form:input path="clearAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="clearAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="clearDueDt">정리기한일자</label></td>
					<td class="tbtd_content">
						<form:input path="clearDueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="clearDueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="suspTypeCd">가수유형</label></td>
					<td class="tbtd_content">
						<form:input path="suspTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="suspTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">추정계약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="autoMatchYn">자동매칭여부</label></td>
					<td class="tbtd_content">
						<form:select path="autoMatchYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="autoMatchYn" />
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
					<td class="tbtd_content"><c:out value="${arSuspenseVO.regId}"/> / <c:out value="${arSuspenseVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${arSuspenseVO.updId}"/> / <c:out value="${arSuspenseVO.updDt}"/></td>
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
