<%--
	고객 등록/수정 (TB_CS_CUSTOMER)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty csCustomerVO.custNo ? '등록' : '수정'}"/>
<title>고객 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cs/csCustomerList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cs/deleteCsCustomer.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.custNo.value == "") {
			alert("고객번호을(를) 입력하세요.");
			frm.custNo.focus();
			return false;
		}
		if (frm.custNm.value == "") {
			alert("고객명을(를) 입력하세요.");
			frm.custNm.focus();
			return false;
		}
		if (frm.birthDt.value != "" && !/^\d{8}$/.test(frm.birthDt.value)) {
			alert("생년월일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.birthDt.focus();
			return false;
		}
		if (frm.annualIncome.value != "" && isNaN(frm.annualIncome.value.replace(/,/g, ""))) {
			alert("연소득은(는) 숫자만 입력 가능합니다.");
			frm.annualIncome.focus();
			return false;
		}
		if (frm.deathDt.value != "" && !/^\d{8}$/.test(frm.deathDt.value)) {
			alert("사망일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.deathDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cs/addCsCustomer.do' : '/cs/updateCsCustomer.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="csCustomerVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					고객 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="custNo">고객번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="custNo" cssClass="essentiality" maxlength="10" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="custNo" cssClass="txt" maxlength="10" />
						</c:if>
						&nbsp;<form:errors path="custNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="custNm">고객명</label></td>
					<td class="tbtd_content">
						<form:input path="custNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="custNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="juminNo">주민등록번호</label></td>
					<td class="tbtd_content">
						<form:input path="juminNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="juminNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="birthDt">생년월일</label></td>
					<td class="tbtd_content">
						<form:input path="birthDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="birthDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sexCd">성별</label></td>
					<td class="tbtd_content">
						<form:input path="sexCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="sexCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="foreignYn">외국인여부</label></td>
					<td class="tbtd_content">
						<form:select path="foreignYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="foreignYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="visaCd">체류자격</label></td>
					<td class="tbtd_content">
						<form:input path="visaCd" maxlength="4" cssClass="txt"/>
						&nbsp;<form:errors path="visaCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="jobCd">직업코드</label></td>
					<td class="tbtd_content">
						<form:input path="jobCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="jobCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="jobGrade">직업위험등급</label></td>
					<td class="tbtd_content">
						<form:input path="jobGrade" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="jobGrade" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="mobileNo">휴대폰번호</label></td>
					<td class="tbtd_content">
						<form:input path="mobileNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="mobileNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="emailAddr">이메일</label></td>
					<td class="tbtd_content">
						<form:input path="emailAddr" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="emailAddr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="annualIncome">연소득</label></td>
					<td class="tbtd_content">
						<form:input path="annualIncome" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="annualIncome" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="custGradeCd">고객등급</label></td>
					<td class="tbtd_content">
						<form:input path="custGradeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="custGradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deathYn">사망여부</label></td>
					<td class="tbtd_content">
						<form:select path="deathYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="deathYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deathDt">사망일</label></td>
					<td class="tbtd_content">
						<form:input path="deathDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="deathDt" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${csCustomerVO.regId}"/> / <c:out value="${csCustomerVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${csCustomerVO.updId}"/> / <c:out value="${csCustomerVO.updDt}"/></td>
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
