package kr.co.nurilife.sfa.rm.service.impl;

import java.util.List;

import kr.co.nurilife.sfa.rm.service.RmDismissReconVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : RmDismissReconMapper.java
 * @Description : 해촉 대사 Mapper 인터페이스
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2015.07.23     서준호         최초생성
 * @ 2018.01.19     조은비         CSR-2018-0821 조회조건 추가
 * @ 2020.06.07     최동욱         CSR-2020-0431 운영 오류 수정
 * @ 2021.02.23     오지은         CSR-2021-0223 신규 상품 대응
 *
 * @author 누리생명 영업지원시스템 개발팀 (서준호)
 * @since 2015.07.23
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Mapper("rmDismissReconMapper")
public interface RmDismissReconMapper {

	/** 해촉 대사 등록 */
	void registRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/** 해촉 대사 수정 */
	void modifyRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/** 해촉 대사 삭제 */
	void removeRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/** 해촉 대사 상세조회 */
	RmDismissReconVO retrieveRmDismissRecon(RmDismissReconVO vo) throws Exception;

	/** 해촉 대사 목록조회 */
	List<?> retrieveRmDismissReconList(CmmDefaultVO searchVO) throws Exception;

	/** 해촉 대사 목록 건수 */
	int retrieveRmDismissReconListCnt(CmmDefaultVO searchVO);

}
