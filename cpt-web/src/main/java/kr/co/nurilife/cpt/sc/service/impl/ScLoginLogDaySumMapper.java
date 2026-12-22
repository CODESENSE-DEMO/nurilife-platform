package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScLoginLogDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScLoginLogDaySumMapper.java
 * @Description : 로그인기록 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.07     한승우         최초생성
 * @ 2022.06.03     한승우         CSR-2022-0112 상품 개정 반영
 * @ 2023.02.16     신미경         CSR-2023-0663 개인정보 마스킹 적용
 * @ 2023.04.27     오지은         CSR-2023-0306 성능 개선(인덱스 힌트 추가)
 * @ 2023.10.01     서준호         CSR-2023-0566 페이징 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.07
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scLoginLogDaySumMapper")
public interface ScLoginLogDaySumMapper {

	/** 로그인기록 일집계 등록 */
	void registScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/** 로그인기록 일집계 수정 */
	void modifyScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/** 로그인기록 일집계 삭제 */
	void removeScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/** 로그인기록 일집계 상세조회 */
	ScLoginLogDaySumVO retrieveScLoginLogDaySum(ScLoginLogDaySumVO vo) throws Exception;

	/** 로그인기록 일집계 목록조회 */
	List<?> retrieveScLoginLogDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 로그인기록 일집계 목록 건수 */
	int retrieveScLoginLogDaySumListCnt(CmmDefaultVO searchVO);

}
