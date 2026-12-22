package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgAtchService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgAtchVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyContInfoChgAtchServiceImpl.java
 * @Description : 계약정보변경 첨부 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.27     조은비         최초생성
 *
 * @author 누리생명 고객포털 개발팀 (조은비)
 * @since 2018.03.27
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgAtchService")
public class MyContInfoChgAtchServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgAtchService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgAtchServiceImpl.class);

	/** MyContInfoChgAtchMapper */
	@Resource(name = "myContInfoChgAtchMapper")
	private MyContInfoChgAtchMapper myContInfoChgAtchMapper;

	/**
	 * 계약정보변경 첨부을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgAtchVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myContInfoChgAtchMapper.registMyContInfoChgAtch(vo);
		return vo.getChgReqNo();
	}

	/**
	 * 계약정보변경 첨부을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception {
		myContInfoChgAtchMapper.modifyMyContInfoChgAtch(vo);
	}

	/**
	 * 계약정보변경 첨부을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgAtchVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception {
		myContInfoChgAtchMapper.removeMyContInfoChgAtch(vo);
	}

	/**
	 * 계약정보변경 첨부을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgAtchVO
	 * @return 조회한 계약정보변경 첨부
	 * @exception Exception
	 */
	@Override
	public MyContInfoChgAtchVO retrieveMyContInfoChgAtch(MyContInfoChgAtchVO vo) throws Exception {
		MyContInfoChgAtchVO resultVO = myContInfoChgAtchMapper.retrieveMyContInfoChgAtch(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약정보변경 첨부 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 첨부 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyContInfoChgAtchList(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgAtchMapper.retrieveMyContInfoChgAtchList(searchVO);
	}

	/**
	 * 계약정보변경 첨부 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 첨부 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyContInfoChgAtchListCnt(CmmDefaultVO searchVO) {
		return myContInfoChgAtchMapper.retrieveMyContInfoChgAtchListCnt(searchVO);
	}

}
