<%--
	모집수수료 처리 (TB_PF_COMMISSION)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>모집수수료 처리</title>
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
	<div id="title"><ul><li>모집수수료 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="모집수수료 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">수수료번호</td>
				<td class="tbtd_content"><c:out value="${result.commNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">지급년월</td>
				<td class="tbtd_content"><c:out value="${result.commYm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">설계사코드</td>
				<td class="tbtd_content"><c:out value="${result.agentCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">설계사명</td>
				<td class="tbtd_content"><c:out value="${result.agentNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">계약번호</td>
				<td class="tbtd_content"><c:out value="${result.contNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">수수료유형</td>
				<td class="tbtd_content"><c:out value="${result.commTypeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">기준보험료금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.basePremAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">지급률</td>
				<td class="tbtd_content"><c:out value="${result.commRate}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">수수료금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.commAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">지급일자</td>
				<td class="tbtd_content"><c:out value="${result.payDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">환수대상여부</td>
				<td class="tbtd_content"><c:out value="${result.clawbackYn}"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/pf/pfCommission/procAction.do'/>">
		<input type="hidden" name="commNo" value="<c:out value='${result.commNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'hold'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/pf/pfCommission/list.do'/>">목록</a></span></li>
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
