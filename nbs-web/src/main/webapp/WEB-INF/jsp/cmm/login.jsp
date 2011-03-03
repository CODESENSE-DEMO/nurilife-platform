<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>누리생명 신계약시스템 로그인</title>
</head>
<body>
<div id="login">
	<h2>누리생명 신계약/심사 시스템 (NBS)</h2>
	<form name="loginForm" method="post" action="<c:url value='/cmm/actionLogin.do'/>">
		<table>
			<tr><th><label for="userId">아이디</label></th><td><input type="text" id="userId" name="userId" class="txt"/></td></tr>
			<tr><th><label for="password">비밀번호</label></th><td><input type="password" id="password" name="password" class="txt"/></td></tr>
		</table>
		<p class="msg"><c:out value="${message}"/></p>
		<input type="submit" value="로그인" class="btn"/>
	</form>
	<p class="help">개발계정 : admin / uw01 / uw02 / nb01 (비밀번호는 README 참고)</p>
</div>
</body>
</html>
