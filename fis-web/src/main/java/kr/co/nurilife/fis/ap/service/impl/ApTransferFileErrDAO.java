package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApTransferFileErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApTransferFileErrDAO.java
 * @Description : 이체파일 오류에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.06     한승우         최초생성
 * @ 2016.08.20     서준호         CSR-2016-0068 상품 개정 반영
 * @ 2021.08.05     임재현         CSR-2021-0030 상품 개정 반영
 * @ 2022.09.17     권혁진         CSR-2022-0632 예외처리 보완
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apTransferFileErrDAO")
public class ApTransferFileErrDAO extends EgovAbstractMapper {

	/**
	 * 이체파일 오류을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileErrVO
	 * @exception Exception
	 */
	public void insertApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		insert("apTransferFileErrDAO.insertApTransferFileErr", vo);
	}

	/**
	 * 이체파일 오류을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileErrVO
	 * @exception Exception
	 */
	public void updateApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		update("apTransferFileErrDAO.updateApTransferFileErr", vo);
	}

	/**
	 * 이체파일 오류을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileErrVO
	 * @exception Exception
	 */
	public void deleteApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		delete("apTransferFileErrDAO.deleteApTransferFileErr", vo);
	}

	/**
	 * 이체파일 오류을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileErrVO
	 * @return 조회한 이체파일 오류
	 * @exception Exception
	 */
	public ApTransferFileErrVO selectApTransferFileErr(ApTransferFileErrVO vo) throws Exception {
		return (ApTransferFileErrVO) selectOne("apTransferFileErrDAO.selectApTransferFileErr", vo);
	}

	/**
	 * 이체파일 오류 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 목록
	 * @exception Exception
	 */
	public List<?> selectApTransferFileErrList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apTransferFileErrDAO.selectApTransferFileErrList", searchVO);
	}

	/**
	 * 이체파일 오류 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 오류 총 갯수
	 * @exception
	 */
	public int selectApTransferFileErrListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apTransferFileErrDAO.selectApTransferFileErrListTotCnt", searchVO);
	}

}
