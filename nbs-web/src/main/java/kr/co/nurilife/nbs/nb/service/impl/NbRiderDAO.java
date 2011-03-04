package kr.co.nurilife.nbs.nb.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : NbRiderDAO.java
 * @Description : 청약특약에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.03     서준호         최초생성
 * @ 2015.06.17     신미경         CSR-2015-0391 조회조건 추가
 * @ 2021.01.03     박지영         CSR-2021-0191 차세대 전환 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (서준호)
 * @since 2011.03.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("nbRiderDAO")
public class NbRiderDAO extends EgovAbstractMapper {

	/**
	 * 청약특약을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 NbRiderVO
	 * @exception Exception
	 */
	public void insertNbRider(NbRiderVO vo) throws Exception {
		insert("nbRiderDAO.insertNbRider", vo);
	}

	/**
	 * 청약특약을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 NbRiderVO
	 * @exception Exception
	 */
	public void updateNbRider(NbRiderVO vo) throws Exception {
		update("nbRiderDAO.updateNbRider", vo);
	}

	/**
	 * 청약특약을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 NbRiderVO
	 * @exception Exception
	 */
	public void deleteNbRider(NbRiderVO vo) throws Exception {
		delete("nbRiderDAO.deleteNbRider", vo);
	}

	/**
	 * 청약특약을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 NbRiderVO
	 * @return 조회한 청약특약
	 * @exception Exception
	 */
	public NbRiderVO selectNbRider(NbRiderVO vo) throws Exception {
		return (NbRiderVO) selectOne("nbRiderDAO.selectNbRider", vo);
	}

	/**
	 * 청약특약 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 목록
	 * @exception Exception
	 */
	public List<?> selectNbRiderList(CmmDefaultVO searchVO) throws Exception {
		return selectList("nbRiderDAO.selectNbRiderList", searchVO);
	}

	/**
	 * 청약특약 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 청약특약 총 갯수
	 * @exception
	 */
	public int selectNbRiderListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("nbRiderDAO.selectNbRiderListTotCnt", searchVO);
	}

}
