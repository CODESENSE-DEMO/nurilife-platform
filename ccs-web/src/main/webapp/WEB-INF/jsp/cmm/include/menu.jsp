<%@ page contentType="text/html; charset=utf-8" pageEncoding="utf-8"%>
<%-- 콜센터시스템 메뉴 --%>
<div id="menu">
	<dl><dt>공통</dt>
		<dd><a href="${pageContext.request.contextPath}/cmm/main.do">메인</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cmm/logout.do">로그아웃</a></dd>
	</dl>
	<dl><dt>콜</dt>
		<dd><a href="${pageContext.request.contextPath}/cb/cbInCallList.do">인바운드콜</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbInCallHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbInCallDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbInCallDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbInCallErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbInCall/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cb/cbOutCallList.do">아웃바운드콜</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbOutCallHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbOutCallTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbOutCallDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbOutCallErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbOutCall/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cb/cbCallbackList.do">콜백</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbCallbackHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbCallbackNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbCallbackTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbCallbackDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbCallback/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/cb/cbIvrFlowList.do">ARS시나리오</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbIvrFlowHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbIvrFlowAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbIvrFlowDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbIvrFlowAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/cb/cbIvrFlow/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>민원</dt>
		<dd><a href="${pageContext.request.contextPath}/vc/vcComplaintList.do">민원</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcComplaintHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcComplaintAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcComplaintDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcComplaintAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcComplaint/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/vc/vcDisputeList.do">분쟁조정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcDisputeHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcDisputeAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcDisputeAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcDisputeNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcDispute/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/vc/vcVocOpinionList.do">고객의소리</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcVocOpinionHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcVocOpinionNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcVocOpinionAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcVocOpinionDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcVocOpinion/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/vc/vcRemedyList.do">개선과제</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcRemedyHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcRemedyAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcRemedyAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcRemedyMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/vc/vcRemedy/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>상담</dt>
		<dd><a href="${pageContext.request.contextPath}/ct/ctConsultList.do">상담이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctConsultHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctConsultDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctConsultAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctConsultNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctConsult/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ct/ctJobRequestList.do">업무의뢰</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctJobRequestHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctJobRequestAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctJobRequestTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctJobRequestNotiList.do">- 통지</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctJobRequest/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ct/ctScriptList.do">상담스크립트</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctScriptHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctScriptAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctScriptAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctScriptCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctScript/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ct/ctKnowledgeList.do">지식정보</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctKnowledgeHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctKnowledgeAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctKnowledgeAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctKnowledgeCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ct/ctKnowledge/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>메시지</dt>
		<dd><a href="${pageContext.request.contextPath}/sm/smSmsList.do">문자발송</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smSmsHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smSmsTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smSmsErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smSmsDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smSms/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sm/smDmList.do">우편발송</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smDmHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smDmTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smDmReconList.do">- 대사</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smDmDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smDm/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/sm/smTemplateList.do">메시지템플릿</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smTemplateHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smTemplateAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smTemplateAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smTemplateCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/sm/smTemplate/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>품질</dt>
		<dd><a href="${pageContext.request.contextPath}/qa/qaEvaluationList.do">상담품질평가</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaEvaluationHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaEvaluationAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaEvaluationDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaEvaluationMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaEvaluation/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/qa/qaRecordingList.do">녹취</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaRecordingHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaRecordingAtchList.do">- 첨부</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaRecordingTrgtList.do">- 처리대상</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaRecordingErrList.do">- 오류</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/qa/qaRecording/summary.do">- 현황</a></dd>
	</dl>
	<dl><dt>인력</dt>
		<dd><a href="${pageContext.request.contextPath}/ws/wsWorkPlanList.do">근무계획</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsWorkPlanHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsWorkPlanAprvList.do">- 결재</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsWorkPlanDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsWorkPlanDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsWorkPlan/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ws/wsSkillGroupList.do">스킬그룹</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsSkillGroupHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsSkillGroupDtlList.do">- 상세</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsSkillGroupCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsSkillGroupDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsSkillGroup/summary.do">- 현황</a></dd>
		<dd><a href="${pageContext.request.contextPath}/ws/wsForecastList.do">콜예측</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsForecastHistList.do">- 변경이력</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsForecastDaySumList.do">- 일집계</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsForecastMonClsList.do">- 월마감</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsForecastCrctList.do">- 정정</a></dd>
		<dd class="sub"><a href="${pageContext.request.contextPath}/ws/wsForecast/summary.do">- 현황</a></dd>
	</dl>
</div>
