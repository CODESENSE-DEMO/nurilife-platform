<%--
	적재작업 등록/수정 (TB_ST_ETL_JOB)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty stEtlJobVO.etlJobNo ? '등록' : '수정'}"/>
<title>적재작업 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/st/stEtlJob/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/st/stEtlJob/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.etlJobNo.value == "") {
			alert("작업번호을(를) 입력하세요.");
			frm.etlJobNo.focus();
			return false;
		}
		if (frm.etlJobNm.value == "") {
			alert("작업명을(를) 입력하세요.");
			frm.etlJobNm.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.readCnt.value != "" && isNaN(frm.readCnt.value.replace(/,/g, ""))) {
			alert("추출건수은(는) 숫자만 입력 가능합니다.");
			frm.readCnt.focus();
			return false;
		}
		if (frm.writeCnt.value != "" && isNaN(frm.writeCnt.value.replace(/,/g, ""))) {
			alert("적재건수은(는) 숫자만 입력 가능합니다.");
			frm.writeCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/st/stEtlJob/regist.do' : '/st/stEtlJob/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="stEtlJobVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					적재작업 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="etlJobNo">작업번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="etlJobNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="etlJobNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="etlJobNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="etlJobNm">작업명</label></td>
					<td class="tbtd_content">
						<form:input path="etlJobNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="etlJobNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="srcSysCd">원천시스템</label></td>
					<td class="tbtd_content">
						<form:input path="srcSysCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="srcSysCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="srcTableNm">원천테이블명</label></td>
					<td class="tbtd_content">
						<form:input path="srcTableNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="srcTableNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="tgtTableNm">대상테이블명</label></td>
					<td class="tbtd_content">
						<form:input path="tgtTableNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="tgtTableNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="cycleCd">실행주기</label></td>
					<td class="tbtd_content">
						<form:input path="cycleCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="cycleCd" />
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
					<td class="tbtd_caption"><label for="readCnt">추출건수</label></td>
					<td class="tbtd_content">
						<form:input path="readCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="readCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="writeCnt">적재건수</label></td>
					<td class="tbtd_content">
						<form:input path="writeCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="writeCnt" />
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
					<td class="tbtd_caption"><label for="parallelYn">병렬여부</label></td>
					<td class="tbtd_content">
						<form:select path="parallelYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="parallelYn" />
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
					<td class="tbtd_content"><c:out value="${stEtlJobVO.regId}"/> / <c:out value="${stEtlJobVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${stEtlJobVO.updId}"/> / <c:out value="${stEtlJobVO.updDt}"/></td>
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
