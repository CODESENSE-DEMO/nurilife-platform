<%--
	보험계약대출신청 변경이력 목록 (TB_RQ_LOAN_REQ_HIST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>보험계약대출신청 변경이력 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(loanReqNo, histSeq) {
		document.listForm.sel_loanReqNo.value = loanReqNo;
		document.listForm.sel_histSeq.value = histSeq;
		document.listForm.action = "<c:url value='/rq/rqLoanReqHist/detail.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/rq/rqLoanReqHist/form.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/rq/rqLoanReqHist/list.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/rq/rqLoanReqHist/list.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_loanReqNo" />
		<input type="hidden" name="sel_histSeq" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 보험계약대출신청 변경이력 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="대출신청번호" />
							<form:option value="1" label="회원명" />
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
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="보험계약대출신청 변경이력 목록">
					<caption style="visibility:hidden">보험계약대출신청 변경이력 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="80"/>
						<col width="150"/>
						<col width="150"/>
						<col width="120"/>
						<col width="80"/>
						<col width="100"/>
						<col width="120"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">대출신청번호</th>
						<th align="center">이력순번</th>
						<th align="center">회원명</th>
						<th align="center">대출가능금액</th>
						<th align="center">변경구분</th>
						<th align="center">변경전상태</th>
						<th align="center">변경후상태</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.loanReqNo}"/>', '<c:out value="${result.histSeq}"/>')"><c:out value="${result.loanReqNo}"/></a>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.histSeq}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.memberNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.limitAmt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.chgTypeCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.befStatCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.aftStatCd}"/>&nbsp;</td>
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
