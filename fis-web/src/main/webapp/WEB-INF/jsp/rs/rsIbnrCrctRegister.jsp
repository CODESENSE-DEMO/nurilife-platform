<%--
	미보고발생손해액 정정 등록/수정 (TB_RS_IBNR_CRCT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rsIbnrCrctVO.ibnrNo ? '등록' : '수정'}"/>
<title>미보고발생손해액 정정 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rs/rsIbnrCrctList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rs/deleteRsIbnrCrct.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.ibnrNo.value == "") {
			alert("산출번호을(를) 입력하세요.");
			frm.ibnrNo.focus();
			return false;
		}
		if (frm.crctSeq.value == "") {
			alert("정정순번을(를) 입력하세요.");
			frm.crctSeq.focus();
			return false;
		}
		if (frm.crctSeq.value != "" && isNaN(frm.crctSeq.value.replace(/,/g, ""))) {
			alert("정정순번은(는) 숫자만 입력 가능합니다.");
			frm.crctSeq.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.paidAmt.value != "" && isNaN(frm.paidAmt.value.replace(/,/g, ""))) {
			alert("지급보험금액은(는) 숫자만 입력 가능합니다.");
			frm.paidAmt.focus();
			return false;
		}
		if (frm.crctItemNm.value == "") {
			alert("정정항목명을(를) 입력하세요.");
			frm.crctItemNm.focus();
			return false;
		}
		if (frm.befCrctAmt.value != "" && isNaN(frm.befCrctAmt.value.replace(/,/g, ""))) {
			alert("정정전금액은(는) 숫자만 입력 가능합니다.");
			frm.befCrctAmt.focus();
			return false;
		}
		if (frm.aftCrctAmt.value != "" && isNaN(frm.aftCrctAmt.value.replace(/,/g, ""))) {
			alert("정정후금액은(는) 숫자만 입력 가능합니다.");
			frm.aftCrctAmt.focus();
			return false;
		}
		if (frm.crctDt.value != "" && !/^\d{8}$/.test(frm.crctDt.value)) {
			alert("정정일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.crctDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rs/addRsIbnrCrct.do' : '/rs/updateRsIbnrCrct.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rsIbnrCrctVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					미보고발생손해액 정정 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="ibnrNo">산출번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="ibnrNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="ibnrNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="ibnrNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctSeq">정정순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="crctSeq" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="crctSeq" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="crctSeq" />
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
					<td class="tbtd_caption"><label for="paidAmt">지급보험금액</label></td>
					<td class="tbtd_content">
						<form:input path="paidAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="paidAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctTypeCd">정정구분</label></td>
					<td class="tbtd_content">
						<form:input path="crctTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="crctTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctItemNm">정정항목명</label></td>
					<td class="tbtd_content">
						<form:input path="crctItemNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="crctItemNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befCrctCn">정정전내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="befCrctCn" rows="5" cols="58" />
						&nbsp;<form:errors path="befCrctCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aftCrctCn">정정후내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="aftCrctCn" rows="5" cols="58" />
						&nbsp;<form:errors path="aftCrctCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="befCrctAmt">정정전금액</label></td>
					<td class="tbtd_content">
						<form:input path="befCrctAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="befCrctAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aftCrctAmt">정정후금액</label></td>
					<td class="tbtd_content">
						<form:input path="aftCrctAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="aftCrctAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctReasonCn">정정사유</label></td>
					<td class="tbtd_content">
						<form:textarea path="crctReasonCn" rows="5" cols="58" />
						&nbsp;<form:errors path="crctReasonCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctUserId">정정자</label></td>
					<td class="tbtd_content">
						<form:input path="crctUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="crctUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="crctDt">정정일자</label></td>
					<td class="tbtd_content">
						<form:input path="crctDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="crctDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="aprvYn">승인여부</label></td>
					<td class="tbtd_content">
						<form:select path="aprvYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="aprvYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${rsIbnrCrctVO.regId}"/> / <c:out value="${rsIbnrCrctVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rsIbnrCrctVO.updId}"/> / <c:out value="${rsIbnrCrctVO.updDt}"/></td>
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
