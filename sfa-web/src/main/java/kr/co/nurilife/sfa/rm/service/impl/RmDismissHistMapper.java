package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmDismissHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissHistMapper.java
 * @Description : 해촉 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.27     한승우         최초생성
 * @ 2017.01.12     서준호         CSR-2017-0173 권한 체크 추가
 * @ 2017.11.06     황보람         CSR-2017-0396 운영 오류 수정
 * @ 2018.11.04     오지은         CSR-2018-0521 예외처리 보완
 * @ 2022.03.20     임재현         CSR-2022-0024 정렬순서 변경
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissHistMapper")
public interface RmDismissHistMapper {

	/** 해촉 변경이력 등록 */
	void registRmDismissHist(RmDismissHistVO vo) throws Exception;

	/** 해촉 변경이력 수정 */
	void modifyRmDismissHist(RmDismissHistVO vo) throws Exception;

	/** 해촉 변경이력 삭제 */
	void removeRmDismissHist(RmDismissHistVO vo) throws Exception;

	/** 해촉 변경이력 상세조회 */
	RmDismissHistVO retrieveRmDismissHist(RmDismissHistVO vo) throws Exception;

	/** 해촉 변경이력 목록조회 */
	List<?> retrieveRmDismissHistList(CmmDefaultVO searchVO) throws Exception;

	/** 해촉 변경이력 목록 건수 */
	int retrieveRmDismissHistListCnt(CmmDefaultVO searchVO);

}
