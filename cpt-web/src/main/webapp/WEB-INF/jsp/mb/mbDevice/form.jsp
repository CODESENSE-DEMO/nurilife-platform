<%--
	등록기기 등록/수정 (TB_MB_DEVICE)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty mbDeviceVO.deviceNo ? '등록' : '수정'}"/>
<title>등록기기 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/mb/mbDevice/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/mb/mbDevice/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.deviceNo.value == "") {
			alert("기기번호을(를) 입력하세요.");
			frm.deviceNo.focus();
			return false;
		}
		if (frm.memberNo.value == "") {
			alert("회원번호을(를) 입력하세요.");
			frm.memberNo.focus();
			return false;
		}
		if (frm.registDt.value != "" && !/^\d{8}$/.test(frm.registDt.value)) {
			alert("등록일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.registDt.focus();
			return false;
		}
		if (frm.lastUseDt.value != "" && !/^\d{8}$/.test(frm.lastUseDt.value)) {
			alert("최종사용일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.lastUseDt.focus();
			return false;
		}
		if (frm.failCnt.value != "" && isNaN(frm.failCnt.value.replace(/,/g, ""))) {
			alert("인증실패횟수은(는) 숫자만 입력 가능합니다.");
			frm.failCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/mb/mbDevice/regist.do' : '/mb/mbDevice/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="mbDeviceVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					등록기기 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="deviceNo">기기번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="deviceNo" cssClass="essentiality" maxlength="20" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="deviceNo" cssClass="txt" maxlength="20" />
						</c:if>
						&nbsp;<form:errors path="deviceNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNo">회원번호</label></td>
					<td class="tbtd_content">
						<form:input path="memberNo" maxlength="14" cssClass="txt"/>
						&nbsp;<form:errors path="memberNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="deviceNm">기기명</label></td>
					<td class="tbtd_content">
						<form:input path="deviceNm" maxlength="100" cssClass="txt"/>
						&nbsp;<form:errors path="deviceNm" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="osTypeCd">운영체제</label></td>
					<td class="tbtd_content">
						<form:input path="osTypeCd" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="osTypeCd" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="appVer">앱버전</label></td>
					<td class="tbtd_content">
						<form:input path="appVer" maxlength="10" cssClass="txt"/>
						&nbsp;<form:errors path="appVer" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="registDt">등록일자</label></td>
					<td class="tbtd_content">
						<form:input path="registDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="registDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="lastUseDt">최종사용일자</label></td>
					<td class="tbtd_content">
						<form:input path="lastUseDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="lastUseDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="pushYn">푸시수신여부</label></td>
					<td class="tbtd_content">
						<form:select path="pushYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="pushYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="bioYn">생체인증여부</label></td>
					<td class="tbtd_content">
						<form:select path="bioYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="bioYn" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="failCnt">인증실패횟수</label></td>
					<td class="tbtd_content">
						<form:input path="failCnt" maxlength="3" cssClass="txt"/>
						&nbsp;<form:errors path="failCnt" />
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
					<td class="tbtd_content"><c:out value="${mbDeviceVO.regId}"/> / <c:out value="${mbDeviceVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${mbDeviceVO.updId}"/> / <c:out value="${mbDeviceVO.updDt}"/></td>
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
