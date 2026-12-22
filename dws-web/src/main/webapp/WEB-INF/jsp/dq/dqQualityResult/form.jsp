<%--
	품질점검결과 등록/수정 (TB_DQ_QUALITY_RESULT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty dqQualityResultVO.dqResultNo ? '등록' : '수정'}"/>
<title>품질점검결과 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/dq/dqQualityResult/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/dq/dqQualityResult/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.dqResultNo.value == "") {
			alert("점검번호을(를) 입력하세요.");
			frm.dqResultNo.focus();
			return false;
		}
		if (frm.dqRuleNo.value == "") {
			alert("규칙번호을(를) 입력하세요.");
			frm.dqRuleNo.focus();
			return false;
		}
		if (frm.checkDt.value != "" && !/^\d{8}$/.test(frm.checkDt.value)) {
			alert("점검일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.checkDt.focus();
			return false;
		}
		if (frm.totalCnt.value != "" && isNaN(frm.totalCnt.value.replace(/,/g, ""))) {
			alert("전체건수은(는) 숫자만 입력 가능합니다.");
			frm.totalCnt.focus();
			return false;
		}
		if (frm.errorCnt.value != "" && isNaN(frm.errorCnt.value.replace(/,/g, ""))) {
			alert("오류건수은(는) 숫자만 입력 가능합니다.");
			frm.errorCnt.focus();
			return false;
		}
		if (frm.errorRate.value != "" && isNaN(frm.errorRate.value.replace(/,/g, ""))) {
			alert("오류율은(는) 숫자만 입력 가능합니다.");
			frm.errorRate.focus();
			return false;
		}
		if (frm.elapsedSec.value != "" && isNaN(frm.elapsedSec.value.replace(/,/g, ""))) {
			alert("소요초은(는) 숫자만 입력 가능합니다.");
			frm.elapsedSec.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/dq/dqQualityResult/regist.do' : '/dq/dqQualityResult/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="dqQualityResultVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					품질점검결과 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="dqResultNo">점검번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="dqResultNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="dqResultNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="dqResultNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dqRuleNo">규칙번호</label></td>
					<td class="tbtd_content">
						<form:input path="dqRuleNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="dqRuleNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="checkNm">점검명</label></td>
					<td class="tbtd_content">
						<form:input path="checkNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="checkNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="checkDt">점검일자</label></td>
					<td class="tbtd_content">
						<form:input path="checkDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="checkDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="totalCnt">전체건수</label></td>
					<td class="tbtd_content">
						<form:input path="totalCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="totalCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errorCnt">오류건수</label></td>
					<td class="tbtd_content">
						<form:input path="errorCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="errorCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errorRate">오류율</label></td>
					<td class="tbtd_content">
						<form:input path="errorRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="errorRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="elapsedSec">소요초</label></td>
					<td class="tbtd_content">
						<form:input path="elapsedSec" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="elapsedSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="passYn">통과여부</label></td>
					<td class="tbtd_content">
						<form:select path="passYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="passYn" />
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
					<td class="tbtd_content"><c:out value="${dqQualityResultVO.regId}"/> / <c:out value="${dqQualityResultVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${dqQualityResultVO.updId}"/> / <c:out value="${dqQualityResultVO.updDt}"/></td>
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
