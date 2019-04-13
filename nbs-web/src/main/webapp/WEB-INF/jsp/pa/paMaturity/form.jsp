<%--
	만기 등록/수정 (TB_PA_MATURITY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty paMaturityVO.contNo ? '등록' : '수정'}"/>
<title>만기 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pa/paMaturity/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pa/paMaturity/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("증권번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.maturityDt.value != "" && !/^\d{8}$/.test(frm.maturityDt.value)) {
			alert("만기일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.maturityDt.focus();
			return false;
		}
		if (frm.maturityAmt.value != "" && isNaN(frm.maturityAmt.value.replace(/,/g, ""))) {
			alert("만기환급금은(는) 숫자만 입력 가능합니다.");
			frm.maturityAmt.focus();
			return false;
		}
		if (frm.dividendAmt.value != "" && isNaN(frm.dividendAmt.value.replace(/,/g, ""))) {
			alert("배당금은(는) 숫자만 입력 가능합니다.");
			frm.dividendAmt.focus();
			return false;
		}
		if (frm.taxAmt.value != "" && isNaN(frm.taxAmt.value.replace(/,/g, ""))) {
			alert("세액은(는) 숫자만 입력 가능합니다.");
			frm.taxAmt.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("지급액은(는) 숫자만 입력 가능합니다.");
			frm.payAmt.focus();
			return false;
		}
		if (frm.noticeDt.value != "" && !/^\d{8}$/.test(frm.noticeDt.value)) {
			alert("안내일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.noticeDt.focus();
			return false;
		}
		if (frm.payDt.value != "" && !/^\d{8}$/.test(frm.payDt.value)) {
			alert("지급일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.payDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pa/paMaturity/regist.do' : '/pa/paMaturity/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="paMaturityVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					만기 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="maturityDt">만기일</label></td>
					<td class="tbtd_content">
						<form:input path="maturityDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="maturityDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="maturityAmt">만기환급금</label></td>
					<td class="tbtd_content">
						<form:input path="maturityAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="maturityAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dividendAmt">배당금</label></td>
					<td class="tbtd_content">
						<form:input path="dividendAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="dividendAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxAmt">세액</label></td>
					<td class="tbtd_content">
						<form:input path="taxAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="taxAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">지급액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="noticeDt">안내일</label></td>
					<td class="tbtd_content">
						<form:input path="noticeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="noticeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDt">지급일</label></td>
					<td class="tbtd_content">
						<form:input path="payDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${paMaturityVO.regId}"/> / <c:out value="${paMaturityVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${paMaturityVO.updId}"/> / <c:out value="${paMaturityVO.updDt}"/></td>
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
