package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbDeviceService;
import kr.co.nurilife.cpt.mb.service.MbDeviceVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import kr.co.nurilife.common.flow.BizRuleException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

import kr.co.nurilife.cpt.mb.service.MbDeviceFlow;
import kr.co.nurilife.cpt.mb.service.MbDeviceValidator;

/**
 * @Class Name : MbDeviceServiceImpl.java
 * @Description : 등록기기 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.22     서준호         최초생성
 * @ 2021.01.07     신미경         CSR-2021-0881 신규 상품 대응
 *
 * @author 누리생명 고객포털 개발팀 (서준호)
 * @since 2018.03.22
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbDeviceService")
public class MbDeviceServiceImpl extends EgovAbstractServiceImpl implements MbDeviceService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbDeviceServiceImpl.class);

	/** MbDeviceMapper */
	@Resource(name = "mbDeviceMapper")
	private MbDeviceMapper mbDeviceMapper;

	@Resource(name = "mbDeviceProcMapper")
	private MbDeviceProcMapper mbDeviceProcMapper;

	/**
	 * 등록기기을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbDeviceVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbDevice(MbDeviceVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());
		// 상태는 화면에서 받지 않고 항상 최초 상태로 시작한다
		vo.setStatCd(MbDeviceFlow.INIT);
		vo.setProcUserId(vo.getRegId());
		MbDeviceValidator.check(vo);
		mbDeviceMapper.registMbDevice(vo);
		return vo.getDeviceNo();
	}

	/**
	 * 등록기기을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbDeviceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbDevice(MbDeviceVO vo) throws Exception {
		MbDeviceVO saved = lock(vo);
		if (!MbDeviceFlow.isEditable(saved.getStatCd())) {
			throw new BizRuleException(MbDeviceFlow.RULE.stateName(saved.getStatCd()) + " 상태에서는 수정할 수 없습니다.");
		}
		MbDeviceValidator.check(vo);
		mbDeviceMapper.modifyMbDevice(vo);
	}

	/**
	 * 등록기기을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbDeviceVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbDevice(MbDeviceVO vo) throws Exception {
		MbDeviceVO saved = lock(vo);
		if (!MbDeviceFlow.INIT.equals(saved.getStatCd())) {
			throw new BizRuleException("처리가 시작된 건은 삭제할 수 없습니다. 상태: " + MbDeviceFlow.RULE.stateName(saved.getStatCd()));
		}
		mbDeviceMapper.removeMbDevice(vo);
	}

	/**
	 * 등록기기을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbDeviceVO
	 * @return 조회한 등록기기
	 * @exception Exception
	 */
	@Override
	public MbDeviceVO retrieveMbDevice(MbDeviceVO vo) throws Exception {
		MbDeviceVO resultVO = mbDeviceMapper.retrieveMbDevice(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 등록기기 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbDeviceList(CmmDefaultVO searchVO) throws Exception {
		return mbDeviceMapper.retrieveMbDeviceList(searchVO);
	}

	/**
	 * 등록기기 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 등록기기 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbDeviceListCnt(CmmDefaultVO searchVO) {
		return mbDeviceMapper.retrieveMbDeviceListCnt(searchVO);
	}

	/** 수정/삭제하는 동안 다른 사용자가 상태를 바꾸지 못하게 행을 잠근다. */
	private MbDeviceVO lock(MbDeviceVO vo) throws Exception {
		MbDeviceVO saved = mbDeviceProcMapper.selectForUpdate(vo.getDeviceNo());
		if (saved == null) {
			throw processException("info.nodata.msg");
		}
		return saved;
	}

}
