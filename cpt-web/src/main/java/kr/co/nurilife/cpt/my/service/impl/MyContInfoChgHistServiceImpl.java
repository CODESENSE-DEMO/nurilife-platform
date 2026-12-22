package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgHistService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgHistVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyContInfoChgHistServiceImpl.java
 * @Description : 계약정보변경 변경이력 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.19     장혜린         최초생성
 * @ 2019.06.15     최동욱         CSR-2019-0871 차세대 전환 대응
 * @ 2019.08.10     임재현         CSR-2019-0487 운영 오류 수정
 * @ 2021.02.17     최동욱         CSR-2021-0340 운영 오류 수정
 * @ 2024.11.10     임재현         CSR-2024-0114 컬럼 추가에 따른 수정
 *
 * @author 누리생명 고객포털 개발팀 (장혜린)
 * @since 2018.03.19
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgHistService")
public class MyContInfoChgHistServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgHistService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgHistServiceImpl.class);

	/** MyContInfoChgHistMapper */
	@Resource(name = "myContInfoChgHistMapper")
	private MyContInfoChgHistMapper myContInfoChgHistMapper;

	/**
	 * 계약정보변경 변경이력을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgHistVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myContInfoChgHistMapper.registMyContInfoChgHist(vo);
		return vo.getChgReqNo();
	}

	/**
	 * 계약정보변경 변경이력을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception {
		myContInfoChgHistMapper.modifyMyContInfoChgHist(vo);
	}

	/**
	 * 계약정보변경 변경이력을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgHistVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception {
		myContInfoChgHistMapper.removeMyContInfoChgHist(vo);
	}

	/**
	 * 계약정보변경 변경이력을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgHistVO
	 * @return 조회한 계약정보변경 변경이력
	 * @exception Exception
	 */
	@Override
	public MyContInfoChgHistVO retrieveMyContInfoChgHist(MyContInfoChgHistVO vo) throws Exception {
		MyContInfoChgHistVO resultVO = myContInfoChgHistMapper.retrieveMyContInfoChgHist(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약정보변경 변경이력 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 변경이력 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyContInfoChgHistList(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgHistMapper.retrieveMyContInfoChgHistList(searchVO);
	}

	/**
	 * 계약정보변경 변경이력 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 변경이력 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyContInfoChgHistListCnt(CmmDefaultVO searchVO) {
		return myContInfoChgHistMapper.retrieveMyContInfoChgHistListCnt(searchVO);
	}

}
