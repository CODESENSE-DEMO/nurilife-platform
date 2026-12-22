package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyOnlinePayErrVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyOnlinePayErrMapper.java
 * @Description : 온라인납입 오류 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.21     한승우         최초생성
 * @ 2019.09.17     윤태식         CSR-2019-0780 상품 개정 반영
 * @ 2024.12.18     김성훈         CSR-2024-0405 성능 개선(인덱스 힌트 추가)
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.21
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyOnlinePayErrMapper")
public interface PyOnlinePayErrMapper {

	/** 온라인납입 오류 등록 */
	void registPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/** 온라인납입 오류 수정 */
	void modifyPyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/** 온라인납입 오류 삭제 */
	void removePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/** 온라인납입 오류 상세조회 */
	PyOnlinePayErrVO retrievePyOnlinePayErr(PyOnlinePayErrVO vo) throws Exception;

	/** 온라인납입 오류 목록조회 */
	List<?> retrievePyOnlinePayErrList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인납입 오류 목록 건수 */
	int retrievePyOnlinePayErrListCnt(CmmDefaultVO searchVO);

}
