package kr.co.nurilife.nbs.pd.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.pd.service.PdSaleChannelVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : PdSaleChannelDAO.java
 * @Description : 판매채널에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.12     최동욱         최초생성
 * @ 2016.01.07     정수진         CSR-2016-0770 운영 오류 수정
 * @ 2024.02.20     신미경         CSR-2024-0477 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.12
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("pdSaleChannelDAO")
public class PdSaleChannelDAO extends EgovAbstractMapper {

	/**
	 * 판매채널을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 PdSaleChannelVO
	 * @exception Exception
	 */
	public void insertPdSaleChannel(PdSaleChannelVO vo) throws Exception {
		insert("pdSaleChannelDAO.insertPdSaleChannel", vo);
	}

	/**
	 * 판매채널을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 PdSaleChannelVO
	 * @exception Exception
	 */
	public void updatePdSaleChannel(PdSaleChannelVO vo) throws Exception {
		update("pdSaleChannelDAO.updatePdSaleChannel", vo);
	}

	/**
	 * 판매채널을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 PdSaleChannelVO
	 * @exception Exception
	 */
	public void deletePdSaleChannel(PdSaleChannelVO vo) throws Exception {
		delete("pdSaleChannelDAO.deletePdSaleChannel", vo);
	}

	/**
	 * 판매채널을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 PdSaleChannelVO
	 * @return 조회한 판매채널
	 * @exception Exception
	 */
	public PdSaleChannelVO selectPdSaleChannel(PdSaleChannelVO vo) throws Exception {
		return (PdSaleChannelVO) selectOne("pdSaleChannelDAO.selectPdSaleChannel", vo);
	}

	/**
	 * 판매채널 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 목록
	 * @exception Exception
	 */
	public List<?> selectPdSaleChannelList(CmmDefaultVO searchVO) throws Exception {
		return selectList("pdSaleChannelDAO.selectPdSaleChannelList", searchVO);
	}

	/**
	 * 판매채널 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 판매채널 총 갯수
	 * @exception
	 */
	public int selectPdSaleChannelListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("pdSaleChannelDAO.selectPdSaleChannelListTotCnt", searchVO);
	}

}
