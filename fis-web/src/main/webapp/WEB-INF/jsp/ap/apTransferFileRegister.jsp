<%--
	이체파일 등록/수정 (TB_AP_TRANSFER_FILE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty apTransferFileVO.transferNo ? '등록' : '수정'}"/>
<title>이체파일 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ap/apTransferFileList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ap/deleteApTransferFile.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.transferNo.value == "") {
			alert("이체번호을(를) 입력하세요.");
			frm.transferNo.focus();
			return false;
		}
		if (frm.transferDt.value != "" && !/^\d{8}$/.test(frm.transferDt.value)) {
			alert("이체일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.transferDt.focus();
			return false;
		}
		if (frm.bankCd.value == "") {
			alert("은행코드을(를) 입력하세요.");
			frm.bankCd.focus();
			return false;
		}
		if (frm.totCnt.value != "" && isNaN(frm.totCnt.value.replace(/,/g, ""))) {
			alert("총건수은(는) 숫자만 입력 가능합니다.");
			frm.totCnt.focus();
			return false;
		}
		if (frm.totAmt.value != "" && isNaN(frm.totAmt.value.replace(/,/g, ""))) {
			alert("총금액은(는) 숫자만 입력 가능합니다.");
			frm.totAmt.focus();
			return false;
		}
		if (frm.normCnt.value != "" && isNaN(frm.normCnt.value.replace(/,/g, ""))) {
			alert("정상건수은(는) 숫자만 입력 가능합니다.");
			frm.normCnt.focus();
			return false;
		}
		if (frm.normAmt.value != "" && isNaN(frm.normAmt.value.replace(/,/g, ""))) {
			alert("정상금액은(는) 숫자만 입력 가능합니다.");
			frm.normAmt.focus();
			return false;
		}
		if (frm.errCnt.value != "" && isNaN(frm.errCnt.value.replace(/,/g, ""))) {
			alert("불능건수은(는) 숫자만 입력 가능합니다.");
			frm.errCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ap/addApTransferFile.do' : '/ap/updateApTransferFile.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="apTransferFileVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					이체파일 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="transferNo">이체번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="transferNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="transferNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="transferNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="transferDt">이체일자</label></td>
					<td class="tbtd_content">
						<form:input path="transferDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="transferDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bankCd">은행코드</label></td>
					<td class="tbtd_content">
						<form:input path="bankCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="bankCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fileNm">파일명</label></td>
					<td class="tbtd_content">
						<form:input path="fileNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="fileNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="totCnt">총건수</label></td>
					<td class="tbtd_content">
						<form:input path="totCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="totCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="totAmt">총금액</label></td>
					<td class="tbtd_content">
						<form:input path="totAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="totAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="normCnt">정상건수</label></td>
					<td class="tbtd_content">
						<form:input path="normCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="normCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="normAmt">정상금액</label></td>
					<td class="tbtd_content">
						<form:input path="normAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="normAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errCnt">불능건수</label></td>
					<td class="tbtd_content">
						<form:input path="errCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="errCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sendYn">전송여부</label></td>
					<td class="tbtd_content">
						<form:select path="sendYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="sendYn" />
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
					<td class="tbtd_content"><c:out value="${apTransferFileVO.regId}"/> / <c:out value="${apTransferFileVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${apTransferFileVO.updId}"/> / <c:out value="${apTransferFileVO.updDt}"/></td>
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
