<%--
	핵심지표 등록/수정 (TB_KP_KPI)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty kpKpiVO.kpiNo ? '등록' : '수정'}"/>
<title>핵심지표 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/kp/kpKpi/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/kp/kpKpi/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.kpiNo.value == "") {
			alert("지표번호을(를) 입력하세요.");
			frm.kpiNo.focus();
			return false;
		}
		if (frm.kpiNm.value == "") {
			alert("지표명을(를) 입력하세요.");
			frm.kpiNm.focus();
			return false;
		}
		if (frm.targetVal.value != "" && isNaN(frm.targetVal.value.replace(/,/g, ""))) {
			alert("목표값은(는) 숫자만 입력 가능합니다.");
			frm.targetVal.focus();
			return false;
		}
		if (frm.actualVal.value != "" && isNaN(frm.actualVal.value.replace(/,/g, ""))) {
			alert("실적값은(는) 숫자만 입력 가능합니다.");
			frm.actualVal.focus();
			return false;
		}
		if (frm.weightRate.value != "" && isNaN(frm.weightRate.value.replace(/,/g, ""))) {
			alert("가중치율은(는) 숫자만 입력 가능합니다.");
			frm.weightRate.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/kp/kpKpi/regist.do' : '/kp/kpKpi/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="kpKpiVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					핵심지표 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="kpiNo">지표번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="kpiNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="kpiNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="kpiNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="kpiNm">지표명</label></td>
					<td class="tbtd_content">
						<form:input path="kpiNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="kpiNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="kpiGrpCd">지표그룹</label></td>
					<td class="tbtd_content">
						<form:input path="kpiGrpCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="kpiGrpCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="formulaCn">산식</label></td>
					<td class="tbtd_content">
						<form:textarea path="formulaCn" rows="5" cols="58" />
						&nbsp;<form:errors path="formulaCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unitCd">단위</label></td>
					<td class="tbtd_content">
						<form:input path="unitCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="unitCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetVal">목표값</label></td>
					<td class="tbtd_content">
						<form:input path="targetVal" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="targetVal" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="actualVal">실적값</label></td>
					<td class="tbtd_content">
						<form:input path="actualVal" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="actualVal" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="weightRate">가중치율</label></td>
					<td class="tbtd_content">
						<form:input path="weightRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="weightRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">기준일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="higherBetterYn">상향지표여부</label></td>
					<td class="tbtd_content">
						<form:select path="higherBetterYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="higherBetterYn" />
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
					<td class="tbtd_content"><c:out value="${kpKpiVO.regId}"/> / <c:out value="${kpKpiVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${kpKpiVO.updId}"/> / <c:out value="${kpKpiVO.updDt}"/></td>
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
