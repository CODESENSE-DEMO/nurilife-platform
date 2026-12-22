<%--
	수익증권 등록/수정 (TB_IV_FUND)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ivFundVO.fundNo ? '등록' : '수정'}"/>
<title>수익증권 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/iv/ivFundList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/iv/deleteIvFund.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.fundNo.value == "") {
			alert("펀드번호을(를) 입력하세요.");
			frm.fundNo.focus();
			return false;
		}
		if (frm.fundNm.value == "") {
			alert("펀드명을(를) 입력하세요.");
			frm.fundNm.focus();
			return false;
		}
		if (frm.buyDt.value != "" && !/^\d{8}$/.test(frm.buyDt.value)) {
			alert("매입일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.buyDt.focus();
			return false;
		}
		if (frm.buyQty.value != "" && isNaN(frm.buyQty.value.replace(/,/g, ""))) {
			alert("매입좌수은(는) 숫자만 입력 가능합니다.");
			frm.buyQty.focus();
			return false;
		}
		if (frm.buyAmt.value != "" && isNaN(frm.buyAmt.value.replace(/,/g, ""))) {
			alert("매입금액은(는) 숫자만 입력 가능합니다.");
			frm.buyAmt.focus();
			return false;
		}
		if (frm.basePrice.value != "" && isNaN(frm.basePrice.value.replace(/,/g, ""))) {
			alert("기준가격은(는) 숫자만 입력 가능합니다.");
			frm.basePrice.focus();
			return false;
		}
		if (frm.evalAmt.value != "" && isNaN(frm.evalAmt.value.replace(/,/g, ""))) {
			alert("평가금액은(는) 숫자만 입력 가능합니다.");
			frm.evalAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/iv/addIvFund.do' : '/iv/updateIvFund.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ivFundVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					수익증권 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="fundNo">펀드번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="fundNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="fundNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="fundNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fundNm">펀드명</label></td>
					<td class="tbtd_content">
						<form:input path="fundNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="fundNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mgmtCompNm">운용사명</label></td>
					<td class="tbtd_content">
						<form:input path="mgmtCompNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="mgmtCompNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="buyDt">매입일자</label></td>
					<td class="tbtd_content">
						<form:input path="buyDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="buyDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="buyQty">매입좌수</label></td>
					<td class="tbtd_content">
						<form:input path="buyQty" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="buyQty" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="buyAmt">매입금액</label></td>
					<td class="tbtd_content">
						<form:input path="buyAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="buyAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="basePrice">기준가격</label></td>
					<td class="tbtd_content">
						<form:input path="basePrice" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="basePrice" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="evalAmt">평가금액</label></td>
					<td class="tbtd_content">
						<form:input path="evalAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="evalAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fundTypeCd">펀드유형</label></td>
					<td class="tbtd_content">
						<form:input path="fundTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="fundTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hedgeYn">환헤지여부</label></td>
					<td class="tbtd_content">
						<form:select path="hedgeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="hedgeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="procUserId">처리자</label></td>
					<td class="tbtd_content">
						<form:input path="procUserId" maxlength="20" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="procUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rmkCn">비고</label></td>
					<td class="tbtd_content">
						<form:textarea path="rmkCn" rows="5" cols="58" />
						&nbsp;<form:errors path="rmkCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${ivFundVO.regId}"/> / <c:out value="${ivFundVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ivFundVO.updId}"/> / <c:out value="${ivFundVO.updDt}"/></td>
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
