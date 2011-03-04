<%--
	초회보험료납입 등록/수정 (TB_NB_PAY_INFO)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty nbPayInfoVO.contNo ? '등록' : '수정'}"/>
<title>초회보험료납입 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/nb/nbPayInfoList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/nb/deleteNbPayInfo.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.bankCd.value == "") {
			alert("은행코드을(를) 입력하세요.");
			frm.bankCd.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("납입금액은(는) 숫자만 입력 가능합니다.");
			frm.payAmt.focus();
			return false;
		}
		if (frm.payDt.value != "" && !/^\d{8}$/.test(frm.payDt.value)) {
			alert("납입일은(는) YYYYMMDD 형식으로 입력하세요.");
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/nb/addNbPayInfo.do' : '/nb/updateNbPayInfo.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="nbPayInfoVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					초회보험료납입 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="payMethodCd">납입방법</label></td>
					<td class="tbtd_content">
						<form:input path="payMethodCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payMethodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bankCd">은행코드</label></td>
					<td class="tbtd_content">
						<form:input path="bankCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="bankCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctNo">계좌번호</label></td>
					<td class="tbtd_content">
						<form:input path="acctNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="acctNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="cardNo">카드번호</label></td>
					<td class="tbtd_content">
						<form:input path="cardNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="cardNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">납입금액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDt">납입일</label></td>
					<td class="tbtd_content">
						<form:input path="payDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payStatCd">납입상태</label></td>
					<td class="tbtd_content">
						<form:input path="payStatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payStatCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${nbPayInfoVO.regId}"/> / <c:out value="${nbPayInfoVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${nbPayInfoVO.updId}"/> / <c:out value="${nbPayInfoVO.updDt}"/></td>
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
