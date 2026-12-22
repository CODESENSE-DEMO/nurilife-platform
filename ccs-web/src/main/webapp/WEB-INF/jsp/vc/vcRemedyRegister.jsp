<%--
	개선과제 등록/수정 (TB_VC_REMEDY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty vcRemedyVO.remedyNo ? '등록' : '수정'}"/>
<title>개선과제 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/vc/vcRemedyList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/vc/deleteVcRemedy.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.remedyNo.value == "") {
			alert("과제번호을(를) 입력하세요.");
			frm.remedyNo.focus();
			return false;
		}
		if (frm.remedyNm.value == "") {
			alert("과제명을(를) 입력하세요.");
			frm.remedyNm.focus();
			return false;
		}
		if (frm.planStartDt.value != "" && !/^\d{8}$/.test(frm.planStartDt.value)) {
			alert("계획시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.planStartDt.focus();
			return false;
		}
		if (frm.planEndDt.value != "" && !/^\d{8}$/.test(frm.planEndDt.value)) {
			alert("계획종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.planEndDt.focus();
			return false;
		}
		if (frm.progressRate.value != "" && isNaN(frm.progressRate.value.replace(/,/g, ""))) {
			alert("진척률은(는) 숫자만 입력 가능합니다.");
			frm.progressRate.focus();
			return false;
		}
		if (frm.costAmt.value != "" && isNaN(frm.costAmt.value.replace(/,/g, ""))) {
			alert("소요비용금액은(는) 숫자만 입력 가능합니다.");
			frm.costAmt.focus();
			return false;
		}
		if (frm.effectAmt.value != "" && isNaN(frm.effectAmt.value.replace(/,/g, ""))) {
			alert("기대효과금액은(는) 숫자만 입력 가능합니다.");
			frm.effectAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/vc/addVcRemedy.do' : '/vc/updateVcRemedy.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="vcRemedyVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					개선과제 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="remedyNo">과제번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="remedyNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="remedyNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="remedyNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="remedyNm">과제명</label></td>
					<td class="tbtd_content">
						<form:input path="remedyNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="remedyNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deptCd">담당부서</label></td>
					<td class="tbtd_content">
						<form:input path="deptCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="deptCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="planStartDt">계획시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="planStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="planStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="planEndDt">계획종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="planEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="planEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="progressRate">진척률</label></td>
					<td class="tbtd_content">
						<form:input path="progressRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="progressRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="costAmt">소요비용금액</label></td>
					<td class="tbtd_content">
						<form:input path="costAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="costAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="effectAmt">기대효과금액</label></td>
					<td class="tbtd_content">
						<form:input path="effectAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="effectAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="gradeCd">중요도</label></td>
					<td class="tbtd_content">
						<form:input path="gradeCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="gradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reportYn">경영진보고여부</label></td>
					<td class="tbtd_content">
						<form:select path="reportYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="reportYn" />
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
					<td class="tbtd_content"><c:out value="${vcRemedyVO.regId}"/> / <c:out value="${vcRemedyVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${vcRemedyVO.updId}"/> / <c:out value="${vcRemedyVO.updDt}"/></td>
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
