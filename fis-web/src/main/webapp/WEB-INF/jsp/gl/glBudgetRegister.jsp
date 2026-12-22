<%--
	예산 등록/수정 (TB_GL_BUDGET)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty glBudgetVO.budgetNo ? '등록' : '수정'}"/>
<title>예산 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/gl/glBudgetList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/gl/deleteGlBudget.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.budgetNo.value == "") {
			alert("예산번호을(를) 입력하세요.");
			frm.budgetNo.focus();
			return false;
		}
		if (frm.budgetYy.value == "") {
			alert("예산연도을(를) 입력하세요.");
			frm.budgetYy.focus();
			return false;
		}
		if (frm.orgBudgetAmt.value != "" && isNaN(frm.orgBudgetAmt.value.replace(/,/g, ""))) {
			alert("최초예산액은(는) 숫자만 입력 가능합니다.");
			frm.orgBudgetAmt.focus();
			return false;
		}
		if (frm.addBudgetAmt.value != "" && isNaN(frm.addBudgetAmt.value.replace(/,/g, ""))) {
			alert("추경예산액은(는) 숫자만 입력 가능합니다.");
			frm.addBudgetAmt.focus();
			return false;
		}
		if (frm.usedAmt.value != "" && isNaN(frm.usedAmt.value.replace(/,/g, ""))) {
			alert("집행금액은(는) 숫자만 입력 가능합니다.");
			frm.usedAmt.focus();
			return false;
		}
		if (frm.applyDt.value != "" && !/^\d{8}$/.test(frm.applyDt.value)) {
			alert("적용일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/gl/addGlBudget.do' : '/gl/updateGlBudget.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="glBudgetVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					예산 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="budgetNo">예산번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="budgetNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="budgetNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="budgetNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="budgetYy">예산연도</label></td>
					<td class="tbtd_content">
						<form:input path="budgetYy" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="budgetYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deptCd">부서코드</label></td>
					<td class="tbtd_content">
						<form:input path="deptCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="deptCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctCd">계정코드</label></td>
					<td class="tbtd_content">
						<form:input path="acctCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="acctCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="budgetNm">예산명</label></td>
					<td class="tbtd_content">
						<form:input path="budgetNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="budgetNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgBudgetAmt">최초예산액</label></td>
					<td class="tbtd_content">
						<form:input path="orgBudgetAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="orgBudgetAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="addBudgetAmt">추경예산액</label></td>
					<td class="tbtd_content">
						<form:input path="addBudgetAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="addBudgetAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="usedAmt">집행금액</label></td>
					<td class="tbtd_content">
						<form:input path="usedAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="usedAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ctrlTypeCd">통제방식</label></td>
					<td class="tbtd_content">
						<form:input path="ctrlTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="ctrlTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyDt">적용일자</label></td>
					<td class="tbtd_content">
						<form:input path="applyDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyDt" />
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
					<td class="tbtd_content"><c:out value="${glBudgetVO.regId}"/> / <c:out value="${glBudgetVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${glBudgetVO.updId}"/> / <c:out value="${glBudgetVO.updDt}"/></td>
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
