<%--
	가입설계 등록/수정 (TB_AC_PROPOSAL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty acProposalVO.proposalNo ? '등록' : '수정'}"/>
<title>가입설계 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ac/acProposal/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ac/acProposal/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.proposalNo.value == "") {
			alert("설계번호을(를) 입력하세요.");
			frm.proposalNo.focus();
			return false;
		}
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.proposalDt.value != "" && !/^\d{8}$/.test(frm.proposalDt.value)) {
			alert("설계일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.proposalDt.focus();
			return false;
		}
		if (frm.validEndDt.value != "" && !/^\d{8}$/.test(frm.validEndDt.value)) {
			alert("유효종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.validEndDt.focus();
			return false;
		}
		if (frm.sumAssuredAmt.value != "" && isNaN(frm.sumAssuredAmt.value.replace(/,/g, ""))) {
			alert("가입금액은(는) 숫자만 입력 가능합니다.");
			frm.sumAssuredAmt.focus();
			return false;
		}
		if (frm.premiumAmt.value != "" && isNaN(frm.premiumAmt.value.replace(/,/g, ""))) {
			alert("설계보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.premiumAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ac/acProposal/regist.do' : '/ac/acProposal/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="acProposalVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					가입설계 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="proposalNo">설계번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="proposalNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="proposalNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="proposalNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCd">설계사코드</label></td>
					<td class="tbtd_content">
						<form:input path="agentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agentCd" />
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
					<td class="tbtd_caption"><label for="prodCd">상품코드</label></td>
					<td class="tbtd_content">
						<form:input path="prodCd" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="prodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="proposalDt">설계일자</label></td>
					<td class="tbtd_content">
						<form:input path="proposalDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="proposalDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="validEndDt">유효종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="validEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="validEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumAssuredAmt">가입금액</label></td>
					<td class="tbtd_content">
						<form:input path="sumAssuredAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="sumAssuredAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="premiumAmt">설계보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="premiumAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="premiumAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payCycleCd">납입주기</label></td>
					<td class="tbtd_content">
						<form:input path="payCycleCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payCycleCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="signYn">전자서명여부</label></td>
					<td class="tbtd_content">
						<form:select path="signYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="signYn" />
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
					<td class="tbtd_content"><c:out value="${acProposalVO.regId}"/> / <c:out value="${acProposalVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${acProposalVO.updId}"/> / <c:out value="${acProposalVO.updDt}"/></td>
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
