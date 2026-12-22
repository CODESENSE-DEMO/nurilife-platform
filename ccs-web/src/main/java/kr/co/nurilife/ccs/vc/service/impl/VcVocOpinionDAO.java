package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.springframework.stereotype.Repository;

import egovframework.rte.psl.dataaccess.EgovAbstractMapper;

/**
 * @Class Name : VcVocOpinionDAO.java
 * @Description : 고객의소리에 관한 데이터처리 DAO 클래스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.06     박지영         최초생성
 * @ 2016.01.18     김성훈         CSR-2016-0011 차세대 전환 대응
 * @ 2021.02.05     장혜린         CSR-2021-0159 검색조건 기본값 변경
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.06
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Repository("vcVocOpinionDAO")
public class VcVocOpinionDAO extends EgovAbstractMapper {

	/**
	 * 고객의소리을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionVO
	 * @exception Exception
	 */
	public void insertVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		insert("vcVocOpinionDAO.insertVcVocOpinion", vo);
	}

	/**
	 * 고객의소리을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionVO
	 * @exception Exception
	 */
	public void updateVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		update("vcVocOpinionDAO.updateVcVocOpinion", vo);
	}

	/**
	 * 고객의소리을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionVO
	 * @exception Exception
	 */
	public void deleteVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		delete("vcVocOpinionDAO.deleteVcVocOpinion", vo);
	}

	/**
	 * 고객의소리을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionVO
	 * @return 조회한 고객의소리
	 * @exception Exception
	 */
	public VcVocOpinionVO selectVcVocOpinion(VcVocOpinionVO vo) throws Exception {
		return (VcVocOpinionVO) selectOne("vcVocOpinionDAO.selectVcVocOpinion", vo);
	}

	/**
	 * 고객의소리 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 목록
	 * @exception Exception
	 */
	public List<?> selectVcVocOpinionList(CmmDefaultVO searchVO) throws Exception {
		return selectList("vcVocOpinionDAO.selectVcVocOpinionList", searchVO);
	}

	/**
	 * 고객의소리 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 총 갯수
	 * @exception
	 */
	public int selectVcVocOpinionListTotCnt(CmmDefaultVO searchVO) {
		return (Integer) selectOne("vcVocOpinionDAO.selectVcVocOpinionListTotCnt", searchVO);
	}

}
