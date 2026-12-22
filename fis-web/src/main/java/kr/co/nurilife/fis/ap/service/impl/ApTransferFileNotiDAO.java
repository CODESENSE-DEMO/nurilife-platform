package kr.co.nurilife.fis.ap.service.impl;

import java.util.List;

import kr.co.nurilife.fis.ap.service.ApTransferFileNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : ApTransferFileNotiDAO.java
 * @Description : 이체파일 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2012.04.03     한승우         최초생성
 * @ 2020.02.03     임재현         CSR-2020-0064 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 회계·결산시스템 개발팀 (한승우)
 * @since 2012.04.03
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("apTransferFileNotiDAO")
public class ApTransferFileNotiDAO extends EgovAbstractMapper {

	/**
	 * 이체파일 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 ApTransferFileNotiVO
	 * @exception Exception
	 */
	public void insertApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		insert("apTransferFileNotiDAO.insertApTransferFileNoti", vo);
	}

	/**
	 * 이체파일 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 ApTransferFileNotiVO
	 * @exception Exception
	 */
	public void updateApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		update("apTransferFileNotiDAO.updateApTransferFileNoti", vo);
	}

	/**
	 * 이체파일 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 ApTransferFileNotiVO
	 * @exception Exception
	 */
	public void deleteApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		delete("apTransferFileNotiDAO.deleteApTransferFileNoti", vo);
	}

	/**
	 * 이체파일 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 ApTransferFileNotiVO
	 * @return 조회한 이체파일 통지
	 * @exception Exception
	 */
	public ApTransferFileNotiVO selectApTransferFileNoti(ApTransferFileNotiVO vo) throws Exception {
		return (ApTransferFileNotiVO) selectOne("apTransferFileNotiDAO.selectApTransferFileNoti", vo);
	}

	/**
	 * 이체파일 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 목록
	 * @exception Exception
	 */
	public List<?> selectApTransferFileNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("apTransferFileNotiDAO.selectApTransferFileNotiList", searchVO);
	}

	/**
	 * 이체파일 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 이체파일 통지 총 갯수
	 * @exception
	 */
	public int selectApTransferFileNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("apTransferFileNotiDAO.selectApTransferFileNotiListTotCnt", searchVO);
	}

}
