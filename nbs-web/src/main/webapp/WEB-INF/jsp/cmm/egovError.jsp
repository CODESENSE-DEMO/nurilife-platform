<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8" isErrorPage="true"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><meta http-equiv="Content-Type" content="text/html; charset=utf-8" /><title>오류</title></head>
<body>
<h3>처리 중 오류가 발생했습니다.</h3>
<p><c:out value="${message}"/></p>
<c:if test="${not empty exception}"><pre><c:out value="${exception.message}"/></pre></c:if>
<a href="javascript:history.back();">이전</a> | <a href="<c:url value='/cmm/main.do'/>">메인</a>
</body>
</html>
