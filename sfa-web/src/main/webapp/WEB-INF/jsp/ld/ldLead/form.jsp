<%--
	가망고객 등록/수정 (TB_LD_LEAD)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ldLeadVO.leadNo ? '등록' : '수정'}"/>
<title>가망고객 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ld/ldLead/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ld/ldLead/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.leadNo.value == "") {
			alert("가망고객번호을(를) 입력하세요.");
			frm.leadNo.focus();
			return false;
		}
		if (frm.leadNm.value == "") {
			alert("가망고객명을(를) 입력하세요.");
			frm.leadNm.focus();
			return false;
		}
		if (frm.birthDt.value != "" && !/^\d{8}$/.test(frm.birthDt.value)) {
			alert("생년월일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.birthDt.focus();
			return false;
		}
		if (frm.expectPremAmt.value != "" && isNaN(frm.expectPremAmt.value.replace(/,/g, ""))) {
			alert("예상보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.expectPremAmt.focus();
			return false;
		}
		if (frm.agreeExpireDt.value != "" && !/^\d{8}$/.test(frm.agreeExpireDt.value)) {
			alert("동의만료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.agreeExpireDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ld/ldLead/regist.do' : '/ld/ldLead/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ldLeadVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					가망고객 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="leadNo">가망고객번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="leadNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="leadNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="leadNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="leadNm">가망고객명</label></td>
					<td class="tbtd_content">
						<form:input path="leadNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="leadNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mobileNo">휴대폰번호</label></td>
					<td class="tbtd_content">
						<form:input path="mobileNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="mobileNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="birthDt">생년월일</label></td>
					<td class="tbtd_content">
						<form:input path="birthDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="birthDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sexCd">성별</label></td>
					<td class="tbtd_content">
						<form:input path="sexCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="sexCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sourceCd">유입경로</label></td>
					<td class="tbtd_content">
						<form:input path="sourceCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="sourceCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="interestProdCd">관심상품</label></td>
					<td class="tbtd_content">
						<form:input path="interestProdCd" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="interestProdCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expectPremAmt">예상보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="expectPremAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="expectPremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCd">담당설계사</label></td>
					<td class="tbtd_content">
						<form:input path="agentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agreeYn">마케팅동의여부</label></td>
					<td class="tbtd_content">
						<form:select path="agreeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="agreeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agreeExpireDt">동의만료일자</label></td>
					<td class="tbtd_content">
						<form:input path="agreeExpireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agreeExpireDt" />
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
					<td class="tbtd_content"><c:out value="${ldLeadVO.regId}"/> / <c:out value="${ldLeadVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ldLeadVO.updId}"/> / <c:out value="${ldLeadVO.updDt}"/></td>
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
