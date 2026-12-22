package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyRefundNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyRefundNotiMapper.java
 * @Description : 환급금지급 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.28     황보람         최초생성
 * @ 2022.07.06     최동욱         CSR-2022-0787 운영 오류 수정
 * @ 2023.11.20     서준호         CSR-2023-0760 정렬순서 변경
 *
 * @author 누리생명 고객포털 개발팀 (황보람)
 * @since 2018.03.28
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyRefundNotiMapper")
public interface PyRefundNotiMapper {

	/** 환급금지급 통지 등록 */
	void registPyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/** 환급금지급 통지 수정 */
	void modifyPyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/** 환급금지급 통지 삭제 */
	void removePyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/** 환급금지급 통지 상세조회 */
	PyRefundNotiVO retrievePyRefundNoti(PyRefundNotiVO vo) throws Exception;

	/** 환급금지급 통지 목록조회 */
	List<?> retrievePyRefundNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 환급금지급 통지 목록 건수 */
	int retrievePyRefundNotiListCnt(CmmDefaultVO searchVO);

}
