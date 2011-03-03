<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 메뉴 (TB_SY_MENU 미사용, 2013 이후 JSP 하드코딩) --%>
<div id="menu">
	<dl><dt>업무</dt>
		<dd><a href="${pageContext.request.contextPath}/nb/contract.do?cmd=list">청약</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/judgeWaitList.do">심사대기</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/cmmCodeList.do">공통코드그룹</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/cmmCodeDetailList.do">공통상세코드</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/cmmFileList.do">첨부파일</a></dd>
	</dl>
	<dl><dt>시스템관리</dt>
		<dd><a href="${pageContext.request.contextPath}/sy/syUserList.do">사용자</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sy/syAuthList.do">권한</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sy/syMenuList.do">메뉴</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sy/syLoginHistList.do">접속이력</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sy/syBranchList.do">지점</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sy/syNoticeList.do">공지사항</a></dd>
	</dl>
	<dl><dt>상품</dt>
		<dd><a href="${pageContext.request.contextPath}/pd/pdProductList.do">상품</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pd/pdRiderList.do">특약</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pd/pdProdRiderList.do">상품특약매핑</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pd/pdRateList.do">보험료율</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pd/pdSaleChannelList.do">판매채널</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pd/pdDiscItemList.do">고지항목</a></dd>
	</dl>
	<dl><dt>고객</dt>
		<dd><a href="${pageContext.request.contextPath}/cs/csCustomerList.do">고객</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cs/csCustAddrList.do">고객주소</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cs/csCustContactList.do">고객접촉이력</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cs/csCustAccountList.do">고객계좌</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cs/csCustConsentList.do">고객동의</a></dd>
	</dl>
	<dl><dt>신계약</dt>
		<dd><a href="${pageContext.request.contextPath}/nb/nbContractList.do">청약</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbInsuredList.do">피보험자</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbBeneficiaryList.do">수익자</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbRiderList.do">청약특약</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbDisclosureList.do">고지사항</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbDocumentList.do">구비서류</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbStatusHistList.do">청약상태이력</a></dd>
		<dd><a href="${pageContext.request.contextPath}/nb/nbPayInfoList.do">초회보험료납입</a></dd>
	</dl>
	<dl><dt>심사</dt>
		<dd><a href="${pageContext.request.contextPath}/uw/uwJudgeHistList.do">심사이력</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwHoldList.do">심사보류</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwExclusionList.do">부담보</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwExtraPremList.do">할증</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwRuleMstList.do">심사룰마스터</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwAuthorityList.do">심사권한</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwMedicalList.do">건강검진</a></dd>
		<dd><a href="${pageContext.request.contextPath}/uw/uwMemoList.do">심사메모</a></dd>
	</dl>
	<dl><dt>보험료</dt>
		<dd><a href="${pageContext.request.contextPath}/pm/pmCalcHist/list.do">보험료계산이력</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pm/pmDiscount/list.do">할인</a></dd>
	</dl>
	<dl><dt>모집</dt>
		<dd><a href="${pageContext.request.contextPath}/ag/agAgent/list.do">설계사</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ag/agCommission/list.do">수수료</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ag/agCommRate/list.do">수수료율</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ag/agOrg/list.do">모집조직</a></dd>
	</dl>
	<dl><dt>수납</dt>
		<dd><a href="${pageContext.request.contextPath}/rc/rcReceipt/list.do">수납</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rc/rcRefund/list.do">환급</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rc/rcAutoTransfer/list.do">자동이체</a></dd>
	</dl>
	<dl><dt>보험금</dt>
		<dd><a href="${pageContext.request.contextPath}/cl/clClaim/list.do">보험금청구</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cl/clClaimDoc/list.do">청구서류</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cl/clPayment/list.do">보험금지급</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cl/clInvestigation/list.do">보험금조사</a></dd>
	</dl>
	<dl><dt>배치</dt>
		<dd><a href="${pageContext.request.contextPath}/bt/btJobMst/list.do">배치작업</a></dd>
		<dd><a href="${pageContext.request.contextPath}/bt/btJobHist/list.do">배치이력</a></dd>
	</dl>
	<dl><dt>계약유지</dt>
		<dd><a href="${pageContext.request.contextPath}/pa/paEndorse/list.do">배서</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paContractorChg/list.do">계약자변경</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paBenefChg/list.do">수익자변경</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paAddrChg/list.do">주소변경</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paPayCycleChg/list.do">납입주기변경</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paSaReduce/list.do">감액</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paRiderAdd/list.do">특약중도부가</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paRiderCancel/list.do">특약해지</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paSurrender/list.do">해약</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paRevival/list.do">부활</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paLapse/list.do">실효</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paLoan/list.do">약관대출</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paLoanRepay/list.do">대출상환</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paMaturity/list.do">만기</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paAnnuity/list.do">연금지급</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paDividend/list.do">배당</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paPolicyReissue/list.do">증권재발행</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pa/paComplaint/list.do">민원</a></dd>
	</dl>
</div>
