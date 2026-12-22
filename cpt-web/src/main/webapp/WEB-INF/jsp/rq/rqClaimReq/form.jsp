<%--
	보험금청구 등록/수정 (TB_RQ_CLAIM_REQ)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rqClaimReqVO.claimReqNo ? '등록' : '수정'}"/>
<title>보험금청구 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rq/rqClaimReq/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rq/rqClaimReq/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.claimReqNo.value == "") {
			alert("청구번호을(를) 입력하세요.");
			frm.claimReqNo.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("계약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.accidentDt.value != "" && !/^\d{8}$/.test(frm.accidentDt.value)) {
			alert("사고일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.accidentDt.focus();
			return false;
		}
		if (frm.claimAmt.value != "" && isNaN(frm.claimAmt.value.replace(/,/g, ""))) {
			alert("청구금액은(는) 숫자만 입력 가능합니다.");
			frm.claimAmt.focus();
			return false;
		}
		if (frm.receiveDt.value != "" && !/^\d{8}$/.test(frm.receiveDt.value)) {
			alert("접수일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.receiveDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rq/rqClaimReq/regist.do' : '/rq/rqClaimReq/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rqClaimReqVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험금청구 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="claimReqNo">청구번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="claimReqNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="claimReqNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="claimReqNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">계약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNo">회원번호</label></td>
					<td class="tbtd_content">
						<form:input path="memberNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="memberNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insuredNm">피보험자명</label></td>
					<td class="tbtd_content">
						<form:input path="insuredNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="insuredNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="accidentDt">사고일자</label></td>
					<td class="tbtd_content">
						<form:input path="accidentDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="accidentDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimTypeCd">청구유형</label></td>
					<td class="tbtd_content">
						<form:input path="claimTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="claimTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hospitalNm">의료기관명</label></td>
					<td class="tbtd_content">
						<form:input path="hospitalNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="hospitalNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diseaseCd">질병코드</label></td>
					<td class="tbtd_content">
						<form:input path="diseaseCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="diseaseCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimAmt">청구금액</label></td>
					<td class="tbtd_content">
						<form:input path="claimAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="claimAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="receiveDt">접수일자</label></td>
					<td class="tbtd_content">
						<form:input path="receiveDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="receiveDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bankCd">지급은행</label></td>
					<td class="tbtd_content">
						<form:input path="bankCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="bankCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acctNo">지급계좌번호</label></td>
					<td class="tbtd_content">
						<form:input path="acctNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="acctNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="simpleYn">간편청구여부</label></td>
					<td class="tbtd_content">
						<form:select path="simpleYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="simpleYn" />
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
					<td class="tbtd_content"><c:out value="${rqClaimReqVO.regId}"/> / <c:out value="${rqClaimReqVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rqClaimReqVO.updId}"/> / <c:out value="${rqClaimReqVO.updDt}"/></td>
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
