<%--
	거래처 등록/수정 (TB_AP_VENDOR)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty apVendorVO.vendorCd ? '등록' : '수정'}"/>
<title>거래처 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ap/apVendorList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ap/deleteApVendor.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.vendorCd.value == "") {
			alert("거래처코드을(를) 입력하세요.");
			frm.vendorCd.focus();
			return false;
		}
		if (frm.vendorNm.value == "") {
			alert("거래처명을(를) 입력하세요.");
			frm.vendorNm.focus();
			return false;
		}
		if (frm.creditLimitAmt.value != "" && isNaN(frm.creditLimitAmt.value.replace(/,/g, ""))) {
			alert("여신한도금액은(는) 숫자만 입력 가능합니다.");
			frm.creditLimitAmt.focus();
			return false;
		}
		if (frm.contractStartDt.value != "" && !/^\d{8}$/.test(frm.contractStartDt.value)) {
			alert("거래시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.contractStartDt.focus();
			return false;
		}
		if (frm.contractEndDt.value != "" && !/^\d{8}$/.test(frm.contractEndDt.value)) {
			alert("거래종료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.contractEndDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ap/addApVendor.do' : '/ap/updateApVendor.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="apVendorVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					거래처 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="vendorCd">거래처코드 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="vendorCd" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="vendorCd" cssClass="txt" maxlength="10" />
						</c:if>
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
					<td class="tbtd_caption"><label for="bizNo">사업자등록번호</label></td>
					<td class="tbtd_content">
						<form:input path="bizNo" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="bizNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ceoNm">대표자명</label></td>
					<td class="tbtd_content">
						<form:input path="ceoNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="ceoNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bizTypeNm">업태</label></td>
					<td class="tbtd_content">
						<form:input path="bizTypeNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="bizTypeNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="telNo">전화번호</label></td>
					<td class="tbtd_content">
						<form:input path="telNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="telNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="zip">우편번호</label></td>
					<td class="tbtd_content">
						<form:input path="zip" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="zip" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="addr">주소</label></td>
					<td class="tbtd_content">
						<form:input path="addr" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="addr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="creditLimitAmt">여신한도금액</label></td>
					<td class="tbtd_content">
						<form:input path="creditLimitAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="creditLimitAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contractStartDt">거래시작일</label></td>
					<td class="tbtd_content">
						<form:input path="contractStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="contractStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contractEndDt">거래종료일</label></td>
					<td class="tbtd_content">
						<form:input path="contractEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="contractEndDt" />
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
					<td class="tbtd_content"><c:out value="${apVendorVO.regId}"/> / <c:out value="${apVendorVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${apVendorVO.updId}"/> / <c:out value="${apVendorVO.updDt}"/></td>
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
