<%--
	채권투자 처리 (TB_IV_BOND)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>채권투자 처리</title>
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
	<div id="title"><ul><li>채권투자 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="채권투자 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">종목번호</td>
				<td class="tbtd_content"><c:out value="${result.bondNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">종목명</td>
				<td class="tbtd_content"><c:out value="${result.bondNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">발행기관명</td>
				<td class="tbtd_content"><c:out value="${result.issuerNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">발행일자</td>
				<td class="tbtd_content"><c:out value="${result.issueDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">만기일자</td>
				<td class="tbtd_content"><c:out value="${result.maturityDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">액면금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.faceAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">매입금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.buyAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">표면이율</td>
				<td class="tbtd_content"><c:out value="${result.couponRate}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">수익률</td>
				<td class="tbtd_content"><c:out value="${result.yieldRate}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">신용등급</td>
				<td class="tbtd_content"><c:out value="${result.creditGradeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">이자주기개월</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.intCycleMm}" pattern="#,##0"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/iv/ivBond/procAction.do'/>">
		<input type="hidden" name="bondNo" value="<c:out value='${result.bondNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'reject' or act.key == 'cancel'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/iv/ivBondList.do'/>">목록</a></span></li>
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
