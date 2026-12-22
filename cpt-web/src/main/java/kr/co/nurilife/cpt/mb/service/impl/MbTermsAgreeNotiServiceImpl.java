package kr.co.nurilife.cpt.mb.service.impl;

import java.util.List;

import javax.annotation.Resource;

import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiService;
import kr.co.nurilife.cpt.mb.service.MbTermsAgreeNotiVO;
import kr.co.nurilife.common.vo.CmmDefaultVO;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import egovframework.rte.fdl.cmmn.EgovAbstractServiceImpl;

/**
 * @Class Name : MbTermsAgreeNotiServiceImpl.java
 * @Description : 약관동의 통지 Business Implement Class
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2018.03.17     한승우         최초생성
 * @ 2020.08.06     박지영         CSR-2020-0128 금감원 지적사항 반영
 * @ 2020.09.26     한승우         CSR-2020-0130 화면 항목 변경
 * @ 2021.09.09     서준호         CSR-2021-0223 조회조건 추가
 *
 * @author 누리생명 고객포털 개발팀 (한승우)
 * @since 2018.03.17
 * @version 1.0
 * @see
 *
 *  Copyright (C) by NURI LIFE INSURANCE All right reserved.
 */
@Service("mbTermsAgreeNotiService")
public class MbTermsAgreeNotiServiceImpl extends EgovAbstractServiceImpl implements MbTermsAgreeNotiService {

	private static final Logger LOGGER = LoggerFactory.getLogger(MbTermsAgreeNotiServiceImpl.class);

	/** MbTermsAgreeNotiMapper */
	@Resource(name = "mbTermsAgreeNotiMapper")
	private MbTermsAgreeNotiMapper mbTermsAgreeNotiMapper;

	/**
	 * 약관동의 통지을(를) 등록한다.
	 * @param vo - 등록할 정보가 담긴 MbTermsAgreeNotiVO
	 * @return 등록 결과
	 * @exception Exception
	 */
	@Override
	public String registMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception {
		LOGGER.debug("등록 요청 : {}", vo.getClass().getSimpleName());

		mbTermsAgreeNotiMapper.registMbTermsAgreeNoti(vo);
		return vo.getAgreeNo();
	}

	/**
	 * 약관동의 통지을(를) 수정한다.
	 * @param vo - 수정할 정보가 담긴 MbTermsAgreeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void modifyMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception {
		mbTermsAgreeNotiMapper.modifyMbTermsAgreeNoti(vo);
	}

	/**
	 * 약관동의 통지을(를) 삭제한다.
	 * @param vo - 삭제할 정보가 담긴 MbTermsAgreeNotiVO
	 * @return void형
	 * @exception Exception
	 */
	@Override
	public void removeMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception {
		mbTermsAgreeNotiMapper.removeMbTermsAgreeNoti(vo);
	}

	/**
	 * 약관동의 통지을(를) 조회한다.
	 * @param vo - 조회할 정보가 담긴 MbTermsAgreeNotiVO
	 * @return 조회한 약관동의 통지
	 * @exception Exception
	 */
	@Override
	public MbTermsAgreeNotiVO retrieveMbTermsAgreeNoti(MbTermsAgreeNotiVO vo) throws Exception {
		MbTermsAgreeNotiVO resultVO = mbTermsAgreeNotiMapper.retrieveMbTermsAgreeNoti(vo);
		if (resultVO == null)
			throw processException("info.nodata.msg");
		return resultVO;
	}

	/**
	 * 약관동의 통지 목록을 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 통지 목록
	 * @exception Exception
	 */
	@Override
	public List<?> retrieveMbTermsAgreeNotiList(CmmDefaultVO searchVO) throws Exception {
		return mbTermsAgreeNotiMapper.retrieveMbTermsAgreeNotiList(searchVO);
	}

	/**
	 * 약관동의 통지 총 갯수를 조회한다.
	 * @param searchVO - 조회할 정보가 담긴 VO
	 * @return 약관동의 통지 총 갯수
	 * @exception
	 */
	@Override
	public int retrieveMbTermsAgreeNotiListCnt(CmmDefaultVO searchVO) {
		return mbTermsAgreeNotiMapper.retrieveMbTermsAgreeNotiListCnt(searchVO);
	}

}
