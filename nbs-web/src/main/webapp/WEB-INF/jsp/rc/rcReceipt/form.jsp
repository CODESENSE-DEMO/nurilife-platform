<%--
	수납 등록/수정 (TB_RC_RECEIPT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rcReceiptVO.contNo ? '등록' : '수정'}"/>
<title>수납 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rc/rcReceipt/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rc/rcReceipt/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.rcptSeq.value == "") {
			alert("수납순번을(를) 입력하세요.");
			frm.rcptSeq.focus();
			return false;
		}
		if (frm.rcptSeq.value != "" && isNaN(frm.rcptSeq.value.replace(/,/g, ""))) {
			alert("수납순번은(는) 숫자만 입력 가능합니다.");
			frm.rcptSeq.focus();
			return false;
		}
		if (frm.rcptAmt.value != "" && isNaN(frm.rcptAmt.value.replace(/,/g, ""))) {
			alert("수납금액은(는) 숫자만 입력 가능합니다.");
			frm.rcptAmt.focus();
			return false;
		}
		if (frm.rcptDt.value != "" && !/^\d{8}$/.test(frm.rcptDt.value)) {
			alert("수납일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.rcptDt.focus();
			return false;
		}
		if (frm.payTimes.value != "" && isNaN(frm.payTimes.value.replace(/,/g, ""))) {
			alert("납입회차은(는) 숫자만 입력 가능합니다.");
			frm.payTimes.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rc/rcReceipt/regist.do' : '/rc/rcReceipt/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rcReceiptVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					수납 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="rcptSeq">수납순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="rcptSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="rcptSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="rcptSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rcptTypeCd">수납유형</label></td>
					<td class="tbtd_content">
						<form:input path="rcptTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="rcptTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rcptAmt">수납금액</label></td>
					<td class="tbtd_content">
						<form:input path="rcptAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="rcptAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rcptDt">수납일</label></td>
					<td class="tbtd_content">
						<form:input path="rcptDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="rcptDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTimes">납입회차</label></td>
					<td class="tbtd_content">
						<form:input path="payTimes" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="payTimes" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rcptMethodCd">수납방법</label></td>
					<td class="tbtd_content">
						<form:input path="rcptMethodCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="rcptMethodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="cancelYn">취소여부</label></td>
					<td class="tbtd_content">
						<form:select path="cancelYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="cancelYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${rcReceiptVO.regId}"/> / <c:out value="${rcReceiptVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rcReceiptVO.updId}"/> / <c:out value="${rcReceiptVO.updDt}"/></td>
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
