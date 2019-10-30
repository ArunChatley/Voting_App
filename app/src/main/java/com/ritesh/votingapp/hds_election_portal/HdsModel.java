package com.ritesh.votingapp.hds_election_portal;

public class HdsModel {

    String stSociteyID;
    String stSociteyName;
    String sttStSociteyAddress;
    String stDescription;
    String imageSocitey;


    public HdsModel() {
    }

    public HdsModel(String stSociteyID, String stSociteyName, String sttStSociteyAddress, String stDescription, String imageSocitey) {
        this.stSociteyID = stSociteyID;
        this.stSociteyName = stSociteyName;
        this.sttStSociteyAddress = sttStSociteyAddress;
        this.stDescription = stDescription;
        this.imageSocitey = imageSocitey;
    }


    public String getStSociteyID() {
        return stSociteyID;
    }

    public void setStSociteyID(String stSociteyID) {
        this.stSociteyID = stSociteyID;
    }

    public String getStSociteyName() {
        return stSociteyName;
    }

    public void setStSociteyName(String stSociteyName) {
        this.stSociteyName = stSociteyName;
    }

    public String getSttStSociteyAddress() {
        return sttStSociteyAddress;
    }

    public void setSttStSociteyAddress(String sttStSociteyAddress) {
        this.sttStSociteyAddress = sttStSociteyAddress;
    }

    public String getStDescription() {
        return stDescription;
    }

    public void setStDescription(String stDescription) {
        this.stDescription = stDescription;
    }

    public String getImageSocitey() {
        return imageSocitey;
    }

    public void setImageSocitey(String imageSocitey) {
        this.imageSocitey = imageSocitey;
    }
}
