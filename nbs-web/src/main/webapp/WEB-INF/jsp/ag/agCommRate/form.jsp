<%--
	수수료율 등록/수정 (TB_AG_COMM_RATE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty agCommRateVO.prodCatCd ? '등록' : '수정'}"/>
<title>수수료율 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ag/agCommRate/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ag/agCommRate/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.prodCatCd.value == "") {
			alert("상품분류을(를) 입력하세요.");
			frm.prodCatCd.focus();
			return false;
		}
		if (frm.channelCd.value == "") {
			alert("채널을(를) 입력하세요.");
			frm.channelCd.focus();
			return false;
		}
		if (frm.commTypeCd.value == "") {
			alert("수수료유형을(를) 입력하세요.");
			frm.commTypeCd.focus();
			return false;
		}
		if (frm.yearSeq.value != "" && isNaN(frm.yearSeq.value.replace(/,/g, ""))) {
			alert("차년도은(는) 숫자만 입력 가능합니다.");
			frm.yearSeq.focus();
			return false;
		}
		if (frm.commRate.value != "" && isNaN(frm.commRate.value.replace(/,/g, ""))) {
			alert("수수료율은(는) 숫자만 입력 가능합니다.");
			frm.commRate.focus();
			return false;
		}
		if (frm.applyStartDt.value != "" && !/^\d{8}$/.test(frm.applyStartDt.value)) {
			alert("적용시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyStartDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ag/agCommRate/regist.do' : '/ag/agCommRate/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="agCommRateVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					수수료율 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="prodCatCd">상품분류 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="prodCatCd" cssClass="essentiality" maxlength="2" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="prodCatCd" cssClass="txt" maxlength="2" />
						</c:if>
						&nbsp;<form:errors path="prodCatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="channelCd">채널 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="channelCd" cssClass="essentiality" maxlength="2" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="channelCd" cssClass="txt" maxlength="2" />
						</c:if>
						&nbsp;<form:errors path="channelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="commTypeCd">수수료유형 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="commTypeCd" cssClass="essentiality" maxlength="2" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="commTypeCd" cssClass="txt" maxlength="2" />
						</c:if>
						&nbsp;<form:errors path="commTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="yearSeq">차년도</label></td>
					<td class="tbtd_content">
						<form:input path="yearSeq" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="yearSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="commRate">수수료율</label></td>
					<td class="tbtd_content">
						<form:input path="commRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="commRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyStartDt">적용시작일</label></td>
					<td class="tbtd_content">
						<form:input path="applyStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyStartDt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${agCommRateVO.regId}"/> / <c:out value="${agCommRateVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${agCommRateVO.updId}"/> / <c:out value="${agCommRateVO.updDt}"/></td>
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
