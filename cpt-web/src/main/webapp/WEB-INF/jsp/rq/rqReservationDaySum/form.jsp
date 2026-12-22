<%--
	상담예약 일집계 등록/수정 (TB_RQ_RESERVATION_DAY_SUM)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rqReservationDaySumVO.sumDt ? '등록' : '수정'}"/>
<title>상담예약 일집계 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rq/rqReservationDaySum/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rq/rqReservationDaySum/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.sumDt.value == "") {
			alert("집계일자을(를) 입력하세요.");
			frm.sumDt.focus();
			return false;
		}
		if (frm.sumDt.value != "" && !/^\d{8}$/.test(frm.sumDt.value)) {
			alert("집계일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.sumDt.focus();
			return false;
		}
		if (frm.sumOrgCd.value == "") {
			alert("집계조직을(를) 입력하세요.");
			frm.sumOrgCd.focus();
			return false;
		}
		if (frm.consultTypeCd.value == "") {
			alert("상담유형을(를) 입력하세요.");
			frm.consultTypeCd.focus();
			return false;
		}
		if (frm.newCnt.value != "" && isNaN(frm.newCnt.value.replace(/,/g, ""))) {
			alert("신규건수은(는) 숫자만 입력 가능합니다.");
			frm.newCnt.focus();
			return false;
		}
		if (frm.doneCnt.value != "" && isNaN(frm.doneCnt.value.replace(/,/g, ""))) {
			alert("완료건수은(는) 숫자만 입력 가능합니다.");
			frm.doneCnt.focus();
			return false;
		}
		if (frm.cancelCnt.value != "" && isNaN(frm.cancelCnt.value.replace(/,/g, ""))) {
			alert("취소건수은(는) 숫자만 입력 가능합니다.");
			frm.cancelCnt.focus();
			return false;
		}
		if (frm.sumCnt.value != "" && isNaN(frm.sumCnt.value.replace(/,/g, ""))) {
			alert("합계건수은(는) 숫자만 입력 가능합니다.");
			frm.sumCnt.focus();
			return false;
		}
		if (frm.sumAmt.value != "" && isNaN(frm.sumAmt.value.replace(/,/g, ""))) {
			alert("합계금액은(는) 숫자만 입력 가능합니다.");
			frm.sumAmt.focus();
			return false;
		}
		if (frm.befDayCnt.value != "" && isNaN(frm.befDayCnt.value.replace(/,/g, ""))) {
			alert("전일건수은(는) 숫자만 입력 가능합니다.");
			frm.befDayCnt.focus();
			return false;
		}
		if (frm.befDayAmt.value != "" && isNaN(frm.befDayAmt.value.replace(/,/g, ""))) {
			alert("전일금액은(는) 숫자만 입력 가능합니다.");
			frm.befDayAmt.focus();
			return false;
		}
		if (frm.monAccumCnt.value != "" && isNaN(frm.monAccumCnt.value.replace(/,/g, ""))) {
			alert("월누계건수은(는) 숫자만 입력 가능합니다.");
			frm.monAccumCnt.focus();
			return false;
		}
		if (frm.monAccumAmt.value != "" && isNaN(frm.monAccumAmt.value.replace(/,/g, ""))) {
			alert("월누계금액은(는) 숫자만 입력 가능합니다.");
			frm.monAccumAmt.focus();
			return false;
		}
		if (frm.jobRunNo.value == "") {
			alert("작업실행번호을(를) 입력하세요.");
			frm.jobRunNo.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rq/rqReservationDaySum/regist.do' : '/rq/rqReservationDaySum/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rqReservationDaySumVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					상담예약 일집계 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="sumDt">집계일자 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="sumDt" cssClass="essentiality" maxlength="8" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="sumDt" cssClass="txt" maxlength="8" />
						</c:if>
						&nbsp;<form:errors path="sumDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumOrgCd">집계조직 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="sumOrgCd" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="sumOrgCd" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="sumOrgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="consultTypeCd">상담유형 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="consultTypeCd" cssClass="essentiality" maxlength="2" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="consultTypeCd" cssClass="txt" maxlength="2" />
						</c:if>
						&nbsp;<form:errors path="consultTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="newCnt">신규건수</label></td>
					<td class="tbtd_content">
						<form:input path="newCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="newCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="doneCnt">완료건수</label></td>
					<td class="tbtd_content">
						<form:input path="doneCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="doneCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="cancelCnt">취소건수</label></td>
					<td class="tbtd_content">
						<form:input path="cancelCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="cancelCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumCnt">합계건수</label></td>
					<td class="tbtd_content">
						<form:input path="sumCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="sumCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumAmt">합계금액</label></td>
					<td class="tbtd_content">
						<form:input path="sumAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="sumAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befDayCnt">전일건수</label></td>
					<td class="tbtd_content">
						<form:input path="befDayCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="befDayCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befDayAmt">전일금액</label></td>
					<td class="tbtd_content">
						<form:input path="befDayAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="befDayAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="monAccumCnt">월누계건수</label></td>
					<td class="tbtd_content">
						<form:input path="monAccumCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="monAccumCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="monAccumAmt">월누계금액</label></td>
					<td class="tbtd_content">
						<form:input path="monAccumAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="monAccumAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="jobRunNo">작업실행번호</label></td>
					<td class="tbtd_content">
						<form:input path="jobRunNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="jobRunNo" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${rqReservationDaySumVO.regId}"/> / <c:out value="${rqReservationDaySumVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rqReservationDaySumVO.updId}"/> / <c:out value="${rqReservationDaySumVO.updDt}"/></td>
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
