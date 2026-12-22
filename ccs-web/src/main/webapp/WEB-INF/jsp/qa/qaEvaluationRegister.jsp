<%--
	상담품질평가 등록/수정 (TB_QA_EVALUATION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty qaEvaluationVO.evalNo ? '등록' : '수정'}"/>
<title>상담품질평가 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/qa/qaEvaluationList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/qa/deleteQaEvaluation.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.evalNo.value == "") {
			alert("평가번호을(를) 입력하세요.");
			frm.evalNo.focus();
			return false;
		}
		if (frm.evalYm.value == "") {
			alert("평가년월을(를) 입력하세요.");
			frm.evalYm.focus();
			return false;
		}
		if (frm.evalDt.value != "" && !/^\d{8}$/.test(frm.evalDt.value)) {
			alert("평가일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.evalDt.focus();
			return false;
		}
		if (frm.scoreTot.value != "" && isNaN(frm.scoreTot.value.replace(/,/g, ""))) {
			alert("총점은(는) 숫자만 입력 가능합니다.");
			frm.scoreTot.focus();
			return false;
		}
		if (frm.scoreScript.value != "" && isNaN(frm.scoreScript.value.replace(/,/g, ""))) {
			alert("스크립트점수은(는) 숫자만 입력 가능합니다.");
			frm.scoreScript.focus();
			return false;
		}
		if (frm.scoreKind.value != "" && isNaN(frm.scoreKind.value.replace(/,/g, ""))) {
			alert("친절도점수은(는) 숫자만 입력 가능합니다.");
			frm.scoreKind.focus();
			return false;
		}
		if (frm.scoreSkill.value != "" && isNaN(frm.scoreSkill.value.replace(/,/g, ""))) {
			alert("업무지식점수은(는) 숫자만 입력 가능합니다.");
			frm.scoreSkill.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/qa/addQaEvaluation.do' : '/qa/updateQaEvaluation.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="qaEvaluationVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					상담품질평가 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="evalNo">평가번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="evalNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="evalNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="evalNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="evalYm">평가년월</label></td>
					<td class="tbtd_content">
						<form:input path="evalYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="evalYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentId">상담원ID</label></td>
					<td class="tbtd_content">
						<form:input path="agentId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="agentId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentNm">상담원명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callNo">콜번호</label></td>
					<td class="tbtd_content">
						<form:input path="callNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="callNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="evalDt">평가일자</label></td>
					<td class="tbtd_content">
						<form:input path="evalDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="evalDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="scoreTot">총점</label></td>
					<td class="tbtd_content">
						<form:input path="scoreTot" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="scoreTot" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="scoreScript">스크립트점수</label></td>
					<td class="tbtd_content">
						<form:input path="scoreScript" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="scoreScript" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="scoreKind">친절도점수</label></td>
					<td class="tbtd_content">
						<form:input path="scoreKind" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="scoreKind" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="scoreSkill">업무지식점수</label></td>
					<td class="tbtd_content">
						<form:input path="scoreSkill" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="scoreSkill" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="evaluatorId">평가자ID</label></td>
					<td class="tbtd_content">
						<form:input path="evaluatorId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="evaluatorId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="objectionYn">이의신청여부</label></td>
					<td class="tbtd_content">
						<form:select path="objectionYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="objectionYn" />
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
					<td class="tbtd_content"><c:out value="${qaEvaluationVO.regId}"/> / <c:out value="${qaEvaluationVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${qaEvaluationVO.updId}"/> / <c:out value="${qaEvaluationVO.updDt}"/></td>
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
