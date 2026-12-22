package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmDismissVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissMapper.java
 * @Description : 해촉 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.10     박지영         최초생성
 * @ 2019.08.15     권혁진         CSR-2019-0367 금감원 지적사항 반영
 * @ 2020.08.03     황보람         CSR-2020-0160 개인정보 마스킹 적용
 * @ 2021.06.06     서준호         CSR-2021-0899 컬럼 추가에 따른 수정
 *
 * @author 누리생명 영업지원시스템 개발팀 (박지영)
 * @since 2015.07.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissMapper")
public interface RmDismissMapper {

	/** 해촉 등록 */
	void registRmDismiss(RmDismissVO vo) throws Exception;

	/** 해촉 수정 */
	void modifyRmDismiss(RmDismissVO vo) throws Exception;

	/** 해촉 삭제 */
	void removeRmDismiss(RmDismissVO vo) throws Exception;

	/** 해촉 상세조회 */
	RmDismissVO retrieveRmDismiss(RmDismissVO vo) throws Exception;

	/** 해촉 목록조회 */
	List<?> retrieveRmDismissList(CmmDefaultVO searchVO) throws Exception;

	/** 해촉 목록 건수 */
	int retrieveRmDismissListCnt(CmmDefaultVO searchVO);

}
