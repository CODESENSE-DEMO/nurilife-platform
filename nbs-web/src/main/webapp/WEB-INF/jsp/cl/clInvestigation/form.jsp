<%--
	보험금조사 등록/수정 (TB_CL_INVESTIGATION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty clInvestigationVO.claimNo ? '등록' : '수정'}"/>
<title>보험금조사 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cl/clInvestigation/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cl/clInvestigation/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.claimNo.value == "") {
			alert("청구번호을(를) 입력하세요.");
			frm.claimNo.focus();
			return false;
		}
		if (frm.investSeq.value == "") {
			alert("조사순번을(를) 입력하세요.");
			frm.investSeq.focus();
			return false;
		}
		if (frm.investSeq.value != "" && isNaN(frm.investSeq.value.replace(/,/g, ""))) {
			alert("조사순번은(는) 숫자만 입력 가능합니다.");
			frm.investSeq.focus();
			return false;
		}
		if (frm.investorNm.value == "") {
			alert("조사자을(를) 입력하세요.");
			frm.investorNm.focus();
			return false;
		}
		if (frm.requestDt.value != "" && !/^\d{8}$/.test(frm.requestDt.value)) {
			alert("의뢰일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.requestDt.focus();
			return false;
		}
		if (frm.completeDt.value != "" && !/^\d{8}$/.test(frm.completeDt.value)) {
			alert("완료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.completeDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cl/clInvestigation/regist.do' : '/cl/clInvestigation/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="clInvestigationVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험금조사 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="claimNo">청구번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="claimNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="claimNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="claimNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="investSeq">조사순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="investSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="investSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="investSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="investTypeCd">조사유형</label></td>
					<td class="tbtd_content">
						<form:input path="investTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="investTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="investorNm">조사자</label></td>
					<td class="tbtd_content">
						<form:input path="investorNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="investorNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="requestDt">의뢰일</label></td>
					<td class="tbtd_content">
						<form:input path="requestDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="requestDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="completeDt">완료일</label></td>
					<td class="tbtd_content">
						<form:input path="completeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="completeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultCd">조사결과</label></td>
					<td class="tbtd_content">
						<form:input path="resultCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="resultCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultCn">조사내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="resultCn" rows="5" cols="58" />
						&nbsp;<form:errors path="resultCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${clInvestigationVO.regId}"/> / <c:out value="${clInvestigationVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${clInvestigationVO.updId}"/> / <c:out value="${clInvestigationVO.updDt}"/></td>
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
