<%--
	고정자산 등록/수정 (TB_FA_ASSET)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty faAssetVO.assetNo ? '등록' : '수정'}"/>
<title>고정자산 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/fa/faAssetList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/fa/deleteFaAsset.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.assetNo.value == "") {
			alert("자산번호을(를) 입력하세요.");
			frm.assetNo.focus();
			return false;
		}
		if (frm.assetNm.value == "") {
			alert("자산명을(를) 입력하세요.");
			frm.assetNm.focus();
			return false;
		}
		if (frm.acquireDt.value != "" && !/^\d{8}$/.test(frm.acquireDt.value)) {
			alert("취득일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.acquireDt.focus();
			return false;
		}
		if (frm.acquireAmt.value != "" && isNaN(frm.acquireAmt.value.replace(/,/g, ""))) {
			alert("취득금액은(는) 숫자만 입력 가능합니다.");
			frm.acquireAmt.focus();
			return false;
		}
		if (frm.residualAmt.value != "" && isNaN(frm.residualAmt.value.replace(/,/g, ""))) {
			alert("잔존금액은(는) 숫자만 입력 가능합니다.");
			frm.residualAmt.focus();
			return false;
		}
		if (frm.usefulYy.value != "" && isNaN(frm.usefulYy.value.replace(/,/g, ""))) {
			alert("내용연수은(는) 숫자만 입력 가능합니다.");
			frm.usefulYy.focus();
			return false;
		}
		if (frm.deprAccumAmt.value != "" && isNaN(frm.deprAccumAmt.value.replace(/,/g, ""))) {
			alert("상각누계금액은(는) 숫자만 입력 가능합니다.");
			frm.deprAccumAmt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/fa/addFaAsset.do' : '/fa/updateFaAsset.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="faAssetVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					고정자산 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="assetNo">자산번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="assetNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="assetNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="assetNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="assetNm">자산명</label></td>
					<td class="tbtd_content">
						<form:input path="assetNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="assetNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="assetTypeCd">자산유형</label></td>
					<td class="tbtd_content">
						<form:input path="assetTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="assetTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acquireDt">취득일자</label></td>
					<td class="tbtd_content">
						<form:input path="acquireDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="acquireDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="acquireAmt">취득금액</label></td>
					<td class="tbtd_content">
						<form:input path="acquireAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="acquireAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="residualAmt">잔존금액</label></td>
					<td class="tbtd_content">
						<form:input path="residualAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="residualAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="usefulYy">내용연수</label></td>
					<td class="tbtd_content">
						<form:input path="usefulYy" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="usefulYy" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deprMethodCd">상각방법</label></td>
					<td class="tbtd_content">
						<form:input path="deprMethodCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="deprMethodCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deprAccumAmt">상각누계금액</label></td>
					<td class="tbtd_content">
						<form:input path="deprAccumAmt" maxlength="15" cssClass="txt"/>
						&nbsp;<form:errors path="deprAccumAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="locationNm">설치장소</label></td>
					<td class="tbtd_content">
						<form:input path="locationNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="locationNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="insureYn">보험가입여부</label></td>
					<td class="tbtd_content">
						<form:select path="insureYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="insureYn" />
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
					<td class="tbtd_content"><c:out value="${faAssetVO.regId}"/> / <c:out value="${faAssetVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${faAssetVO.updId}"/> / <c:out value="${faAssetVO.updDt}"/></td>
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
