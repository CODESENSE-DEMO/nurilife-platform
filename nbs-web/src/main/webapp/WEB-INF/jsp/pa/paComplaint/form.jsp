<%--
	민원 등록/수정 (TB_PA_COMPLAINT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty paComplaintVO.complaintNo ? '등록' : '수정'}"/>
<title>민원 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pa/paComplaint/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pa/paComplaint/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.complaintNo.value == "") {
			alert("민원번호을(를) 입력하세요.");
			frm.complaintNo.focus();
			return false;
		}
		if (frm.contNo.value == "") {
			alert("증권번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.receiptDt.value != "" && !/^\d{8}$/.test(frm.receiptDt.value)) {
			alert("접수일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.receiptDt.focus();
			return false;
		}
		if (frm.closeDt.value != "" && !/^\d{8}$/.test(frm.closeDt.value)) {
			alert("종결일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.closeDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pa/paComplaint/regist.do' : '/pa/paComplaint/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="paComplaintVO" id="detailForm" name="detailForm">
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
					<td class="tbtd_caption"><label for="contNo">증권번호</label></td>
					<td class="tbtd_content">
						<form:input path="contNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="contNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="channelCd">접수채널</label></td>
					<td class="tbtd_content">
						<form:input path="channelCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="channelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="typeCd">민원유형</label></td>
					<td class="tbtd_content">
						<form:input path="typeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="typeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="receiptDt">접수일</label></td>
					<td class="tbtd_content">
						<form:input path="receiptDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="receiptDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contentCn">민원내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="contentCn" rows="5" cols="58" />
						&nbsp;<form:errors path="contentCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="answerCn">답변내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="answerCn" rows="5" cols="58" />
						&nbsp;<form:errors path="answerCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="handlerId">처리자</label></td>
					<td class="tbtd_content">
						<form:input path="handlerId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="handlerId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="closeDt">종결일</label></td>
					<td class="tbtd_content">
						<form:input path="closeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="closeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fssYn">금감원민원</label></td>
					<td class="tbtd_content">
						<form:select path="fssYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="fssYn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${paComplaintVO.regId}"/> / <c:out value="${paComplaintVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${paComplaintVO.updId}"/> / <c:out value="${paComplaintVO.updDt}"/></td>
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
