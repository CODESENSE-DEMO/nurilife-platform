<%--
	지급요청 등록/수정 (TB_AP_PAY_REQ)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty apPayReqVO.payReqNo ? '등록' : '수정'}"/>
<title>지급요청 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ap/apPayReqList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ap/deleteApPayReq.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.payReqNo.value == "") {
			alert("지급요청번호을(를) 입력하세요.");
			frm.payReqNo.focus();
			return false;
		}
		if (frm.reqDt.value != "" && !/^\d{8}$/.test(frm.reqDt.value)) {
			alert("요청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reqDt.focus();
			return false;
		}
		if (frm.payDueDt.value != "" && !/^\d{8}$/.test(frm.payDueDt.value)) {
			alert("지급예정일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.payDueDt.focus();
			return false;
		}
		if (frm.vendorCd.value == "") {
			alert("거래처코드을(를) 입력하세요.");
			frm.vendorCd.focus();
			return false;
		}
		if (frm.supplyAmt.value != "" && isNaN(frm.supplyAmt.value.replace(/,/g, ""))) {
			alert("공급가액은(는) 숫자만 입력 가능합니다.");
			frm.supplyAmt.focus();
			return false;
		}
		if (frm.vatAmt.value != "" && isNaN(frm.vatAmt.value.replace(/,/g, ""))) {
			alert("부가세액은(는) 숫자만 입력 가능합니다.");
			frm.vatAmt.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("지급금액은(는) 숫자만 입력 가능합니다.");
			frm.payAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ap/addApPayReq.do' : '/ap/updateApPayReq.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="apPayReqVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					지급요청 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="payReqNo">지급요청번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="payReqNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="payReqNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="payReqNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reqDt">요청일자</label></td>
					<td class="tbtd_content">
						<form:input path="reqDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="reqDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDueDt">지급예정일</label></td>
					<td class="tbtd_content">
						<form:input path="payDueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="vendorCd">거래처코드</label></td>
					<td class="tbtd_content">
						<form:input path="vendorCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="vendorCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="vendorNm">거래처명</label></td>
					<td class="tbtd_content">
						<form:input path="vendorNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="vendorNm" />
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
					<td class="tbtd_caption"><label for="supplyAmt">공급가액</label></td>
					<td class="tbtd_content">
						<form:input path="supplyAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="supplyAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="vatAmt">부가세액</label></td>
					<td class="tbtd_content">
						<form:input path="vatAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="vatAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">지급금액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTypeCd">지급유형</label></td>
					<td class="tbtd_content">
						<form:input path="payTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="urgentYn">긴급여부</label></td>
					<td class="tbtd_content">
						<form:select path="urgentYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="urgentYn" />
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
					<td class="tbtd_content"><c:out value="${apPayReqVO.regId}"/> / <c:out value="${apPayReqVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${apPayReqVO.updId}"/> / <c:out value="${apPayReqVO.updDt}"/></td>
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
