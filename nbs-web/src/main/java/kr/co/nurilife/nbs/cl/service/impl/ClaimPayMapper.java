package kr.co.nurilife.nbs.cl.service.impl;

import java.util.List;
import java.util.Map;

import kr.co.nurilife.nbs.cl.service.ClClaimVO;
import kr.co.nurilife.nbs.nb.service.NbContractVO;
import kr.co.nurilife.nbs.nb.service.NbRiderVO;
import kr.co.nurilife.nbs.pd.service.PdProductVO;

import org.apache.ibatis.annotations.Param;

import egovframework.rte.psl.dataaccess.mapper.Mapper;

/**
 * @Class Name : ClaimPayMapper.java
 * @Description : 보험금 지급 Mapper
 * @Modification Information
 * @
 * @  수정일          수정자         수정내용
 * @ ------------   --------    ---------------------------
 * @ 2016.06.13     신미경        최초생성
 *
 * @author 누리생명 신계약시스템 구축 TF
 * @since 2016.06.13
 * @version 1.0
 */
@Mapper("claimPayMapper")
public interface ClaimPayMapper {

	ClClaimVO selectClaim(String claimNo) throws Exception;

	NbContractVO selectContract(String contNo) throws Exception;

	PdProductVO selectProduct(String prodCd) throws Exception;

	List<NbRiderVO> selectRiderList(String contNo) throws Exception;

	List<Map<String, Object>> selectPaidList(@Param("contNo") String contNo, @Param("riderCd") String riderCd) throws Exception;

	Integer selectUsedHospitalDays(@Param("contNo") String contNo, @Param("riderCd") String riderCd) throws Exception;

	List<Map<String, Object>> selectExclusionList(String contNo) throws Exception;

	void insertPayment(Map<String, Object> param) throws Exception;

	void updateClaimStat(Map<String, Object> param) throws Exception;

	List<Map<String, Object>> selectAutoPayList() throws Exception;
}
