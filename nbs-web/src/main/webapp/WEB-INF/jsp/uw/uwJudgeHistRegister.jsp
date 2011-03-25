<%--
	심사이력 등록/수정 (TB_UW_JUDGE_HIST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwJudgeHistVO.contNo ? '등록' : '수정'}"/>
<title>심사이력 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwJudgeHistList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwJudgeHist.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.judgeSeq.value == "") {
			alert("심사순번을(를) 입력하세요.");
			frm.judgeSeq.focus();
			return false;
		}
		if (frm.judgeSeq.value != "" && isNaN(frm.judgeSeq.value.replace(/,/g, ""))) {
			alert("심사순번은(는) 숫자만 입력 가능합니다.");
			frm.judgeSeq.focus();
			return false;
		}
		if (frm.extraRate.value != "" && isNaN(frm.extraRate.value.replace(/,/g, ""))) {
			alert("할증률은(는) 숫자만 입력 가능합니다.");
			frm.extraRate.focus();
			return false;
		}
		if (frm.reasonCn.value == "") {
			alert("심사사유을(를) 입력하세요.");
			frm.reasonCn.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwJudgeHist.do' : '/uw/updateUwJudgeHist.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwJudgeHistVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					심사이력 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">청약번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="judgeSeq">심사순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="judgeSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="judgeSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="judgeSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultCd">심사결과</label></td>
					<td class="tbtd_content">
						<form:input path="resultCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="resultCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="gradeCd">심사등급</label></td>
					<td class="tbtd_content">
						<form:input path="gradeCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="gradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="extraRate">할증률</label></td>
					<td class="tbtd_content">
						<form:input path="extraRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="extraRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reasonCn">심사사유</label></td>
					<td class="tbtd_content">
						<form:textarea path="reasonCn" rows="5" cols="58" />
						&nbsp;<form:errors path="reasonCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="autoJudgeYn">자동심사여부</label></td>
					<td class="tbtd_content">
						<form:select path="autoJudgeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="autoJudgeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="judgeUserId">심사자</label></td>
					<td class="tbtd_content">
						<form:input path="judgeUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="judgeUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="judgeDt">심사일시</label></td>
					<td class="tbtd_content">
						<form:input path="judgeDt" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="judgeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ruleVer">룰버전</label></td>
					<td class="tbtd_content">
						<form:input path="ruleVer" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="ruleVer" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwJudgeHistVO.regId}"/> / <c:out value="${uwJudgeHistVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwJudgeHistVO.updId}"/> / <c:out value="${uwJudgeHistVO.updDt}"/></td>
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
