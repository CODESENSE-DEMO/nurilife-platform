<%--
	원천파일 처리 (TB_ST_SOURCE_FILE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>원천파일 처리</title>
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
	<div id="title"><ul><li>원천파일 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="원천파일 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">원천파일번호</td>
				<td class="tbtd_content"><c:out value="${result.srcFileNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">파일명</td>
				<td class="tbtd_content"><c:out value="${result.fileNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">원천시스템</td>
				<td class="tbtd_content"><c:out value="${result.srcSysCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">수신일자</td>
				<td class="tbtd_content"><c:out value="${result.receiveDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">라인수</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.lineCnt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">파일크기</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.fileSize}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">체크섬</td>
				<td class="tbtd_content"><c:out value="${result.checksumVal}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">인코딩</td>
				<td class="tbtd_content"><c:out value="${result.encodingCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">레이아웃버전</td>
				<td class="tbtd_content"><c:out value="${result.layoutVer}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">압축여부</td>
				<td class="tbtd_content"><c:out value="${result.compressYn}"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/st/stSourceFile/procAction.do'/>">
		<input type="hidden" name="srcFileNo" value="<c:out value='${result.srcFileNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'fail'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/st/stSourceFile/list.do'/>">목록</a></span></li>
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
