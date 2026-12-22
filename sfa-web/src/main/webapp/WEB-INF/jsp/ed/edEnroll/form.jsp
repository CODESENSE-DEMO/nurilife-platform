<%--
	수강신청 등록/수정 (TB_ED_ENROLL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty edEnrollVO.enrollNo ? '등록' : '수정'}"/>
<title>수강신청 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ed/edEnroll/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ed/edEnroll/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.enrollNo.value == "") {
			alert("수강번호을(를) 입력하세요.");
			frm.enrollNo.focus();
			return false;
		}
		if (frm.courseNo.value == "") {
			alert("과정번호을(를) 입력하세요.");
			frm.courseNo.focus();
			return false;
		}
		if (frm.applyDt.value != "" && !/^\d{8}$/.test(frm.applyDt.value)) {
			alert("신청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyDt.focus();
			return false;
		}
		if (frm.attendRate.value != "" && isNaN(frm.attendRate.value.replace(/,/g, ""))) {
			alert("출석률은(는) 숫자만 입력 가능합니다.");
			frm.attendRate.focus();
			return false;
		}
		if (frm.score.value != "" && isNaN(frm.score.value.replace(/,/g, ""))) {
			alert("평가점수은(는) 숫자만 입력 가능합니다.");
			frm.score.focus();
			return false;
		}
		if (frm.finishDt.value != "" && !/^\d{8}$/.test(frm.finishDt.value)) {
			alert("수료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.finishDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ed/edEnroll/regist.do' : '/ed/edEnroll/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="edEnrollVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					수강신청 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="enrollNo">수강번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="enrollNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="enrollNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="enrollNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="courseNo">과정번호</label></td>
					<td class="tbtd_content">
						<form:input path="courseNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="courseNo" />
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
					<td class="tbtd_caption"><label for="applyDt">신청일자</label></td>
					<td class="tbtd_content">
						<form:input path="applyDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="attendRate">출석률</label></td>
					<td class="tbtd_content">
						<form:input path="attendRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="attendRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="score">평가점수</label></td>
					<td class="tbtd_content">
						<form:input path="score" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="score" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="passYn">수료여부</label></td>
					<td class="tbtd_content">
						<form:select path="passYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="passYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="certNo">수료증번호</label></td>
					<td class="tbtd_content">
						<form:input path="certNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="certNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="finishDt">수료일자</label></td>
					<td class="tbtd_content">
						<form:input path="finishDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="finishDt" />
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
					<td class="tbtd_content"><c:out value="${edEnrollVO.regId}"/> / <c:out value="${edEnrollVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${edEnrollVO.updId}"/> / <c:out value="${edEnrollVO.updDt}"/></td>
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
