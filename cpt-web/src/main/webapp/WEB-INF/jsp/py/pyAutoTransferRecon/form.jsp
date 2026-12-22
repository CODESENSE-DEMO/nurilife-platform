<%--
	자동이체신청 대사 등록/수정 (TB_PY_AUTO_TRANSFER_RECON)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pyAutoTransferReconVO.reconDt ? '등록' : '수정'}"/>
<title>자동이체신청 대사 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/py/pyAutoTransferRecon/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/py/pyAutoTransferRecon/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.reconDt.value == "") {
			alert("대사일자을(를) 입력하세요.");
			frm.reconDt.focus();
			return false;
		}
		if (frm.reconDt.value != "" && !/^\d{8}$/.test(frm.reconDt.value)) {
			alert("대사일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reconDt.focus();
			return false;
		}
		if (frm.reconSeq.value == "") {
			alert("대사순번을(를) 입력하세요.");
			frm.reconSeq.focus();
			return false;
		}
		if (frm.reconSeq.value != "" && isNaN(frm.reconSeq.value.replace(/,/g, ""))) {
			alert("대사순번은(는) 숫자만 입력 가능합니다.");
			frm.reconSeq.focus();
			return false;
		}
		if (frm.srcSysCd.value == "") {
			alert("원천시스템을(를) 입력하세요.");
			frm.srcSysCd.focus();
			return false;
		}
		if (frm.srcCnt.value != "" && isNaN(frm.srcCnt.value.replace(/,/g, ""))) {
			alert("원천건수은(는) 숫자만 입력 가능합니다.");
			frm.srcCnt.focus();
			return false;
		}
		if (frm.srcAmt.value != "" && isNaN(frm.srcAmt.value.replace(/,/g, ""))) {
			alert("원천금액은(는) 숫자만 입력 가능합니다.");
			frm.srcAmt.focus();
			return false;
		}
		if (frm.tgtCnt.value != "" && isNaN(frm.tgtCnt.value.replace(/,/g, ""))) {
			alert("대상건수은(는) 숫자만 입력 가능합니다.");
			frm.tgtCnt.focus();
			return false;
		}
		if (frm.tgtAmt.value != "" && isNaN(frm.tgtAmt.value.replace(/,/g, ""))) {
			alert("대상금액은(는) 숫자만 입력 가능합니다.");
			frm.tgtAmt.focus();
			return false;
		}
		if (frm.diffCnt.value != "" && isNaN(frm.diffCnt.value.replace(/,/g, ""))) {
			alert("차이건수은(는) 숫자만 입력 가능합니다.");
			frm.diffCnt.focus();
			return false;
		}
		if (frm.diffAmt.value != "" && isNaN(frm.diffAmt.value.replace(/,/g, ""))) {
			alert("차이금액은(는) 숫자만 입력 가능합니다.");
			frm.diffAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/py/pyAutoTransferRecon/regist.do' : '/py/pyAutoTransferRecon/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pyAutoTransferReconVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					자동이체신청 대사 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="reconDt">대사일자 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="reconDt" cssClass="essentiality" maxlength="8" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="reconDt" cssClass="txt" maxlength="8" />
						</c:if>
						&nbsp;<form:errors path="reconDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reconSeq">대사순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="reconSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="reconSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="reconSeq" />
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
					<td class="tbtd_caption"><label for="srcCnt">원천건수</label></td>
					<td class="tbtd_content">
						<form:input path="srcCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="srcCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="srcAmt">원천금액</label></td>
					<td class="tbtd_content">
						<form:input path="srcAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="srcAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="tgtCnt">대상건수</label></td>
					<td class="tbtd_content">
						<form:input path="tgtCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="tgtCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="tgtAmt">대상금액</label></td>
					<td class="tbtd_content">
						<form:input path="tgtAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="tgtAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diffCnt">차이건수</label></td>
					<td class="tbtd_content">
						<form:input path="diffCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="diffCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diffAmt">차이금액</label></td>
					<td class="tbtd_content">
						<form:input path="diffAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="diffAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reconStatCd">대사상태</label></td>
					<td class="tbtd_content">
						<form:input path="reconStatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="reconStatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diffReasonCn">차이사유</label></td>
					<td class="tbtd_content">
						<form:textarea path="diffReasonCn" rows="5" cols="58" />
						&nbsp;<form:errors path="diffReasonCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reconUserId">대사자</label></td>
					<td class="tbtd_content">
						<form:input path="reconUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="reconUserId" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${pyAutoTransferReconVO.regId}"/> / <c:out value="${pyAutoTransferReconVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pyAutoTransferReconVO.updId}"/> / <c:out value="${pyAutoTransferReconVO.updDt}"/></td>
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
