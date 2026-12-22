package kr.co.nurilife.cpt.py.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.py.service.PyOnlinePayHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PyOnlinePayHistMapper.java
 * @Description : 온라인납입 변경이력 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.25     한승우         최초생성
 * @ 2021.06.24     윤태식         CSR-2021-0248 불필요 로그 정리
 * @ 2023.06.12     한승우         CSR-2023-0637 예외처리 보완
 * @ 2023.08.23     권혁진         CSR-2023-0193 금감원 지적사항 반영
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.25
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pyOnlinePayHistMapper")
public interface PyOnlinePayHistMapper {

	/** 온라인납입 변경이력 등록 */
	void registPyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/** 온라인납입 변경이력 수정 */
	void modifyPyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/** 온라인납입 변경이력 삭제 */
	void removePyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/** 온라인납입 변경이력 상세조회 */
	PyOnlinePayHistVO retrievePyOnlinePayHist(PyOnlinePayHistVO vo) throws Exception;

	/** 온라인납입 변경이력 목록조회 */
	List<?> retrievePyOnlinePayHistList(CmmDefaultVO searchVO) throws Exception;

	/** 온라인납입 변경이력 목록 건수 */
	int retrievePyOnlinePayHistListCnt(CmmDefaultVO searchVO);

}
