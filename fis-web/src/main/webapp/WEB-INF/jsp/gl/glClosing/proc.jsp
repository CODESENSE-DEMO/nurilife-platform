<%--
	결산작업 처리 (TB_GL_CLOSING)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>결산작업 처리</title>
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
	<div id="title"><ul><li>결산작업 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="결산작업 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">결산번호</td>
				<td class="tbtd_content"><c:out value="${result.closingNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">결산년월</td>
				<td class="tbtd_content"><c:out value="${result.closingYm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">결산구분</td>
				<td class="tbtd_content"><c:out value="${result.closingTypeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">결산작업명</td>
				<td class="tbtd_content"><c:out value="${result.closingNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">작업순서</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.workOrdr}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">예정일자</td>
				<td class="tbtd_content"><c:out value="${result.planDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">완료일자</td>
				<td class="tbtd_content"><c:out value="${result.finishDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">대상건수</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.targetCnt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">당기손익금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.profitAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">강제마감여부</td>
				<td class="tbtd_content"><c:out value="${result.forceYn}"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/gl/glClosing/procAction.do'/>">
		<input type="hidden" name="closingNo" value="<c:out value='${result.closingNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'reject' or act.key == 'cancel'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/gl/glClosingList.do'/>">목록</a></span></li>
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
