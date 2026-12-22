<%--
	우편발송 등록/수정 (TB_SM_DM)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty smDmVO.dmNo ? '등록' : '수정'}"/>
<title>우편발송 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/sm/smDmList.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/sm/deleteSmDm.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.dmNo.value == "") {
			alert("우편번호을(를) 입력하세요.");
			frm.dmNo.focus();
			return false;
		}
		if (frm.sendDt.value != "" && !/^\d{8}$/.test(frm.sendDt.value)) {
			alert("발송일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.sendDt.focus();
			return false;
		}
		if (frm.recvNm.value == "") {
			alert("수신자명을(를) 입력하세요.");
			frm.recvNm.focus();
			return false;
		}
		if (frm.postageAmt.value != "" && isNaN(frm.postageAmt.value.replace(/,/g, ""))) {
			alert("우편료금액은(는) 숫자만 입력 가능합니다.");
			frm.postageAmt.focus();
			return false;
		}
		if (frm.returnDt.value != "" && !/^\d{8}$/.test(frm.returnDt.value)) {
			alert("반송일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.returnDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/sm/addSmDm.do' : '/sm/updateSmDm.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="smDmVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					우편발송 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="dmNo">우편번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="dmNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="dmNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="dmNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="sendDt">발송일자</label></td>
					<td class="tbtd_content">
						<form:input path="sendDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="sendDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dmTypeCd">우편유형</label></td>
					<td class="tbtd_content">
						<form:input path="dmTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="dmTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="recvNm">수신자명</label></td>
					<td class="tbtd_content">
						<form:input path="recvNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="recvNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="zip">우편번호5</label></td>
					<td class="tbtd_content">
						<form:input path="zip" maxlength="6" cssClass="txt"/>
						&nbsp;<form:errors path="zip" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="addr">주소</label></td>
					<td class="tbtd_content">
						<form:input path="addr" maxlength="200" cssClass="txt"/>
						&nbsp;<form:errors path="addr" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="registerNo">등기번호</label></td>
					<td class="tbtd_content">
						<form:input path="registerNo" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="registerNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="postageAmt">우편료금액</label></td>
					<td class="tbtd_content">
						<form:input path="postageAmt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="postageAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="returnYn">반송여부</label></td>
					<td class="tbtd_content">
						<form:select path="returnYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="returnYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="returnDt">반송일자</label></td>
					<td class="tbtd_content">
						<form:input path="returnDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="returnDt" />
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
					<td class="tbtd_content"><c:out value="${smDmVO.regId}"/> / <c:out value="${smDmVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${smDmVO.updId}"/> / <c:out value="${smDmVO.updDt}"/></td>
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
