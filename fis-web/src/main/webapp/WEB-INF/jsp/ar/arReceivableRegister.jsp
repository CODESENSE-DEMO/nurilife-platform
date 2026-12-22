<%--
	미수채권 등록/수정 (TB_AR_RECEIVABLE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty arReceivableVO.recvNo ? '등록' : '수정'}"/>
<title>미수채권 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ar/arReceivableList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ar/deleteArReceivable.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.recvNo.value == "") {
			alert("채권번호을(를) 입력하세요.");
			frm.recvNo.focus();
			return false;
		}
		if (frm.occurDt.value != "" && !/^\d{8}$/.test(frm.occurDt.value)) {
			alert("발생일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.occurDt.focus();
			return false;
		}
		if (frm.dueDt.value != "" && !/^\d{8}$/.test(frm.dueDt.value)) {
			alert("만기일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.dueDt.focus();
			return false;
		}
		if (frm.debtorCd.value == "") {
			alert("채무자코드을(를) 입력하세요.");
			frm.debtorCd.focus();
			return false;
		}
		if (frm.principalAmt.value != "" && isNaN(frm.principalAmt.value.replace(/,/g, ""))) {
			alert("원금금액은(는) 숫자만 입력 가능합니다.");
			frm.principalAmt.focus();
			return false;
		}
		if (frm.interestAmt.value != "" && isNaN(frm.interestAmt.value.replace(/,/g, ""))) {
			alert("이자금액은(는) 숫자만 입력 가능합니다.");
			frm.interestAmt.focus();
			return false;
		}
		if (frm.collectAmt.value != "" && isNaN(frm.collectAmt.value.replace(/,/g, ""))) {
			alert("회수금액은(는) 숫자만 입력 가능합니다.");
			frm.collectAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ar/addArReceivable.do' : '/ar/updateArReceivable.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="arReceivableVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					미수채권 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="recvNo">채권번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="recvNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="recvNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="recvNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="occurDt">발생일자</label></td>
					<td class="tbtd_content">
						<form:input path="occurDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="occurDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dueDt">만기일자</label></td>
					<td class="tbtd_content">
						<form:input path="dueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="dueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="debtorCd">채무자코드</label></td>
					<td class="tbtd_content">
						<form:input path="debtorCd" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="debtorCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="debtorNm">채무자명</label></td>
					<td class="tbtd_content">
						<form:input path="debtorNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="debtorNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recvTypeCd">채권유형</label></td>
					<td class="tbtd_content">
						<form:input path="recvTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="recvTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="principalAmt">원금금액</label></td>
					<td class="tbtd_content">
						<form:input path="principalAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="principalAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="interestAmt">이자금액</label></td>
					<td class="tbtd_content">
						<form:input path="interestAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="interestAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="collectAmt">회수금액</label></td>
					<td class="tbtd_content">
						<form:input path="collectAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="collectAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="badDebtYn">부실채권여부</label></td>
					<td class="tbtd_content">
						<form:select path="badDebtYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="badDebtYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="guaranteeYn">보증여부</label></td>
					<td class="tbtd_content">
						<form:select path="guaranteeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="guaranteeYn" />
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
					<td class="tbtd_content"><c:out value="${arReceivableVO.regId}"/> / <c:out value="${arReceivableVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${arReceivableVO.updId}"/> / <c:out value="${arReceivableVO.updDt}"/></td>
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
