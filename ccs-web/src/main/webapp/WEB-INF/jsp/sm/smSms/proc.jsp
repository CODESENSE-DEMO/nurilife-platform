<%--
	문자발송 처리 (TB_SM_SMS)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>문자발송 처리</title>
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
	<div id="title"><ul><li>문자발송 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="문자발송 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">발송번호</td>
				<td class="tbtd_content"><c:out value="${result.smsNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">발송일자</td>
				<td class="tbtd_content"><c:out value="${result.sendDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">발송시각</td>
				<td class="tbtd_content"><c:out value="${result.sendTm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">수신번호</td>
				<td class="tbtd_content"><c:out value="${result.recvTelNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">고객명</td>
				<td class="tbtd_content"><c:out value="${result.custNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">템플릿코드</td>
				<td class="tbtd_content"><c:out value="${result.templateCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">메시지내용</td>
				<td class="tbtd_content"><c:out value="${result.msgCn}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">메시지유형</td>
				<td class="tbtd_content"><c:out value="${result.msgTypeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">건당금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.unitAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">발송결과</td>
				<td class="tbtd_content"><c:out value="${result.resultCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">광고여부</td>
				<td class="tbtd_content"><c:out value="${result.adYn}"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/sm/smSms/procAction.do'/>">
		<input type="hidden" name="smsNo" value="<c:out value='${result.smsNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'transfer'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/sm/smSmsList.do'/>">목록</a></span></li>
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
