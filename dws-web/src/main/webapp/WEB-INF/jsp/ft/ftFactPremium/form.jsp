<%--
	수입보험료팩트 등록/수정 (TB_FT_FACT_PREMIUM)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ftFactPremiumVO.factPremNo ? '등록' : '수정'}"/>
<title>수입보험료팩트 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ft/ftFactPremium/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ft/ftFactPremium/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.factPremNo.value == "") {
			alert("팩트번호을(를) 입력하세요.");
			frm.factPremNo.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.prodKey.value == "") {
			alert("상품키을(를) 입력하세요.");
			frm.prodKey.focus();
			return false;
		}
		if (frm.firstPremAmt.value != "" && isNaN(frm.firstPremAmt.value.replace(/,/g, ""))) {
			alert("초회보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.firstPremAmt.focus();
			return false;
		}
		if (frm.contPremAmt.value != "" && isNaN(frm.contPremAmt.value.replace(/,/g, ""))) {
			alert("계속보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.contPremAmt.focus();
			return false;
		}
		if (frm.unpaidAmt.value != "" && isNaN(frm.unpaidAmt.value.replace(/,/g, ""))) {
			alert("미수보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.unpaidAmt.focus();
			return false;
		}
		if (frm.payCnt.value != "" && isNaN(frm.payCnt.value.replace(/,/g, ""))) {
			alert("납입건수은(는) 숫자만 입력 가능합니다.");
			frm.payCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ft/ftFactPremium/regist.do' : '/ft/ftFactPremium/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ftFactPremiumVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					수입보험료팩트 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="factPremNo">팩트번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="factPremNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="factPremNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="factPremNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">기준일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodKey">상품키</label></td>
					<td class="tbtd_content">
						<form:input path="prodKey" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="prodKey" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="channelCd">채널</label></td>
					<td class="tbtd_content">
						<form:input path="channelCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="channelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="premNm">보험료구분명</label></td>
					<td class="tbtd_content">
						<form:input path="premNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="premNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="firstPremAmt">초회보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="firstPremAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="firstPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contPremAmt">계속보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="contPremAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="contPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unpaidAmt">미수보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="unpaidAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="unpaidAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payCnt">납입건수</label></td>
					<td class="tbtd_content">
						<form:input path="payCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="payCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="adjustYn">조정여부</label></td>
					<td class="tbtd_content">
						<form:select path="adjustYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="adjustYn" />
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
					<td class="tbtd_content"><c:out value="${ftFactPremiumVO.regId}"/> / <c:out value="${ftFactPremiumVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ftFactPremiumVO.updId}"/> / <c:out value="${ftFactPremiumVO.updDt}"/></td>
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
