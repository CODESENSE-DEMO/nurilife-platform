<%--
	영업목표 등록/수정 (TB_PF_TARGET)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pfTargetVO.targetNo ? '등록' : '수정'}"/>
<title>영업목표 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pf/pfTarget/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pf/pfTarget/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.targetNo.value == "") {
			alert("목표번호을(를) 입력하세요.");
			frm.targetNo.focus();
			return false;
		}
		if (frm.targetYm.value == "") {
			alert("목표년월을(를) 입력하세요.");
			frm.targetYm.focus();
			return false;
		}
		if (frm.targetCnt.value != "" && isNaN(frm.targetCnt.value.replace(/,/g, ""))) {
			alert("목표건수은(는) 숫자만 입력 가능합니다.");
			frm.targetCnt.focus();
			return false;
		}
		if (frm.targetAmt.value != "" && isNaN(frm.targetAmt.value.replace(/,/g, ""))) {
			alert("목표금액은(는) 숫자만 입력 가능합니다.");
			frm.targetAmt.focus();
			return false;
		}
		if (frm.resultCnt.value != "" && isNaN(frm.resultCnt.value.replace(/,/g, ""))) {
			alert("실적건수은(는) 숫자만 입력 가능합니다.");
			frm.resultCnt.focus();
			return false;
		}
		if (frm.resultAmt.value != "" && isNaN(frm.resultAmt.value.replace(/,/g, ""))) {
			alert("실적금액은(는) 숫자만 입력 가능합니다.");
			frm.resultAmt.focus();
			return false;
		}
		if (frm.baseDt.value != "" && !/^\d{8}$/.test(frm.baseDt.value)) {
			alert("기준일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.baseDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pf/pfTarget/regist.do' : '/pf/pfTarget/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pfTargetVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					영업목표 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="targetNo">목표번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="targetNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="targetNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="targetNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetYm">목표년월</label></td>
					<td class="tbtd_content">
						<form:input path="targetYm" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="targetYm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgCd">조직코드</label></td>
					<td class="tbtd_content">
						<form:input path="orgCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="orgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgNm">조직명</label></td>
					<td class="tbtd_content">
						<form:input path="orgNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="orgNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetTypeCd">목표유형</label></td>
					<td class="tbtd_content">
						<form:input path="targetTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="targetTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetCnt">목표건수</label></td>
					<td class="tbtd_content">
						<form:input path="targetCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="targetCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="targetAmt">목표금액</label></td>
					<td class="tbtd_content">
						<form:input path="targetAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="targetAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultCnt">실적건수</label></td>
					<td class="tbtd_content">
						<form:input path="resultCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="resultCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="resultAmt">실적금액</label></td>
					<td class="tbtd_content">
						<form:input path="resultAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="resultAmt" />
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
					<td class="tbtd_content"><c:out value="${pfTargetVO.regId}"/> / <c:out value="${pfTargetVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pfTargetVO.updId}"/> / <c:out value="${pfTargetVO.updDt}"/></td>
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
