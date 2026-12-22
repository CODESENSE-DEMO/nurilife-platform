<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 고객포털 메뉴 --%>
<div id="menu">
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/main.do">메인</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>회원</dt>
		<dd><a href="${pageContext.request.contextPath}/mb/mbMember/list.do">포털회원</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbMemberHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbMemberNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbMemberDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbMemberCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbMember/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/mb/mbTermsAgree/list.do">약관동의</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbTermsAgreeHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbTermsAgreeNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbTermsAgreeCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbTermsAgreeDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbTermsAgree/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/mb/mbDevice/list.do">등록기기</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbDeviceHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbDeviceNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbDeviceErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbDeviceTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/mb/mbDevice/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>나의계약</dt>
		<dd><a href="${pageContext.request.contextPath}/my/myContInfoChg/list.do">계약정보변경</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myContInfoChgHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myContInfoChgAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myContInfoChgNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myContInfoChgCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myContInfoChg/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/my/myCertIssue/list.do">증명서발급</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myCertIssueHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myCertIssueAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myCertIssueNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myCertIssueDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/myCertIssue/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/my/mySimulation/list.do">해약환급금조회</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/mySimulationHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/mySimulationDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/mySimulationDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/mySimulationErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/my/mySimulation/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>신청</dt>
		<dd><a href="${pageContext.request.contextPath}/rq/rqClaimReq/list.do">보험금청구</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqClaimReqHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqClaimReqAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqClaimReqNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqClaimReqAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqClaimReq/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rq/rqLoanReq/list.do">보험계약대출신청</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqLoanReqHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqLoanReqAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqLoanReqNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqLoanReqAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqLoanReq/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rq/rqSurrenderReq/list.do">해약신청</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqSurrenderReqHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqSurrenderReqAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqSurrenderReqNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqSurrenderReqAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqSurrenderReq/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rq/rqInquiry/list.do">온라인문의</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqInquiryHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqInquiryAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqInquiryNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqInquiryErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqInquiry/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rq/rqReservation/list.do">상담예약</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqReservationHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqReservationNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqReservationErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqReservationDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rq/rqReservation/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>납입·지급</dt>
		<dd><a href="${pageContext.request.contextPath}/py/pyOnlinePay/list.do">온라인납입</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyOnlinePayHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyOnlinePayRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyOnlinePayErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyOnlinePayDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyOnlinePay/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/py/pyAutoTransfer/list.do">자동이체신청</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyAutoTransferHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyAutoTransferNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyAutoTransferRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyAutoTransferErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyAutoTransfer/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/py/pyRefund/list.do">환급금지급</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyRefundHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyRefundRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyRefundNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyRefundErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/py/pyRefund/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>안내</dt>
		<dd><a href="${pageContext.request.contextPath}/bd/bdNotice/list.do">공지사항</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdNoticeHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdNoticeAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdNoticeAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdNoticeCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdNotice/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/bd/bdFaq/list.do">자주묻는질문</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdFaqHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdFaqAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdFaqCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdFaqDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdFaq/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/bd/bdBanner/list.do">배너</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdBannerHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdBannerAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdBannerAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdBannerDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/bd/bdBanner/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>보안</dt>
		<dd><a href="${pageContext.request.contextPath}/sc/scLoginLog/list.do">로그인기록</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scLoginLogHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scLoginLogErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scLoginLogTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scLoginLogDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scLoginLog/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sc/scOtpIssue/list.do">인증번호발급</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scOtpIssueHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scOtpIssueNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scOtpIssueErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scOtpIssueDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scOtpIssue/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sc/scFraudAlert/list.do">이상거래탐지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scFraudAlertHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scFraudAlertNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scFraudAlertAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scFraudAlertErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sc/scFraudAlert/summary.do">- 현황</a></dd>
	</dl>
</div>
