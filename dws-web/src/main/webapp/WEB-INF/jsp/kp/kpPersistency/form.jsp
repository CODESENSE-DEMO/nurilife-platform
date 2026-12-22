<%--
	유지율지표 등록/수정 (TB_KP_PERSISTENCY)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty kpPersistencyVO.persistNo ? '등록' : '수정'}"/>
<title>유지율지표 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/kp/kpPersistency/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/kp/kpPersistency/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.persistNo.value == "") {
			alert("산출번호을(를) 입력하세요.");
			frm.persistNo.focus();
			return false;
		}
		if (frm.persistNm.value == "") {
			alert("산출명을(를) 입력하세요.");
			frm.persistNm.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("산출일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
			return false;
		}
		if (frm.termMm.value != "" && isNaN(frm.termMm.value.replace(/,/g, ""))) {
			alert("회차개월은(는) 숫자만 입력 가능합니다.");
			frm.termMm.focus();
			return false;
		}
		if (frm.startCnt.value != "" && isNaN(frm.startCnt.value.replace(/,/g, ""))) {
			alert("대상건수은(는) 숫자만 입력 가능합니다.");
			frm.startCnt.focus();
			return false;
		}
		if (frm.keepCnt.value != "" && isNaN(frm.keepCnt.value.replace(/,/g, ""))) {
			alert("유지건수은(는) 숫자만 입력 가능합니다.");
			frm.keepCnt.focus();
			return false;
		}
		if (frm.startAmt.value != "" && isNaN(frm.startAmt.value.replace(/,/g, ""))) {
			alert("대상보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.startAmt.focus();
			return false;
		}
		if (frm.keepAmt.value != "" && isNaN(frm.keepAmt.value.replace(/,/g, ""))) {
			alert("유지보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.keepAmt.focus();
			return false;
		}
		if (frm.persistRate.value != "" && isNaN(frm.persistRate.value.replace(/,/g, ""))) {
			alert("유지율은(는) 숫자만 입력 가능합니다.");
			frm.persistRate.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/kp/kpPersistency/regist.do' : '/kp/kpPersistency/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="kpPersistencyVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					유지율지표 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="persistNo">산출번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="persistNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="persistNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="persistNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="persistNm">산출명</label></td>
					<td class="tbtd_content">
						<form:input path="persistNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="persistNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseYm">기준년월</label></td>
					<td class="tbtd_content">
						<form:input path="baseYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="baseYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="baseDt">산출일자</label></td>
					<td class="tbtd_content">
						<form:input path="baseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="baseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="termMm">회차개월</label></td>
					<td class="tbtd_content">
						<form:input path="termMm" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="termMm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="startCnt">대상건수</label></td>
					<td class="tbtd_content">
						<form:input path="startCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="startCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="keepCnt">유지건수</label></td>
					<td class="tbtd_content">
						<form:input path="keepCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="keepCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="startAmt">대상보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="startAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="startAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="keepAmt">유지보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="keepAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="keepAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="persistRate">유지율</label></td>
					<td class="tbtd_content">
						<form:input path="persistRate" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="persistRate" />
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
					<td class="tbtd_content"><c:out value="${kpPersistencyVO.regId}"/> / <c:out value="${kpPersistencyVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${kpPersistencyVO.updId}"/> / <c:out value="${kpPersistencyVO.updDt}"/></td>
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
