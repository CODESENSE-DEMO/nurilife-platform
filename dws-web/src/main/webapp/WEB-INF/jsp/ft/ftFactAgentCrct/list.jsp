<%--
	설계사실적팩트 정정 목록 (TB_FT_FACT_AGENT_CRCT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>설계사실적팩트 정정 목록</title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 수정 화면 function */
	function fn_egov_select(factAgentNo, crctSeq) {
		document.listForm.sel_factAgentNo.value = factAgentNo;
		document.listForm.sel_crctSeq.value = crctSeq;
		document.listForm.action = "<c:url value='/ft/ftFactAgentCrct/detail.do'/>";
		document.listForm.submit();
	}

	/* 글 등록 화면 function */
	function fn_egov_addView() {
		document.listForm.action = "<c:url value='/ft/ftFactAgentCrct/form.do'/>";
		document.listForm.submit();
	}

	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.listForm.action = "<c:url value='/ft/ftFactAgentCrct/list.do'/>";
		document.listForm.submit();
	}

	/* pagination 페이지 링크 function */
	function fn_egov_link_page(pageNo){
		document.listForm.pageIndex.value = pageNo;
		document.listForm.action = "<c:url value='/ft/ftFactAgentCrct/list.do'/>";
		document.listForm.submit();
	}
	//-->
</script>
</head>

<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
	<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
	<form:form modelAttribute="searchVO" id="listForm" name="listForm" method="post">
		<input type="hidden" name="sel_factAgentNo" />
		<input type="hidden" name="sel_crctSeq" />
		<div id="content_pop">
			<!-- 타이틀 -->
			<div id="title">
				<ul>
					<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/> 설계사실적팩트 정정 목록</li>
				</ul>
			</div>
			<!-- // 타이틀 -->
			<div id="search">
				<ul>
					<li>
						<label for="searchCondition" style="visibility:hidden;">검색조건</label>
						<form:select path="searchCondition" cssClass="use">
							<form:option value="0" label="팩트번호" />
							<form:option value="1" label="설계사명" />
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
				<table width="100%" border="0" cellpadding="0" cellspacing="0" summary="설계사실적팩트 정정 목록">
					<caption style="visibility:hidden">설계사실적팩트 정정 목록</caption>
					<colgroup>
						<col width="40"/>
						<col width="120"/>
						<col width="200"/>
						<col width="100"/>
						<col width="200"/>
						<col width="100"/>
						<col width="200"/>
						<col width="200"/>
					</colgroup>
					<tr>
						<th align="center">No</th>
						<th align="center">팩트번호</th>
						<th align="center">정정순번</th>
						<th align="center">설계사명</th>
						<th align="center">월초보험료금액</th>
						<th align="center">정정구분</th>
						<th align="center">정정항목명</th>
						<th align="center">정정전내용</th>
					</tr>
					<c:forEach var="result" items="${resultList}" varStatus="status">
					<tr>
						<td align="center" class="listtd"><c:out value="${paginationInfo.totalRecordCount+1 - ((searchVO.pageIndex-1) * searchVO.pageSize + status.count)}"/></td>
						<td align="center" class="listtd"><a href="javascript:fn_egov_select('<c:out value="${result.factAgentNo}"/>', '<c:out value="${result.crctSeq}"/>')"><c:out value="${result.factAgentNo}"/></a>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.crctSeq}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.agentNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.premAmt}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.crctTypeCd}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.crctItemNm}"/>&nbsp;</td>
						<td align="center" class="listtd"><c:out value="${result.befCrctCn}"/>&nbsp;</td>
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
