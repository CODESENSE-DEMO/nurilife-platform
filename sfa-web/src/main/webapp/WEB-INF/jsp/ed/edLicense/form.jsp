<%--
	판매자격 등록/수정 (TB_ED_LICENSE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty edLicenseVO.licenseNo ? '등록' : '수정'}"/>
<title>판매자격 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ed/edLicense/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ed/edLicense/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.licenseNo.value == "") {
			alert("자격번호을(를) 입력하세요.");
			frm.licenseNo.focus();
			return false;
		}
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.acquireDt.value != "" && !/^\d{8}$/.test(frm.acquireDt.value)) {
			alert("취득일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.acquireDt.focus();
			return false;
		}
		if (frm.expireDt.value != "" && !/^\d{8}$/.test(frm.expireDt.value)) {
			alert("만료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.expireDt.focus();
			return false;
		}
		if (frm.renewCnt.value != "" && isNaN(frm.renewCnt.value.replace(/,/g, ""))) {
			alert("갱신횟수은(는) 숫자만 입력 가능합니다.");
			frm.renewCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ed/edLicense/regist.do' : '/ed/edLicense/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="edLicenseVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					판매자격 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="licenseNo">자격번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="licenseNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="licenseNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="licenseNo" />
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
					<td class="tbtd_caption"><label for="licenseTypeCd">자격유형</label></td>
					<td class="tbtd_content">
						<form:input path="licenseTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="licenseTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acquireDt">취득일자</label></td>
					<td class="tbtd_content">
						<form:input path="acquireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="acquireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expireDt">만료일자</label></td>
					<td class="tbtd_content">
						<form:input path="expireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="expireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="issueOrgNm">발급기관명</label></td>
					<td class="tbtd_content">
						<form:input path="issueOrgNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="issueOrgNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="renewCnt">갱신횟수</label></td>
					<td class="tbtd_content">
						<form:input path="renewCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="renewCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="variableYn">변액판매가능여부</label></td>
					<td class="tbtd_content">
						<form:select path="variableYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="variableYn" />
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
					<td class="tbtd_content"><c:out value="${edLicenseVO.regId}"/> / <c:out value="${edLicenseVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${edLicenseVO.updId}"/> / <c:out value="${edLicenseVO.updDt}"/></td>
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
