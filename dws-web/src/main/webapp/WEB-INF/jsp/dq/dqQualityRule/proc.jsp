<%--
	품질규칙 처리 (TB_DQ_QUALITY_RULE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>품질규칙 처리</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 상태 처리 */
	function fn_proc(action, actionNm, needReason) {
		var frm = document.procForm;
		if (needReason && frm.reasonCn.value.replace(/\s/g, "") == "") {
			alert(actionNm + " 사유를 입력하세요.");
			frm.reasonCn.focus();
			return;
		}
		if (!confirm(actionNm + " 처리하시겠습니까?")) {
			return;
		}
		frm.action.value = action;
		frm.submit();
	}
	//-->
</script>
</head>
<body>
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<div id="content_pop">
	<div id="title"><ul><li>품질규칙 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="품질규칙 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">규칙번호</td>
				<td class="tbtd_content"><c:out value="${result.dqRuleNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">규칙명</td>
				<td class="tbtd_content"><c:out value="${result.dqRuleNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">규칙유형</td>
				<td class="tbtd_content"><c:out value="${result.ruleTypeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">테이블명</td>
				<td class="tbtd_content"><c:out value="${result.tableNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">컬럼명</td>
				<td class="tbtd_content"><c:out value="${result.columnNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">점검조건</td>
				<td class="tbtd_content"><c:out value="${result.ruleSqlCn}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">허용오류율</td>
				<td class="tbtd_content"><c:out value="${result.thresholdRate}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">적용일자</td>
				<td class="tbtd_content"><c:out value="${result.applyDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">심각도</td>
				<td class="tbtd_content"><c:out value="${result.severityCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">자동보정여부</td>
				<td class="tbtd_content"><c:out value="${result.autoFixYn}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">상태</td>
				<td class="tbtd_content"><c:out value="${statNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">처리자</td>
				<td class="tbtd_content"><c:out value="${result.procUserId}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">비고</td>
				<td class="tbtd_content"><c:out value="${result.rmkCn}"/></td>
			</tr>
		</table>
	</div>
	<form name="procForm" method="post" action="<c:url value='/dq/dqQualityRule/procAction.do'/>">
		<input type="hidden" name="dqRuleNo" value="<c:out value='${result.dqRuleNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'fail'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/dq/dqQualityRule/list.do'/>">목록</a></span></li>
			</ul>
		</div>
	</form>
	<h3>처리 이력</h3>
	<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="처리 이력">
		<tr><th>순번</th><th>변경 전</th><th>변경 후</th><th>사유</th><th>처리자</th><th>처리일시</th></tr>
		<c:forEach var="hist" items="${histList}">
		<tr>
			<td class="listtd"><c:out value="${hist.histSeq}"/></td>
			<td class="listtd"><c:out value="${hist.befValueCn}"/></td>
			<td class="listtd"><c:out value="${hist.aftValueCn}"/></td>
			<td class="listtd"><c:out value="${hist.chgReasonCn}"/></td>
			<td class="listtd"><c:out value="${hist.chgUserId}"/></td>
			<td class="listtd"><c:out value="${hist.chgDt}"/></td>
		</tr>
		</c:forEach>
		<c:if test="${empty histList}">
		<tr><td class="listtd" colspan="6">처리 이력이 없습니다.</td></tr>
		</c:if>
	</table>
</div>
</body>
</html>
