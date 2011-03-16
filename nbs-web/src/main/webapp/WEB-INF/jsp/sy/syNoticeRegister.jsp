<%--
	공지사항 등록/수정 (TB_SY_NOTICE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty syNoticeVO.nttId ? '등록' : '수정'}"/>
<title>공지사항 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/sy/syNoticeList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/sy/deleteSyNotice.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.nttId.value == "") {
			alert("게시물ID을(를) 입력하세요.");
			frm.nttId.focus();
			return false;
		}
		if (frm.nttId.value != "" && isNaN(frm.nttId.value.replace(/,/g, ""))) {
			alert("게시물ID은(는) 숫자만 입력 가능합니다.");
			frm.nttId.focus();
			return false;
		}
		if (frm.nttSj.value == "") {
			alert("제목을(를) 입력하세요.");
			frm.nttSj.focus();
			return false;
		}
		if (frm.ntceBgnde.value != "" && !/^\d{8}$/.test(frm.ntceBgnde.value)) {
			alert("게시시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.ntceBgnde.focus();
			return false;
		}
		if (frm.ntceEndde.value != "" && !/^\d{8}$/.test(frm.ntceEndde.value)) {
			alert("게시종료일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.ntceEndde.focus();
			return false;
		}
		if (frm.inqireCo.value != "" && isNaN(frm.inqireCo.value.replace(/,/g, ""))) {
			alert("조회수은(는) 숫자만 입력 가능합니다.");
			frm.inqireCo.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/sy/addSyNotice.do' : '/sy/updateSyNotice.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="syNoticeVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					공지사항 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="nttId">게시물ID *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="nttId" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="nttId" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="nttId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="nttSj">제목</label></td>
					<td class="tbtd_content">
						<form:input path="nttSj" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="nttSj" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="nttCn">내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="nttCn" rows="5" cols="58" />
						&nbsp;<form:errors path="nttCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ntcrId">게시자ID</label></td>
					<td class="tbtd_content">
						<form:input path="ntcrId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="ntcrId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ntceBgnde">게시시작일</label></td>
					<td class="tbtd_content">
						<form:input path="ntceBgnde" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="ntceBgnde" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="ntceEndde">게시종료일</label></td>
					<td class="tbtd_content">
						<form:input path="ntceEndde" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="ntceEndde" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="inqireCo">조회수</label></td>
					<td class="tbtd_content">
						<form:input path="inqireCo" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="inqireCo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="atchFileId">첨부파일ID</label></td>
					<td class="tbtd_content">
						<form:input path="atchFileId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="atchFileId" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${syNoticeVO.regId}"/> / <c:out value="${syNoticeVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${syNoticeVO.updId}"/> / <c:out value="${syNoticeVO.updDt}"/></td>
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
