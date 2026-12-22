<%--
	위촉 등록/수정 (TB_RM_RECRUIT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rmRecruitVO.recruitNo ? '등록' : '수정'}"/>
<title>위촉 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rm/rmRecruit/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rm/rmRecruit/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.recruitNo.value == "") {
			alert("위촉번호을(를) 입력하세요.");
			frm.recruitNo.focus();
			return false;
		}
		if (frm.agentNm.value == "") {
			alert("설계사명을(를) 입력하세요.");
			frm.agentNm.focus();
			return false;
		}
		if (frm.applyDt.value != "" && !/^\d{8}$/.test(frm.applyDt.value)) {
			alert("신청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyDt.focus();
			return false;
		}
		if (frm.recruitDt.value != "" && !/^\d{8}$/.test(frm.recruitDt.value)) {
			alert("위촉일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.recruitDt.focus();
			return false;
		}
		if (frm.settleAmt.value != "" && isNaN(frm.settleAmt.value.replace(/,/g, ""))) {
			alert("정착지원금액은(는) 숫자만 입력 가능합니다.");
			frm.settleAmt.focus();
			return false;
		}
		if (frm.guaranteeAmt.value != "" && isNaN(frm.guaranteeAmt.value.replace(/,/g, ""))) {
			alert("보증금액은(는) 숫자만 입력 가능합니다.");
			frm.guaranteeAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rm/rmRecruit/regist.do' : '/rm/rmRecruit/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rmRecruitVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					위촉 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="recruitNo">위촉번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="recruitNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="recruitNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="recruitNo" />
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
					<td class="tbtd_caption"><label for="mobileNo">휴대폰번호</label></td>
					<td class="tbtd_content">
						<form:input path="mobileNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="mobileNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgCd">소속조직</label></td>
					<td class="tbtd_content">
						<form:input path="orgCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="orgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recruiterCd">유치자코드</label></td>
					<td class="tbtd_content">
						<form:input path="recruiterCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="recruiterCd" />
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
					<td class="tbtd_caption"><label for="recruitDt">위촉일자</label></td>
					<td class="tbtd_content">
						<form:input path="recruitDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="recruitDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="careerTypeCd">경력구분</label></td>
					<td class="tbtd_content">
						<form:input path="careerTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="careerTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="settleAmt">정착지원금액</label></td>
					<td class="tbtd_content">
						<form:input path="settleAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="settleAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="guaranteeAmt">보증금액</label></td>
					<td class="tbtd_content">
						<form:input path="guaranteeAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="guaranteeAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crossSellYn">교차모집여부</label></td>
					<td class="tbtd_content">
						<form:select path="crossSellYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="crossSellYn" />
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
					<td class="tbtd_content"><c:out value="${rmRecruitVO.regId}"/> / <c:out value="${rmRecruitVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rmRecruitVO.updId}"/> / <c:out value="${rmRecruitVO.updDt}"/></td>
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
