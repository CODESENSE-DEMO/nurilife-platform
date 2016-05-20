<%--
	보험금청구 등록/수정 (TB_CL_CLAIM)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty clClaimVO.claimNo ? '등록' : '수정'}"/>
<title>보험금청구 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cl/clClaim/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cl/clClaim/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.claimNo.value == "") {
			alert("청구번호을(를) 입력하세요.");
			frm.claimNo.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.accidentDt.value != "" && !/^\d{8}$/.test(frm.accidentDt.value)) {
			alert("사고일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.accidentDt.focus();
			return false;
		}
		if (frm.hospitalDays.value != "" && isNaN(frm.hospitalDays.value.replace(/,/g, ""))) {
			alert("입원일수은(는) 숫자만 입력 가능합니다.");
			frm.hospitalDays.focus();
			return false;
		}
		if (frm.coveredAmt.value != "" && isNaN(frm.coveredAmt.value.replace(/,/g, ""))) {
			alert("급여본인부담금은(는) 숫자만 입력 가능합니다.");
			frm.coveredAmt.focus();
			return false;
		}
		if (frm.nonCoveredAmt.value != "" && isNaN(frm.nonCoveredAmt.value.replace(/,/g, ""))) {
			alert("비급여금액은(는) 숫자만 입력 가능합니다.");
			frm.nonCoveredAmt.focus();
			return false;
		}
		if (frm.claimAmt.value != "" && isNaN(frm.claimAmt.value.replace(/,/g, ""))) {
			alert("청구금액은(는) 숫자만 입력 가능합니다.");
			frm.claimAmt.focus();
			return false;
		}
		if (frm.claimDt.value != "" && !/^\d{8}$/.test(frm.claimDt.value)) {
			alert("청구일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.claimDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cl/clClaim/regist.do' : '/cl/clClaim/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="clClaimVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험금청구 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="claimNo">청구번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="claimNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="claimNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="claimNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">청약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimTypeCd">청구유형</label></td>
					<td class="tbtd_content">
						<form:input path="claimTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="claimTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="accidentDt">사고일</label></td>
					<td class="tbtd_content">
						<form:input path="accidentDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="accidentDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diagCd">진단코드</label></td>
					<td class="tbtd_content">
						<form:input path="diagCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="diagCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diagNm">진단명</label></td>
					<td class="tbtd_content">
						<form:input path="diagNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="diagNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hospitalNm">병원명</label></td>
					<td class="tbtd_content">
						<form:input path="hospitalNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="hospitalNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hospitalDays">입원일수</label></td>
					<td class="tbtd_content">
						<form:input path="hospitalDays" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="hospitalDays" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="surgeryCd">수술코드</label></td>
					<td class="tbtd_content">
						<form:input path="surgeryCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="surgeryCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="coveredAmt">급여본인부담금</label></td>
					<td class="tbtd_content">
						<form:input path="coveredAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="coveredAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="nonCoveredAmt">비급여금액</label></td>
					<td class="tbtd_content">
						<form:input path="nonCoveredAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="nonCoveredAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimAmt">청구금액</label></td>
					<td class="tbtd_content">
						<form:input path="claimAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="claimAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimDt">청구일</label></td>
					<td class="tbtd_content">
						<form:input path="claimDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="claimDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">처리상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="investYn">조사여부</label></td>
					<td class="tbtd_content">
						<form:select path="investYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="investYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${clClaimVO.regId}"/> / <c:out value="${clClaimVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${clClaimVO.updId}"/> / <c:out value="${clClaimVO.updDt}"/></td>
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
