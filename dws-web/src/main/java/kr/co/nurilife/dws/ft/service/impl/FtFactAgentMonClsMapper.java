package kr.co.nurilife.dws.ft.service.impl;

import java.util.List;

import kr.co.nurilife.dws.ft.service.FtFactAgentMonClsVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : FtFactAgentMonClsMapper.java
 * @Description : 설계사실적팩트 월마감 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2017.01.18     정수진         최초생성
 * @ 2018.10.05     정수진         CSR-2018-0633 불필요 로그 정리
 * @ 2021.06.24     강민호         CSR-2021-0338 불필요 로그 정리
 * @ 2023.04.25     정수진         CSR-2023-0434 성능 개선(인덱스 힌트 추가)
 * @ 2023.09.19     오지은         CSR-2023-0095 차세대 전환 대응
 *
 * @author 누리생명 정보계시스템 개발팀 (정수진)
 * @since 2017.01.18
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("ftFactAgentMonClsMapper")
public interface FtFactAgentMonClsMapper {

	/** 설계사실적팩트 월마감 등록 */
	void registFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/** 설계사실적팩트 월마감 수정 */
	void modifyFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/** 설계사실적팩트 월마감 삭제 */
	void removeFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/** 설계사실적팩트 월마감 상세조회 */
	FtFactAgentMonClsVO retrieveFtFactAgentMonCls(FtFactAgentMonClsVO vo) throws Exception;

	/** 설계사실적팩트 월마감 목록조회 */
	List<?> retrieveFtFactAgentMonClsList(CmmDefaultVO searchVO) throws Exception;

	/** 설계사실적팩트 월마감 목록 건수 */
	int retrieveFtFactAgentMonClsListCnt(CmmDefaultVO searchVO);

}
