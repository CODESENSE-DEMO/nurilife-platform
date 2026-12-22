<%--
	인바운드콜 등록/수정 (TB_CB_IN_CALL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cbInCallVO.callNo ? '등록' : '수정'}"/>
<title>인바운드콜 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cb/cbInCallList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cb/deleteCbInCall.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.callNo.value == "") {
			alert("콜번호을(를) 입력하세요.");
			frm.callNo.focus();
			return false;
		}
		if (frm.callDt.value != "" && !/^\d{8}$/.test(frm.callDt.value)) {
			alert("콜일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.callDt.focus();
			return false;
		}
		if (frm.callTm.value == "") {
			alert("콜시각을(를) 입력하세요.");
			frm.callTm.focus();
			return false;
		}
		if (frm.waitSec.value != "" && isNaN(frm.waitSec.value.replace(/,/g, ""))) {
			alert("대기초은(는) 숫자만 입력 가능합니다.");
			frm.waitSec.focus();
			return false;
		}
		if (frm.talkSec.value != "" && isNaN(frm.talkSec.value.replace(/,/g, ""))) {
			alert("통화초은(는) 숫자만 입력 가능합니다.");
			frm.talkSec.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cb/addCbInCall.do' : '/cb/updateCbInCall.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cbInCallVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					인바운드콜 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="callNo">콜번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="callNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="callNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="callNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callDt">콜일자</label></td>
					<td class="tbtd_content">
						<form:input path="callDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="callDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callTm">콜시각</label></td>
					<td class="tbtd_content">
						<form:input path="callTm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="callTm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callerTelNo">발신번호</label></td>
					<td class="tbtd_content">
						<form:input path="callerTelNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="callerTelNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="custNo">고객번호</label></td>
					<td class="tbtd_content">
						<form:input path="custNo" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="custNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="custNm">고객명</label></td>
					<td class="tbtd_content">
						<form:input path="custNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="custNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ivrMenuCd">ARS메뉴</label></td>
					<td class="tbtd_content">
						<form:input path="ivrMenuCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="ivrMenuCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="waitSec">대기초</label></td>
					<td class="tbtd_content">
						<form:input path="waitSec" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="waitSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="talkSec">통화초</label></td>
					<td class="tbtd_content">
						<form:input path="talkSec" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="talkSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentId">상담원ID</label></td>
					<td class="tbtd_content">
						<form:input path="agentId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="agentId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="abandonYn">포기호여부</label></td>
					<td class="tbtd_content">
						<form:select path="abandonYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="abandonYn" />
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
					<td class="tbtd_content"><c:out value="${cbInCallVO.regId}"/> / <c:out value="${cbInCallVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cbInCallVO.updId}"/> / <c:out value="${cbInCallVO.updDt}"/></td>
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
