<%--
	온라인문의 등록/수정 (TB_RQ_INQUIRY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty rqInquiryVO.inquiryNo ? '등록' : '수정'}"/>
<title>온라인문의 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/rq/rqInquiry/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/rq/rqInquiry/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.inquiryNo.value == "") {
			alert("문의번호을(를) 입력하세요.");
			frm.inquiryNo.focus();
			return false;
		}
		if (frm.memberNo.value == "") {
			alert("회원번호을(를) 입력하세요.");
			frm.memberNo.focus();
			return false;
		}
		if (frm.inquiryDt.value != "" && !/^\d{8}$/.test(frm.inquiryDt.value)) {
			alert("문의일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.inquiryDt.focus();
			return false;
		}
		if (frm.answerDt.value != "" && !/^\d{8}$/.test(frm.answerDt.value)) {
			alert("답변일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.answerDt.focus();
			return false;
		}
		if (frm.satisfyScore.value != "" && isNaN(frm.satisfyScore.value.replace(/,/g, ""))) {
			alert("만족도점수은(는) 숫자만 입력 가능합니다.");
			frm.satisfyScore.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/rq/rqInquiry/regist.do' : '/rq/rqInquiry/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="rqInquiryVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					온라인문의 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="inquiryNo">문의번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="inquiryNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="inquiryNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="inquiryNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNo">회원번호</label></td>
					<td class="tbtd_content">
						<form:input path="memberNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="memberNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNm">회원명</label></td>
					<td class="tbtd_content">
						<form:input path="memberNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="memberNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="inquiryTypeCd">문의유형</label></td>
					<td class="tbtd_content">
						<form:input path="inquiryTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="inquiryTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="inquiryNm">문의제목</label></td>
					<td class="tbtd_content">
						<form:input path="inquiryNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="inquiryNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="inquiryCn">문의내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="inquiryCn" rows="5" cols="58" />
						&nbsp;<form:errors path="inquiryCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="inquiryDt">문의일자</label></td>
					<td class="tbtd_content">
						<form:input path="inquiryDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="inquiryDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="answerDt">답변일자</label></td>
					<td class="tbtd_content">
						<form:input path="answerDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="answerDt" />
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
					<td class="tbtd_caption"><label for="satisfyScore">만족도점수</label></td>
					<td class="tbtd_content">
						<form:input path="satisfyScore" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="satisfyScore" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="secretYn">비밀글여부</label></td>
					<td class="tbtd_content">
						<form:select path="secretYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="secretYn" />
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
					<td class="tbtd_content"><c:out value="${rqInquiryVO.regId}"/> / <c:out value="${rqInquiryVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${rqInquiryVO.updId}"/> / <c:out value="${rqInquiryVO.updDt}"/></td>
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
