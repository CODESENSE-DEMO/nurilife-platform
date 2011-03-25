<%--
	심사보류 등록/수정 (TB_UW_HOLD)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwHoldVO.contNo ? '등록' : '수정'}"/>
<title>심사보류 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwHoldList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwHold.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.holdSeq.value == "") {
			alert("보류순번을(를) 입력하세요.");
			frm.holdSeq.focus();
			return false;
		}
		if (frm.holdSeq.value != "" && isNaN(frm.holdSeq.value.replace(/,/g, ""))) {
			alert("보류순번은(는) 숫자만 입력 가능합니다.");
			frm.holdSeq.focus();
			return false;
		}
		if (frm.holdReasonCn.value == "") {
			alert("보류상세을(를) 입력하세요.");
			frm.holdReasonCn.focus();
			return false;
		}
		if (frm.holdDt.value != "" && !/^\d{8}$/.test(frm.holdDt.value)) {
			alert("보류일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.holdDt.focus();
			return false;
		}
		if (frm.releaseDt.value != "" && !/^\d{8}$/.test(frm.releaseDt.value)) {
			alert("해제일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.releaseDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwHold.do' : '/uw/updateUwHold.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwHoldVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					심사보류 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="holdSeq">보류순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="holdSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="holdSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="holdSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="holdReasonCd">보류사유</label></td>
					<td class="tbtd_content">
						<form:input path="holdReasonCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="holdReasonCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="holdReasonCn">보류상세</label></td>
					<td class="tbtd_content">
						<form:textarea path="holdReasonCn" rows="5" cols="58" />
						&nbsp;<form:errors path="holdReasonCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reqDocCd">요청서류</label></td>
					<td class="tbtd_content">
						<form:input path="reqDocCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="reqDocCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="holdDt">보류일</label></td>
					<td class="tbtd_content">
						<form:input path="holdDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="holdDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="releaseDt">해제일</label></td>
					<td class="tbtd_content">
						<form:input path="releaseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="releaseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="holdUserId">보류자</label></td>
					<td class="tbtd_content">
						<form:input path="holdUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="holdUserId" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwHoldVO.regId}"/> / <c:out value="${uwHoldVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwHoldVO.updId}"/> / <c:out value="${uwHoldVO.updDt}"/></td>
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
