package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScOtpIssueDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScOtpIssueDaySumMapper.java
 * @Description : 인증번호발급 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.05     권혁진         최초생성
 * @ 2019.12.18     김성훈         CSR-2019-0096 화면 항목 변경
 * @ 2022.04.05     김성훈         CSR-2022-0529 페이징 오류 수정
 * @ 2022.08.06     한승우         CSR-2022-0649 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.05
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scOtpIssueDaySumMapper")
public interface ScOtpIssueDaySumMapper {

	/** 인증번호발급 일집계 등록 */
	void registScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception;

	/** 인증번호발급 일집계 수정 */
	void modifyScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception;

	/** 인증번호발급 일집계 삭제 */
	void removeScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception;

	/** 인증번호발급 일집계 상세조회 */
	ScOtpIssueDaySumVO retrieveScOtpIssueDaySum(ScOtpIssueDaySumVO vo) throws Exception;

	/** 인증번호발급 일집계 목록조회 */
	List<?> retrieveScOtpIssueDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 인증번호발급 일집계 목록 건수 */
	int retrieveScOtpIssueDaySumListCnt(CmmDefaultVO searchVO);

}
