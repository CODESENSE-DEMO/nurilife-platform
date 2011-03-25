<%--
	건강검진 등록/수정 (TB_UW_MEDICAL)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty uwMedicalVO.contNo ? '등록' : '수정'}"/>
<title>건강검진 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/uw/uwMedicalList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/uw/deleteUwMedical.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.medSeq.value == "") {
			alert("검진순번을(를) 입력하세요.");
			frm.medSeq.focus();
			return false;
		}
		if (frm.medSeq.value != "" && isNaN(frm.medSeq.value.replace(/,/g, ""))) {
			alert("검진순번은(는) 숫자만 입력 가능합니다.");
			frm.medSeq.focus();
			return false;
		}
		if (frm.hospitalNm.value == "") {
			alert("검진기관을(를) 입력하세요.");
			frm.hospitalNm.focus();
			return false;
		}
		if (frm.medDt.value != "" && !/^\d{8}$/.test(frm.medDt.value)) {
			alert("검진일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.medDt.focus();
			return false;
		}
		if (frm.sbp.value != "" && isNaN(frm.sbp.value.replace(/,/g, ""))) {
			alert("수축기혈압은(는) 숫자만 입력 가능합니다.");
			frm.sbp.focus();
			return false;
		}
		if (frm.dbp.value != "" && isNaN(frm.dbp.value.replace(/,/g, ""))) {
			alert("이완기혈압은(는) 숫자만 입력 가능합니다.");
			frm.dbp.focus();
			return false;
		}
		if (frm.fbs.value != "" && isNaN(frm.fbs.value.replace(/,/g, ""))) {
			alert("공복혈당은(는) 숫자만 입력 가능합니다.");
			frm.fbs.focus();
			return false;
		}
		if (frm.totChol.value != "" && isNaN(frm.totChol.value.replace(/,/g, ""))) {
			alert("총콜레스테롤은(는) 숫자만 입력 가능합니다.");
			frm.totChol.focus();
			return false;
		}
		if (frm.ast.value != "" && isNaN(frm.ast.value.replace(/,/g, ""))) {
			alert("AST은(는) 숫자만 입력 가능합니다.");
			frm.ast.focus();
			return false;
		}
		if (frm.alt.value != "" && isNaN(frm.alt.value.replace(/,/g, ""))) {
			alert("ALT은(는) 숫자만 입력 가능합니다.");
			frm.alt.focus();
			return false;
		}
		if (frm.ggt.value != "" && isNaN(frm.ggt.value.replace(/,/g, ""))) {
			alert("GGT은(는) 숫자만 입력 가능합니다.");
			frm.ggt.focus();
			return false;
		}
		if (frm.hba1c.value != "" && isNaN(frm.hba1c.value.replace(/,/g, ""))) {
			alert("당화혈색소은(는) 숫자만 입력 가능합니다.");
			frm.hba1c.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/uw/addUwMedical.do' : '/uw/updateUwMedical.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="uwMedicalVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					건강검진 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">청약번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="medSeq">검진순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="medSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="medSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="medSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hospitalNm">검진기관</label></td>
					<td class="tbtd_content">
						<form:input path="hospitalNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="hospitalNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="medDt">검진일</label></td>
					<td class="tbtd_content">
						<form:input path="medDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="medDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sbp">수축기혈압</label></td>
					<td class="tbtd_content">
						<form:input path="sbp" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="sbp" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dbp">이완기혈압</label></td>
					<td class="tbtd_content">
						<form:input path="dbp" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="dbp" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fbs">공복혈당</label></td>
					<td class="tbtd_content">
						<form:input path="fbs" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="fbs" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="totChol">총콜레스테롤</label></td>
					<td class="tbtd_content">
						<form:input path="totChol" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="totChol" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ast">AST</label></td>
					<td class="tbtd_content">
						<form:input path="ast" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="ast" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="alt">ALT</label></td>
					<td class="tbtd_content">
						<form:input path="alt" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="alt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ggt">GGT</label></td>
					<td class="tbtd_content">
						<form:input path="ggt" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="ggt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hba1c">당화혈색소</label></td>
					<td class="tbtd_content">
						<form:input path="hba1c" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="hba1c" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultCn">소견</label></td>
					<td class="tbtd_content">
						<form:textarea path="resultCn" rows="5" cols="58" />
						&nbsp;<form:errors path="resultCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${uwMedicalVO.regId}"/> / <c:out value="${uwMedicalVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${uwMedicalVO.updId}"/> / <c:out value="${uwMedicalVO.updDt}"/></td>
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
