package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApTransferFileReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApTransferFileReconDAO.java
 * @Description : 이체파일 대사에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.02     황보람         최초생성
 * @ 2020.03.01     박지영         CSR-2020-0153 운영 오류 수정
 *
 * @author 누리생명 회계·결산시스템 개발팀 (황보람)
 * @since 2012.04.02
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apTransferFileReconDAO")
public class ApTransferFileReconDAO extends EgovAbstractMapper {

	/**
	 * 이체파일 대사을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileReconVO
	 * @exception Exception
	 */
	public void insertApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		insert("apTransferFileReconDAO.insertApTransferFileRecon", vo);
	}

	/**
	 * 이체파일 대사을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileReconVO
	 * @exception Exception
	 */
	public void updateApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		update("apTransferFileReconDAO.updateApTransferFileRecon", vo);
	}

	/**
	 * 이체파일 대사을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileReconVO
	 * @exception Exception
	 */
	public void deleteApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		delete("apTransferFileReconDAO.deleteApTransferFileRecon", vo);
	}

	/**
	 * 이체파일 대사을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileReconVO
	 * @return 조회한 이체파일 대사
	 * @exception Exception
	 */
	public ApTransferFileReconVO selectApTransferFileRecon(ApTransferFileReconVO vo) throws Exception {
		return (ApTransferFileReconVO) selectOne("apTransferFileReconDAO.selectApTransferFileRecon", vo);
	}

	/**
	 * 이체파일 대사 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 목록
	 * @exception Exception
	 */
	public List<?> selectApTransferFileReconList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apTransferFileReconDAO.selectApTransferFileReconList", searchVO);
	}

	/**
	 * 이체파일 대사 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 대사 총 갯수
	 * @exception
	 */
	public int selectApTransferFileReconListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apTransferFileReconDAO.selectApTransferFileReconListTotCnt", searchVO);
	}

}
