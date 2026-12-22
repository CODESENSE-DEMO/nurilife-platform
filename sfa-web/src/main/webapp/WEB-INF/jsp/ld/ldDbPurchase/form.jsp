<%--
	DB구매 등록/수정 (TB_LD_DB_PURCHASE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ldDbPurchaseVO.purchaseNo ? '등록' : '수정'}"/>
<title>DB구매 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ld/ldDbPurchase/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ld/ldDbPurchase/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.purchaseNo.value == "") {
			alert("구매번호을(를) 입력하세요.");
			frm.purchaseNo.focus();
			return false;
		}
		if (frm.supplierNm.value == "") {
			alert("공급업체명을(를) 입력하세요.");
			frm.supplierNm.focus();
			return false;
		}
		if (frm.purchaseDt.value != "" && !/^\d{8}$/.test(frm.purchaseDt.value)) {
			alert("구매일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.purchaseDt.focus();
			return false;
		}
		if (frm.purchaseCnt.value != "" && isNaN(frm.purchaseCnt.value.replace(/,/g, ""))) {
			alert("구매건수은(는) 숫자만 입력 가능합니다.");
			frm.purchaseCnt.focus();
			return false;
		}
		if (frm.validCnt.value != "" && isNaN(frm.validCnt.value.replace(/,/g, ""))) {
			alert("유효건수은(는) 숫자만 입력 가능합니다.");
			frm.validCnt.focus();
			return false;
		}
		if (frm.unitPrice.value != "" && isNaN(frm.unitPrice.value.replace(/,/g, ""))) {
			alert("건당단가은(는) 숫자만 입력 가능합니다.");
			frm.unitPrice.focus();
			return false;
		}
		if (frm.purchaseAmt.value != "" && isNaN(frm.purchaseAmt.value.replace(/,/g, ""))) {
			alert("구매금액은(는) 숫자만 입력 가능합니다.");
			frm.purchaseAmt.focus();
			return false;
		}
		if (frm.expireDt.value != "" && !/^\d{8}$/.test(frm.expireDt.value)) {
			alert("사용만료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.expireDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ld/ldDbPurchase/regist.do' : '/ld/ldDbPurchase/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ldDbPurchaseVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					DB구매 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="purchaseNo">구매번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="purchaseNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="purchaseNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="purchaseNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="supplierNm">공급업체명</label></td>
					<td class="tbtd_content">
						<form:input path="supplierNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="supplierNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purchaseDt">구매일자</label></td>
					<td class="tbtd_content">
						<form:input path="purchaseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="purchaseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dbTypeCd">DB유형</label></td>
					<td class="tbtd_content">
						<form:input path="dbTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="dbTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purchaseCnt">구매건수</label></td>
					<td class="tbtd_content">
						<form:input path="purchaseCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="purchaseCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="validCnt">유효건수</label></td>
					<td class="tbtd_content">
						<form:input path="validCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="validCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unitPrice">건당단가</label></td>
					<td class="tbtd_content">
						<form:input path="unitPrice" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="unitPrice" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purchaseAmt">구매금액</label></td>
					<td class="tbtd_content">
						<form:input path="purchaseAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="purchaseAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expireDt">사용만료일자</label></td>
					<td class="tbtd_content">
						<form:input path="expireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="expireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="returnYn">반품여부</label></td>
					<td class="tbtd_content">
						<form:select path="returnYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="returnYn" />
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
					<td class="tbtd_content"><c:out value="${ldDbPurchaseVO.regId}"/> / <c:out value="${ldDbPurchaseVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ldDbPurchaseVO.updId}"/> / <c:out value="${ldDbPurchaseVO.updDt}"/></td>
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
