package kr.co.nurilife.sfa.pf.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.pf.service.PfTargetVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : PfTargetMapper.java
 * @Description : 영업목표 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.14     신미경         최초생성
 * @ 2019.08.03     윤태식         CSR-2019-0690 차세대 전환 대응
 * @ 2019.12.21     최동욱         CSR-2019-0395 화면 항목 변경
 * @ 2021.01.17     정수진         CSR-2021-0009 개인정보 마스킹 적용
 *
 * @author 누리생명 영업지원시스템 개발팀 (신미경)
 * @since 2015.07.14
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("pfTargetMapper")
public interface PfTargetMapper {

	/** 영업목표 등록 */
	void registPfTarget(PfTargetVO vo) throws Exception;

	/** 영업목표 수정 */
	void modifyPfTarget(PfTargetVO vo) throws Exception;

	/** 영업목표 삭제 */
	void removePfTarget(PfTargetVO vo) throws Exception;

	/** 영업목표 상세조회 */
	PfTargetVO retrievePfTarget(PfTargetVO vo) throws Exception;

	/** 영업목표 목록조회 */
	List<?> retrievePfTargetList(CmmDefaultVO searchVO) throws Exception;

	/** 영업목표 목록 건수 */
	int retrievePfTargetListCnt(CmmDefaultVO searchVO);

}
