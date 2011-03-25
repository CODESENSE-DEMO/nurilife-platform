package kr.co.nurilife.nbs.uw.service.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbDisclosureVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.pd.service.PdProductVO;
import kr.co.nurilife.nbs.uw.service.UwAuthorityVO;
import kr.co.nurilife.nbs.uw.service.UwJudgeHistVO;
import kr.co.nurilife.nbs.uw.service.UwMedicalVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwJudgeDAO.java
 * @Description : 심사 판정/저장용 DAO (청약, 특약, 고지, 상품, 심사이력 등 여러 테이블 사용)
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     박지영        최초생성
 * @ 2017.10.16     정수진        누적 사망보험금 조회 추가
 * @ 2018.04.02     최동욱        실손 중복가입 건수 조회 추가
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2011.03.02
 * @version 1.0
 */
@Repository("uwJudgeDAO")
public class UwJudgeDAO extends EgovAbstractMapper {

	public NbContractVO selectContract(String contNo) throws Exception {
		return (NbContractVO) selectOne("uwJudgeDAO.selectContract", contNo);
	}

	public List<NbRiderVO> selectRiderList(String contNo) throws Exception {
		return selectList("uwJudgeDAO.selectRiderList", contNo);
	}

	public List<NbDisclosureVO> selectDisclosureList(String contNo) throws Exception {
		return selectList("uwJudgeDAO.selectDisclosureList", contNo);
	}

	public PdProductVO selectProduct(String prodCd) throws Exception {
		return (PdProductVO) selectOne("uwJudgeDAO.selectProduct", prodCd);
	}

	public UwAuthorityVO selectUwAuthority(String uwGradeCd) throws Exception {
		return (UwAuthorityVO) selectOne("uwJudgeDAO.selectUwAuthority", uwGradeCd);
	}

	public List<Map<String, Object>> selectAccumDeathAmtList(String juminNo) throws Exception {
		return selectList("uwJudgeDAO.selectAccumDeathAmtList", juminNo);
	}

	public int selectMrContCnt(String juminNo) throws Exception {
		Integer cnt = (Integer) selectOne("uwJudgeDAO.selectMrContCnt", juminNo);
		return cnt == null ? 0 : cnt.intValue();
	}

	public UwMedicalVO selectLastMedical(String contNo) throws Exception {
		return (UwMedicalVO) selectOne("uwJudgeDAO.selectLastMedical", contNo);
	}

	public void insertJudgeHist(UwJudgeHistVO vo) throws Exception {
		insert("uwJudgeDAO.insertJudgeHist", vo);
	}

	public void deleteExclusion(String contNo) throws Exception {
		delete("uwJudgeDAO.deleteExclusion", contNo);
	}

	public void insertExclusion(String contNo, int seq, String partCd, String partNm, int years, String startDt,
			String riderCd, String userId) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("exclSeq", seq);
		param.put("exclPartCd", partCd);
		param.put("exclPartNm", partNm);
		param.put("exclPeriodYy", years);
		param.put("exclStartDt", startDt);
		param.put("riderCd", riderCd);
		param.put("userId", userId);
		insert("uwJudgeDAO.insertExclusion", param);
	}

	public void deleteExtraPrem(String contNo) throws Exception {
		delete("uwJudgeDAO.deleteExtraPrem", contNo);
	}

	public void insertExtraPrem(String contNo, int seq, String typeCd, int rate, String userId) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("extraSeq", seq);
		param.put("extraTypeCd", typeCd);
		param.put("extraRate", rate);
		param.put("userId", userId);
		insert("uwJudgeDAO.insertExtraPrem", param);
	}

	public void insertHold(String contNo, int seq, String docCd, String reason, String userId) throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("holdSeq", seq);
		param.put("reqDocCd", docCd);
		param.put("holdReasonCn", reason);
		param.put("userId", userId);
		insert("uwJudgeDAO.insertHold", param);
	}

	public void updateContractUwResult(Map<String, Object> param) throws Exception {
		update("uwJudgeDAO.updateContractUwResult", param);
	}

	public void insertStatusHist(String contNo, String befStatCd, String aftStatCd, String reason, String userId)
			throws Exception {
		Map<String, Object> param = new HashMap<String, Object>();
		param.put("contNo", contNo);
		param.put("befStatCd", befStatCd);
		param.put("aftStatCd", aftStatCd);
		param.put("chgReasonCn", reason);
		param.put("userId", userId);
		insert("uwJudgeDAO.insertStatusHist", param);
	}

	public List<Map<String, Object>> selectJudgeWaitList(Map<String, Object> param) throws Exception {
		return selectList("uwJudgeDAO.selectJudgeWaitList", param);
	}
}
