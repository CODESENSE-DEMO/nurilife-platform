<%--
	심사권한 등록/수정 (TB_UW_AUTHORITY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwAuthorityVO.uwGradeCd ? '등록' : '수정'}"/>
<title>심사권한 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwAuthorityList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwAuthority.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.uwGradeCd.value == "") {
			alert("심사자등급을(를) 입력하세요.");
			frm.uwGradeCd.focus();
			return false;
		}
		if (frm.gradeNm.value == "") {
			alert("등급명을(를) 입력하세요.");
			frm.gradeNm.focus();
			return false;
		}
		if (frm.maxSumAssured.value != "" && isNaN(frm.maxSumAssured.value.replace(/,/g, ""))) {
			alert("최대승인금액은(는) 숫자만 입력 가능합니다.");
			frm.maxSumAssured.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwAuthority.do' : '/uw/updateUwAuthority.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwAuthorityVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					심사권한 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="uwGradeCd">심사자등급 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="uwGradeCd" cssClass="essentiality" maxlength="1" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="uwGradeCd" cssClass="txt" maxlength="1" />
						</c:if>
						&nbsp;<form:errors path="uwGradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="gradeNm">등급명</label></td>
					<td class="tbtd_content">
						<form:input path="gradeNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="gradeNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="maxSumAssured">최대승인금액</label></td>
					<td class="tbtd_content">
						<form:input path="maxSumAssured" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="maxSumAssured" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rejectAuthYn">거절권한</label></td>
					<td class="tbtd_content">
						<form:select path="rejectAuthYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="rejectAuthYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="substdAuthYn">표준미달체승인권한</label></td>
					<td class="tbtd_content">
						<form:select path="substdAuthYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="substdAuthYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwAuthorityVO.regId}"/> / <c:out value="${uwAuthorityVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwAuthorityVO.updId}"/> / <c:out value="${uwAuthorityVO.updDt}"/></td>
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
