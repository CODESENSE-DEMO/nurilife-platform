package kr.co.nurilife.nbs.uw.service.impl;

import java.util.List;

import kr.co.nurilife.nbs.uw.service.UwExclusionVO;
import kr.co.nurilife.nbs.cmm.service.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : UwExclusionDAO.java
 * @Description : 부담보에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2011.03.08     박지영         최초생성
 * @ 2013.04.15     최동욱         CSR-2013-0481 금감원 지적사항 반영
 * @ 2016.07.19     김성훈         CSR-2016-0592 페이징 오류 수정
 * @ 2019.02.28     강민호         CSR-2019-0209 성능 개선(인덱스 힌트 추가)
 * @ 2023.02.26     한승우         CSR-2023-0575 불필요 로그 정리
 *
 * @author 누리생명 신계약시스템 구축 TF (박지영)
 * @since 2011.03.08
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("uwExclusionDAO")
public class UwExclusionDAO extends EgovAbstractMapper {

	/**
	 * 부담보을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 UwExclusionVO
	 * @exception Exception
	 */
	public void insertUwExclusion(UwExclusionVO vo) throws Exception {
		insert("uwExclusionDAO.insertUwExclusion", vo);
	}

	/**
	 * 부담보을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 UwExclusionVO
	 * @exception Exception
	 */
	public void updateUwExclusion(UwExclusionVO vo) throws Exception {
		update("uwExclusionDAO.updateUwExclusion", vo);
	}

	/**
	 * 부담보을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 UwExclusionVO
	 * @exception Exception
	 */
	public void deleteUwExclusion(UwExclusionVO vo) throws Exception {
		delete("uwExclusionDAO.deleteUwExclusion", vo);
	}

	/**
	 * 부담보을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 UwExclusionVO
	 * @return 조회한 부담보
	 * @exception Exception
	 */
	public UwExclusionVO selectUwExclusion(UwExclusionVO vo) throws Exception {
		return (UwExclusionVO) selectOne("uwExclusionDAO.selectUwExclusion", vo);
	}

	/**
	 * 부담보 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 목록
	 * @exception Exception
	 */
	public List<?> selectUwExclusionList(CmmDefaultVO searchVO) throws Exception {
		return selectList("uwExclusionDAO.selectUwExclusionList", searchVO);
	}

	/**
	 * 부담보 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 부담보 총 갯수
	 * @exception
	 */
	public int selectUwExclusionListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("uwExclusionDAO.selectUwExclusionListTotCnt", searchVO);
	}

}
