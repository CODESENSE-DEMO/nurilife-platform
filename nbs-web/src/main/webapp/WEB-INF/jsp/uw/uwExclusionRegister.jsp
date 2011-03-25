<%--
	부담보 등록/수정 (TB_UW_EXCLUSION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwExclusionVO.contNo ? '등록' : '수정'}"/>
<title>부담보 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwExclusionList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwExclusion.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.exclSeq.value == "") {
			alert("부담보순번을(를) 입력하세요.");
			frm.exclSeq.focus();
			return false;
		}
		if (frm.exclSeq.value != "" && isNaN(frm.exclSeq.value.replace(/,/g, ""))) {
			alert("부담보순번은(는) 숫자만 입력 가능합니다.");
			frm.exclSeq.focus();
			return false;
		}
		if (frm.exclPartNm.value == "") {
			alert("부담보부위명을(를) 입력하세요.");
			frm.exclPartNm.focus();
			return false;
		}
		if (frm.exclPeriodYy.value != "" && isNaN(frm.exclPeriodYy.value.replace(/,/g, ""))) {
			alert("부담보기간은(는) 숫자만 입력 가능합니다.");
			frm.exclPeriodYy.focus();
			return false;
		}
		if (frm.exclStartDt.value != "" && !/^\d{8}$/.test(frm.exclStartDt.value)) {
			alert("시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.exclStartDt.focus();
			return false;
		}
		if (frm.exclEndDt.value != "" && !/^\d{8}$/.test(frm.exclEndDt.value)) {
			alert("종료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.exclEndDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwExclusion.do' : '/uw/updateUwExclusion.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwExclusionVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					부담보 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">청약번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclSeq">부담보순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="exclSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="exclSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="exclSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclPartCd">부담보부위</label></td>
					<td class="tbtd_content">
						<form:input path="exclPartCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="exclPartCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclPartNm">부담보부위명</label></td>
					<td class="tbtd_content">
						<form:input path="exclPartNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="exclPartNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclPeriodYy">부담보기간</label></td>
					<td class="tbtd_content">
						<form:input path="exclPeriodYy" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="exclPeriodYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclStartDt">시작일</label></td>
					<td class="tbtd_content">
						<form:input path="exclStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="exclStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="exclEndDt">종료일</label></td>
					<td class="tbtd_content">
						<form:input path="exclEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="exclEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="riderCd">대상특약</label></td>
					<td class="tbtd_content">
						<form:input path="riderCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="riderCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwExclusionVO.regId}"/> / <c:out value="${uwExclusionVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwExclusionVO.updId}"/> / <c:out value="${uwExclusionVO.updDt}"/></td>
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
