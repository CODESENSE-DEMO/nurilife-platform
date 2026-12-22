<%--
	상품차원 등록/수정 (TB_DM_DIM_PRODUCT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty dmDimProductVO.prodKey ? '등록' : '수정'}"/>
<title>상품차원 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/dm/dmDimProduct/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/dm/dmDimProduct/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.prodKey.value == "") {
			alert("상품키을(를) 입력하세요.");
			frm.prodKey.focus();
			return false;
		}
		if (frm.prodCd.value == "") {
			alert("상품코드을(를) 입력하세요.");
			frm.prodCd.focus();
			return false;
		}
		if (frm.saleStartDt.value != "" && !/^\d{8}$/.test(frm.saleStartDt.value)) {
			alert("판매시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.saleStartDt.focus();
			return false;
		}
		if (frm.saleEndDt.value != "" && !/^\d{8}$/.test(frm.saleEndDt.value)) {
			alert("판매종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.saleEndDt.focus();
			return false;
		}
		if (frm.basePremAmt.value != "" && isNaN(frm.basePremAmt.value.replace(/,/g, ""))) {
			alert("기준보험료금액은(는) 숫자만 입력 가능합니다.");
			frm.basePremAmt.focus();
			return false;
		}
		if (frm.versionNo.value != "" && isNaN(frm.versionNo.value.replace(/,/g, ""))) {
			alert("버전은(는) 숫자만 입력 가능합니다.");
			frm.versionNo.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/dm/dmDimProduct/regist.do' : '/dm/dmDimProduct/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="dmDimProductVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					상품차원 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="prodKey">상품키 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="prodKey" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="prodKey" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="prodKey" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodCd">상품코드</label></td>
					<td class="tbtd_content">
						<form:input path="prodCd" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="prodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodNm">상품명</label></td>
					<td class="tbtd_content">
						<form:input path="prodNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="prodNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="prodCatCd">상품분류</label></td>
					<td class="tbtd_content">
						<form:input path="prodCatCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="prodCatCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="coverTypeCd">담보유형</label></td>
					<td class="tbtd_content">
						<form:input path="coverTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="coverTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="saleStartDt">판매시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="saleStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="saleStartDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="saleEndDt">판매종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="saleEndDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="saleEndDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="basePremAmt">기준보험료금액</label></td>
					<td class="tbtd_content">
						<form:input path="basePremAmt" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="basePremAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="versionNo">버전</label></td>
					<td class="tbtd_content">
						<form:input path="versionNo" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="versionNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="saleYn">판매여부</label></td>
					<td class="tbtd_content">
						<form:select path="saleYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="saleYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="procUserId">처리자</label></td>
					<td class="tbtd_content">
						<form:input path="procUserId" maxlength="20" cssClass="essentiality" readonly="true"/>
						&nbsp;<form:errors path="procUserId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rmkCn">비고</label></td>
					<td class="tbtd_content">
						<form:textarea path="rmkCn" rows="5" cols="58" />
						&nbsp;<form:errors path="rmkCn" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${dmDimProductVO.regId}"/> / <c:out value="${dmDimProductVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${dmDimProductVO.updId}"/> / <c:out value="${dmDimProductVO.updDt}"/></td>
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
