<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 영업지원시스템 메뉴 --%>
<div id="menu">
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/main.do">메인</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>가망고객</dt>
		<dd><a href="${pageContext.request.contextPath}/ld/ldLead/list.do">가망고객</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldLeadHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldLeadDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldLeadTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldLeadNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldLead/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ld/ldReferral/list.do">소개</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldReferralHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldReferralNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldReferralDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldReferralCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldReferral/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ld/ldDbPurchase/list.do">DB구매</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldDbPurchaseHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldDbPurchaseAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldDbPurchaseRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldDbPurchaseCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ld/ldDbPurchase/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>영업활동</dt>
		<dd><a href="${pageContext.request.contextPath}/ac/acVisit/list.do">방문활동</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acVisitHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acVisitAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acVisitDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acVisitNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acVisit/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ac/acProposal/list.do">가입설계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acProposalHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acProposalDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acProposalAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acProposalAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acProposal/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ac/acSchedule/list.do">영업일정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acScheduleHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acScheduleNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acScheduleErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acScheduleDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acSchedule/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ac/acCustNote/list.do">고객메모</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acCustNoteHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acCustNoteAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acCustNoteCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acCustNoteNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ac/acCustNote/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>캠페인</dt>
		<dd><a href="${pageContext.request.contextPath}/cm/cmCampaign/list.do">캠페인</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmCampaignHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmCampaignAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmCampaignTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmCampaignDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmCampaign/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cm/cmPromotion/list.do">시책</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmPromotionHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmPromotionAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmPromotionDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmPromotionMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmPromotion/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cm/cmEvent/list.do">고객이벤트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmEventHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmEventTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmEventNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmEventAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cm/cmEvent/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>실적·수수료</dt>
		<dd><a href="${pageContext.request.contextPath}/pf/pfCommission/list.do">모집수수료</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfCommissionHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfCommissionDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfCommissionRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfCommissionMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfCommission/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pf/pfClawback/list.do">환수</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfClawbackHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfClawbackCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfClawbackNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfClawbackRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfClawback/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pf/pfTarget/list.do">영업목표</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfTargetHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfTargetAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfTargetMonCls/list.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfTargetDaySum/list.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfTarget/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/pf/pfAward/list.do">시상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfAwardHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfAwardAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfAwardNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfAwardAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/pf/pfAward/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>교육</dt>
		<dd><a href="${pageContext.request.contextPath}/ed/edCourse/list.do">교육과정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edCourseHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edCourseDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edCourseAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edCourseTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edCourse/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ed/edEnroll/list.do">수강신청</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edEnrollHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edEnrollErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edEnrollNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edEnrollAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edEnroll/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ed/edLicense/list.do">판매자격</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edLicenseHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edLicenseNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edLicenseTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edLicenseAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ed/edLicense/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>위촉·조직</dt>
		<dd><a href="${pageContext.request.contextPath}/rm/rmRecruit/list.do">위촉</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmRecruitHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmRecruitAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmRecruitAtch/list.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmRecruitNoti/list.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmRecruit/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rm/rmDismiss/list.do">해촉</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmDismissHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmDismissAprv/list.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmDismissCrct/list.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmDismissRecon/list.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmDismiss/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/rm/rmContTransfer/list.do">계약이관</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmContTransferHist/list.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmContTransferTrgt/list.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmContTransferErr/list.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmContTransferDtl/list.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/rm/rmContTransfer/summary.do">- 현황</a></dd>
	</dl>
</div>
