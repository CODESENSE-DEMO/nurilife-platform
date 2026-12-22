package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import kr.co.nurilife.cpt.my.service.MyContInfoChgAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : MyContInfoChgAtchMapper.java
 * @Description : 계약정보변경 첨부 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.11     김성훈         최초생성
 * @ 2019.01.26     정수진         CSR-2019-0183 정렬순서 변경
 * @ 2019.08.14     신미경         CSR-2019-0181 신규 상품 대응
 * @ 2019.12.06     박지영         CSR-2019-0041 정렬순서 변경
 * @ 2020.10.25     한승우         CSR-2020-0292 개인정보 마스킹 적용
 *
 * @author 누리생명 고객포털 개발팀 (김성훈)
 * @since 2018.03.11
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("myContInfoChgAtchMapper")
public interface MyContInfoChgAtchMapper {

	/** 계약정보변경 첨부 등록 */
	void registMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/** 계약정보변경 첨부 수정 */
	void modifyMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/** 계약정보변경 첨부 삭제 */
	void removeMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/** 계약정보변경 첨부 상세조회 */
	MyContInfoChgAtchVO retrieveMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception;

	/** 계약정보변경 첨부 목록조회 */
	List<?> retrieveMyContInfoChgAtchList(CmmDefaultVO searchVO) throws Exception;

	/** 계약정보변경 첨부 목록 건수 */
	int retrieveMyContInfoChgAtchListCnt(CmmDefaultVO searchVO);

}
