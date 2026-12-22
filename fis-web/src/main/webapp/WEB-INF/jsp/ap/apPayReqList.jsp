<%--
	지급요청 목록 (TB_AP_PAY_REQ)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>지급요청 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(payReqNo) {
		document.listForm.sel_payReqNo.value = payReqNo;
		document.listForm.action = "<c:url value='/ap/updateApPayReqView.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/ap/addApPayReqView.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/ap/apPayReqList.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/ap/apPayReqList.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_payReqNo" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 지급요청 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="지급요청번호" />
							<form:option value="1" label="거래처코드" />
						</form:select>
					</li>
					<li><label for="searchKeyword" style="visibility:hidden;display:none;">검색어</label>
						<form:input path="searchKeyword" cssClass="txt"/>
					</li>
					<li>
						<span class="btn_blue_l">
							<a href="javascript:fn_egov_selectList();">검색</a>
							<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
						</span>
					</li>
				</ul>
			</div>

			<!-- List -->
			<div id="table">
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="지급요청 목록">
					<caption style="visibility:hidden">지급요청 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="150"/>
						<col width="100"/>
						<col width="100"/>
						<col width="150"/>
						<col width="100"/>
						<col width="100"/>
						<col width="120"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">지급요청번호</th>
						<th align="center">요청일자</th>
						<th align="center">지급예정일</th>
						<th align="center">거래처코드</th>
						<th align="center">거래처명</th>
						<th align="center">은행코드</th>
						<th align="center">계좌번호</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.payReqNo}"/>')"><c:out value="${result.payReqNo}"/></a>
							<c:url var="procUrl" value="/ap/apPayReq/proc.do"><c:param name="payReqNo" value="${result.payReqNo}"/></c:url><a href="<c:out value='${procUrl}'/>">[처리]</a></td>
						<td align="center" class="listtd"><c:out value="${result.reqDt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.payDueDt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.vendorCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.vendorNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.bankCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.acctNo}"/>&nbsp;</td>
					</tr>
					</c:forEach>
					<c:if test="${empty resultList}">
					<tr>
						<td align="center" class="listtd" colspan="8">조회된 데이터가 없습니다.</td>
					</tr>
					</c:if>
				</table>
			</div>
			<!-- /List -->
			<div id="paging">
				<ui:pagination paginationInfo = "${paginationInfo}" type="image" jsFunction="fn_egov_link_page" />
				<form:hidden path="pageIndex" />
			</div>
			<div id="sysbtn">
				<ul>
					<li>
						<span class="btn_blue_l">
							<a href="javascript:fn_egov_addView();">등록</a>
							<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
						</span>
					</li>
				</ul>
			</div>
		</div>
	</form:form>
</body>
</html>
