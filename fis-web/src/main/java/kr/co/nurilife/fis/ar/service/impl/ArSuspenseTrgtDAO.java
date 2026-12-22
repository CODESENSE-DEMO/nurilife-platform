package kr.co.nurilife.fis.ar.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ar.service.ArSuspenseTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ArSuspenseTrgtDAO.java
 * @Description : 가수금 처리대상에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.23     강민호         최초생성
 * @ 2014.08.24     임재현         CSR-2014-0449 금감원 지적사항 반영
 * @ 2016.01.20     신미경         CSR-2016-0497 차세대 전환 대응
 * @ 2018.05.18     최동욱         CSR-2018-0736 금감원 지적사항 반영
 * @ 2020.06.28     오지은         CSR-2020-0429 검색조건 기본값 변경
 *
 * @author 누리생명 회계·결산시스템 개발팀 (강민호)
 * @since 2012.04.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("arSuspenseTrgtDAO")
public class ArSuspenseTrgtDAO extends EgovAbstractMapper {

	/**
	 * 가수금 처리대상을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ArSuspenseTrgtVO
	 * @exception Exception
	 */
	public void insertArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		insert("arSuspenseTrgtDAO.insertArSuspenseTrgt", vo);
	}

	/**
	 * 가수금 처리대상을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ArSuspenseTrgtVO
	 * @exception Exception
	 */
	public void updateArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		update("arSuspenseTrgtDAO.updateArSuspenseTrgt", vo);
	}

	/**
	 * 가수금 처리대상을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ArSuspenseTrgtVO
	 * @exception Exception
	 */
	public void deleteArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		delete("arSuspenseTrgtDAO.deleteArSuspenseTrgt", vo);
	}

	/**
	 * 가수금 처리대상을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ArSuspenseTrgtVO
	 * @return 조회한 가수금 처리대상
	 * @exception Exception
	 */
	public ArSuspenseTrgtVO selectArSuspenseTrgt(ArSuspenseTrgtVO vo) throws Exception {
		return (ArSuspenseTrgtVO) selectOne("arSuspenseTrgtDAO.selectArSuspenseTrgt", vo);
	}

	/**
	 * 가수금 처리대상 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 목록
	 * @exception Exception
	 */
	public List<?> selectArSuspenseTrgtList(CmmDefaultVO searchVO) throws Exception {
		return selectList("arSuspenseTrgtDAO.selectArSuspenseTrgtList", searchVO);
	}

	/**
	 * 가수금 처리대상 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 가수금 처리대상 총 갯수
	 * @exception
	 */
	public int selectArSuspenseTrgtListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("arSuspenseTrgtDAO.selectArSuspenseTrgtListTotCnt", searchVO);
	}

}
