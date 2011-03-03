<%--
	보험료율 목록 (TB_PD_RATE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>보험료율 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(prodCd, sexCd, insAge, payTermYy, insTermYy) {
		document.listForm.sel_prodCd.value = prodCd;
		document.listForm.sel_sexCd.value = sexCd;
		document.listForm.sel_insAge.value = insAge;
		document.listForm.sel_payTermYy.value = payTermYy;
		document.listForm.sel_insTermYy.value = insTermYy;
		document.listForm.action = "<c:url value='/pd/updatePdRateView.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/pd/addPdRateView.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/pd/pdRateList.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/pd/pdRateList.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_prodCd" />
		<input type="hidden" name="sel_sexCd" />
		<input type="hidden" name="sel_insAge" />
		<input type="hidden" name="sel_payTermYy" />
		<input type="hidden" name="sel_insTermYy" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 보험료율 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="상품코드" />
							<form:option value="1" label="상품코드" />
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
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="보험료율 목록">
					<caption style="visibility:hidden">보험료율 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="80"/>
						<col width="100"/>
						<col width="80"/>
						<col width="100"/>
						<col width="120"/>
						<col width="80"/>
						<col width="150"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">상품코드</th>
						<th align="center">성별</th>
						<th align="center">보험나이</th>
						<th align="center">납입기간</th>
						<th align="center">보험기간</th>
						<th align="center">요율</th>
						<th align="center">적용시작일</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.prodCd}"/>', '<c:out value="${result.sexCd}"/>', '<c:out value="${result.insAge}"/>', '<c:out value="${result.payTermYy}"/>', '<c:out value="${result.insTermYy}"/>')"><c:out value="${result.prodCd}"/></a>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.sexCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.insAge}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.payTermYy}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.insTermYy}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.rate}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.applyStartDt}"/>&nbsp;</td>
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
