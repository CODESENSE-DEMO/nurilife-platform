<%--
	세금계산서 목록 (TB_TX_TAX_INVOICE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>세금계산서 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(invoiceNo) {
		document.listForm.sel_invoiceNo.value = invoiceNo;
		document.listForm.action = "<c:url value='/tx/updateTxTaxInvoiceView.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/tx/addTxTaxInvoiceView.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/tx/txTaxInvoiceList.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/tx/txTaxInvoiceList.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_invoiceNo" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 세금계산서 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="계산서번호" />
							<form:option value="1" label="공급자사업자번호" />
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
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="세금계산서 목록">
					<caption style="visibility:hidden">세금계산서 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="150"/>
						<col width="120"/>
						<col width="150"/>
						<col width="150"/>
						<col width="100"/>
						<col width="150"/>
						<col width="150"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">계산서번호</th>
						<th align="center">작성일자</th>
						<th align="center">전송일자</th>
						<th align="center">공급자사업자번호</th>
						<th align="center">매입자사업자번호</th>
						<th align="center">매입자명</th>
						<th align="center">공급금액</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.invoiceNo}"/>')"><c:out value="${result.invoiceNo}"/></a>
							<c:url var="procUrl" value="/tx/txTaxInvoice/proc.do"><c:param name="invoiceNo" value="${result.invoiceNo}"/></c:url><a href="<c:out value='${procUrl}'/>">[처리]</a></td>
						<td align="center" class="listtd"><c:out value="${result.writeDt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.sendDt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.supplierBizNo}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.buyerBizNo}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.buyerNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.supplyAmt}"/>&nbsp;</td>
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
