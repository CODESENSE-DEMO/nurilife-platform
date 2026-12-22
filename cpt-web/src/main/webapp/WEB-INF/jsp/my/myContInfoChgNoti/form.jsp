<%--
	계약정보변경 통지 등록/수정 (TB_MY_CONT_INFO_CHG_NOTI)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty myContInfoChgNotiVO.chgReqNo ? '등록' : '수정'}"/>
<title>계약정보변경 통지 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/my/myContInfoChgNoti/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/my/myContInfoChgNoti/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.chgReqNo.value == "") {
			alert("변경신청번호을(를) 입력하세요.");
			frm.chgReqNo.focus();
			return false;
		}
		if (frm.notiSeq.value == "") {
			alert("통지순번을(를) 입력하세요.");
			frm.notiSeq.focus();
			return false;
		}
		if (frm.notiSeq.value != "" && isNaN(frm.notiSeq.value.replace(/,/g, ""))) {
			alert("통지순번은(는) 숫자만 입력 가능합니다.");
			frm.notiSeq.focus();
			return false;
		}
		if (frm.contractorNm.value == "") {
			alert("계약자명을(를) 입력하세요.");
			frm.contractorNm.focus();
			return false;
		}
		if (frm.reqDt.value != "" && !/^\d{8}$/.test(frm.reqDt.value)) {
			alert("신청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reqDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/my/myContInfoChgNoti/regist.do' : '/my/myContInfoChgNoti/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="myContInfoChgNotiVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					계약정보변경 통지 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="chgReqNo">변경신청번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="chgReqNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="chgReqNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="chgReqNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="notiSeq">통지순번 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="notiSeq" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="notiSeq" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="notiSeq" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contractorNm">계약자명</label></td>
					<td class="tbtd_content">
						<form:input path="contractorNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="contractorNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="reqDt">신청일자</label></td>
					<td class="tbtd_content">
						<form:input path="reqDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="reqDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="notiChannelCd">통지채널</label></td>
					<td class="tbtd_content">
						<form:input path="notiChannelCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="notiChannelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="notiTypeCd">통지유형</label></td>
					<td class="tbtd_content">
						<form:input path="notiTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="notiTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recvUserId">수신자</label></td>
					<td class="tbtd_content">
						<form:input path="recvUserId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="recvUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recvNm">수신자명</label></td>
					<td class="tbtd_content">
						<form:input path="recvNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="recvNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recvAddr">수신주소</label></td>
					<td class="tbtd_content">
						<form:input path="recvAddr" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="recvAddr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="notiTitleNm">통지제목</label></td>
					<td class="tbtd_content">
						<form:input path="notiTitleNm" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="notiTitleNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="notiCn">통지내용</label></td>
					<td class="tbtd_content">
						<form:textarea path="notiCn" rows="5" cols="58" />
						&nbsp;<form:errors path="notiCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sendDt">발송일시</label></td>
					<td class="tbtd_content">
						<form:input path="sendDt" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="sendDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="readYn">확인여부</label></td>
					<td class="tbtd_content">
						<form:select path="readYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="readYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sendResultCd">발송결과</label></td>
					<td class="tbtd_content">
						<form:input path="sendResultCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="sendResultCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${myContInfoChgNotiVO.regId}"/> / <c:out value="${myContInfoChgNotiVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${myContInfoChgNotiVO.updId}"/> / <c:out value="${myContInfoChgNotiVO.updDt}"/></td>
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
