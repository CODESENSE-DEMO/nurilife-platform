<%--
	해촉 등록/수정 (TB_RM_DISMISS)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rmDismissVO.dismissNo ? '등록' : '수정'}"/>
<title>해촉 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rm/rmDismiss/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rm/rmDismiss/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.dismissNo.value == "") {
			alert("해촉번호을(를) 입력하세요.");
			frm.dismissNo.focus();
			return false;
		}
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.requestDt.value != "" && !/^\d{8}$/.test(frm.requestDt.value)) {
			alert("신청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.requestDt.focus();
			return false;
		}
		if (frm.dismissDt.value != "" && !/^\d{8}$/.test(frm.dismissDt.value)) {
			alert("해촉일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.dismissDt.focus();
			return false;
		}
		if (frm.remainContCnt.value != "" && isNaN(frm.remainContCnt.value.replace(/,/g, ""))) {
			alert("잔여계약건수은(는) 숫자만 입력 가능합니다.");
			frm.remainContCnt.focus();
			return false;
		}
		if (frm.unpaidCommAmt.value != "" && isNaN(frm.unpaidCommAmt.value.replace(/,/g, ""))) {
			alert("미지급수수료금액은(는) 숫자만 입력 가능합니다.");
			frm.unpaidCommAmt.focus();
			return false;
		}
		if (frm.returnAmt.value != "" && isNaN(frm.returnAmt.value.replace(/,/g, ""))) {
			alert("반환금액은(는) 숫자만 입력 가능합니다.");
			frm.returnAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rm/rmDismiss/regist.do' : '/rm/rmDismiss/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rmDismissVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					해촉 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="dismissNo">해촉번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="dismissNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="dismissNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="dismissNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCd">설계사코드</label></td>
					<td class="tbtd_content">
						<form:input path="agentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentNm">설계사명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="requestDt">신청일자</label></td>
					<td class="tbtd_content">
						<form:input path="requestDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="requestDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dismissDt">해촉일자</label></td>
					<td class="tbtd_content">
						<form:input path="dismissDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="dismissDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reasonCd">해촉사유</label></td>
					<td class="tbtd_content">
						<form:input path="reasonCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="reasonCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="remainContCnt">잔여계약건수</label></td>
					<td class="tbtd_content">
						<form:input path="remainContCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="remainContCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="transferAgentCd">이관설계사</label></td>
					<td class="tbtd_content">
						<form:input path="transferAgentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="transferAgentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="unpaidCommAmt">미지급수수료금액</label></td>
					<td class="tbtd_content">
						<form:input path="unpaidCommAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="unpaidCommAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="returnAmt">반환금액</label></td>
					<td class="tbtd_content">
						<form:input path="returnAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="returnAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="blackYn">재위촉제한여부</label></td>
					<td class="tbtd_content">
						<form:select path="blackYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="blackYn" />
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
					<td class="tbtd_content"><c:out value="${rmDismissVO.regId}"/> / <c:out value="${rmDismissVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rmDismissVO.updId}"/> / <c:out value="${rmDismissVO.updDt}"/></td>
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
