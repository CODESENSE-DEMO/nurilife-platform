<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ include file="/WEB-INF/jsp/cmm/include/header.jsp" %>
<title>청약서</title>
</head>
<body onload="window.print();">
<h2>보험 청약서 (<c:out value="${contract.contNo}"/>)</h2>
<p>피보험자 : <c:out value="${contract.insuredNm}"/> / 상품 : <c:out value="${contract.prodCd}"/></p>
<p>보험료 : <c:out value="${premiumKor}"/></p>
<p>출력일 : <c:out value="${printDt}"/></p>
</body>
</html>
