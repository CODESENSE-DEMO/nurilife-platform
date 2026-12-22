<%--
	근무계획 등록/수정 (TB_WS_WORK_PLAN)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty wsWorkPlanVO.workPlanNo ? '등록' : '수정'}"/>
<title>근무계획 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ws/wsWorkPlanList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ws/deleteWsWorkPlan.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.workPlanNo.value == "") {
			alert("근무계획번호을(를) 입력하세요.");
			frm.workPlanNo.focus();
			return false;
		}
		if (frm.workDt.value != "" && !/^\d{8}$/.test(frm.workDt.value)) {
			alert("근무일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.workDt.focus();
			return false;
		}
		if (frm.agentId.value == "") {
			alert("상담원ID을(를) 입력하세요.");
			frm.agentId.focus();
			return false;
		}
		if (frm.breakMi.value != "" && isNaN(frm.breakMi.value.replace(/,/g, ""))) {
			alert("휴게시간분은(는) 숫자만 입력 가능합니다.");
			frm.breakMi.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ws/addWsWorkPlan.do' : '/ws/updateWsWorkPlan.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="wsWorkPlanVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					근무계획 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="workPlanNo">근무계획번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="workPlanNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="workPlanNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="workPlanNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="workDt">근무일자</label></td>
					<td class="tbtd_content">
						<form:input path="workDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="workDt" />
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
					<td class="tbtd_caption"><label for="teamCd">상담팀</label></td>
					<td class="tbtd_content">
						<form:input path="teamCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="teamCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="shiftCd">근무조</label></td>
					<td class="tbtd_content">
						<form:input path="shiftCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="shiftCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="startTm">시작시각</label></td>
					<td class="tbtd_content">
						<form:input path="startTm" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="startTm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="endTm">종료시각</label></td>
					<td class="tbtd_content">
						<form:input path="endTm" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="endTm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="breakMi">휴게시간분</label></td>
					<td class="tbtd_content">
						<form:input path="breakMi" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="breakMi" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="overtimeYn">연장근무여부</label></td>
					<td class="tbtd_content">
						<form:select path="overtimeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="overtimeYn" />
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
					<td class="tbtd_content"><c:out value="${wsWorkPlanVO.regId}"/> / <c:out value="${wsWorkPlanVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${wsWorkPlanVO.updId}"/> / <c:out value="${wsWorkPlanVO.updDt}"/></td>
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
