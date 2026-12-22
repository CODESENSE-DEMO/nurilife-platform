<%--
	채권투자 등록/수정 (TB_IV_BOND)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ivBondVO.bondNo ? '등록' : '수정'}"/>
<title>채권투자 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/iv/ivBondList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/iv/deleteIvBond.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.bondNo.value == "") {
			alert("종목번호을(를) 입력하세요.");
			frm.bondNo.focus();
			return false;
		}
		if (frm.bondNm.value == "") {
			alert("종목명을(를) 입력하세요.");
			frm.bondNm.focus();
			return false;
		}
		if (frm.issueDt.value != "" && !/^\d{8}$/.test(frm.issueDt.value)) {
			alert("발행일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.issueDt.focus();
			return false;
		}
		if (frm.maturityDt.value != "" && !/^\d{8}$/.test(frm.maturityDt.value)) {
			alert("만기일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.maturityDt.focus();
			return false;
		}
		if (frm.faceAmt.value != "" && isNaN(frm.faceAmt.value.replace(/,/g, ""))) {
			alert("액면금액은(는) 숫자만 입력 가능합니다.");
			frm.faceAmt.focus();
			return false;
		}
		if (frm.buyAmt.value != "" && isNaN(frm.buyAmt.value.replace(/,/g, ""))) {
			alert("매입금액은(는) 숫자만 입력 가능합니다.");
			frm.buyAmt.focus();
			return false;
		}
		if (frm.couponRate.value != "" && isNaN(frm.couponRate.value.replace(/,/g, ""))) {
			alert("표면이율은(는) 숫자만 입력 가능합니다.");
			frm.couponRate.focus();
			return false;
		}
		if (frm.yieldRate.value != "" && isNaN(frm.yieldRate.value.replace(/,/g, ""))) {
			alert("수익률은(는) 숫자만 입력 가능합니다.");
			frm.yieldRate.focus();
			return false;
		}
		if (frm.intCycleMm.value != "" && isNaN(frm.intCycleMm.value.replace(/,/g, ""))) {
			alert("이자주기개월은(는) 숫자만 입력 가능합니다.");
			frm.intCycleMm.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/iv/addIvBond.do' : '/iv/updateIvBond.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ivBondVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					채권투자 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="bondNo">종목번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="bondNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="bondNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="bondNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bondNm">종목명</label></td>
					<td class="tbtd_content">
						<form:input path="bondNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="bondNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="issuerNm">발행기관명</label></td>
					<td class="tbtd_content">
						<form:input path="issuerNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="issuerNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="issueDt">발행일자</label></td>
					<td class="tbtd_content">
						<form:input path="issueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="issueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="maturityDt">만기일자</label></td>
					<td class="tbtd_content">
						<form:input path="maturityDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="maturityDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="faceAmt">액면금액</label></td>
					<td class="tbtd_content">
						<form:input path="faceAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="faceAmt" />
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
					<td class="tbtd_caption"><label for="couponRate">표면이율</label></td>
					<td class="tbtd_content">
						<form:input path="couponRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="couponRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="yieldRate">수익률</label></td>
					<td class="tbtd_content">
						<form:input path="yieldRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="yieldRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="creditGradeCd">신용등급</label></td>
					<td class="tbtd_content">
						<form:input path="creditGradeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="creditGradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="intCycleMm">이자주기개월</label></td>
					<td class="tbtd_content">
						<form:input path="intCycleMm" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="intCycleMm" />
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
					<td class="tbtd_content"><c:out value="${ivBondVO.regId}"/> / <c:out value="${ivBondVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ivBondVO.updId}"/> / <c:out value="${ivBondVO.updDt}"/></td>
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
