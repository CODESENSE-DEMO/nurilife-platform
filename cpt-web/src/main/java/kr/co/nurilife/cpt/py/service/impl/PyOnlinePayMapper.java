package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyOnlinePayVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyOnlinePayMapper.java
 * @Description : 온라인납입 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     황보람         최초생성
 * @ 2020.01.11     이정민         CSR-2020-0152 정렬순서 변경
 * @ 2020.10.14     박지영         CSR-2020-0475 권한 체크 추가
 * @ 2021.04.02     황보람         CSR-2021-0724 차세대 전환 대응
 * @ 2022.09.24     장혜린         CSR-2022-0391 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyOnlinePayMapper")
public interface PyOnlinePayMapper {

	/** 온라인납입 등록 */
	void registPyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/** 온라인납입 수정 */
	void modifyPyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/** 온라인납입 삭제 */
	void removePyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/** 온라인납입 상세조회 */
	PyOnlinePayVO retrievePyOnlinePay(PyOnlinePayVO vo) throws Exception;

	/** 온라인납입 목록조회 */
	List<?> retrievePyOnlinePayList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인납입 목록 건수 */
	int retrievePyOnlinePayListCnt(CmmDefaultVO searchVO);

}
