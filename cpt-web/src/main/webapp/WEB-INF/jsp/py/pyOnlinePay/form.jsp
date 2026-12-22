<%--
	온라인납입 등록/수정 (TB_PY_ONLINE_PAY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pyOnlinePayVO.onlinePayNo ? '등록' : '수정'}"/>
<title>온라인납입 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/py/pyOnlinePay/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/py/pyOnlinePay/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.onlinePayNo.value == "") {
			alert("납입번호을(를) 입력하세요.");
			frm.onlinePayNo.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("계약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.payDt.value != "" && !/^\d{8}$/.test(frm.payDt.value)) {
			alert("납입일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.payDt.focus();
			return false;
		}
		if (frm.payTimes.value != "" && isNaN(frm.payTimes.value.replace(/,/g, ""))) {
			alert("납입회차은(는) 숫자만 입력 가능합니다.");
			frm.payTimes.focus();
			return false;
		}
		if (frm.premAmt.value != "" && isNaN(frm.premAmt.value.replace(/,/g, ""))) {
			alert("보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.premAmt.focus();
			return false;
		}
		if (frm.discAmt.value != "" && isNaN(frm.discAmt.value.replace(/,/g, ""))) {
			alert("할인금액은(는) 숫자만 입력 가능합니다.");
			frm.discAmt.focus();
			return false;
		}
		if (frm.payAmt.value != "" && isNaN(frm.payAmt.value.replace(/,/g, ""))) {
			alert("결제금액은(는) 숫자만 입력 가능합니다.");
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/py/pyOnlinePay/regist.do' : '/py/pyOnlinePay/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pyOnlinePayVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					온라인납입 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="onlinePayNo">납입번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="onlinePayNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="onlinePayNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="onlinePayNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">계약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNm">회원명</label></td>
					<td class="tbtd_content">
						<form:input path="memberNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="memberNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payDt">납입일자</label></td>
					<td class="tbtd_content">
						<form:input path="payDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="payDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payMethodCd">납입수단</label></td>
					<td class="tbtd_content">
						<form:input path="payMethodCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payMethodCd" />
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
					<td class="tbtd_caption"><label for="premAmt">보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="premAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="premAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="discAmt">할인금액</label></td>
					<td class="tbtd_content">
						<form:input path="discAmt" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="discAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payAmt">결제금액</label></td>
					<td class="tbtd_content">
						<form:input path="payAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="payAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="pgTranNo">PG거래번호</label></td>
					<td class="tbtd_content">
						<form:input path="pgTranNo" maxlength="40" cssClass="txt"/>
						&nbsp;<form:errors path="pgTranNo" />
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
					<td class="tbtd_content"><c:out value="${pyOnlinePayVO.regId}"/> / <c:out value="${pyOnlinePayVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pyOnlinePayVO.updId}"/> / <c:out value="${pyOnlinePayVO.updDt}"/></td>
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
