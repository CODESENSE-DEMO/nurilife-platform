<%--
	고객이벤트 등록/수정 (TB_CM_EVENT)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty cmEventVO.eventNo ? '등록' : '수정'}"/>
<title>고객이벤트 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/cm/cmEvent/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/cm/cmEvent/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.eventNo.value == "") {
			alert("이벤트번호을(를) 입력하세요.");
			frm.eventNo.focus();
			return false;
		}
		if (frm.eventNm.value == "") {
			alert("이벤트명을(를) 입력하세요.");
			frm.eventNm.focus();
			return false;
		}
		if (frm.startDt.value != "" && !/^\d{8}$/.test(frm.startDt.value)) {
			alert("시작일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.startDt.focus();
			return false;
		}
		if (frm.endDt.value != "" && !/^\d{8}$/.test(frm.endDt.value)) {
			alert("종료일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.endDt.focus();
			return false;
		}
		if (frm.winnerCnt.value != "" && isNaN(frm.winnerCnt.value.replace(/,/g, ""))) {
			alert("당첨자수은(는) 숫자만 입력 가능합니다.");
			frm.winnerCnt.focus();
			return false;
		}
		if (frm.giftAmt.value != "" && isNaN(frm.giftAmt.value.replace(/,/g, ""))) {
			alert("경품금액은(는) 숫자만 입력 가능합니다.");
			frm.giftAmt.focus();
			return false;
		}
		if (frm.applyCnt.value != "" && isNaN(frm.applyCnt.value.replace(/,/g, ""))) {
			alert("응모자수은(는) 숫자만 입력 가능합니다.");
			frm.applyCnt.focus();
			return false;
		}
		if (frm.announceDt.value != "" && !/^\d{8}$/.test(frm.announceDt.value)) {
			alert("발표일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.announceDt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/cm/cmEvent/regist.do' : '/cm/cmEvent/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="cmEventVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					고객이벤트 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="eventNo">이벤트번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="eventNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="eventNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="eventNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="eventNm">이벤트명</label></td>
					<td class="tbtd_content">
						<form:input path="eventNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="eventNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="startDt">시작일자</label></td>
					<td class="tbtd_content">
						<form:input path="startDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="startDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="endDt">종료일자</label></td>
					<td class="tbtd_content">
						<form:input path="endDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="endDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="winnerCnt">당첨자수</label></td>
					<td class="tbtd_content">
						<form:input path="winnerCnt" maxlength="7" cssClass="txt"/>
						&nbsp;<form:errors path="winnerCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="giftNm">경품명</label></td>
					<td class="tbtd_content">
						<form:input path="giftNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="giftNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="giftAmt">경품금액</label></td>
					<td class="tbtd_content">
						<form:input path="giftAmt" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="giftAmt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="applyCnt">응모자수</label></td>
					<td class="tbtd_content">
						<form:input path="applyCnt" maxlength="9" cssClass="txt"/>
						&nbsp;<form:errors path="applyCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="announceDt">발표일자</label></td>
					<td class="tbtd_content">
						<form:input path="announceDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="announceDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="taxYn">제세공과금대상여부</label></td>
					<td class="tbtd_content">
						<form:select path="taxYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="taxYn" />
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
					<td class="tbtd_content"><c:out value="${cmEventVO.regId}"/> / <c:out value="${cmEventVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${cmEventVO.updId}"/> / <c:out value="${cmEventVO.updDt}"/></td>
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
