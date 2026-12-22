<%--
	민원 등록/수정 (TB_VC_COMPLAINT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty vcComplaintVO.complaintNo ? '등록' : '수정'}"/>
<title>민원 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/vc/vcComplaintList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/vc/deleteVcComplaint.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.complaintNo.value == "") {
			alert("민원번호을(를) 입력하세요.");
			frm.complaintNo.focus();
			return false;
		}
		if (frm.receiveDt.value != "" && !/^\d{8}$/.test(frm.receiveDt.value)) {
			alert("접수일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.receiveDt.focus();
			return false;
		}
		if (frm.complainerNm.value == "") {
			alert("민원인명을(를) 입력하세요.");
			frm.complainerNm.focus();
			return false;
		}
		if (frm.dueDt.value != "" && !/^\d{8}$/.test(frm.dueDt.value)) {
			alert("처리기한일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.dueDt.focus();
			return false;
		}
		if (frm.claimAmt.value != "" && isNaN(frm.claimAmt.value.replace(/,/g, ""))) {
			alert("요구금액은(는) 숫자만 입력 가능합니다.");
			frm.claimAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/vc/addVcComplaint.do' : '/vc/updateVcComplaint.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="vcComplaintVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					민원 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="complaintNo">민원번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="complaintNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="complaintNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="complaintNo" />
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
					<td class="tbtd_caption"><label for="complainerNm">민원인명</label></td>
					<td class="tbtd_content">
						<form:input path="complainerNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="complainerNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="telNo">전화번호</label></td>
					<td class="tbtd_content">
						<form:input path="telNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="telNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="complaintTypeCd">민원유형</label></td>
					<td class="tbtd_content">
						<form:input path="complaintTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="complaintTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="channelCd">접수경로</label></td>
					<td class="tbtd_content">
						<form:input path="channelCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="channelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contNo">관련계약번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dueDt">처리기한일자</label></td>
					<td class="tbtd_content">
						<form:input path="dueDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="dueDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="claimAmt">요구금액</label></td>
					<td class="tbtd_content">
						<form:input path="claimAmt" maxlength="13" cssClass="txt"/>
						&nbsp;<form:errors path="claimAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="complaintNm">민원제목</label></td>
					<td class="tbtd_content">
						<form:input path="complaintNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="complaintNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fssYn">금감원접수여부</label></td>
					<td class="tbtd_content">
						<form:select path="fssYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="fssYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="repeatYn">반복민원여부</label></td>
					<td class="tbtd_content">
						<form:select path="repeatYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="repeatYn" />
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
					<td class="tbtd_content"><c:out value="${vcComplaintVO.regId}"/> / <c:out value="${vcComplaintVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${vcComplaintVO.updId}"/> / <c:out value="${vcComplaintVO.updDt}"/></td>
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
