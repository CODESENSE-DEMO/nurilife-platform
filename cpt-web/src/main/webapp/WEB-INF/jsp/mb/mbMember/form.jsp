<%--
	포털회원 등록/수정 (TB_MB_MEMBER)
--%>
<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<%@ taglib prefix="ui" uri="http://egovframework.gov/ctl/ui"%>
<%@ taglib prefix="spring" uri="http://www.springframework.org/tags"%>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<c:set var="registerFlag" value="${empty mbMemberVO.memberNo ? '등록' : '수정'}"/>
<title>포털회원 <c:out value="${registerFlag}"/></title>
<script type="text/javaScript" language="javascript" defer="defer">
	<!--
	/* 글 목록 화면 function */
	function fn_egov_selectList() {
		document.detailForm.action = "<c:url value='/mb/mbMember/list.do'/>";
		document.detailForm.submit();
	}

	/* 글 삭제 function */
	function fn_egov_delete() {
		if (!confirm("삭제하시겠습니까?")) {
			return;
		}
		document.detailForm.action = "<c:url value='/mb/mbMember/remove.do'/>";
		document.detailForm.submit();
	}

	/* 입력값 검증 function */
	function fn_egov_validate(frm) {
		if (frm.memberNo.value == "") {
			alert("회원번호을(를) 입력하세요.");
			frm.memberNo.focus();
			return false;
		}
		if (frm.loginId.value == "") {
			alert("로그인ID을(를) 입력하세요.");
			frm.loginId.focus();
			return false;
		}
		if (frm.birthDt.value != "" && !/^\d{8}$/.test(frm.birthDt.value)) {
			alert("생년월일은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.birthDt.focus();
			return false;
		}
		if (frm.joinDt.value != "" && !/^\d{8}$/.test(frm.joinDt.value)) {
			alert("가입일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.joinDt.focus();
			return false;
		}
		if (frm.lastLoginDt.value != "" && !/^\d{8}$/.test(frm.lastLoginDt.value)) {
			alert("최종로그인일자은(는) YYYYMMDD 형식으로 입력하세요.");
			frm.lastLoginDt.focus();
			return false;
		}
		if (frm.pwdFailCnt.value != "" && isNaN(frm.pwdFailCnt.value.replace(/,/g, ""))) {
			alert("비밀번호오류횟수은(는) 숫자만 입력 가능합니다.");
			frm.pwdFailCnt.focus();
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
		frm.action = "<c:url value="${registerFlag == '등록' ? '/mb/mbMember/regist.do' : '/mb/mbMember/modify.do'}"/>";
		frm.submit();
	}
	-->
</script>
</head>
<body style="text-align:center; margin:0 auto; display:inline; padding-top:100px;">
<%@ include file="/WEB-INF/jsp/cmm/include/menu.jsp" %>
<form:form modelAttribute="mbMemberVO" id="detailForm" name="detailForm">
	<div id="content_pop">
		<!-- 타이틀 -->
		<div id="title">
			<ul>
				<li><img src="<c:url value='/images/egovframework/example/title_dot.gif'/>" alt=""/>
					포털회원 <c:out value="${registerFlag}"/>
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
					<td class="tbtd_caption"><label for="memberNo">회원번호 *</label></td>
					<td class="tbtd_content">
						<c:if test="${registerFlag == '수정'}">
							<form:input path="memberNo" cssClass="essentiality" maxlength="14" readonly="true" />
						</c:if>
						<c:if test="${registerFlag != '수정'}">
							<form:input path="memberNo" cssClass="txt" maxlength="14" />
						</c:if>
						&nbsp;<form:errors path="memberNo" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="loginId">로그인ID</label></td>
					<td class="tbtd_content">
						<form:input path="loginId" maxlength="20" cssClass="txt"/>
						&nbsp;<form:errors path="loginId" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="memberNm">회원명</label></td>
					<td class="tbtd_content">
						<form:input path="memberNm" maxlength="50" cssClass="txt"/>
						&nbsp;<form:errors path="memberNm" />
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
					<td class="tbtd_caption"><label for="joinDt">가입일자</label></td>
					<td class="tbtd_content">
						<form:input path="joinDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="joinDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="lastLoginDt">최종로그인일자</label></td>
					<td class="tbtd_content">
						<form:input path="lastLoginDt" maxlength="8" cssClass="txt"/>
						&nbsp;<form:errors path="lastLoginDt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="pwdFailCnt">비밀번호오류횟수</label></td>
					<td class="tbtd_content">
						<form:input path="pwdFailCnt" maxlength="2" cssClass="txt"/>
						&nbsp;<form:errors path="pwdFailCnt" />
					</td>
				</tr>
				<tr>
					<td class="tbtd_caption"><label for="dormantYn">휴면여부</label></td>
					<td class="tbtd_content">
						<form:select path="dormantYn" cssClass="use">
							<form:option value="Y" label="Y" />
							<form:option value="N" label="N" />
						</form:select>
						&nbsp;<form:errors path="dormantYn" />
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
					<td class="tbtd_content"><c:out value="${mbMemberVO.regId}"/> / <c:out value="${mbMemberVO.regDt}"/></td>
				</tr>
				<tr>
					<td class="tbtd_caption">수정자/수정일시</td>
					<td class="tbtd_content"><c:out value="${mbMemberVO.updId}"/> / <c:out value="${mbMemberVO.updDt}"/></td>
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
