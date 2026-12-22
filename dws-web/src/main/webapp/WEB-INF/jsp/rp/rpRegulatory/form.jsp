<%--
	감독보고 등록/수정 (TB_RP_REGULATORY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rpRegulatoryVO.regReportNo ? '등록' : '수정'}"/>
<title>감독보고 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rp/rpRegulatory/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rp/rpRegulatory/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.regReportNo.value == "") {
			alert("제출번호을(를) 입력하세요.");
			frm.regReportNo.focus();
			return false;
		}
		if (frm.regReportNm.value == "") {
			alert("보고서명을(를) 입력하세요.");
			frm.regReportNm.focus();
			return false;
		}
		if (frm.dueDt.value != "" && !/^\d{8}$/.test(frm.dueDt.value)) {
			alert("제출기한일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.dueDt.focus();
			return false;
		}
		if (frm.submitDt.value != "" && !/^\d{8}$/.test(frm.submitDt.value)) {
			alert("제출일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.submitDt.focus();
			return false;
		}
		if (frm.itemCnt.value != "" && isNaN(frm.itemCnt.value.replace(/,/g, ""))) {
			alert("항목수은(는) 숫자만 입력 가능합니다.");
			frm.itemCnt.focus();
			return false;
		}
		if (frm.totAmt.value != "" && isNaN(frm.totAmt.value.replace(/,/g, ""))) {
			alert("합계금액은(는) 숫자만 입력 가능합니다.");
			frm.totAmt.focus();
			return false;
		}
		if (frm.resubmitCnt.value != "" && isNaN(frm.resubmitCnt.value.replace(/,/g, ""))) {
			alert("재제출횟수은(는) 숫자만 입력 가능합니다.");
			frm.resubmitCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rp/rpRegulatory/regist.do' : '/rp/rpRegulatory/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rpRegulatoryVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					감독보고 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="regReportNo">제출번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="regReportNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="regReportNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="regReportNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="regReportNm">보고서명</label></td>
					<td class="tbtd_content">
						<form:input path="regReportNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="regReportNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agencyCd">감독기관</label></td>
					<td class="tbtd_content">
						<form:input path="agencyCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="agencyCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseYm">기준년월</label></td>
					<td class="tbtd_content">
						<form:input path="baseYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="baseYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dueDt">제출기한일자</label></td>
					<td class="tbtd_content">
						<form:input path="dueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="dueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="submitDt">제출일자</label></td>
					<td class="tbtd_content">
						<form:input path="submitDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="submitDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="itemCnt">항목수</label></td>
					<td class="tbtd_content">
						<form:input path="itemCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="itemCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="totAmt">합계금액</label></td>
					<td class="tbtd_content">
						<form:input path="totAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="totAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resubmitCnt">재제출횟수</label></td>
					<td class="tbtd_content">
						<form:input path="resubmitCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="resubmitCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="lateYn">지연여부</label></td>
					<td class="tbtd_content">
						<form:select path="lateYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="lateYn" />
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
					<td class="tbtd_content"><c:out value="${rpRegulatoryVO.regId}"/> / <c:out value="${rpRegulatoryVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rpRegulatoryVO.updId}"/> / <c:out value="${rpRegulatoryVO.updDt}"/></td>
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
