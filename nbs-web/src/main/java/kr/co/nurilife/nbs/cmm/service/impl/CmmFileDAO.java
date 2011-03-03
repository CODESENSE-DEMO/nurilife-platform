package kr.co.nurilife.nbs.cmm.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.cmm.service.CmmFileVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CmmFileDAO.java
 * @Description : 첨부파일에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.07     박지영         최초생성
 * @ 2014.10.08     서준호         CSR-2014-0753 예외처리 보완
 * @ 2016.05.15     김성훈         CSR-2016-0702 신규 상품 대응
 * @ 2016.10.19     신미경         CSR-2016-0619 정렬순서 변경
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("cmmFileDAO")
public class CmmFileDAO extends EgovAbstractMapper {

	/**
	 * 첨부파일을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CmmFileVO
	 * @exception Exception
	 */
	public void insertCmmFile(CmmFileVO vo) throws Exception {
		insert("cmmFileDAO.insertCmmFile", vo);
	}

	/**
	 * 첨부파일을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CmmFileVO
	 * @exception Exception
	 */
	public void updateCmmFile(CmmFileVO vo) throws Exception {
		update("cmmFileDAO.updateCmmFile", vo);
	}

	/**
	 * 첨부파일을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CmmFileVO
	 * @exception Exception
	 */
	public void deleteCmmFile(CmmFileVO vo) throws Exception {
		delete("cmmFileDAO.deleteCmmFile", vo);
	}

	/**
	 * 첨부파일을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CmmFileVO
	 * @return 조회한 첨부파일
	 * @exception Exception
	 */
	public CmmFileVO selectCmmFile(CmmFileVO vo) throws Exception {
		return (CmmFileVO) selectOne("cmmFileDAO.selectCmmFile", vo);
	}

	/**
	 * 첨부파일 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 목록
	 * @exception Exception
	 */
	public List<?> selectCmmFileList(CmmDefaultVO searchVO) throws Exception {
		return selectList("cmmFileDAO.selectCmmFileList", searchVO);
	}

	/**
	 * 첨부파일 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 첨부파일 총 갯수
	 * @exception
	 */
	public int selectCmmFileListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("cmmFileDAO.selectCmmFileListTotCnt", searchVO);
	}

}
