package kr.co.nurilife.cpt.my.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.my.service.MyContInfoChgService;
import kr.co.nurilife.cpt.my.service.MyContInfoChgVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.my.service.MyContInfoChgFlow;
import kr.co.nurilife.cpt.my.service.MyContInfoChgValidator;

/**
 * @Class Name : MyContInfoChgServiceImpl.java
 * @Description : 계약정보변경 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     윤태식         최초생성
 * @ 2019.12.20     박지영         CSR-2019-0276 차세대 전환 대응
 * @ 2024.07.06     김성훈         CSR-2024-0434 상품 개정 반영
 * @ 2024.08.19     한승우         CSR-2024-0641 차세대 전환 대응
 *
 * @author 누리생명 고객포털 개발팀 (윤태식)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("myContInfoChgService")
public class MyContInfoChgServiceImpl extends EgovAbstractServiceImpl implements MyContInfoChgService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MyContInfoChgServiceImpl.class);

	/** MyContInfoChgMapper */
	@Resource(name = "myContInfoChgMapper")
	private MyContInfoChgMapper myContInfoChgMapper;

	@Resource(name = "myContInfoChgProcMapper")
	private MyContInfoChgProcMapper myContInfoChgProcMapper;

	/**
	 * 계약정보변경을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MyContInfoChgVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMyContInfoChg(MyContInfoChgVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MyContInfoChgFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MyContInfoChgValidator.check(vo);
		myContInfoChgMapper.registMyContInfoChg(vo);
		return vo.getChgReqNo();
	}

	/**
	 * 계약정보변경을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MyContInfoChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMyContInfoChg(MyContInfoChgVO vo) throws Exception {
		MyContInfoChgVO saved = lock(vo);
		if (!MyContInfoChgFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MyContInfoChgFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MyContInfoChgValidator.check(vo);
		myContInfoChgMapper.modifyMyContInfoChg(vo);
	}

	/**
	 * 계약정보변경을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MyContInfoChgVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMyContInfoChg(MyContInfoChgVO vo) throws Exception {
		MyContInfoChgVO saved = lock(vo);
		if (!MyContInfoChgFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MyContInfoChgFlow.RULE.stateName(saved.getStatCd()));
		}
		myContInfoChgMapper.removeMyContInfoChg(vo);
	}

	/**
	 * 계약정보변경을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MyContInfoChgVO
	 * @return 조회한 계약정보변경
	 * @exception Exception
	 */
	@Override
	public MyContInfoChgVO retrieveMyContInfoChg(MyContInfoChgVO vo) throws Exception {
		MyContInfoChgVO resultVO = myContInfoChgMapper.retrieveMyContInfoChg(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 계약정보변경 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMyContInfoChgList(CmmDefaultVO searchVO) throws Exception {
		return myContInfoChgMapper.retrieveMyContInfoChgList(searchVO);
	}

	/**
	 * 계약정보변경 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 계약정보변경 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMyContInfoChgListCnt(CmmDefaultVO searchVO) {
		return myContInfoChgMapper.retrieveMyContInfoChgListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MyContInfoChgVO lock(MyContInfoChgVO vo) throws Exception {
		MyContInfoChgVO saved = myContInfoChgProcMapper.selectForUpdate(vo.getChgReqNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
