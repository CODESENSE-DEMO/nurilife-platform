<%--
	고지사항 등록/수정 (TB_NB_DISCLOSURE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty nbDisclosureVO.contNo ? '등록' : '수정'}"/>
<title>고지사항 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/nb/nbDisclosureList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/nb/deleteNbDisclosure.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.discSeq.value == "") {
			alert("고지순번을(를) 입력하세요.");
			frm.discSeq.focus();
			return false;
		}
		if (frm.discSeq.value != "" && isNaN(frm.discSeq.value.replace(/,/g, ""))) {
			alert("고지순번은(는) 숫자만 입력 가능합니다.");
			frm.discSeq.focus();
			return false;
		}
		if (frm.discItemCd.value == "") {
			alert("고지항목을(를) 입력하세요.");
			frm.discItemCd.focus();
			return false;
		}
		if (frm.diagDt.value != "" && !/^\d{8}$/.test(frm.diagDt.value)) {
			alert("진단일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.diagDt.focus();
			return false;
		}
		if (frm.treatEndDt.value != "" && !/^\d{8}$/.test(frm.treatEndDt.value)) {
			alert("치료종료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.treatEndDt.focus();
			return false;
		}
		if (frm.hospitalDays.value != "" && isNaN(frm.hospitalDays.value.replace(/,/g, ""))) {
			alert("입원일수은(는) 숫자만 입력 가능합니다.");
			frm.hospitalDays.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/nb/addNbDisclosure.do' : '/nb/updateNbDisclosure.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="nbDisclosureVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					고지사항 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="discSeq">고지순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="discSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="discSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="discSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="discItemCd">고지항목</label></td>
					<td class="tbtd_content">
						<form:input path="discItemCd" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="discItemCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="answerYn">해당여부</label></td>
					<td class="tbtd_content">
						<form:select path="answerYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="answerYn" />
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
					<td class="tbtd_caption"><label for="diseaseNm">질병명</label></td>
					<td class="tbtd_content">
						<form:input path="diseaseNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="diseaseNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="diagDt">진단일</label></td>
					<td class="tbtd_content">
						<form:input path="diagDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="diagDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="treatEndDt">치료종료일</label></td>
					<td class="tbtd_content">
						<form:input path="treatEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="treatEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="hospitalDays">입원일수</label></td>
					<td class="tbtd_content">
						<form:input path="hospitalDays" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="hospitalDays" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="surgeryYn">수술여부</label></td>
					<td class="tbtd_content">
						<form:select path="surgeryYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="surgeryYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="medicineYn">투약여부</label></td>
					<td class="tbtd_content">
						<form:select path="medicineYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="medicineYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recurYn">재발여부</label></td>
					<td class="tbtd_content">
						<form:select path="recurYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="recurYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="detailCn">상세내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="detailCn" rows="5" cols="58" />
						&nbsp;<form:errors path="detailCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${nbDisclosureVO.regId}"/> / <c:out value="${nbDisclosureVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${nbDisclosureVO.updId}"/> / <c:out value="${nbDisclosureVO.updDt}"/></td>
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
