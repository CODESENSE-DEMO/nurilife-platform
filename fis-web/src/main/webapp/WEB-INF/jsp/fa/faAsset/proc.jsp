<%--
	고정자산 처리 (TB_FA_ASSET)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>고정자산 처리</title>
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
	<div id="title"><ul><li>고정자산 처리</li></ul></div>
	<c:if test="${not empty message}"><p class="msg"><c:out value="${message}"/></p></c:if>
	<div id="table">
		<table width="100%" border="1" cellpadding="0" cellspacing="0" summary="고정자산 상세">
			<colgroup><col width="150"/><col width="?"/></colgroup>
			<tr>
				<td class="tbtd_caption">자산번호</td>
				<td class="tbtd_content"><c:out value="${result.assetNo}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">자산명</td>
				<td class="tbtd_content"><c:out value="${result.assetNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">자산유형</td>
				<td class="tbtd_content"><c:out value="${result.assetTypeCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">취득일자</td>
				<td class="tbtd_content"><c:out value="${result.acquireDt}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">취득금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.acquireAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">잔존금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.residualAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">내용연수</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.usefulYy}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">상각방법</td>
				<td class="tbtd_content"><c:out value="${result.deprMethodCd}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">상각누계금액</td>
				<td class="tbtd_content"><fmt:formatNumber value="${result.deprAccumAmt}" pattern="#,##0"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">설치장소</td>
				<td class="tbtd_content"><c:out value="${result.locationNm}"/></td>
			</tr>
			<tr>
				<td class="tbtd_caption">보험가입여부</td>
				<td class="tbtd_content"><c:out value="${result.insureYn}"/></td>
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
	<form name="procForm" method="post" action="<c:url value='/fa/faAsset/procAction.do'/>">
		<input type="hidden" name="assetNo" value="<c:out value='${result.assetNo}'/>"/>
		<input type="hidden" name="action" value=""/>
		<label for="reasonCn">처리 사유</label>
		<input type="text" id="reasonCn" name="reasonCn" maxlength="160" class="txt" size="60"/>
		<div id="sysbtn">
			<ul>
				<c:forEach var="act" items="${actions}">
				<li><span class="btn_blue_l"><a href="javascript:fn_proc('<c:out value="${act.key}"/>', '<c:out value="${act.value}"/>', ${act.key == 'reject' or act.key == 'cancel'});"><c:out value="${act.value}"/></a></span></li>
				</c:forEach>
				<li><span class="btn_blue_l"><a href="<c:url value='/fa/faAssetList.do'/>">목록</a></span></li>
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
