package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgCrctVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyContInfoChgCrctServiceImpl.java
 * @Description : 계약정보변경 정정 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.26     신미경         최초생성
 * @ 2020.11.11     오지은         CSR-2020-0396 페이징 오류 수정
 * @ 2022.11.17     김성훈         CSR-2022-0258 신규 상품 대응
 * @ 2023.02.14     최동욱         CSR-2023-0691 페이징 오류 수정
 * @ 2023.08.22     오지은         CSR-2023-0819 검색조건 기본값 변경
 *
 * @author 누리생명 고객포털 개발팀 (신미경)
 * @since 2018.03.26
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgCrctService")
public class MyContInfoChgCrctServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgCrctService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgCrctServiceImpl.class);

	/** MyContInfoChgCrctMapper */
	@Resource(name = "myContInfoChgCrctMapper")
	private MyContInfoChgCrctMapper myContInfoChgCrctMapper;

	/**
	 * 계약정보변경 정정을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgCrctVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myContInfoChgCrctMapper.registMyContInfoChgCrct(vo);
		return vo.getChgReqNo();
	}

	/**
	 * 계약정보변경 정정을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception {
		myContInfoChgCrctMapper.modifyMyContInfoChgCrct(vo);
	}

	/**
	 * 계약정보변경 정정을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgCrctVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception {
		myContInfoChgCrctMapper.removeMyContInfoChgCrct(vo);
	}

	/**
	 * 계약정보변경 정정을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgCrctVO
	 * @return 조회한 계약정보변경 정정
	 * @exception Exception
	 */
	@Override
	public MyContInfoChgCrctVO retrieveMyContInfoChgCrct(MyContInfoChgCrctVO vo) throws Exception {
		MyContInfoChgCrctVO resultVO = myContInfoChgCrctMapper.retrieveMyContInfoChgCrct(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약정보변경 정정 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 정정 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyContInfoChgCrctList(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgCrctMapper.retrieveMyContInfoChgCrctList(searchVO);
	}

	/**
	 * 계약정보변경 정정 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 정정 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyContInfoChgCrctListCnt(CmmDefaultVO searchVO) {
		return myContInfoChgCrctMapper.retrieveMyContInfoChgCrctListCnt(searchVO);
	}

}
