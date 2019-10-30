package com.ritesh.votingapp.CandidateList;

public class CandidateModel {

    String CondidateId;
    String SocietyId;
    String SocietyName;
    String CandidateName;
    String father_name;
    String Logo;
    String HdsState;


    public CandidateModel() {
    }

    public CandidateModel(String condidateId, String societyId, String societyName, String candidateName, String father_name, String logo, String hdsState) {
        CondidateId = condidateId;
        SocietyId = societyId;
        SocietyName = societyName;
        CandidateName = candidateName;
        this.father_name = father_name;
        Logo = logo;
        HdsState = hdsState;
    }


    /* public CandidateModel(String condidateId, String societyId, String societyName, String candidateName, String father_name, String logo) {
        CondidateId = condidateId;
        SocietyId = societyId;
        SocietyName = societyName;
        CandidateName = candidateName;
        this.father_name = father_name;
        Logo = logo;
    }*/

    public String getHdsState() {
        return HdsState;
    }

    public void setHdsState(String hdsState) {
        HdsState = hdsState;
    }

    public String getFather_name() {
        return father_name;
    }

    public void setFather_name(String father_name) {
        this.father_name = father_name;
    }

    public String getCondidateId() {
        return CondidateId;
    }

    public void setCondidateId(String condidateId) {
        CondidateId = condidateId;
    }

    public String getSocietyId() {
        return SocietyId;
    }

    public void setSocietyId(String societyId) {
        SocietyId = societyId;
    }

    public String getSocietyName() {
        return SocietyName;
    }

    public void setSocietyName(String societyName) {
        SocietyName = societyName;
    }

    public String getCandidateName() {
        return CandidateName;
    }

    public void setCandidateName(String candidateName) {
        CandidateName = candidateName;
    }

    public String getLogo() {
        return Logo;
    }

    public void setLogo(String logo) {
        Logo = logo;
    }
}

