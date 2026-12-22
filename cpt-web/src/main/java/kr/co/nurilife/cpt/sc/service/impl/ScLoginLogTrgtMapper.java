package kr.co.nurilife.cpt.sc.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.sc.service.ScLoginLogTrgtVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ScLoginLogTrgtMapper.java
 * @Description : 로그인기록 처리대상 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     정수진         최초생성
 * @ 2019.07.06     서준호         CSR-2019-0045 페이징 오류 수정
 * @ 2021.09.11     신미경         CSR-2021-0156 차세대 전환 대응
 * @ 2021.10.14     조은비         CSR-2021-0426 운영 오류 수정
 * @ 2023.07.22     서준호         CSR-2023-0837 권한 체크 추가
 *
 * @author 누리생명 고객포털 개발팀 (정수진)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("scLoginLogTrgtMapper")
public interface ScLoginLogTrgtMapper {

	/** 로그인기록 처리대상 등록 */
	void registScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/** 로그인기록 처리대상 수정 */
	void modifyScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/** 로그인기록 처리대상 삭제 */
	void removeScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/** 로그인기록 처리대상 상세조회 */
	ScLoginLogTrgtVO retrieveScLoginLogTrgt(ScLoginLogTrgtVO vo) throws Exception;

	/** 로그인기록 처리대상 목록조회 */
	List<?> retrieveScLoginLogTrgtList(CmmDefaultVO searchVO) throws Exception;

	/** 로그인기록 처리대상 목록 건수 */
	int retrieveScLoginLogTrgtListCnt(CmmDefaultVO searchVO);

}
