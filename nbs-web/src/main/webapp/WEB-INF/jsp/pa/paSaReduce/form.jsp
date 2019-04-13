<%--
	감액 등록/수정 (TB_PA_SA_REDUCE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty paSaReduceVO.contNo ? '등록' : '수정'}"/>
<title>감액 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pa/paSaReduce/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pa/paSaReduce/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("증권번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.reduceSeq.value == "") {
			alert("감액순번을(를) 입력하세요.");
			frm.reduceSeq.focus();
			return false;
		}
		if (frm.reduceSeq.value != "" && isNaN(frm.reduceSeq.value.replace(/,/g, ""))) {
			alert("감액순번은(는) 숫자만 입력 가능합니다.");
			frm.reduceSeq.focus();
			return false;
		}
		if (frm.befSa.value != "" && isNaN(frm.befSa.value.replace(/,/g, ""))) {
			alert("변경전가입금액은(는) 숫자만 입력 가능합니다.");
			frm.befSa.focus();
			return false;
		}
		if (frm.aftSa.value != "" && isNaN(frm.aftSa.value.replace(/,/g, ""))) {
			alert("변경후가입금액은(는) 숫자만 입력 가능합니다.");
			frm.aftSa.focus();
			return false;
		}
		if (frm.refundAmt.value != "" && isNaN(frm.refundAmt.value.replace(/,/g, ""))) {
			alert("감액환급금은(는) 숫자만 입력 가능합니다.");
			frm.refundAmt.focus();
			return false;
		}
		if (frm.applyDt.value != "" && !/^\d{8}$/.test(frm.applyDt.value)) {
			alert("적용일은(는) YYYYMMDD 형식으로 입력하세요.");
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pa/paSaReduce/regist.do' : '/pa/paSaReduce/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="paSaReduceVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					감액 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">증권번호 *</label></td>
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
					<td class="tbtd_caption"><label for="reduceSeq">감액순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="reduceSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="reduceSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="reduceSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befSa">변경전가입금액</label></td>
					<td class="tbtd_content">
						<form:input path="befSa" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="befSa" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aftSa">변경후가입금액</label></td>
					<td class="tbtd_content">
						<form:input path="aftSa" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="aftSa" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="refundAmt">감액환급금</label></td>
					<td class="tbtd_content">
						<form:input path="refundAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="refundAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyDt">적용일</label></td>
					<td class="tbtd_content">
						<form:input path="applyDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">처리상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${paSaReduceVO.regId}"/> / <c:out value="${paSaReduceVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${paSaReduceVO.updId}"/> / <c:out value="${paSaReduceVO.updDt}"/></td>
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
