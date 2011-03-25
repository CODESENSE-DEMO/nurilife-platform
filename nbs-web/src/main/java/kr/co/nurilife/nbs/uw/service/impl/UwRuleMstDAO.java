package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwRuleMstVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwRuleMstDAO.java
 * @Description : 심사룰마스터에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.28     최동욱         최초생성
 * @ 2013.11.04     서준호         CSR-2013-0797 성능 개선(인덱스 힌트 추가)
 * @ 2013.11.27     서준호         CSR-2013-0383 페이징 오류 수정
 * @ 2023.04.11     임재현         CSR-2023-0099 개인정보 마스킹 적용
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwRuleMstDAO")
public class UwRuleMstDAO extends EgovAbstractMapper {

	/**
	 * 심사룰마스터을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwRuleMstVO
	 * @exception Exception
	 */
	public void insertUwRuleMst(UwRuleMstVO vo) throws Exception {
		insert("uwRuleMstDAO.insertUwRuleMst", vo);
	}

	/**
	 * 심사룰마스터을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwRuleMstVO
	 * @exception Exception
	 */
	public void updateUwRuleMst(UwRuleMstVO vo) throws Exception {
		update("uwRuleMstDAO.updateUwRuleMst", vo);
	}

	/**
	 * 심사룰마스터을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwRuleMstVO
	 * @exception Exception
	 */
	public void deleteUwRuleMst(UwRuleMstVO vo) throws Exception {
		delete("uwRuleMstDAO.deleteUwRuleMst", vo);
	}

	/**
	 * 심사룰마스터을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwRuleMstVO
	 * @return 조회한 심사룰마스터
	 * @exception Exception
	 */
	public UwRuleMstVO selectUwRuleMst(UwRuleMstVO vo) throws Exception {
		return (UwRuleMstVO) selectOne("uwRuleMstDAO.selectUwRuleMst", vo);
	}

	/**
	 * 심사룰마스터 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 목록
	 * @exception Exception
	 */
	public List<?> selectUwRuleMstList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwRuleMstDAO.selectUwRuleMstList", searchVO);
	}

	/**
	 * 심사룰마스터 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 심사룰마스터 총 갯수
	 * @exception
	 */
	public int selectUwRuleMstListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwRuleMstDAO.selectUwRuleMstListTotCnt", searchVO);
	}

}
