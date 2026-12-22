package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcScheduleHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleHistMapper.java
 * @Description : 영업일정 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.20     임재현         최초생성
 * @ 2017.02.15     한승우         CSR-2017-0331 페이징 오류 수정
 * @ 2021.12.15     조은비         CSR-2021-0152 차세대 전환 대응
 * @ 2022.10.19     장혜린         CSR-2022-0443 금감원 지적사항 반영
 *
 * @author 누리생명 영업지원시스템 개발팀 (임재현)
 * @since 2015.07.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleHistMapper")
public interface AcScheduleHistMapper {

	/** 영업일정 변경이력 등록 */
	void registAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/** 영업일정 변경이력 수정 */
	void modifyAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/** 영업일정 변경이력 삭제 */
	void removeAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/** 영업일정 변경이력 상세조회 */
	AcScheduleHistVO retrieveAcScheduleHist(AcScheduleHistVO vo) throws Exception;

	/** 영업일정 변경이력 목록조회 */
	List<?> retrieveAcScheduleHistList(CmmDefaultVO searchVO) throws Exception;

	/** 영업일정 변경이력 목록 건수 */
	int retrieveAcScheduleHistListCnt(CmmDefaultVO searchVO);

}
