<%--
	조직차원 등록/수정 (TB_DM_DIM_ORG)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty dmDimOrgVO.orgKey ? '등록' : '수정'}"/>
<title>조직차원 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/dm/dmDimOrg/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/dm/dmDimOrg/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.orgKey.value == "") {
			alert("조직키을(를) 입력하세요.");
			frm.orgKey.focus();
			return false;
		}
		if (frm.orgCd.value == "") {
			alert("조직코드을(를) 입력하세요.");
			frm.orgCd.focus();
			return false;
		}
		if (frm.orgLevel.value != "" && isNaN(frm.orgLevel.value.replace(/,/g, ""))) {
			alert("조직레벨은(는) 숫자만 입력 가능합니다.");
			frm.orgLevel.focus();
			return false;
		}
		if (frm.validStartDt.value != "" && !/^\d{8}$/.test(frm.validStartDt.value)) {
			alert("유효시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.validStartDt.focus();
			return false;
		}
		if (frm.validEndDt.value != "" && !/^\d{8}$/.test(frm.validEndDt.value)) {
			alert("유효종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.validEndDt.focus();
			return false;
		}
		if (frm.headCnt.value != "" && isNaN(frm.headCnt.value.replace(/,/g, ""))) {
			alert("인원수은(는) 숫자만 입력 가능합니다.");
			frm.headCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/dm/dmDimOrg/regist.do' : '/dm/dmDimOrg/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="dmDimOrgVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					조직차원 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="orgKey">조직키 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="orgKey" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="orgKey" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="orgKey" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgCd">조직코드</label></td>
					<td class="tbtd_content">
						<form:input path="orgCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="orgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgNm">조직명</label></td>
					<td class="tbtd_content">
						<form:input path="orgNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="orgNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="upperOrgCd">상위조직</label></td>
					<td class="tbtd_content">
						<form:input path="upperOrgCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="upperOrgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgLevel">조직레벨</label></td>
					<td class="tbtd_content">
						<form:input path="orgLevel" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="orgLevel" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgTypeCd">조직유형</label></td>
					<td class="tbtd_content">
						<form:input path="orgTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="orgTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="validStartDt">유효시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="validStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="validStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="validEndDt">유효종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="validEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="validEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="headCnt">인원수</label></td>
					<td class="tbtd_content">
						<form:input path="headCnt" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="headCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeYn">폐쇄여부</label></td>
					<td class="tbtd_content">
						<form:select path="closeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="closeYn" />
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
					<td class="tbtd_content"><c:out value="${dmDimOrgVO.regId}"/> / <c:out value="${dmDimOrgVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${dmDimOrgVO.updId}"/> / <c:out value="${dmDimOrgVO.updDt}"/></td>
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
