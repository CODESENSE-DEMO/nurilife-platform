<%--
	스킬그룹 등록/수정 (TB_WS_SKILL_GROUP)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty wsSkillGroupVO.skillNo ? '등록' : '수정'}"/>
<title>스킬그룹 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ws/wsSkillGroupList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ws/deleteWsSkillGroup.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.skillNo.value == "") {
			alert("스킬번호을(를) 입력하세요.");
			frm.skillNo.focus();
			return false;
		}
		if (frm.skillNm.value == "") {
			alert("스킬명을(를) 입력하세요.");
			frm.skillNm.focus();
			return false;
		}
		if (frm.priorityNo.value != "" && isNaN(frm.priorityNo.value.replace(/,/g, ""))) {
			alert("우선순위은(는) 숫자만 입력 가능합니다.");
			frm.priorityNo.focus();
			return false;
		}
		if (frm.agentCnt.value != "" && isNaN(frm.agentCnt.value.replace(/,/g, ""))) {
			alert("상담원수은(는) 숫자만 입력 가능합니다.");
			frm.agentCnt.focus();
			return false;
		}
		if (frm.slaSec.value != "" && isNaN(frm.slaSec.value.replace(/,/g, ""))) {
			alert("목표응답초은(는) 숫자만 입력 가능합니다.");
			frm.slaSec.focus();
			return false;
		}
		if (frm.targetRate.value != "" && isNaN(frm.targetRate.value.replace(/,/g, ""))) {
			alert("목표응대율은(는) 숫자만 입력 가능합니다.");
			frm.targetRate.focus();
			return false;
		}
		if (frm.applyDt.value != "" && !/^\d{8}$/.test(frm.applyDt.value)) {
			alert("적용일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ws/addWsSkillGroup.do' : '/ws/updateWsSkillGroup.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="wsSkillGroupVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					스킬그룹 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="skillNo">스킬번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="skillNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="skillNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="skillNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="skillNm">스킬명</label></td>
					<td class="tbtd_content">
						<form:input path="skillNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="skillNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="skillTypeCd">스킬유형</label></td>
					<td class="tbtd_content">
						<form:input path="skillTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="skillTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="priorityNo">우선순위</label></td>
					<td class="tbtd_content">
						<form:input path="priorityNo" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="priorityNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCnt">상담원수</label></td>
					<td class="tbtd_content">
						<form:input path="agentCnt" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="agentCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="slaSec">목표응답초</label></td>
					<td class="tbtd_content">
						<form:input path="slaSec" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="slaSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetRate">목표응대율</label></td>
					<td class="tbtd_content">
						<form:input path="targetRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="targetRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="overflowSkillNo">초과전환스킬</label></td>
					<td class="tbtd_content">
						<form:input path="overflowSkillNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="overflowSkillNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyDt">적용일자</label></td>
					<td class="tbtd_content">
						<form:input path="applyDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyDt" />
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
					<td class="tbtd_content"><c:out value="${wsSkillGroupVO.regId}"/> / <c:out value="${wsSkillGroupVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${wsSkillGroupVO.updId}"/> / <c:out value="${wsSkillGroupVO.updDt}"/></td>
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
