<%--
	녹취 등록/수정 (TB_QA_RECORDING)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty qaRecordingVO.recordNo ? '등록' : '수정'}"/>
<title>녹취 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/qa/qaRecordingList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/qa/deleteQaRecording.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.recordNo.value == "") {
			alert("녹취번호을(를) 입력하세요.");
			frm.recordNo.focus();
			return false;
		}
		if (frm.callNo.value == "") {
			alert("콜번호을(를) 입력하세요.");
			frm.callNo.focus();
			return false;
		}
		if (frm.recordDt.value != "" && !/^\d{8}$/.test(frm.recordDt.value)) {
			alert("녹취일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.recordDt.focus();
			return false;
		}
		if (frm.playSec.value != "" && isNaN(frm.playSec.value.replace(/,/g, ""))) {
			alert("재생초은(는) 숫자만 입력 가능합니다.");
			frm.playSec.focus();
			return false;
		}
		if (frm.fileSize.value != "" && isNaN(frm.fileSize.value.replace(/,/g, ""))) {
			alert("파일크기은(는) 숫자만 입력 가능합니다.");
			frm.fileSize.focus();
			return false;
		}
		if (frm.retentionDt.value != "" && !/^\d{8}$/.test(frm.retentionDt.value)) {
			alert("보존기한일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.retentionDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/qa/addQaRecording.do' : '/qa/updateQaRecording.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="qaRecordingVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					녹취 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="recordNo">녹취번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="recordNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="recordNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="recordNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="callNo">콜번호</label></td>
					<td class="tbtd_content">
						<form:input path="callNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="callNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recordDt">녹취일자</label></td>
					<td class="tbtd_content">
						<form:input path="recordDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="recordDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentNm">상담원명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="filePathNm">파일경로명</label></td>
					<td class="tbtd_content">
						<form:input path="filePathNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="filePathNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="playSec">재생초</label></td>
					<td class="tbtd_content">
						<form:input path="playSec" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="playSec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fileSize">파일크기</label></td>
					<td class="tbtd_content">
						<form:input path="fileSize" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="fileSize" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="retentionDt">보존기한일자</label></td>
					<td class="tbtd_content">
						<form:input path="retentionDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="retentionDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="encryptYn">암호화여부</label></td>
					<td class="tbtd_content">
						<form:select path="encryptYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="encryptYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sttYn">문자변환여부</label></td>
					<td class="tbtd_content">
						<form:select path="sttYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="sttYn" />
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
					<td class="tbtd_content"><c:out value="${qaRecordingVO.regId}"/> / <c:out value="${qaRecordingVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${qaRecordingVO.updId}"/> / <c:out value="${qaRecordingVO.updDt}"/></td>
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
