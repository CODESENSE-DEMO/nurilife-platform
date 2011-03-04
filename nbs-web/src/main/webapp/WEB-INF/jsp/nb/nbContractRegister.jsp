<%--
	청약 등록/수정 (TB_NB_CONTRACT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty nbContractVO.contNo ? '등록' : '수정'}"/>
<title>청약 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/nb/nbContractList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/nb/deleteNbContract.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.contNo.value == "") {
			alert("청약번호을(를) 입력하세요.");
			frm.contNo.focus();
			return false;
		}
		if (frm.prodCd.value == "") {
			alert("상품코드을(를) 입력하세요.");
			frm.prodCd.focus();
			return false;
		}
		if (frm.birthDt.value != "" && !/^\d{8}$/.test(frm.birthDt.value)) {
			alert("생년월일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.birthDt.focus();
			return false;
		}
		if (frm.heightCm.value != "" && isNaN(frm.heightCm.value.replace(/,/g, ""))) {
			alert("키은(는) 숫자만 입력 가능합니다.");
			frm.heightCm.focus();
			return false;
		}
		if (frm.weightKg.value != "" && isNaN(frm.weightKg.value.replace(/,/g, ""))) {
			alert("몸무게은(는) 숫자만 입력 가능합니다.");
			frm.weightKg.focus();
			return false;
		}
		if (frm.annualIncome.value != "" && isNaN(frm.annualIncome.value.replace(/,/g, ""))) {
			alert("연소득은(는) 숫자만 입력 가능합니다.");
			frm.annualIncome.focus();
			return false;
		}
		if (frm.sumAssured.value != "" && isNaN(frm.sumAssured.value.replace(/,/g, ""))) {
			alert("주계약가입금액은(는) 숫자만 입력 가능합니다.");
			frm.sumAssured.focus();
			return false;
		}
		if (frm.premium.value != "" && isNaN(frm.premium.value.replace(/,/g, ""))) {
			alert("합계보험료은(는) 숫자만 입력 가능합니다.");
			frm.premium.focus();
			return false;
		}
		if (frm.payTermYy.value != "" && isNaN(frm.payTermYy.value.replace(/,/g, ""))) {
			alert("납입기간은(는) 숫자만 입력 가능합니다.");
			frm.payTermYy.focus();
			return false;
		}
		if (frm.insTermYy.value != "" && isNaN(frm.insTermYy.value.replace(/,/g, ""))) {
			alert("보험기간은(는) 숫자만 입력 가능합니다.");
			frm.insTermYy.focus();
			return false;
		}
		if (frm.contDt.value != "" && !/^\d{8}$/.test(frm.contDt.value)) {
			alert("청약일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.contDt.focus();
			return false;
		}
		if (frm.extraRate.value != "" && isNaN(frm.extraRate.value.replace(/,/g, ""))) {
			alert("할증률은(는) 숫자만 입력 가능합니다.");
			frm.extraRate.focus();
			return false;
		}
		if (frm.dueBirthDt.value != "" && !/^\d{8}$/.test(frm.dueBirthDt.value)) {
			alert("출산예정일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.dueBirthDt.focus();
			return false;
		}
		if (frm.annuityStartAge.value != "" && isNaN(frm.annuityStartAge.value.replace(/,/g, ""))) {
			alert("연금개시나이은(는) 숫자만 입력 가능합니다.");
			frm.annuityStartAge.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/nb/addNbContract.do' : '/nb/updateNbContract.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="nbContractVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					청약 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="contNo">청약번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="contNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="contNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="contNo" />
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
					<td class="tbtd_caption"><label for="contractorNo">계약자고객번호</label></td>
					<td class="tbtd_content">
						<form:input path="contractorNo" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="contractorNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insuredNo">피보험자고객번호</label></td>
					<td class="tbtd_content">
						<form:input path="insuredNo" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="insuredNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insuredNm">피보험자명</label></td>
					<td class="tbtd_content">
						<form:input path="insuredNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="insuredNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="juminNo">피보험자주민번호</label></td>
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
					<td class="tbtd_caption"><label for="heightCm">키</label></td>
					<td class="tbtd_content">
						<form:input path="heightCm" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="heightCm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="weightKg">몸무게</label></td>
					<td class="tbtd_content">
						<form:input path="weightKg" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="weightKg" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="smokeYn">흡연여부</label></td>
					<td class="tbtd_content">
						<form:select path="smokeYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="smokeYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="drinkCd">음주정도</label></td>
					<td class="tbtd_content">
						<form:input path="drinkCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="drinkCd" />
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
					<td class="tbtd_caption"><label for="annualIncome">연소득</label></td>
					<td class="tbtd_content">
						<form:input path="annualIncome" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="annualIncome" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sumAssured">주계약가입금액</label></td>
					<td class="tbtd_content">
						<form:input path="sumAssured" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="sumAssured" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="premium">합계보험료</label></td>
					<td class="tbtd_content">
						<form:input path="premium" maxlength="12" cssClass="txt"/>
						&nbsp;<form:errors path="premium" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payCycleCd">납입주기</label></td>
					<td class="tbtd_content">
						<form:input path="payCycleCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="payCycleCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="payTermYy">납입기간</label></td>
					<td class="tbtd_content">
						<form:input path="payTermYy" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="payTermYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insTermYy">보험기간</label></td>
					<td class="tbtd_content">
						<form:input path="insTermYy" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="insTermYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="contDt">청약일</label></td>
					<td class="tbtd_content">
						<form:input path="contDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="contDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="statCd">청약상태</label></td>
					<td class="tbtd_content">
						<form:input path="statCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="statCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="uwResultCd">심사결과</label></td>
					<td class="tbtd_content">
						<form:input path="uwResultCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="uwResultCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="uwGradeCd">심사등급</label></td>
					<td class="tbtd_content">
						<form:input path="uwGradeCd" maxlength="1" cssClass="txt"/>
						&nbsp;<form:errors path="uwGradeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="extraRate">할증률</label></td>
					<td class="tbtd_content">
						<form:input path="extraRate" maxlength="5" cssClass="txt"/>
						&nbsp;<form:errors path="extraRate" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="channelCd">모집채널</label></td>
					<td class="tbtd_content">
						<form:input path="channelCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="channelCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="agentCd">설계사코드</label></td>
					<td class="tbtd_content">
						<form:input path="agentCd" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="agentCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="branchCd">지점코드</label></td>
					<td class="tbtd_content">
						<form:input path="branchCd" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="branchCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dueBirthDt">출산예정일</label></td>
					<td class="tbtd_content">
						<form:input path="dueBirthDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="dueBirthDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="annuityStartAge">연금개시나이</label></td>
					<td class="tbtd_content">
						<form:input path="annuityStartAge" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="annuityStartAge" />
					</td>
				</tr>
				<c:if test="${registerFlag == '수정'}">
				<tr>
					<td class="tbtd_caption">등록자/등록일시</td>
					<td class="tbtd_content"><c:out value="${nbContractVO.regId}"/> / <c:out value="${nbContractVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${nbContractVO.updId}"/> / <c:out value="${nbContractVO.updDt}"/></td>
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
