package kr.co.nurilife.ccs.vc.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.ccs.vc.service.VcVocOpinionNotiService;
import kr.co.nurilife.ccs.vc.service.VcVocOpinionNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : VcVocOpinionNotiServiceImpl.java
 * @Description : 고객의소리 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2013.09.20     박지영         최초생성
 * @ 2018.07.26     윤태식         CSR-2018-0548 권한 체크 추가
 *
 * @author 누리생명 콜센터시스템 개발팀 (박지영)
 * @since 2013.09.20
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("vcVocOpinionNotiService")
public class VcVocOpinionNotiServiceImpl extends EgovAbstractServiceImpl implements VcVocOpinionNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(VcVocOpinionNotiServiceImpl.class);

	/** VcVocOpinionNotiDAO */
	@Resource(name = "vcVocOpinionNotiDAO")
	private VcVocOpinionNotiDAO vcVocOpinionNotiDAO;

	/**
	 * 고객의소리 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 VcVocOpinionNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String insertVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		vcVocOpinionNotiDAO.insertVcVocOpinionNoti(vo);
		return vo.getVocNo();
	}

	/**
	 * 고객의소리 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 VcVocOpinionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void updateVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception {
		vcVocOpinionNotiDAO.updateVcVocOpinionNoti(vo);
	}

	/**
	 * 고객의소리 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 VcVocOpinionNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void deleteVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception {
		vcVocOpinionNotiDAO.deleteVcVocOpinionNoti(vo);
	}

	/**
	 * 고객의소리 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 VcVocOpinionNotiVO
	 * @return 조회한 고객의소리 통지
	 * @exception Exception
	 */
	@Override
	public VcVocOpinionNotiVO selectVcVocOpinionNoti(VcVocOpinionNotiVO vo) throws Exception {
		VcVocOpinionNotiVO resultVO = vcVocOpinionNotiDAO.selectVcVocOpinionNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 고객의소리 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> selectVcVocOpinionNotiList(CmmDefaultVO searchVO) throws Exception {
		return vcVocOpinionNotiDAO.selectVcVocOpinionNotiList(searchVO);
	}

	/**
	 * 고객의소리 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 고객의소리 통지 총 갯수
	 * @exception
	 */
	@Override
	public int selectVcVocOpinionNotiListTotCnt(CmmDefaultVO searchVO) {
		return vcVocOpinionNotiDAO.selectVcVocOpinionNotiListTotCnt(searchVO);
	}

}
