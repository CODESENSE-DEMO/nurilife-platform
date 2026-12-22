<%--
	영업일정 등록/수정 (TB_AC_SCHEDULE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty acScheduleVO.scheduleNo ? '등록' : '수정'}"/>
<title>영업일정 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ac/acSchedule/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ac/acSchedule/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.scheduleNo.value == "") {
			alert("일정번호을(를) 입력하세요.");
			frm.scheduleNo.focus();
			return false;
		}
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.startDt.value != "" && !/^\d{8}$/.test(frm.startDt.value)) {
			alert("시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.startDt.focus();
			return false;
		}
		if (frm.endDt.value != "" && !/^\d{8}$/.test(frm.endDt.value)) {
			alert("종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.endDt.focus();
			return false;
		}
		if (frm.alarmMi.value != "" && isNaN(frm.alarmMi.value.replace(/,/g, ""))) {
			alert("알림분은(는) 숫자만 입력 가능합니다.");
			frm.alarmMi.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ac/acSchedule/regist.do' : '/ac/acSchedule/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="acScheduleVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					영업일정 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="scheduleNo">일정번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="scheduleNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="scheduleNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="scheduleNo" />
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
					<td class="tbtd_caption"><label for="scheduleNm">일정명</label></td>
					<td class="tbtd_content">
						<form:input path="scheduleNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="scheduleNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="startDt">시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="startDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="startDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="endDt">종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="endDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="endDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="scheduleTypeCd">일정유형</label></td>
					<td class="tbtd_content">
						<form:input path="scheduleTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="scheduleTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="repeatCd">반복구분</label></td>
					<td class="tbtd_content">
						<form:input path="repeatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="repeatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="alarmMi">알림분</label></td>
					<td class="tbtd_content">
						<form:input path="alarmMi" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="alarmMi" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="shareYn">공유여부</label></td>
					<td class="tbtd_content">
						<form:select path="shareYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="shareYn" />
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
					<td class="tbtd_content"><c:out value="${acScheduleVO.regId}"/> / <c:out value="${acScheduleVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${acScheduleVO.updId}"/> / <c:out value="${acScheduleVO.updDt}"/></td>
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
