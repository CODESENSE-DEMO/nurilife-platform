<%--
	시책 변경이력 등록/수정 (TB_CM_PROMOTION_HIST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cmPromotionHistVO.promoNo ? '등록' : '수정'}"/>
<title>시책 변경이력 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cm/cmPromotionHist/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cm/cmPromotionHist/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.promoNo.value == "") {
			alert("시책번호을(를) 입력하세요.");
			frm.promoNo.focus();
			return false;
		}
		if (frm.histSeq.value == "") {
			alert("이력순번을(를) 입력하세요.");
			frm.histSeq.focus();
			return false;
		}
		if (frm.histSeq.value != "" && isNaN(frm.histSeq.value.replace(/,/g, ""))) {
			alert("이력순번은(는) 숫자만 입력 가능합니다.");
			frm.histSeq.focus();
			return false;
		}
		if (frm.promoNm.value == "") {
			alert("시책명을(를) 입력하세요.");
			frm.promoNm.focus();
			return false;
		}
		if (frm.minPremAmt.value != "" && isNaN(frm.minPremAmt.value.replace(/,/g, ""))) {
			alert("최소보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.minPremAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cm/cmPromotionHist/regist.do' : '/cm/cmPromotionHist/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cmPromotionHistVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					시책 변경이력 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="histSeq">이력순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="histSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="histSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="histSeq" />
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
					<td class="tbtd_caption"><label for="minPremAmt">최소보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="minPremAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="minPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="chgTypeCd">변경구분</label></td>
					<td class="tbtd_content">
						<form:input path="chgTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="chgTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befStatCd">변경전상태</label></td>
					<td class="tbtd_content">
						<form:input path="befStatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="befStatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aftStatCd">변경후상태</label></td>
					<td class="tbtd_content">
						<form:input path="aftStatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="aftStatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befValueCn">변경전값</label></td>
					<td class="tbtd_content">
						<form:textarea path="befValueCn" rows="5" cols="58" />
						&nbsp;<form:errors path="befValueCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aftValueCn">변경후값</label></td>
					<td class="tbtd_content">
						<form:textarea path="aftValueCn" rows="5" cols="58" />
						&nbsp;<form:errors path="aftValueCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="chgReasonCn">변경사유</label></td>
					<td class="tbtd_content">
						<form:textarea path="chgReasonCn" rows="5" cols="58" />
						&nbsp;<form:errors path="chgReasonCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="chgUserId">변경자</label></td>
					<td class="tbtd_content">
						<form:input path="chgUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="chgUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="chgDt">변경일시</label></td>
					<td class="tbtd_content">
						<form:input path="chgDt" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="chgDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="chgIp">변경IP</label></td>
					<td class="tbtd_content">
						<form:input path="chgIp" maxlength="40" cssClass="txt"/>
						&nbsp;<form:errors path="chgIp" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${cmPromotionHistVO.regId}"/> / <c:out value="${cmPromotionHistVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cmPromotionHistVO.updId}"/> / <c:out value="${cmPromotionHistVO.updDt}"/></td>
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
