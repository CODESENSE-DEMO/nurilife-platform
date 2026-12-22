package kr.co.nurilife.ccs.ct.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.ct.service.CtJobRequestNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : CtJobRequestNotiDAO.java
 * @Description : 업무의뢰 통지에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     임재현         최초생성
 * @ 2018.09.08     서준호         CSR-2018-0825 조회조건 추가
 * @ 2021.06.17     김성훈         CSR-2021-0023 페이징 오류 수정
 * @ 2023.05.20     권혁진         CSR-2023-0511 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 콜센터시스템 개발팀 (임재현)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("ctJobRequestNotiDAO")
public class CtJobRequestNotiDAO extends EgovAbstractMapper {

	/**
	 * 업무의뢰 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 CtJobRequestNotiVO
	 * @exception Exception
	 */
	public void insertCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		insert("ctJobRequestNotiDAO.insertCtJobRequestNoti", vo);
	}

	/**
	 * 업무의뢰 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 CtJobRequestNotiVO
	 * @exception Exception
	 */
	public void updateCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		update("ctJobRequestNotiDAO.updateCtJobRequestNoti", vo);
	}

	/**
	 * 업무의뢰 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 CtJobRequestNotiVO
	 * @exception Exception
	 */
	public void deleteCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		delete("ctJobRequestNotiDAO.deleteCtJobRequestNoti", vo);
	}

	/**
	 * 업무의뢰 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 CtJobRequestNotiVO
	 * @return 조회한 업무의뢰 통지
	 * @exception Exception
	 */
	public CtJobRequestNotiVO selectCtJobRequestNoti(CtJobRequestNotiVO vo) throws Exception {
		return (CtJobRequestNotiVO) selectOne("ctJobRequestNotiDAO.selectCtJobRequestNoti", vo);
	}

	/**
	 * 업무의뢰 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 목록
	 * @exception Exception
	 */
	public List<?> selectCtJobRequestNotiList(CmmDefaultVO searchVO) throws Exception {
		return selectList("ctJobRequestNotiDAO.selectCtJobRequestNotiList", searchVO);
	}

	/**
	 * 업무의뢰 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 업무의뢰 통지 총 갯수
	 * @exception
	 */
	public int selectCtJobRequestNotiListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("ctJobRequestNotiDAO.selectCtJobRequestNotiListTotCnt", searchVO);
	}

}
