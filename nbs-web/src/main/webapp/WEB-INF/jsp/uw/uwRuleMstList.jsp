<%--
	심사룰마스터 목록 (TB_UW_RULE_MST)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>심사룰마스터 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(ruleVer, ruleId) {
		document.listForm.sel_ruleVer.value = ruleVer;
		document.listForm.sel_ruleId.value = ruleId;
		document.listForm.action = "<c:url value='/uw/updateUwRuleMstView.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/uw/addUwRuleMstView.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/uw/uwRuleMstList.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/uw/uwRuleMstList.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_ruleVer" />
		<input type="hidden" name="sel_ruleId" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 심사룰마스터 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="룰버전" />
							<form:option value="1" label="룰명" />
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
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="심사룰마스터 목록">
					<caption style="visibility:hidden">심사룰마스터 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="100"/>
						<col width="100"/>
						<col width="120"/>
						<col width="200"/>
						<col width="120"/>
						<col width="80"/>
						<col width="120"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">룰버전</th>
						<th align="center">룰ID</th>
						<th align="center">룰명</th>
						<th align="center">적용상품분류</th>
						<th align="center">룰유형</th>
						<th align="center">파라미터1</th>
						<th align="center">파라미터2</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.ruleVer}"/>', '<c:out value="${result.ruleId}"/>')"><c:out value="${result.ruleVer}"/></a>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.ruleId}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.ruleNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.prodCatCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.ruleTypeCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.paramVal1}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.paramVal2}"/>&nbsp;</td>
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
