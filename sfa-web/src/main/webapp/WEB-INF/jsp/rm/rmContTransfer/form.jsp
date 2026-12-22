<%--
	계약이관 등록/수정 (TB_RM_CONT_TRANSFER)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rmContTransferVO.contTransferNo ? '등록' : '수정'}"/>
<title>계약이관 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rm/rmContTransfer/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rm/rmContTransfer/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contTransferNo.value == "") {
			alert("이관번호을(를) 입력하세요.");
			frm.contTransferNo.focus();
			return false;
		}
		if (frm.fromAgentCd.value == "") {
			alert("이전설계사을(를) 입력하세요.");
			frm.fromAgentCd.focus();
			return false;
		}
		if (frm.transferDt.value != "" && !/^\d{8}$/.test(frm.transferDt.value)) {
			alert("이관일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.transferDt.focus();
			return false;
		}
		if (frm.contCnt.value != "" && isNaN(frm.contCnt.value.replace(/,/g, ""))) {
			alert("이관계약건수은(는) 숫자만 입력 가능합니다.");
			frm.contCnt.focus();
			return false;
		}
		if (frm.premAmt.value != "" && isNaN(frm.premAmt.value.replace(/,/g, ""))) {
			alert("이관보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.premAmt.focus();
			return false;
		}
		if (frm.noticeDt.value != "" && !/^\d{8}$/.test(frm.noticeDt.value)) {
			alert("안내일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.noticeDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rm/rmContTransfer/regist.do' : '/rm/rmContTransfer/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rmContTransferVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계약이관 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="fromAgentCd">이전설계사</label></td>
					<td class="tbtd_content">
						<form:input path="fromAgentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="fromAgentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="toAgentCd">인수설계사</label></td>
					<td class="tbtd_content">
						<form:input path="toAgentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="toAgentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="transferDt">이관일자</label></td>
					<td class="tbtd_content">
						<form:input path="transferDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="transferDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reasonCd">이관사유</label></td>
					<td class="tbtd_content">
						<form:input path="reasonCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="reasonCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contCnt">이관계약건수</label></td>
					<td class="tbtd_content">
						<form:input path="contCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="contCnt" />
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
					<td class="tbtd_caption"><label for="custAgreeYn">고객동의여부</label></td>
					<td class="tbtd_content">
						<form:select path="custAgreeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="custAgreeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="noticeDt">안내일자</label></td>
					<td class="tbtd_content">
						<form:input path="noticeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="noticeDt" />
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
					<td class="tbtd_content"><c:out value="${rmContTransferVO.regId}"/> / <c:out value="${rmContTransferVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rmContTransferVO.updId}"/> / <c:out value="${rmContTransferVO.updDt}"/></td>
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
