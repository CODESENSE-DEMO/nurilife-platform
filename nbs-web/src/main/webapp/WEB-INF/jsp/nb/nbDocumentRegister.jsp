<%--
	구비서류 등록/수정 (TB_NB_DOCUMENT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty nbDocumentVO.contNo ? '등록' : '수정'}"/>
<title>구비서류 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/nb/nbDocumentList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/nb/deleteNbDocument.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.docSeq.value == "") {
			alert("서류순번을(를) 입력하세요.");
			frm.docSeq.focus();
			return false;
		}
		if (frm.docSeq.value != "" && isNaN(frm.docSeq.value.replace(/,/g, ""))) {
			alert("서류순번은(는) 숫자만 입력 가능합니다.");
			frm.docSeq.focus();
			return false;
		}
		if (frm.docTypeCd.value == "") {
			alert("서류유형을(를) 입력하세요.");
			frm.docTypeCd.focus();
			return false;
		}
		if (frm.submitDt.value != "" && !/^\d{8}$/.test(frm.submitDt.value)) {
			alert("제출일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.submitDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/nb/addNbDocument.do' : '/nb/updateNbDocument.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="nbDocumentVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					구비서류 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">청약번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="docSeq">서류순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="docSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="docSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="docSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="docTypeCd">서류유형</label></td>
					<td class="tbtd_content">
						<form:input path="docTypeCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="docTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="submitYn">제출여부</label></td>
					<td class="tbtd_content">
						<form:select path="submitYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="submitYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="submitDt">제출일</label></td>
					<td class="tbtd_content">
						<form:input path="submitDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="submitDt" />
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
					<td class="tbtd_caption"><label for="checkUserId">확인자</label></td>
					<td class="tbtd_content">
						<form:input path="checkUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="checkUserId" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${nbDocumentVO.regId}"/> / <c:out value="${nbDocumentVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${nbDocumentVO.updId}"/> / <c:out value="${nbDocumentVO.updDt}"/></td>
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
