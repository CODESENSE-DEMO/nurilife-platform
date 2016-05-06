<%--
	설계사 등록/수정 (TB_AG_AGENT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty agAgentVO.agentCd ? '등록' : '수정'}"/>
<title>설계사 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/ag/agAgent/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/ag/agAgent/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.agentCd.value == "") {
			alert("설계사코드을(를) 입력하세요.");
			frm.agentCd.focus();
			return false;
		}
		if (frm.agentNm.value == "") {
			alert("설계사명을(를) 입력하세요.");
			frm.agentNm.focus();
			return false;
		}
		if (frm.entryDt.value != "" && !/^\d{8}$/.test(frm.entryDt.value)) {
			alert("위촉일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.entryDt.focus();
			return false;
		}
		if (frm.retireDt.value != "" && !/^\d{8}$/.test(frm.retireDt.value)) {
			alert("해촉일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.retireDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/ag/agAgent/regist.do' : '/ag/agAgent/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="agAgentVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					설계사 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="agentCd">설계사코드 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="agentCd" cssClass="essentiality" maxlength="8" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="agentCd" cssClass="txt" maxlength="8" />
						</c:if>
						&nbsp;<form:errors path="agentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentNm">설계사명</label></td>
					<td class="tbtd_content">
						<form:input path="agentNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="agentNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="orgCd">소속조직</label></td>
					<td class="tbtd_content">
						<form:input path="orgCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="orgCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentTypeCd">설계사유형</label></td>
					<td class="tbtd_content">
						<form:input path="agentTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="agentTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="licenseNo">등록번호</label></td>
					<td class="tbtd_content">
						<form:input path="licenseNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="licenseNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="entryDt">위촉일</label></td>
					<td class="tbtd_content">
						<form:input path="entryDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="entryDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="retireDt">해촉일</label></td>
					<td class="tbtd_content">
						<form:input path="retireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="retireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="gradeCd">등급</label></td>
					<td class="tbtd_content">
						<form:input path="gradeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="gradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mobileNo">휴대폰번호</label></td>
					<td class="tbtd_content">
						<form:input path="mobileNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="mobileNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${agAgentVO.regId}"/> / <c:out value="${agAgentVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${agAgentVO.updId}"/> / <c:out value="${agAgentVO.updDt}"/></td>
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
