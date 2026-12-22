package kr.co.nurilife.sfa.ac.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.ac.service.AcScheduleDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : AcScheduleDaySumMapper.java
 * @Description : 영업일정 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.11     한승우         최초생성
 * @ 2018.01.22     한승우         CSR-2018-0422 신규 상품 대응
 * @ 2021.07.20     신미경         CSR-2021-0806 페이징 오류 수정
 * @ 2021.10.25     장혜린         CSR-2021-0317 차세대 전환 대응
 * @ 2022.11.01     윤태식         CSR-2022-0467 예외처리 보완
 *
 * @author 누리생명 영업지원시스템 개발팀 (한승우)
 * @since 2015.07.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("acScheduleDaySumMapper")
public interface AcScheduleDaySumMapper {

	/** 영업일정 일집계 등록 */
	void registAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/** 영업일정 일집계 수정 */
	void modifyAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/** 영업일정 일집계 삭제 */
	void removeAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/** 영업일정 일집계 상세조회 */
	AcScheduleDaySumVO retrieveAcScheduleDaySum(AcScheduleDaySumVO vo) throws Exception;

	/** 영업일정 일집계 목록조회 */
	List<?> retrieveAcScheduleDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 영업일정 일집계 목록 건수 */
	int retrieveAcScheduleDaySumListCnt(CmmDefaultVO searchVO);

}
