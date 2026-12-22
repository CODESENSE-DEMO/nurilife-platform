<%--
	데이터권한 등록/수정 (TB_GV_ACCESS_GRANT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty gvAccessGrantVO.grantNo ? '등록' : '수정'}"/>
<title>데이터권한 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/gv/gvAccessGrant/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/gv/gvAccessGrant/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.grantNo.value == "") {
			alert("권한번호을(를) 입력하세요.");
			frm.grantNo.focus();
			return false;
		}
		if (frm.userId.value == "") {
			alert("사용자ID을(를) 입력하세요.");
			frm.userId.focus();
			return false;
		}
		if (frm.reqDt.value != "" && !/^\d{8}$/.test(frm.reqDt.value)) {
			alert("신청일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.reqDt.focus();
			return false;
		}
		if (frm.grantStartDt.value != "" && !/^\d{8}$/.test(frm.grantStartDt.value)) {
			alert("권한시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.grantStartDt.focus();
			return false;
		}
		if (frm.grantEndDt.value != "" && !/^\d{8}$/.test(frm.grantEndDt.value)) {
			alert("권한종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.grantEndDt.focus();
			return false;
		}
		if (frm.rowLimitCnt.value != "" && isNaN(frm.rowLimitCnt.value.replace(/,/g, ""))) {
			alert("조회제한건수은(는) 숫자만 입력 가능합니다.");
			frm.rowLimitCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/gv/gvAccessGrant/regist.do' : '/gv/gvAccessGrant/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="gvAccessGrantVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					데이터권한 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="grantNo">권한번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="grantNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="grantNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="grantNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="userId">사용자ID</label></td>
					<td class="tbtd_content">
						<form:input path="userId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="userId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="userNm">사용자명</label></td>
					<td class="tbtd_content">
						<form:input path="userNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="userNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="tableNm">테이블명</label></td>
					<td class="tbtd_content">
						<form:input path="tableNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="tableNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="grantTypeCd">권한유형</label></td>
					<td class="tbtd_content">
						<form:input path="grantTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="grantTypeCd" />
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
					<td class="tbtd_caption"><label for="grantStartDt">권한시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="grantStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="grantStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="grantEndDt">권한종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="grantEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="grantEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="purposeCn">사용목적</label></td>
					<td class="tbtd_content">
						<form:textarea path="purposeCn" rows="5" cols="58" />
						&nbsp;<form:errors path="purposeCn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rowLimitCnt">조회제한건수</label></td>
					<td class="tbtd_content">
						<form:input path="rowLimitCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="rowLimitCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="maskYn">마스킹여부</label></td>
					<td class="tbtd_content">
						<form:select path="maskYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="maskYn" />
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
					<td class="tbtd_content"><c:out value="${gvAccessGrantVO.regId}"/> / <c:out value="${gvAccessGrantVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${gvAccessGrantVO.updId}"/> / <c:out value="${gvAccessGrantVO.updDt}"/></td>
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
