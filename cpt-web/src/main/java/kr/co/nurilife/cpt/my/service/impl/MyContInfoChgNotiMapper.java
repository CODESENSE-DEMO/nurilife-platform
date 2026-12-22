package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgNotiMapper.java
 * @Description : 계약정보변경 통지 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.20     오지은         최초생성
 * @ 2020.01.04     이정민         CSR-2020-0543 차세대 전환 대응
 * @ 2021.09.11     조은비         CSR-2021-0619 운영 오류 수정
 * @ 2022.04.27     이정민         CSR-2022-0036 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (오지은)
 * @since 2018.03.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgNotiMapper")
public interface MyContInfoChgNotiMapper {

	/** 계약정보변경 통지 등록 */
	void registMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/** 계약정보변경 통지 수정 */
	void modifyMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/** 계약정보변경 통지 삭제 */
	void removeMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/** 계약정보변경 통지 상세조회 */
	MyContInfoChgNotiVO retrieveMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception;

	/** 계약정보변경 통지 목록조회 */
	List<?> retrieveMyContInfoChgNotiList(CmmDefaultVO searchVO) throws Exception;

	/** 계약정보변경 통지 목록 건수 */
	int retrieveMyContInfoChgNotiListCnt(CmmDefaultVO searchVO);

}
