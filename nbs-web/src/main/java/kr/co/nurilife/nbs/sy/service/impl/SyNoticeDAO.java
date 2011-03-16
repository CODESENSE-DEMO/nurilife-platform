package kr.co.nurilife.nbs.sy.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.sy.service.SyNoticeVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : SyNoticeDAO.java
 * @Description : 공지사항에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.26     최동욱         최초생성
 * @ 2017.03.16     한승우         CSR-2017-0182 개인정보 마스킹 적용
 * @ 2019.11.28     서준호         CSR-2019-0785 신규 상품 대응
 *
 * @author 누리생명 신계약시스템 구축 TF (최동욱)
 * @since 2011.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("syNoticeDAO")
public class SyNoticeDAO extends EgovAbstractMapper {

	/**
	 * 공지사항을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 SyNoticeVO
	 * @exception Exception
	 */
	public void insertSyNotice(SyNoticeVO vo) throws Exception {
		insert("syNoticeDAO.insertSyNotice", vo);
	}

	/**
	 * 공지사항을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 SyNoticeVO
	 * @exception Exception
	 */
	public void updateSyNotice(SyNoticeVO vo) throws Exception {
		update("syNoticeDAO.updateSyNotice", vo);
	}

	/**
	 * 공지사항을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 SyNoticeVO
	 * @exception Exception
	 */
	public void deleteSyNotice(SyNoticeVO vo) throws Exception {
		delete("syNoticeDAO.deleteSyNotice", vo);
	}

	/**
	 * 공지사항을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 SyNoticeVO
	 * @return 조회한 공지사항
	 * @exception Exception
	 */
	public SyNoticeVO selectSyNotice(SyNoticeVO vo) throws Exception {
		return (SyNoticeVO) selectOne("syNoticeDAO.selectSyNotice", vo);
	}

	/**
	 * 공지사항 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 목록
	 * @exception Exception
	 */
	public List<?> selectSyNoticeList(CmmDefaultVO searchVO) throws Exception {
		return selectList("syNoticeDAO.selectSyNoticeList", searchVO);
	}

	/**
	 * 공지사항 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 공지사항 총 갯수
	 * @exception
	 */
	public int selectSyNoticeListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("syNoticeDAO.selectSyNoticeListTotCnt", searchVO);
	}

}
