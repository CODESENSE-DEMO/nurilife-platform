<%--
	녹취 첨부 등록/수정 (TB_QA_RECORDING_ATCH)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty qaRecordingAtchVO.recordNo ? '등록' : '수정'}"/>
<title>녹취 첨부 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/qa/qaRecordingAtchList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/qa/deleteQaRecordingAtch.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.recordNo.value == "") {
			alert("녹취번호을(를) 입력하세요.");
			frm.recordNo.focus();
			return false;
		}
		if (frm.atchSeq.value == "") {
			alert("첨부순번을(를) 입력하세요.");
			frm.atchSeq.focus();
			return false;
		}
		if (frm.atchSeq.value != "" && isNaN(frm.atchSeq.value.replace(/,/g, ""))) {
			alert("첨부순번은(는) 숫자만 입력 가능합니다.");
			frm.atchSeq.focus();
			return false;
		}
		if (frm.agentNm.value == "") {
			alert("상담원명을(를) 입력하세요.");
			frm.agentNm.focus();
			return false;
		}
		if (frm.recordDt.value != "" && !/^\d{8}$/.test(frm.recordDt.value)) {
			alert("녹취일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.recordDt.focus();
			return false;
		}
		if (frm.fileSize.value != "" && isNaN(frm.fileSize.value.replace(/,/g, ""))) {
			alert("파일크기은(는) 숫자만 입력 가능합니다.");
			frm.fileSize.focus();
			return false;
		}
		if (frm.uploadDt.value != "" && !/^\d{8}$/.test(frm.uploadDt.value)) {
			alert("등록일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.uploadDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/qa/addQaRecordingAtch.do' : '/qa/updateQaRecordingAtch.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="qaRecordingAtchVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					녹취 첨부 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="atchSeq">첨부순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="atchSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="atchSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="atchSeq" />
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
					<td class="tbtd_caption"><label for="recordDt">녹취일자</label></td>
					<td class="tbtd_content">
						<form:input path="recordDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="recordDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="atchTypeCd">첨부유형</label></td>
					<td class="tbtd_content">
						<form:input path="atchTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="atchTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="atchFileId">첨부파일ID</label></td>
					<td class="tbtd_content">
						<form:input path="atchFileId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="atchFileId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orignlFileNm">원파일명</label></td>
					<td class="tbtd_content">
						<form:input path="orignlFileNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="orignlFileNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fileExtsn">확장자</label></td>
					<td class="tbtd_content">
						<form:input path="fileExtsn" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="fileExtsn" />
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
					<td class="tbtd_caption"><label for="uploadUserId">등록자</label></td>
					<td class="tbtd_content">
						<form:input path="uploadUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="uploadUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="uploadDt">등록일자</label></td>
					<td class="tbtd_content">
						<form:input path="uploadDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="uploadDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="delYn">삭제여부</label></td>
					<td class="tbtd_content">
						<form:select path="delYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="delYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${qaRecordingAtchVO.regId}"/> / <c:out value="${qaRecordingAtchVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${qaRecordingAtchVO.updId}"/> / <c:out value="${qaRecordingAtchVO.updDt}"/></td>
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
