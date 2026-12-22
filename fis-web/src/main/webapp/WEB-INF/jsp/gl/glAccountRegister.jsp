<%--
	계정과목 등록/수정 (TB_GL_ACCOUNT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty glAccountVO.acctCd ? '등록' : '수정'}"/>
<title>계정과목 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/gl/glAccountList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/gl/deleteGlAccount.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.acctCd.value == "") {
			alert("계정코드을(를) 입력하세요.");
			frm.acctCd.focus();
			return false;
		}
		if (frm.acctNm.value == "") {
			alert("계정명을(를) 입력하세요.");
			frm.acctNm.focus();
			return false;
		}
		if (frm.useStartDt.value != "" && !/^\d{8}$/.test(frm.useStartDt.value)) {
			alert("사용시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.useStartDt.focus();
			return false;
		}
		if (frm.useEndDt.value != "" && !/^\d{8}$/.test(frm.useEndDt.value)) {
			alert("사용종료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.useEndDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/gl/addGlAccount.do' : '/gl/updateGlAccount.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="glAccountVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계정과목 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="acctCd">계정코드 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="acctCd" cssClass="essentiality" maxlength="8" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="acctCd" cssClass="txt" maxlength="8" />
						</c:if>
						&nbsp;<form:errors path="acctCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctNm">계정명</label></td>
					<td class="tbtd_content">
						<form:input path="acctNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="acctNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="upperAcctCd">상위계정</label></td>
					<td class="tbtd_content">
						<form:input path="upperAcctCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="upperAcctCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctTypeCd">계정유형</label></td>
					<td class="tbtd_content">
						<form:input path="acctTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="acctTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="drCrCd">차대구분</label></td>
					<td class="tbtd_content">
						<form:input path="drCrCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="drCrCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mgmtItemYn">관리항목필수여부</label></td>
					<td class="tbtd_content">
						<form:select path="mgmtItemYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="mgmtItemYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="budgetCtrlYn">예산통제여부</label></td>
					<td class="tbtd_content">
						<form:select path="budgetCtrlYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="budgetCtrlYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="useStartDt">사용시작일</label></td>
					<td class="tbtd_content">
						<form:input path="useStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="useStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="useEndDt">사용종료일</label></td>
					<td class="tbtd_content">
						<form:input path="useEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="useEndDt" />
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
					<td class="tbtd_content"><c:out value="${glAccountVO.regId}"/> / <c:out value="${glAccountVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${glAccountVO.updId}"/> / <c:out value="${glAccountVO.updDt}"/></td>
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
