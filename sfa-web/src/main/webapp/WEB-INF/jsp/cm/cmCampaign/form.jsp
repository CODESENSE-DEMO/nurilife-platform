<%--
	캠페인 등록/수정 (TB_CM_CAMPAIGN)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cmCampaignVO.campNo ? '등록' : '수정'}"/>
<title>캠페인 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cm/cmCampaign/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cm/cmCampaign/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.campNo.value == "") {
			alert("캠페인번호을(를) 입력하세요.");
			frm.campNo.focus();
			return false;
		}
		if (frm.campNm.value == "") {
			alert("캠페인명을(를) 입력하세요.");
			frm.campNm.focus();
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
		if (frm.targetCnt.value != "" && isNaN(frm.targetCnt.value.replace(/,/g, ""))) {
			alert("대상건수은(는) 숫자만 입력 가능합니다.");
			frm.targetCnt.focus();
			return false;
		}
		if (frm.budgetAmt.value != "" && isNaN(frm.budgetAmt.value.replace(/,/g, ""))) {
			alert("예산금액은(는) 숫자만 입력 가능합니다.");
			frm.budgetAmt.focus();
			return false;
		}
		if (frm.usedAmt.value != "" && isNaN(frm.usedAmt.value.replace(/,/g, ""))) {
			alert("집행금액은(는) 숫자만 입력 가능합니다.");
			frm.usedAmt.focus();
			return false;
		}
		if (frm.goalRate.value != "" && isNaN(frm.goalRate.value.replace(/,/g, ""))) {
			alert("목표달성률은(는) 숫자만 입력 가능합니다.");
			frm.goalRate.focus();
			return false;
		}
		if (frm.contactLimitCnt.value != "" && isNaN(frm.contactLimitCnt.value.replace(/,/g, ""))) {
			alert("접촉제한횟수은(는) 숫자만 입력 가능합니다.");
			frm.contactLimitCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cm/cmCampaign/regist.do' : '/cm/cmCampaign/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cmCampaignVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					캠페인 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="campNo">캠페인번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="campNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="campNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="campNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="campNm">캠페인명</label></td>
					<td class="tbtd_content">
						<form:input path="campNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="campNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="campTypeCd">캠페인유형</label></td>
					<td class="tbtd_content">
						<form:input path="campTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="campTypeCd" />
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
					<td class="tbtd_caption"><label for="targetCnt">대상건수</label></td>
					<td class="tbtd_content">
						<form:input path="targetCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="targetCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="budgetAmt">예산금액</label></td>
					<td class="tbtd_content">
						<form:input path="budgetAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="budgetAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="usedAmt">집행금액</label></td>
					<td class="tbtd_content">
						<form:input path="usedAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="usedAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="goalRate">목표달성률</label></td>
					<td class="tbtd_content">
						<form:input path="goalRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="goalRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ownerDeptCd">주관부서</label></td>
					<td class="tbtd_content">
						<form:input path="ownerDeptCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="ownerDeptCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contactLimitCnt">접촉제한횟수</label></td>
					<td class="tbtd_content">
						<form:input path="contactLimitCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="contactLimitCnt" />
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
					<td class="tbtd_content"><c:out value="${cmCampaignVO.regId}"/> / <c:out value="${cmCampaignVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cmCampaignVO.updId}"/> / <c:out value="${cmCampaignVO.updDt}"/></td>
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
