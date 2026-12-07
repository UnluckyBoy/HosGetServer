package com.cloudestudio.hosgetserver.model;

import lombok.Data;

/**
 * @Class PatientInfReport
 * @Author Create By Matrix·张
 * @Date 2024/12/16 下午10:13
 * 传染病报告卡实体类
 */
@Data
public class PatientInfReport {
    private String id;
    private String patient_id;
    private String serial_number;
    private String activity_type_code;
    private String activity_type_name;
    private String patient_name;
    private String id_card_type_code;
    private String id_card_type_name;
    private String id_card;
    private String gender_code;
    private String gender_name;
    private String birth_date;
    private String nationality_code;
    private String nationality_name;
    private String nation_code;
    private String nation_name;
    private String permanent_addr_code;
    private String permanent_addr_name;
    private String permanent_addr_detail;
    private String current_addr_code;
    private String current_addr_name;
    private String current_addr_detail;
    private Object workunit;
    private Object marital_status_code;
    private String marital_status_name;
    private String education_code;
    private String education_name;
    private String nultitude_type_code;
    private String nultitude_type_name;
    private String nultitude_type_other;
    private String tel;
    private String contacts;
    private String contacts_tel;
    private String onset_date;
    private String diagnose_time;
    private String disease_code;
    private String disease_name;
    private String disease_other;
    private String diagnose_state_code;
    private String diagnose_state_name;
    private String case_type_code;
    private String case_type_name;
    private String dead_date;
    private String is_dead_by_this_code;
    private String is_dead_by_this_name;
    private String symptoms_code;
    private String symptoms_name;
    private String verdict_code;//laboratory_detection_verdict_code
    private String verdict_name;//laboratory_detection_verdict_name
    private String detection_positive_date;
    private String detection_org_code;
    private String dt_diagnose;
    private String afp_areatype1_code;
    private String afp_areatype1name;
    private String afp_palsy_date;
    private String afp_doctor_date;
    private String afp_areatype2_code;
    private String afp_areatype2_name;
    private String afp_addrcode_code;
    private String afp_addrcode_name;
    private String afp_addr;
    private String afp_palsy_symptom;
    private String report_date;
    private String discovery_mode_code;
    private String discovery_mode_name;
    private String discovery_mode_other;
    private String venereal_dis_code;
    private String venereal_dis_name;
    private String bs_transmission_code;
    private String bs_transmission_name;
    private String bs_transmission_other;
    private String contact_type_code;
    private String contact_type_name;
    private String inject_count;
    private String nonweb_count;
    private String sm_count;
    private String contact_other;
    private String sinfect_code;
    private String sinfect_name;
    private String serverity_code;
    private String serverity_name;
    private String lab_result_code;
    private String lab_result_name;
    private String hbsag_code;
    private String hbsag_name;
    private String hbsag_first;
    private String hbsag_buxiang;
    private String hbsag_alt;
    private String hbcig_result_code;
    private String hbcig_result_name;
    private String hbliver_puncture_code;
    private String hbliver_puncture_name;
    private String hbsag_changename;
    private String contactflag_code;
    private String contactflag_name;
    private String fill_doctor;
    private String notes;
    private String ncv_severity_code;
    private String ncv_severity_name;
    private String foreign_type_code;
    private String foreign_type_name;
    private String place_code;
    private String place_name;
    private String report_zone_code;
    private String report_zone_name;
    private String report_org_code;
    private String report_org_name;
    private String dept_code;
    private String dept_name;
    private String operator_id;
    private String operation_time;

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_id */
    public void setPatientId(String value) { this.patient_id = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 serial_number */
    public void setSerialNumber(String value) { this.serial_number = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 activity_type_code */
    public void setActivityTypeCode(String value) { this.activity_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 activity_type_name */
    public void setActivityTypeName(String value) { this.activity_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 patient_name */
    public void setPatientName(String value) { this.patient_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 id_card_type_code */
    public void setIdCardTypeCode(String value) { this.id_card_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 id_card_type_name */
    public void setIdCardTypeName(String value) { this.id_card_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 id_card */
    public void setIdCard(String value) { this.id_card = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 gender_code */
    public void setGenderCode(String value) { this.gender_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 gender_name */
    public void setGenderName(String value) { this.gender_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 birth_date */
    public void setBirthDate(String value) { this.birth_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nationality_code */
    public void setNationalityCode(String value) { this.nationality_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nationality_name */
    public void setNationalityName(String value) { this.nationality_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nation_code */
    public void setNationCode(String value) { this.nation_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nation_name */
    public void setNationName(String value) { this.nation_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 permanent_addr_code */
    public void setPermanentAddrCode(String value) { this.permanent_addr_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 permanent_addr_name */
    public void setPermanentAddrName(String value) { this.permanent_addr_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 permanent_addr_detail */
    public void setPermanentAddrDetail(String value) { this.permanent_addr_detail = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 current_addr_code */
    public void setCurrentAddrCode(String value) { this.current_addr_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 current_addr_name */
    public void setCurrentAddrName(String value) { this.current_addr_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 current_addr_detail */
    public void setCurrentAddrDetail(String value) { this.current_addr_detail = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 marital_status_code */
    public void setMaritalStatusCode(Object value) { this.marital_status_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 marital_status_name */
    public void setMaritalStatusName(String value) { this.marital_status_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 education_code */
    public void setEducationCode(String value) { this.education_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 education_name */
    public void setEducationName(String value) { this.education_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nultitude_type_code */
    public void setNultitudeTypeCode(String value) { this.nultitude_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nultitude_type_name */
    public void setNultitudeTypeName(String value) { this.nultitude_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nultitude_type_other */
    public void setNultitudeTypeOther(String value) { this.nultitude_type_other = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contacts_tel */
    public void setContactsTel(String value) { this.contacts_tel = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 onset_date */
    public void setOnsetDate(String value) { this.onset_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 diagnose_time */
    public void setDiagnoseTime(String value) { this.diagnose_time = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 disease_code */
    public void setDiseaseCode(String value) { this.disease_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 disease_name */
    public void setDiseaseName(String value) { this.disease_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 disease_other */
    public void setDiseaseOther(String value) { this.disease_other = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 diagnose_state_code */
    public void setDiagnoseStateCode(String value) { this.diagnose_state_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 diagnose_state_name */
    public void setDiagnoseStateName(String value) { this.diagnose_state_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 case_type_code */
    public void setCaseTypeCode(String value) { this.case_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 case_type_name */
    public void setCaseTypeName(String value) { this.case_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 dead_date */
    public void setDeadDate(String value) { this.dead_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 is_dead_by_this_code */
    public void setIsDeadByThisCode(String value) { this.is_dead_by_this_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 is_dead_by_this_name */
    public void setIsDeadByThisName(String value) { this.is_dead_by_this_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 symptoms_code */
    public void setSymptomsCode(String value) { this.symptoms_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 symptoms_name */
    public void setSymptomsName(String value) { this.symptoms_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 verdict_code */
    public void setVerdictCode(String value) { this.verdict_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 verdict_name */
    public void setVerdictName(String value) { this.verdict_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 detection_positive_date */
    public void setDetectionPositiveDate(String value) { this.detection_positive_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 detection_org_code */
    public void setDetectionOrgCode(String value) { this.detection_org_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 dt_diagnose */
    public void setDtDiagnose(String value) { this.dt_diagnose = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_areatype1_code */
    public void setAfpAreatype1Code(String value) { this.afp_areatype1_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_areatype1name */
    public void setAfpAreatype1name(String value) { this.afp_areatype1name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_palsy_date */
    public void setAfpPalsyDate(String value) { this.afp_palsy_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_doctor_date */
    public void setAfpDoctorDate(String value) { this.afp_doctor_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_areatype2_code */
    public void setAfpAreatype2Code(String value) { this.afp_areatype2_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_areatype2_name */
    public void setAfpAreatype2Name(String value) { this.afp_areatype2_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_addrcode_code */
    public void setAfpAddrcodeCode(String value) { this.afp_addrcode_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_addrcode_name */
    public void setAfpAddrcodeName(String value) { this.afp_addrcode_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_addr */
    public void setAfpAddr(String value) { this.afp_addr = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 afp_palsy_symptom */
    public void setAfpPalsySymptom(String value) { this.afp_palsy_symptom = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 report_date */
    public void setReportDate(String value) { this.report_date = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 discovery_mode_code */
    public void setDiscoveryModeCode(String value) { this.discovery_mode_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 discovery_mode_name */
    public void setDiscoveryModeName(String value) { this.discovery_mode_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 discovery_mode_other */
    public void setDiscoveryModeOther(String value) { this.discovery_mode_other = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 venereal_dis_code */
    public void setVenerealDisCode(String value) { this.venereal_dis_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 venereal_dis_name */
    public void setVenerealDisName(String value) { this.venereal_dis_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 bs_transmission_code */
    public void setBsTransmissionCode(String value) { this.bs_transmission_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 bs_transmission_name */
    public void setBsTransmissionName(String value) { this.bs_transmission_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 bs_transmission_other */
    public void setBsTransmissionOther(String value) { this.bs_transmission_other = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contact_type_code */
    public void setContactTypeCode(String value) { this.contact_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contact_type_name */
    public void setContactTypeName(String value) { this.contact_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 inject_count */
    public void setInjectCount(String value) { this.inject_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 nonweb_count */
    public void setNonwebCount(String value) { this.nonweb_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 sm_count */
    public void setSmCount(String value) { this.sm_count = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contact_other */
    public void setContactOther(String value) { this.contact_other = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 sinfect_code */
    public void setSinfectCode(String value) { this.sinfect_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 sinfect_name */
    public void setSinfectName(String value) { this.sinfect_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 serverity_code */
    public void setServerityCode(String value) { this.serverity_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 serverity_name */
    public void setServerityName(String value) { this.serverity_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 lab_result_code */
    public void setLabResultCode(String value) { this.lab_result_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 lab_result_name */
    public void setLabResultName(String value) { this.lab_result_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_code */
    public void setHbsagCode(String value) { this.hbsag_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_name */
    public void setHbsagName(String value) { this.hbsag_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_first */
    public void setHbsagFirst(String value) { this.hbsag_first = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_buxiang */
    public void setHbsagBuxiang(String value) { this.hbsag_buxiang = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_alt */
    public void setHbsagAlt(String value) { this.hbsag_alt = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbcig_result_code */
    public void setHbcigResultCode(String value) { this.hbcig_result_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbcig_result_name */
    public void setHbcigResultName(String value) { this.hbcig_result_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbliver_puncture_code */
    public void setHbliverPunctureCode(String value) { this.hbliver_puncture_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbliver_puncture_name */
    public void setHbliverPunctureName(String value) { this.hbliver_puncture_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 hbsag_changename */
    public void setHbsagChangename(String value) { this.hbsag_changename = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contactflag_code */
    public void setContactflagCode(String value) { this.contactflag_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 contactflag_name */
    public void setContactflagName(String value) { this.contactflag_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 fill_doctor */
    public void setFillDoctor(String value) { this.fill_doctor = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 ncv_severity_code */
    public void setNcvSeverityCode(String value) { this.ncv_severity_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 ncv_severity_name */
    public void setNcvSeverityName(String value) { this.ncv_severity_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 foreign_type_code */
    public void setForeignTypeCode(String value) { this.foreign_type_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 foreign_type_name */
    public void setForeignTypeName(String value) { this.foreign_type_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 place_code */
    public void setPlaceCode(String value) { this.place_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 place_name */
    public void setPlaceName(String value) { this.place_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 report_zone_code */
    public void setReportZoneCode(String value) { this.report_zone_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 report_zone_name */
    public void setReportZoneName(String value) { this.report_zone_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 report_org_code */
    public void setReportOrgCode(String value) { this.report_org_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 report_org_name */
    public void setReportOrgName(String value) { this.report_org_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 dept_code */
    public void setDeptCode(String value) { this.dept_code = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 dept_name */
    public void setDeptName(String value) { this.dept_name = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 operator_id */
    public void setOperatorId(String value) { this.operator_id = value; }

    /** MyBatis-Plus 下划线转驼峰兼容：列名 -> 原字段 operation_time */
    public void setOperationTime(String value) { this.operation_time = value; }
}
