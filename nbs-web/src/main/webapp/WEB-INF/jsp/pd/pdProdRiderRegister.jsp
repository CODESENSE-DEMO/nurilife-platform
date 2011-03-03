<%--
	상품특약매핑 등록/수정 (TB_PD_PROD_RIDER)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pdProdRiderVO.prodCd ? '등록' : '수정'}"/>
<title>상품특약매핑 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pd/pdProdRiderList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pd/deletePdProdRider.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.prodCd.value == "") {
			alert("상품코드을(를) 입력하세요.");
			frm.prodCd.focus();
			return false;
		}
		if (frm.riderCd.value == "") {
			alert("특약코드을(를) 입력하세요.");
			frm.riderCd.focus();
			return false;
		}
		if (frm.maxRatio.value != "" && isNaN(frm.maxRatio.value.replace(/,/g, ""))) {
			alert("주계약대비최대비율은(는) 숫자만 입력 가능합니다.");
			frm.maxRatio.focus();
			return false;
		}
		if (frm.sortOrdr.value != "" && isNaN(frm.sortOrdr.value.replace(/,/g, ""))) {
			alert("정렬순서은(는) 숫자만 입력 가능합니다.");
			frm.sortOrdr.focus();
			return false;
		}
		return true;
	}

	/* 글 등록 function */
	function fn_egov_save() {
		frm = document.detailForm;
		if (!fn_egov_validate(frm)) {
			return;
		}
		if (!confirm("<c:out value='${registerFlag}'/>하시겠습니까?")) {
			return;
		}
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pd/addPdProdRider.do' : '/pd/updatePdProdRider.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pdProdRiderVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					상품특약매핑 <c:out value="${registerFlag}"/>
				</li>
			</ul>
		</div>
		<!-- // 타이틀 -->
		<div id="table">
			<table width="100%" border="1" cellpadding="0" cellspacing="0" style="bordercolor:#D3E2EC; bordercolordark:#FFFFFF; BORDER-TOP:#C2D0DB 2px solid; BORDER-LEFT:#ffffff 1px solid; BORDER-RIGHT:#ffffff 1px solid; BORDER-BOTTOM:#C2D0DB 1px solid; border-collapse: collapse;">
				<colgroup>
					<col width="150"/>
					<col width="?"/>
				</colgroup>
				<tr>
					<td class="tbtd_caption"><label for="prodCd">상품코드 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="prodCd" cssClass="essentiality" maxlength="5" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="prodCd" cssClass="txt" maxlength="5" />
						</c:if>
						&nbsp;<form:errors path="prodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="riderCd">특약코드 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="riderCd" cssClass="essentiality" maxlength="6" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="riderCd" cssClass="txt" maxlength="6" />
						</c:if>
						&nbsp;<form:errors path="riderCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mandatoryYn">필수여부</label></td>
					<td class="tbtd_content">
						<form:select path="mandatoryYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="mandatoryYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="maxRatio">주계약대비최대비율</label></td>
					<td class="tbtd_content">
						<form:input path="maxRatio" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="maxRatio" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sortOrdr">정렬순서</label></td>
					<td class="tbtd_content">
						<form:input path="sortOrdr" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="sortOrdr" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${pdProdRiderVO.regId}"/> / <c:out value="${pdProdRiderVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pdProdRiderVO.updId}"/> / <c:out value="${pdProdRiderVO.updDt}"/></td>
				</tr>
				</c:if>
			</table>
		</div>
		<div id="sysbtn">
			<ul>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_selectList();">목록</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_save();"><c:out value='${registerFlag}'/></a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				<c:if test="${registerFlag == '수정'}">
				<li>
					<span class="btn_blue_l">
						<a href="javascript:fn_egov_delete();">삭제</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
				</c:if>
				<li>
					<span class="btn_blue_l">
						<a href="javascript:document.detailForm.reset();">취소</a>
						<img src="<c:url value='/images/egovframework/example/btn_bg_r.gif'/>" style="margin-left:6px;" alt=""/>
					</span>
				</li>
			</ul>
		</div>
	</div>
	<!-- 검색조건 유지 -->
	<input type="hidden" name="searchCondition" value="<c:out value='${searchVO.searchCondition}'/>"/>
	<input type="hidden" name="searchKeyword" value="<c:out value='${searchVO.searchKeyword}'/>"/>
	<input type="hidden" name="pageIndex" value="<c:out value='${searchVO.pageIndex}'/>"/>
</form:form>
</body>
</html>
