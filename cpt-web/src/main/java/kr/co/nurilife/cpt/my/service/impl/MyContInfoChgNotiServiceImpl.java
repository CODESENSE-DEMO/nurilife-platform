package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MyContInfoChgNotiServiceImpl.java
 * @Description : 계약정보변경 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.24     윤태식         최초생성
 * @ 2019.08.19     김성훈         CSR-2019-0695 운영 오류 수정
 * @ 2021.02.01     신미경         CSR-2021-0488 페이징 오류 수정
 * @ 2023.05.14     최동욱         CSR-2023-0086 개인정보 마스킹 적용
 * @ 2024.10.18     권혁진         CSR-2024-0080 상품 개정 반영
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.24
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgNotiService")
public class MyContInfoChgNotiServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgNotiServiceImpl.class);

	/** MyContInfoChgNotiMapper */
	@Resource(name = "myContInfoChgNotiMapper")
	private MyContInfoChgNotiMapper myContInfoChgNotiMapper;

	/**
	 * 계약정보변경 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		myContInfoChgNotiMapper.registMyContInfoChgNoti(vo);
		return vo.getChgReqNo();
	}

	/**
	 * 계약정보변경 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception {
		myContInfoChgNotiMapper.modifyMyContInfoChgNoti(vo);
	}

	/**
	 * 계약정보변경 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception {
		myContInfoChgNotiMapper.removeMyContInfoChgNoti(vo);
	}

	/**
	 * 계약정보변경 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgNotiVO
	 * @return 조회한 계약정보변경 통지
	 * @exception Exception
	 */
	@Override
	public MyContInfoChgNotiVO retrieveMyContInfoChgNoti(MyContInfoChgNotiVO vo) throws Exception {
		MyContInfoChgNotiVO resultVO = myContInfoChgNotiMapper.retrieveMyContInfoChgNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약정보변경 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyContInfoChgNotiList(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgNotiMapper.retrieveMyContInfoChgNotiList(searchVO);
	}

	/**
	 * 계약정보변경 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyContInfoChgNotiListCnt(CmmDefaultVO searchVO) {
		return myContInfoChgNotiMapper.retrieveMyContInfoChgNotiListCnt(searchVO);
	}

}
