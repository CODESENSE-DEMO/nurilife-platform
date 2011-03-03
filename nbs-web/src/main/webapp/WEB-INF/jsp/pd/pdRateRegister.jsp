<%--
	보험료율 등록/수정 (TB_PD_RATE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty pdRateVO.prodCd ? '등록' : '수정'}"/>
<title>보험료율 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/pd/pdRateList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/pd/deletePdRate.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.prodCd.value == "") {
			alert("상품코드을(를) 입력하세요.");
			frm.prodCd.focus();
			return false;
		}
		if (frm.sexCd.value == "") {
			alert("성별을(를) 입력하세요.");
			frm.sexCd.focus();
			return false;
		}
		if (frm.insAge.value == "") {
			alert("보험나이을(를) 입력하세요.");
			frm.insAge.focus();
			return false;
		}
		if (frm.insAge.value != "" && isNaN(frm.insAge.value.replace(/,/g, ""))) {
			alert("보험나이은(는) 숫자만 입력 가능합니다.");
			frm.insAge.focus();
			return false;
		}
		if (frm.payTermYy.value == "") {
			alert("납입기간을(를) 입력하세요.");
			frm.payTermYy.focus();
			return false;
		}
		if (frm.payTermYy.value != "" && isNaN(frm.payTermYy.value.replace(/,/g, ""))) {
			alert("납입기간은(는) 숫자만 입력 가능합니다.");
			frm.payTermYy.focus();
			return false;
		}
		if (frm.insTermYy.value == "") {
			alert("보험기간을(를) 입력하세요.");
			frm.insTermYy.focus();
			return false;
		}
		if (frm.insTermYy.value != "" && isNaN(frm.insTermYy.value.replace(/,/g, ""))) {
			alert("보험기간은(는) 숫자만 입력 가능합니다.");
			frm.insTermYy.focus();
			return false;
		}
		if (frm.rate.value != "" && isNaN(frm.rate.value.replace(/,/g, ""))) {
			alert("요율은(는) 숫자만 입력 가능합니다.");
			frm.rate.focus();
			return false;
		}
		if (frm.applyStartDt.value != "" && !/^\d{8}$/.test(frm.applyStartDt.value)) {
			alert("적용시작일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.applyStartDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/pd/addPdRate.do' : '/pd/updatePdRate.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="pdRateVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					보험료율 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="sexCd">성별 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="sexCd" cssClass="essentiality" maxlength="1" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="sexCd" cssClass="txt" maxlength="1" />
						</c:if>
						&nbsp;<form:errors path="sexCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insAge">보험나이 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="insAge" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="insAge" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="insAge" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTermYy">납입기간 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="payTermYy" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="payTermYy" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="payTermYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insTermYy">보험기간 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="insTermYy" cssClass="essentiality" maxlength="3" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="insTermYy" cssClass="txt" maxlength="3" />
						</c:if>
						&nbsp;<form:errors path="insTermYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="rate">요율</label></td>
					<td class="tbtd_content">
						<form:input path="rate" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="rate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyStartDt">적용시작일</label></td>
					<td class="tbtd_content">
						<form:input path="applyStartDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="applyStartDt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${pdRateVO.regId}"/> / <c:out value="${pdRateVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${pdRateVO.updId}"/> / <c:out value="${pdRateVO.updDt}"/></td>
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
