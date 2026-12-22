<%--
	계약팩트 등록/수정 (TB_FT_FACT_CONTRACT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ftFactContractVO.factContNo ? '등록' : '수정'}"/>
<title>계약팩트 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ft/ftFactContract/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ft/ftFactContract/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.factContNo.value == "") {
			alert("팩트번호을(를) 입력하세요.");
			frm.factContNo.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("계약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.contCnt.value != "" && isNaN(frm.contCnt.value.replace(/,/g, ""))) {
			alert("계약건수은(는) 숫자만 입력 가능합니다.");
			frm.contCnt.focus();
			return false;
		}
		if (frm.premAmt.value != "" && isNaN(frm.premAmt.value.replace(/,/g, ""))) {
			alert("월초보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.premAmt.focus();
			return false;
		}
		if (frm.sumAssuredAmt.value != "" && isNaN(frm.sumAssuredAmt.value.replace(/,/g, ""))) {
			alert("가입금액은(는) 숫자만 입력 가능합니다.");
			frm.sumAssuredAmt.focus();
			return false;
		}
		if (frm.persistMm.value != "" && isNaN(frm.persistMm.value.replace(/,/g, ""))) {
			alert("유지개월은(는) 숫자만 입력 가능합니다.");
			frm.persistMm.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ft/ftFactContract/regist.do' : '/ft/ftFactContract/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ftFactContractVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계약팩트 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="factContNo">팩트번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="factContNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="factContNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="factContNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">기준일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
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
					<td class="tbtd_caption"><label for="prodKey">상품키</label></td>
					<td class="tbtd_content">
						<form:input path="prodKey" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="prodKey" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgKey">조직키</label></td>
					<td class="tbtd_content">
						<form:input path="orgKey" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="orgKey" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contCnt">계약건수</label></td>
					<td class="tbtd_content">
						<form:input path="contCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="contCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="premAmt">월초보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="premAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="premAmt" />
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
					<td class="tbtd_caption"><label for="persistMm">유지개월</label></td>
					<td class="tbtd_content">
						<form:input path="persistMm" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="persistMm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="lapseYn">실효해약여부</label></td>
					<td class="tbtd_content">
						<form:select path="lapseYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="lapseYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNm">계약명</label></td>
					<td class="tbtd_content">
						<form:input path="contNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="contNm" />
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
					<td class="tbtd_content"><c:out value="${ftFactContractVO.regId}"/> / <c:out value="${ftFactContractVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ftFactContractVO.updId}"/> / <c:out value="${ftFactContractVO.updDt}"/></td>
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
