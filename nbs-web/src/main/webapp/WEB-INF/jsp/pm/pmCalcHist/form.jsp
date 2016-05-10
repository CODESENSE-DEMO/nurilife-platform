<%--
	보험료계산이력 등록/수정 (TB_PM_CALC_HIST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pmCalcHistVO.calcSeq ? '등록' : '수정'}"/>
<title>보험료계산이력 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pm/pmCalcHist/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pm/pmCalcHist/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.calcSeq.value == "") {
			alert("계산순번을(를) 입력하세요.");
			frm.calcSeq.focus();
			return false;
		}
		if (frm.calcSeq.value != "" && isNaN(frm.calcSeq.value.replace(/,/g, ""))) {
			alert("계산순번은(는) 숫자만 입력 가능합니다.");
			frm.calcSeq.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.insAge.value != "" && isNaN(frm.insAge.value.replace(/,/g, ""))) {
			alert("보험나이은(는) 숫자만 입력 가능합니다.");
			frm.insAge.focus();
			return false;
		}
		if (frm.sumAssured.value != "" && isNaN(frm.sumAssured.value.replace(/,/g, ""))) {
			alert("가입금액은(는) 숫자만 입력 가능합니다.");
			frm.sumAssured.focus();
			return false;
		}
		if (frm.basePremium.value != "" && isNaN(frm.basePremium.value.replace(/,/g, ""))) {
			alert("기본보험료은(는) 숫자만 입력 가능합니다.");
			frm.basePremium.focus();
			return false;
		}
		if (frm.discAmt.value != "" && isNaN(frm.discAmt.value.replace(/,/g, ""))) {
			alert("할인액은(는) 숫자만 입력 가능합니다.");
			frm.discAmt.focus();
			return false;
		}
		if (frm.extraAmt.value != "" && isNaN(frm.extraAmt.value.replace(/,/g, ""))) {
			alert("할증액은(는) 숫자만 입력 가능합니다.");
			frm.extraAmt.focus();
			return false;
		}
		if (frm.finalPremium.value != "" && isNaN(frm.finalPremium.value.replace(/,/g, ""))) {
			alert("최종보험료은(는) 숫자만 입력 가능합니다.");
			frm.finalPremium.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pm/pmCalcHist/regist.do' : '/pm/pmCalcHist/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pmCalcHistVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험료계산이력 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="calcSeq">계산순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="calcSeq" cssClass="essentiality" maxlength="12" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="calcSeq" cssClass="txt" maxlength="12" />
						</c:if>
						&nbsp;<form:errors path="calcSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">청약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodCd">상품코드</label></td>
					<td class="tbtd_content">
						<form:input path="prodCd" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="prodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insAge">보험나이</label></td>
					<td class="tbtd_content">
						<form:input path="insAge" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="insAge" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sexCd">성별</label></td>
					<td class="tbtd_content">
						<form:input path="sexCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="sexCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumAssured">가입금액</label></td>
					<td class="tbtd_content">
						<form:input path="sumAssured" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="sumAssured" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="basePremium">기본보험료</label></td>
					<td class="tbtd_content">
						<form:input path="basePremium" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="basePremium" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="discAmt">할인액</label></td>
					<td class="tbtd_content">
						<form:input path="discAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="discAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="extraAmt">할증액</label></td>
					<td class="tbtd_content">
						<form:input path="extraAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="extraAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="finalPremium">최종보험료</label></td>
					<td class="tbtd_content">
						<form:input path="finalPremium" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="finalPremium" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="calcDt">계산일시</label></td>
					<td class="tbtd_content">
						<form:input path="calcDt" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="calcDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="calcUserId">계산자</label></td>
					<td class="tbtd_content">
						<form:input path="calcUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="calcUserId" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${pmCalcHistVO.regId}"/> / <c:out value="${pmCalcHistVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pmCalcHistVO.updId}"/> / <c:out value="${pmCalcHistVO.updDt}"/></td>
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
