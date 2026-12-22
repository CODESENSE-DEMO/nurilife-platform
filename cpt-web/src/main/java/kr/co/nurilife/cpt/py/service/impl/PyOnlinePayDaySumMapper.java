package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyOnlinePayDaySumVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyOnlinePayDaySumMapper.java
 * @Description : 온라인납입 일집계 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.10     김성훈         최초생성
 * @ 2020.05.06     박지영         CSR-2020-0597 컬럼 추가에 따른 수정
 * @ 2020.09.05     장혜린         CSR-2020-0467 상품 개정 반영
 * @ 2021.03.08     장혜린         CSR-2021-0015 페이징 오류 수정
 * @ 2023.02.05     조은비         CSR-2023-0148 운영 오류 수정
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.10
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyOnlinePayDaySumMapper")
public interface PyOnlinePayDaySumMapper {

	/** 온라인납입 일집계 등록 */
	void registPyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception;

	/** 온라인납입 일집계 수정 */
	void modifyPyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception;

	/** 온라인납입 일집계 삭제 */
	void removePyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception;

	/** 온라인납입 일집계 상세조회 */
	PyOnlinePayDaySumVO retrievePyOnlinePayDaySum(PyOnlinePayDaySumVO vo) throws Exception;

	/** 온라인납입 일집계 목록조회 */
	List<?> retrievePyOnlinePayDaySumList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인납입 일집계 목록 건수 */
	int retrievePyOnlinePayDaySumListCnt(CmmDefaultVO searchVO);

}
