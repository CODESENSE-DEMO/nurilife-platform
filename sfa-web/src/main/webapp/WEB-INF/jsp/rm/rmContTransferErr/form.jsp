<%--
	계약이관 오류 등록/수정 (TB_RM_CONT_TRANSFER_ERR)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rmContTransferErrVO.contTransferNo ? '등록' : '수정'}"/>
<title>계약이관 오류 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rm/rmContTransferErr/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rm/rmContTransferErr/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contTransferNo.value == "") {
			alert("이관번호을(를) 입력하세요.");
			frm.contTransferNo.focus();
			return false;
		}
		if (frm.errSeq.value == "") {
			alert("오류순번을(를) 입력하세요.");
			frm.errSeq.focus();
			return false;
		}
		if (frm.errSeq.value != "" && isNaN(frm.errSeq.value.replace(/,/g, ""))) {
			alert("오류순번은(는) 숫자만 입력 가능합니다.");
			frm.errSeq.focus();
			return false;
		}
		if (frm.transferNm.value == "") {
			alert("이관명을(를) 입력하세요.");
			frm.transferNm.focus();
			return false;
		}
		if (frm.premAmt.value != "" && isNaN(frm.premAmt.value.replace(/,/g, ""))) {
			alert("이관보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.premAmt.focus();
			return false;
		}
		if (frm.retryCnt.value != "" && isNaN(frm.retryCnt.value.replace(/,/g, ""))) {
			alert("재시도횟수은(는) 숫자만 입력 가능합니다.");
			frm.retryCnt.focus();
			return false;
		}
		if (frm.resolveDt.value != "" && !/^\d{8}$/.test(frm.resolveDt.value)) {
			alert("조치일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.resolveDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rm/rmContTransferErr/regist.do' : '/rm/rmContTransferErr/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rmContTransferErrVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계약이관 오류 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contTransferNo">이관번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contTransferNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contTransferNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contTransferNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errSeq">오류순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="errSeq" cssClass="essentiality" maxlength="7" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="errSeq" cssClass="txt" maxlength="7" />
						</c:if>
						&nbsp;<form:errors path="errSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="transferNm">이관명</label></td>
					<td class="tbtd_content">
						<form:input path="transferNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="transferNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="premAmt">이관보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="premAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="premAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errCd">오류코드</label></td>
					<td class="tbtd_content">
						<form:input path="errCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="errCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errStepCd">오류단계</label></td>
					<td class="tbtd_content">
						<form:input path="errStepCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="errStepCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errNm">오류명</label></td>
					<td class="tbtd_content">
						<form:input path="errNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="errNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errCn">오류내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="errCn" rows="5" cols="58" />
						&nbsp;<form:errors path="errCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="errDt">발생일시</label></td>
					<td class="tbtd_content">
						<form:input path="errDt" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="errDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="retryCnt">재시도횟수</label></td>
					<td class="tbtd_content">
						<form:input path="retryCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="retryCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resolveYn">조치여부</label></td>
					<td class="tbtd_content">
						<form:select path="resolveYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="resolveYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resolveUserId">조치자</label></td>
					<td class="tbtd_content">
						<form:input path="resolveUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="resolveUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resolveCn">조치내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="resolveCn" rows="5" cols="58" />
						&nbsp;<form:errors path="resolveCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resolveDt">조치일자</label></td>
					<td class="tbtd_content">
						<form:input path="resolveDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="resolveDt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${rmContTransferErrVO.regId}"/> / <c:out value="${rmContTransferErrVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rmContTransferErrVO.updId}"/> / <c:out value="${rmContTransferErrVO.updDt}"/></td>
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
