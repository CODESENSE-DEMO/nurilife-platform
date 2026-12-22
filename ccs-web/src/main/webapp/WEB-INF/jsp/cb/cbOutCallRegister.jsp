<%--
	아웃바운드콜 등록/수정 (TB_CB_OUT_CALL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cbOutCallVO.outCallNo ? '등록' : '수정'}"/>
<title>아웃바운드콜 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cb/cbOutCallList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cb/deleteCbOutCall.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.outCallNo.value == "") {
			alert("발신번호을(를) 입력하세요.");
			frm.outCallNo.focus();
			return false;
		}
		if (frm.callDt.value != "" && !/^\d{8}$/.test(frm.callDt.value)) {
			alert("발신일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.callDt.focus();
			return false;
		}
		if (frm.campNo.value == "") {
			alert("캠페인번호을(를) 입력하세요.");
			frm.campNo.focus();
			return false;
		}
		if (frm.tryCnt.value != "" && isNaN(frm.tryCnt.value.replace(/,/g, ""))) {
			alert("시도횟수은(는) 숫자만 입력 가능합니다.");
			frm.tryCnt.focus();
			return false;
		}
		if (frm.talkSec.value != "" && isNaN(frm.talkSec.value.replace(/,/g, ""))) {
			alert("통화초은(는) 숫자만 입력 가능합니다.");
			frm.talkSec.focus();
			return false;
		}
		if (frm.nextCallDt.value != "" && !/^\d{8}$/.test(frm.nextCallDt.value)) {
			alert("재통화예정일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.nextCallDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cb/addCbOutCall.do' : '/cb/updateCbOutCall.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cbOutCallVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					아웃바운드콜 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="outCallNo">발신번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="outCallNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="outCallNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="outCallNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callDt">발신일자</label></td>
					<td class="tbtd_content">
						<form:input path="callDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="callDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="campNo">캠페인번호</label></td>
					<td class="tbtd_content">
						<form:input path="campNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="campNo" />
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
					<td class="tbtd_caption"><label for="telNo">전화번호</label></td>
					<td class="tbtd_content">
						<form:input path="telNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="telNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="tryCnt">시도횟수</label></td>
					<td class="tbtd_content">
						<form:input path="tryCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="tryCnt" />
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
					<td class="tbtd_caption"><label for="resultCd">통화결과</label></td>
					<td class="tbtd_content">
						<form:input path="resultCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="resultCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="nextCallDt">재통화예정일자</label></td>
					<td class="tbtd_content">
						<form:input path="nextCallDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="nextCallDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dncYn">발신금지여부</label></td>
					<td class="tbtd_content">
						<form:select path="dncYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="dncYn" />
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
					<td class="tbtd_content"><c:out value="${cbOutCallVO.regId}"/> / <c:out value="${cbOutCallVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cbOutCallVO.updId}"/> / <c:out value="${cbOutCallVO.updDt}"/></td>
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
