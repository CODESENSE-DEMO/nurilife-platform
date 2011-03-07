package kr.co.nurilife.nbs.cs.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cs.service.CsCustConsentVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CsCustConsentDAO.java
 * @Description : 고객동의에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.02     한승우         최초생성
 * @ 2013.09.09     서준호         CSR-2013-0384 예외처리 보완
 * @ 2015.08.01     신미경         CSR-2015-0367 금감원 지적사항 반영
 * @ 2020.06.18     임재현         CSR-2020-0625 운영 오류 수정
 * @ 2023.03.23     박지영         CSR-2023-0584 금감원 지적사항 반영
 *
 * @author 누리생명 신계약시스템 구축 TF (한승우)
 * @since 2011.03.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("csCustConsentDAO")
public class CsCustConsentDAO extends EgovAbstractMapper {

	/**
	 * 고객동의을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CsCustConsentVO
	 * @exception Exception
	 */
	public void insertCsCustConsent(CsCustConsentVO vo) throws Exception {
		insert("csCustConsentDAO.insertCsCustConsent", vo);
	}

	/**
	 * 고객동의을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CsCustConsentVO
	 * @exception Exception
	 */
	public void updateCsCustConsent(CsCustConsentVO vo) throws Exception {
		update("csCustConsentDAO.updateCsCustConsent", vo);
	}

	/**
	 * 고객동의을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CsCustConsentVO
	 * @exception Exception
	 */
	public void deleteCsCustConsent(CsCustConsentVO vo) throws Exception {
		delete("csCustConsentDAO.deleteCsCustConsent", vo);
	}

	/**
	 * 고객동의을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CsCustConsentVO
	 * @return 조회한 고객동의
	 * @exception Exception
	 */
	public CsCustConsentVO selectCsCustConsent(CsCustConsentVO vo) throws Exception {
		return (CsCustConsentVO) selectOne("csCustConsentDAO.selectCsCustConsent", vo);
	}

	/**
	 * 고객동의 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 목록
	 * @exception Exception
	 */
	public List<?> selectCsCustConsentList(CmmDefaultVO searchVO) throws Exception {
		return selectList("csCustConsentDAO.selectCsCustConsentList", searchVO);
	}

	/**
	 * 고객동의 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객동의 총 갯수
	 * @exception
	 */
	public int selectCsCustConsentListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("csCustConsentDAO.selectCsCustConsentListTotCnt", searchVO);
	}

}
