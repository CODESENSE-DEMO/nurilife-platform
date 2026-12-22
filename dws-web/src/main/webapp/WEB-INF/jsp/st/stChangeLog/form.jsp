<%--
	변경분수집 등록/수정 (TB_ST_CHANGE_LOG)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty stChangeLogVO.changeLogNo ? '등록' : '수정'}"/>
<title>변경분수집 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/st/stChangeLog/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/st/stChangeLog/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.changeLogNo.value == "") {
			alert("수집번호을(를) 입력하세요.");
			frm.changeLogNo.focus();
			return false;
		}
		if (frm.srcTableNm.value == "") {
			alert("원천테이블명을(를) 입력하세요.");
			frm.srcTableNm.focus();
			return false;
		}
		if (frm.captureDt.value != "" && !/^\d{8}$/.test(frm.captureDt.value)) {
			alert("수집일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.captureDt.focus();
			return false;
		}
		if (frm.insertCnt.value != "" && isNaN(frm.insertCnt.value.replace(/,/g, ""))) {
			alert("등록건수은(는) 숫자만 입력 가능합니다.");
			frm.insertCnt.focus();
			return false;
		}
		if (frm.updateCnt.value != "" && isNaN(frm.updateCnt.value.replace(/,/g, ""))) {
			alert("수정건수은(는) 숫자만 입력 가능합니다.");
			frm.updateCnt.focus();
			return false;
		}
		if (frm.deleteCnt.value != "" && isNaN(frm.deleteCnt.value.replace(/,/g, ""))) {
			alert("삭제건수은(는) 숫자만 입력 가능합니다.");
			frm.deleteCnt.focus();
			return false;
		}
		if (frm.delaySec.value != "" && isNaN(frm.delaySec.value.replace(/,/g, ""))) {
			alert("지연초은(는) 숫자만 입력 가능합니다.");
			frm.delaySec.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/st/stChangeLog/regist.do' : '/st/stChangeLog/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="stChangeLogVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					변경분수집 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="changeLogNo">수집번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="changeLogNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="changeLogNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="changeLogNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="srcTableNm">원천테이블명</label></td>
					<td class="tbtd_content">
						<form:input path="srcTableNm" maxlength="60" cssClass="txt"/>
						&nbsp;<form:errors path="srcTableNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="captureDt">수집일자</label></td>
					<td class="tbtd_content">
						<form:input path="captureDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="captureDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insertCnt">등록건수</label></td>
					<td class="tbtd_content">
						<form:input path="insertCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="insertCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="updateCnt">수정건수</label></td>
					<td class="tbtd_content">
						<form:input path="updateCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="updateCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deleteCnt">삭제건수</label></td>
					<td class="tbtd_content">
						<form:input path="deleteCnt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="deleteCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="lastScnNo">최종변경번호</label></td>
					<td class="tbtd_content">
						<form:input path="lastScnNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="lastScnNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="delaySec">지연초</label></td>
					<td class="tbtd_content">
						<form:input path="delaySec" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="delaySec" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="fullLoadYn">전체적재여부</label></td>
					<td class="tbtd_content">
						<form:select path="fullLoadYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="fullLoadYn" />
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
					<td class="tbtd_content"><c:out value="${stChangeLogVO.regId}"/> / <c:out value="${stChangeLogVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${stChangeLogVO.updId}"/> / <c:out value="${stChangeLogVO.updDt}"/></td>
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
