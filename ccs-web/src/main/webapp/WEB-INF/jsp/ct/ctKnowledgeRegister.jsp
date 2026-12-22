<%--
	지식정보 등록/수정 (TB_CT_KNOWLEDGE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty ctKnowledgeVO.knowNo ? '등록' : '수정'}"/>
<title>지식정보 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ct/ctKnowledgeList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ct/deleteCtKnowledge.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.knowNo.value == "") {
			alert("지식번호을(를) 입력하세요.");
			frm.knowNo.focus();
			return false;
		}
		if (frm.knowNm.value == "") {
			alert("지식제목을(를) 입력하세요.");
			frm.knowNm.focus();
			return false;
		}
		if (frm.writeDt.value != "" && !/^\d{8}$/.test(frm.writeDt.value)) {
			alert("작성일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.writeDt.focus();
			return false;
		}
		if (frm.expireDt.value != "" && !/^\d{8}$/.test(frm.expireDt.value)) {
			alert("만료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.expireDt.focus();
			return false;
		}
		if (frm.viewCnt.value != "" && isNaN(frm.viewCnt.value.replace(/,/g, ""))) {
			alert("조회수은(는) 숫자만 입력 가능합니다.");
			frm.viewCnt.focus();
			return false;
		}
		if (frm.recommendCnt.value != "" && isNaN(frm.recommendCnt.value.replace(/,/g, ""))) {
			alert("추천수은(는) 숫자만 입력 가능합니다.");
			frm.recommendCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ct/addCtKnowledge.do' : '/ct/updateCtKnowledge.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="ctKnowledgeVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					지식정보 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="knowNo">지식번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="knowNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="knowNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="knowNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="knowNm">지식제목</label></td>
					<td class="tbtd_content">
						<form:input path="knowNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="knowNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="categoryCd">분류</label></td>
					<td class="tbtd_content">
						<form:input path="categoryCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="categoryCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="knowCn">지식내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="knowCn" rows="5" cols="58" />
						&nbsp;<form:errors path="knowCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="writerId">작성자ID</label></td>
					<td class="tbtd_content">
						<form:input path="writerId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="writerId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="writeDt">작성일자</label></td>
					<td class="tbtd_content">
						<form:input path="writeDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="writeDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="expireDt">만료일자</label></td>
					<td class="tbtd_content">
						<form:input path="expireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="expireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="viewCnt">조회수</label></td>
					<td class="tbtd_content">
						<form:input path="viewCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="viewCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recommendCnt">추천수</label></td>
					<td class="tbtd_content">
						<form:input path="recommendCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="recommendCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="openYn">공개여부</label></td>
					<td class="tbtd_content">
						<form:select path="openYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="openYn" />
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
					<td class="tbtd_content"><c:out value="${ctKnowledgeVO.regId}"/> / <c:out value="${ctKnowledgeVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${ctKnowledgeVO.updId}"/> / <c:out value="${ctKnowledgeVO.updDt}"/></td>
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
