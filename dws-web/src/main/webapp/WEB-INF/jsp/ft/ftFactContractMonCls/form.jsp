<%--
	계약팩트 월마감 등록/수정 (TB_FT_FACT_CONTRACT_MON_CLS)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ftFactContractMonClsVO.closeYm ? '등록' : '수정'}"/>
<title>계약팩트 월마감 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ft/ftFactContractMonCls/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ft/ftFactContractMonCls/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.closeYm.value == "") {
			alert("마감년월을(를) 입력하세요.");
			frm.closeYm.focus();
			return false;
		}
		if (frm.closeOrgCd.value == "") {
			alert("마감조직을(를) 입력하세요.");
			frm.closeOrgCd.focus();
			return false;
		}
		if (frm.sumGubunCd.value == "") {
			alert("집계구분을(를) 입력하세요.");
			frm.sumGubunCd.focus();
			return false;
		}
		if (frm.openCnt.value != "" && isNaN(frm.openCnt.value.replace(/,/g, ""))) {
			alert("기초건수은(는) 숫자만 입력 가능합니다.");
			frm.openCnt.focus();
			return false;
		}
		if (frm.openAmt.value != "" && isNaN(frm.openAmt.value.replace(/,/g, ""))) {
			alert("기초금액은(는) 숫자만 입력 가능합니다.");
			frm.openAmt.focus();
			return false;
		}
		if (frm.incAmt.value != "" && isNaN(frm.incAmt.value.replace(/,/g, ""))) {
			alert("증가금액은(는) 숫자만 입력 가능합니다.");
			frm.incAmt.focus();
			return false;
		}
		if (frm.decAmt.value != "" && isNaN(frm.decAmt.value.replace(/,/g, ""))) {
			alert("감소금액은(는) 숫자만 입력 가능합니다.");
			frm.decAmt.focus();
			return false;
		}
		if (frm.closeCnt.value != "" && isNaN(frm.closeCnt.value.replace(/,/g, ""))) {
			alert("기말건수은(는) 숫자만 입력 가능합니다.");
			frm.closeCnt.focus();
			return false;
		}
		if (frm.closeAmt.value != "" && isNaN(frm.closeAmt.value.replace(/,/g, ""))) {
			alert("기말금액은(는) 숫자만 입력 가능합니다.");
			frm.closeAmt.focus();
			return false;
		}
		if (frm.closeUserId.value == "") {
			alert("마감자을(를) 입력하세요.");
			frm.closeUserId.focus();
			return false;
		}
		if (frm.closeDt.value != "" && !/^\d{8}$/.test(frm.closeDt.value)) {
			alert("마감일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.closeDt.focus();
			return false;
		}
		if (frm.reopenCnt.value != "" && isNaN(frm.reopenCnt.value.replace(/,/g, ""))) {
			alert("재마감횟수은(는) 숫자만 입력 가능합니다.");
			frm.reopenCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ft/ftFactContractMonCls/regist.do' : '/ft/ftFactContractMonCls/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ftFactContractMonClsVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계약팩트 월마감 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="closeYm">마감년월 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="closeYm" cssClass="essentiality" maxlength="6" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="closeYm" cssClass="txt" maxlength="6" />
						</c:if>
						&nbsp;<form:errors path="closeYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeOrgCd">마감조직 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="closeOrgCd" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="closeOrgCd" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="closeOrgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumGubunCd">집계구분 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="sumGubunCd" cssClass="essentiality" maxlength="2" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="sumGubunCd" cssClass="txt" maxlength="2" />
						</c:if>
						&nbsp;<form:errors path="sumGubunCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="openCnt">기초건수</label></td>
					<td class="tbtd_content">
						<form:input path="openCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="openCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="openAmt">기초금액</label></td>
					<td class="tbtd_content">
						<form:input path="openAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="openAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="incAmt">증가금액</label></td>
					<td class="tbtd_content">
						<form:input path="incAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="incAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="decAmt">감소금액</label></td>
					<td class="tbtd_content">
						<form:input path="decAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="decAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeCnt">기말건수</label></td>
					<td class="tbtd_content">
						<form:input path="closeCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="closeCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeAmt">기말금액</label></td>
					<td class="tbtd_content">
						<form:input path="closeAmt" maxlength="18" cssClass="txt"/>
						&nbsp;<form:errors path="closeAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeUserId">마감자</label></td>
					<td class="tbtd_content">
						<form:input path="closeUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="closeUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeDt">마감일자</label></td>
					<td class="tbtd_content">
						<form:input path="closeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="closeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeYn">마감여부</label></td>
					<td class="tbtd_content">
						<form:select path="closeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="closeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reopenCnt">재마감횟수</label></td>
					<td class="tbtd_content">
						<form:input path="reopenCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="reopenCnt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${ftFactContractMonClsVO.regId}"/> / <c:out value="${ftFactContractMonClsVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ftFactContractMonClsVO.updId}"/> / <c:out value="${ftFactContractMonClsVO.updDt}"/></td>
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
