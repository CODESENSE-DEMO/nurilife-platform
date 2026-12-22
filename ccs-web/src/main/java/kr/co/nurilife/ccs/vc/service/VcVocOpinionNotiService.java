package kr.co.nurilife.ccs.vc.service;

import java.util.List;

import kr.co.nurilife.common.vo.CmmDefaultVO;

/**
 * @Class Name : VcVocOpinionNotiService.java
 * @Description : 고객의소리 통지 Service Interface
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.13     김성훈         최초생성
 * @ 2016.03.02     한승우         CSR-2016-0791 신규 상품 대응
 * @ 2019.07.23     강민호         CSR-2019-0494 페이징 오류 수정
 * @ 2021.05.05     장혜린         CSR-2021-0562 예외처리 보완
 *
 * @author 누리생명 콜센터시스템 개발팀 (김성훈)
 * @since 2013.09.13
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
public interface VcVocOpinionNotiService {

	/**
	 * 고객의소리 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	String insertVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception;

	/**
	 * 고객의소리 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void updateVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception;

	/**
	 * 고객의소리 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	void deleteVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception;

	/**
	 * 고객의소리 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionNotiVO
	 * @return 조회한 고객의소리 통지
	 * @exception Exception
	 */
	VcVocOpinionNotiVO selectVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception;

	/**
	 * 고객의소리 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 통지 목록
	 * @exception Exception
	 */
	List<?> selectVcVocOpinionNotiList(CmmDefaultVO searchVO) throws Exception;

	/**
	 * 고객의소리 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 통지 총 갯수
	 * @exception
	 */
	int selectVcVocOpinionNotiListTotCnt(CmmDefaultVO searchVO);

}
