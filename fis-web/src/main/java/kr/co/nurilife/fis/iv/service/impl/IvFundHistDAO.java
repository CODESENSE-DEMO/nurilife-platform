package kr.co.nurilife.fis.iv.service.impl;

import java.util.List;

import kr.co.nurilife.fis.iv.service.IvFundHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : IvFundHistDAO.java
 * @Description : 수익증권 변경이력에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.01     신미경         최초생성
 * @ 2014.01.23     조은비         CSR-2014-0586 신규 상품 대응
 * @ 2020.02.07     신미경         CSR-2020-0454 운영 오류 수정
 * @ 2022.01.08     정수진         CSR-2022-0442 화면 항목 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (신미경)
 * @since 2012.04.01
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ivFundHistDAO")
public class IvFundHistDAO extends EgovAbstractMapper {

	/**
	 * 수익증권 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 IvFundHistVO
	 * @exception Exception
	 */
	public void insertIvFundHist(IvFundHistVO vo) throws Exception {
		insert("ivFundHistDAO.insertIvFundHist", vo);
	}

	/**
	 * 수익증권 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 IvFundHistVO
	 * @exception Exception
	 */
	public void updateIvFundHist(IvFundHistVO vo) throws Exception {
		update("ivFundHistDAO.updateIvFundHist", vo);
	}

	/**
	 * 수익증권 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 IvFundHistVO
	 * @exception Exception
	 */
	public void deleteIvFundHist(IvFundHistVO vo) throws Exception {
		delete("ivFundHistDAO.deleteIvFundHist", vo);
	}

	/**
	 * 수익증권 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 IvFundHistVO
	 * @return 조회한 수익증권 변경이력
	 * @exception Exception
	 */
	public IvFundHistVO selectIvFundHist(IvFundHistVO vo) throws Exception {
		return (IvFundHistVO) selectOne("ivFundHistDAO.selectIvFundHist", vo);
	}

	/**
	 * 수익증권 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 변경이력 목록
	 * @exception Exception
	 */
	public List<?> selectIvFundHistList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ivFundHistDAO.selectIvFundHistList", searchVO);
	}

	/**
	 * 수익증권 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 수익증권 변경이력 총 갯수
	 * @exception
	 */
	public int selectIvFundHistListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ivFundHistDAO.selectIvFundHistListTotCnt", searchVO);
	}

}
