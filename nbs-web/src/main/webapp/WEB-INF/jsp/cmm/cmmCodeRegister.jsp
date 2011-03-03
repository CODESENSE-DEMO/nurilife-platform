<%--
	공통코드그룹 등록/수정 (TB_CMM_CODE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cmmCodeVO.codeId ? '등록' : '수정'}"/>
<title>공통코드그룹 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cmm/cmmCodeList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cmm/deleteCmmCode.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.codeId.value == "") {
			alert("코드그룹ID을(를) 입력하세요.");
			frm.codeId.focus();
			return false;
		}
		if (frm.codeIdNm.value == "") {
			alert("코드그룹명을(를) 입력하세요.");
			frm.codeIdNm.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cmm/addCmmCode.do' : '/cmm/updateCmmCode.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cmmCodeVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					공통코드그룹 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="codeId">코드그룹ID *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="codeId" cssClass="essentiality" maxlength="6" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="codeId" cssClass="txt" maxlength="6" />
						</c:if>
						&nbsp;<form:errors path="codeId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="codeIdNm">코드그룹명</label></td>
					<td class="tbtd_content">
						<form:input path="codeIdNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="codeIdNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="codeIdDc">코드그룹설명</label></td>
					<td class="tbtd_content">
						<form:input path="codeIdDc" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="codeIdDc" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="clCode">분류코드</label></td>
					<td class="tbtd_content">
						<form:input path="clCode" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="clCode" />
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
					<td class="tbtd_content"><c:out value="${cmmCodeVO.regId}"/> / <c:out value="${cmmCodeVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cmmCodeVO.updId}"/> / <c:out value="${cmmCodeVO.updDt}"/></td>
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
