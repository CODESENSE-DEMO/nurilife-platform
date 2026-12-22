<%--
	시책 등록/수정 (TB_CM_PROMOTION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cmPromotionVO.promoNo ? '등록' : '수정'}"/>
<title>시책 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cm/cmPromotion/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cm/cmPromotion/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.promoNo.value == "") {
			alert("시책번호을(를) 입력하세요.");
			frm.promoNo.focus();
			return false;
		}
		if (frm.promoNm.value == "") {
			alert("시책명을(를) 입력하세요.");
			frm.promoNm.focus();
			return false;
		}
		if (frm.applyStartDt.value != "" && !/^\d{8}$/.test(frm.applyStartDt.value)) {
			alert("적용시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyStartDt.focus();
			return false;
		}
		if (frm.applyEndDt.value != "" && !/^\d{8}$/.test(frm.applyEndDt.value)) {
			alert("적용종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyEndDt.focus();
			return false;
		}
		if (frm.minContCnt.value != "" && isNaN(frm.minContCnt.value.replace(/,/g, ""))) {
			alert("최소계약건수은(는) 숫자만 입력 가능합니다.");
			frm.minContCnt.focus();
			return false;
		}
		if (frm.minPremAmt.value != "" && isNaN(frm.minPremAmt.value.replace(/,/g, ""))) {
			alert("최소보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.minPremAmt.focus();
			return false;
		}
		if (frm.rewardAmt.value != "" && isNaN(frm.rewardAmt.value.replace(/,/g, ""))) {
			alert("시상금액은(는) 숫자만 입력 가능합니다.");
			frm.rewardAmt.focus();
			return false;
		}
		if (frm.rewardLimitAmt.value != "" && isNaN(frm.rewardLimitAmt.value.replace(/,/g, ""))) {
			alert("시상한도금액은(는) 숫자만 입력 가능합니다.");
			frm.rewardLimitAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cm/cmPromotion/regist.do' : '/cm/cmPromotion/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cmPromotionVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					시책 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="promoNo">시책번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="promoNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="promoNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="promoNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="promoNm">시책명</label></td>
					<td class="tbtd_content">
						<form:input path="promoNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="promoNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyStartDt">적용시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="applyStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyEndDt">적용종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="applyEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodCatCd">대상상품분류</label></td>
					<td class="tbtd_content">
						<form:input path="prodCatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="prodCatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="minContCnt">최소계약건수</label></td>
					<td class="tbtd_content">
						<form:input path="minContCnt" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="minContCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="minPremAmt">최소보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="minPremAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="minPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rewardAmt">시상금액</label></td>
					<td class="tbtd_content">
						<form:input path="rewardAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="rewardAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rewardLimitAmt">시상한도금액</label></td>
					<td class="tbtd_content">
						<form:input path="rewardLimitAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="rewardLimitAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dupYn">중복시상여부</label></td>
					<td class="tbtd_content">
						<form:select path="dupYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="dupYn" />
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
					<td class="tbtd_content"><c:out value="${cmPromotionVO.regId}"/> / <c:out value="${cmPromotionVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cmPromotionVO.updId}"/> / <c:out value="${cmPromotionVO.updDt}"/></td>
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
