<%--
	심사룰마스터 등록/수정 (TB_UW_RULE_MST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwRuleMstVO.ruleVer ? '등록' : '수정'}"/>
<title>심사룰마스터 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwRuleMstList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwRuleMst.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.ruleVer.value == "") {
			alert("룰버전을(를) 입력하세요.");
			frm.ruleVer.focus();
			return false;
		}
		if (frm.ruleId.value == "") {
			alert("룰ID을(를) 입력하세요.");
			frm.ruleId.focus();
			return false;
		}
		if (frm.ruleNm.value == "") {
			alert("룰명을(를) 입력하세요.");
			frm.ruleNm.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwRuleMst.do' : '/uw/updateUwRuleMst.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwRuleMstVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					심사룰마스터 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="ruleVer">룰버전 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="ruleVer" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="ruleVer" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="ruleVer" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ruleId">룰ID *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="ruleId" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="ruleId" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="ruleId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ruleNm">룰명</label></td>
					<td class="tbtd_content">
						<form:input path="ruleNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="ruleNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodCatCd">적용상품분류</label></td>
					<td class="tbtd_content">
						<form:input path="prodCatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="prodCatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ruleTypeCd">룰유형</label></td>
					<td class="tbtd_content">
						<form:input path="ruleTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="ruleTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="paramVal1">파라미터1</label></td>
					<td class="tbtd_content">
						<form:input path="paramVal1" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="paramVal1" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="paramVal2">파라미터2</label></td>
					<td class="tbtd_content">
						<form:input path="paramVal2" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="paramVal2" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="useAt">사용여부</label></td>
					<td class="tbtd_content">
						<form:select path="useAt" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="useAt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwRuleMstVO.regId}"/> / <c:out value="${uwRuleMstVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwRuleMstVO.updId}"/> / <c:out value="${uwRuleMstVO.updDt}"/></td>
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
