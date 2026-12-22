package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyOnlinePayReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyOnlinePayReconMapper.java
 * @Description : 온라인납입 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     최동욱         최초생성
 * @ 2019.10.19     신미경         CSR-2019-0165 금감원 지적사항 반영
 * @ 2020.10.21     임재현         CSR-2020-0471 정렬순서 변경
 * @ 2022.05.08     오지은         CSR-2022-0145 개인정보 마스킹 적용
 * @ 2023.07.14     이정민         CSR-2023-0845 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (최동욱)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyOnlinePayReconMapper")
public interface PyOnlinePayReconMapper {

	/** 온라인납입 대사 등록 */
	void registPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/** 온라인납입 대사 수정 */
	void modifyPyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/** 온라인납입 대사 삭제 */
	void removePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/** 온라인납입 대사 상세조회 */
	PyOnlinePayReconVO retrievePyOnlinePayRecon(PyOnlinePayReconVO vo) throws Exception;

	/** 온라인납입 대사 목록조회 */
	List<?> retrievePyOnlinePayReconList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인납입 대사 목록 건수 */
	int retrievePyOnlinePayReconListCnt(CmmDefaultVO searchVO);

}
