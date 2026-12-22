<%--
	환수 등록/수정 (TB_PF_CLAWBACK)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pfClawbackVO.clawbackNo ? '등록' : '수정'}"/>
<title>환수 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pf/pfClawback/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pf/pfClawback/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.clawbackNo.value == "") {
			alert("환수번호을(를) 입력하세요.");
			frm.clawbackNo.focus();
			return false;
		}
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.occurDt.value != "" && !/^\d{8}$/.test(frm.occurDt.value)) {
			alert("발생일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.occurDt.focus();
			return false;
		}
		if (frm.paidCommAmt.value != "" && isNaN(frm.paidCommAmt.value.replace(/,/g, ""))) {
			alert("기지급수수료금액은(는) 숫자만 입력 가능합니다.");
			frm.paidCommAmt.focus();
			return false;
		}
		if (frm.clawbackAmt.value != "" && isNaN(frm.clawbackAmt.value.replace(/,/g, ""))) {
			alert("환수금액은(는) 숫자만 입력 가능합니다.");
			frm.clawbackAmt.focus();
			return false;
		}
		if (frm.collectAmt.value != "" && isNaN(frm.collectAmt.value.replace(/,/g, ""))) {
			alert("회수금액은(는) 숫자만 입력 가능합니다.");
			frm.collectAmt.focus();
			return false;
		}
		if (frm.installCnt.value != "" && isNaN(frm.installCnt.value.replace(/,/g, ""))) {
			alert("분할횟수은(는) 숫자만 입력 가능합니다.");
			frm.installCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pf/pfClawback/regist.do' : '/pf/pfClawback/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pfClawbackVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					환수 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="clawbackNo">환수번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="clawbackNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="clawbackNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="clawbackNo" />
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
					<td class="tbtd_caption"><label for="agentNm">설계사명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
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
					<td class="tbtd_caption"><label for="occurDt">발생일자</label></td>
					<td class="tbtd_content">
						<form:input path="occurDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="occurDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reasonCd">환수사유</label></td>
					<td class="tbtd_content">
						<form:input path="reasonCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="reasonCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="paidCommAmt">기지급수수료금액</label></td>
					<td class="tbtd_content">
						<form:input path="paidCommAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="paidCommAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="clawbackAmt">환수금액</label></td>
					<td class="tbtd_content">
						<form:input path="clawbackAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="clawbackAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="collectAmt">회수금액</label></td>
					<td class="tbtd_content">
						<form:input path="collectAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="collectAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="installCnt">분할횟수</label></td>
					<td class="tbtd_content">
						<form:input path="installCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="installCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="guaranteeUseYn">보증보험청구여부</label></td>
					<td class="tbtd_content">
						<form:select path="guaranteeUseYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="guaranteeUseYn" />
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
					<td class="tbtd_content"><c:out value="${pfClawbackVO.regId}"/> / <c:out value="${pfClawbackVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pfClawbackVO.updId}"/> / <c:out value="${pfClawbackVO.updDt}"/></td>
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
