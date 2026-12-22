package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyAutoTransferNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyAutoTransferNotiMapper.java
 * @Description : 자동이체신청 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     권혁진         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (권혁진)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyAutoTransferNotiMapper")
public interface PyAutoTransferNotiMapper {

	/** 자동이체신청 통지 등록 */
	void registPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/** 자동이체신청 통지 수정 */
	void modifyPyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/** 자동이체신청 통지 삭제 */
	void removePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/** 자동이체신청 통지 상세조회 */
	PyAutoTransferNotiVO retrievePyAutoTransferNoti(PyAutoTransferNotiVO vo) throws Exception;

	/** 자동이체신청 통지 목록조회 */
	List<?> retrievePyAutoTransferNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 자동이체신청 통지 목록 건수 */
	int retrievePyAutoTransferNotiListCnt(CmmDefaultVO searchVO);

}
