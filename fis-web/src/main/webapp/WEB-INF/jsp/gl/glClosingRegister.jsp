<%--
	결산작업 등록/수정 (TB_GL_CLOSING)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty glClosingVO.closingNo ? '등록' : '수정'}"/>
<title>결산작업 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/gl/glClosingList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/gl/deleteGlClosing.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.closingNo.value == "") {
			alert("결산번호을(를) 입력하세요.");
			frm.closingNo.focus();
			return false;
		}
		if (frm.closingYm.value == "") {
			alert("결산년월을(를) 입력하세요.");
			frm.closingYm.focus();
			return false;
		}
		if (frm.workOrdr.value != "" && isNaN(frm.workOrdr.value.replace(/,/g, ""))) {
			alert("작업순서은(는) 숫자만 입력 가능합니다.");
			frm.workOrdr.focus();
			return false;
		}
		if (frm.planDt.value != "" && !/^\d{8}$/.test(frm.planDt.value)) {
			alert("예정일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.planDt.focus();
			return false;
		}
		if (frm.finishDt.value != "" && !/^\d{8}$/.test(frm.finishDt.value)) {
			alert("완료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.finishDt.focus();
			return false;
		}
		if (frm.targetCnt.value != "" && isNaN(frm.targetCnt.value.replace(/,/g, ""))) {
			alert("대상건수은(는) 숫자만 입력 가능합니다.");
			frm.targetCnt.focus();
			return false;
		}
		if (frm.profitAmt.value != "" && isNaN(frm.profitAmt.value.replace(/,/g, ""))) {
			alert("당기손익금액은(는) 숫자만 입력 가능합니다.");
			frm.profitAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/gl/addGlClosing.do' : '/gl/updateGlClosing.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="glClosingVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					결산작업 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="closingNo">결산번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="closingNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="closingNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="closingNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closingYm">결산년월</label></td>
					<td class="tbtd_content">
						<form:input path="closingYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="closingYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closingTypeCd">결산구분</label></td>
					<td class="tbtd_content">
						<form:input path="closingTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="closingTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closingNm">결산작업명</label></td>
					<td class="tbtd_content">
						<form:input path="closingNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="closingNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="workOrdr">작업순서</label></td>
					<td class="tbtd_content">
						<form:input path="workOrdr" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="workOrdr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="planDt">예정일자</label></td>
					<td class="tbtd_content">
						<form:input path="planDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="planDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="finishDt">완료일자</label></td>
					<td class="tbtd_content">
						<form:input path="finishDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="finishDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetCnt">대상건수</label></td>
					<td class="tbtd_content">
						<form:input path="targetCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="targetCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="profitAmt">당기손익금액</label></td>
					<td class="tbtd_content">
						<form:input path="profitAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="profitAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="forceYn">강제마감여부</label></td>
					<td class="tbtd_content">
						<form:select path="forceYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="forceYn" />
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
					<td class="tbtd_content"><c:out value="${glClosingVO.regId}"/> / <c:out value="${glClosingVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${glClosingVO.updId}"/> / <c:out value="${glClosingVO.updDt}"/></td>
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
