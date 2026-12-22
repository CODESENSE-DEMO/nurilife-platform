<%--
	콜예측 등록/수정 (TB_WS_FORECAST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty wsForecastVO.forecastNo ? '등록' : '수정'}"/>
<title>콜예측 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ws/wsForecastList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ws/deleteWsForecast.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.forecastNo.value == "") {
			alert("예측번호을(를) 입력하세요.");
			frm.forecastNo.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("예측일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.forecastNm.value == "") {
			alert("예측명을(를) 입력하세요.");
			frm.forecastNm.focus();
			return false;
		}
		if (frm.expectCnt.value != "" && isNaN(frm.expectCnt.value.replace(/,/g, ""))) {
			alert("예상콜수은(는) 숫자만 입력 가능합니다.");
			frm.expectCnt.focus();
			return false;
		}
		if (frm.actualCnt.value != "" && isNaN(frm.actualCnt.value.replace(/,/g, ""))) {
			alert("실제콜수은(는) 숫자만 입력 가능합니다.");
			frm.actualCnt.focus();
			return false;
		}
		if (frm.ahtSec.value != "" && isNaN(frm.ahtSec.value.replace(/,/g, ""))) {
			alert("평균처리초은(는) 숫자만 입력 가능합니다.");
			frm.ahtSec.focus();
			return false;
		}
		if (frm.needAgentCnt.value != "" && isNaN(frm.needAgentCnt.value.replace(/,/g, ""))) {
			alert("필요상담원수은(는) 숫자만 입력 가능합니다.");
			frm.needAgentCnt.focus();
			return false;
		}
		if (frm.errorRate.value != "" && isNaN(frm.errorRate.value.replace(/,/g, ""))) {
			alert("오차율은(는) 숫자만 입력 가능합니다.");
			frm.errorRate.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ws/addWsForecast.do' : '/ws/updateWsForecast.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="wsForecastVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					콜예측 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="forecastNo">예측번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="forecastNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="forecastNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="forecastNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">예측일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="timeSlotCd">시간대</label></td>
					<td class="tbtd_content">
						<form:input path="timeSlotCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="timeSlotCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="forecastNm">예측명</label></td>
					<td class="tbtd_content">
						<form:input path="forecastNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="forecastNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expectCnt">예상콜수</label></td>
					<td class="tbtd_content">
						<form:input path="expectCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="expectCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="actualCnt">실제콜수</label></td>
					<td class="tbtd_content">
						<form:input path="actualCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="actualCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ahtSec">평균처리초</label></td>
					<td class="tbtd_content">
						<form:input path="ahtSec" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="ahtSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="needAgentCnt">필요상담원수</label></td>
					<td class="tbtd_content">
						<form:input path="needAgentCnt" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="needAgentCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errorRate">오차율</label></td>
					<td class="tbtd_content">
						<form:input path="errorRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="errorRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="holidayYn">휴일여부</label></td>
					<td class="tbtd_content">
						<form:select path="holidayYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="holidayYn" />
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
					<td class="tbtd_content"><c:out value="${wsForecastVO.regId}"/> / <c:out value="${wsForecastVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${wsForecastVO.updId}"/> / <c:out value="${wsForecastVO.updDt}"/></td>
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
