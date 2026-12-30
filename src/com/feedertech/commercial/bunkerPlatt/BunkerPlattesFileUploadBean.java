package com.feedertech.commercial.bunkerPlatt;

public class BunkerPlattesFileUploadBean {

	private String	date;
	private String	port;
	private String	highsulphur;
	private String diffStatus;
	
	private Double lowsulpharQtyPsa;
	private Double lowsulpharQtyAefuj;
	private String fromdate;
	private String daily;
	private String date1;
	private Double avgAefuj;
	private Double avgPsa;
	private String weekno;
	
	
	private String lowsulphurdiffStatus;
	private String highsulphurdiffStatus;
	private String mgsulphurdiffStatus;
	private String mgohighsulphurdiffStatus;
	private String lsmgo; 
	
	private String mgo5; 

	private String description; 
	private Double VLSFORate;
	private Double HSFORate; 
	private Double MGORate;
	private Double LSMGORate;
	private int pageno; 
	private double rates;
	private String portabb;
	
	
	public String getPortabb() {
		return portabb;
	}
	public void setPortabb(String portabb) {
		this.portabb = portabb;
	}
	public double getRates() {
		return rates;
	}
	public void setRates(double rates) {
		this.rates = rates;
	}
	public int getPageno() {
		return pageno;
	}
	public void setPageno(int pageno) {
		this.pageno = pageno;
	}
	public Double getLSMGORate() {
		return LSMGORate;
	}
	public void setLSMGORate(Double lSMGORate) {
		LSMGORate = lSMGORate;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public Double getVLSFORate() {
		return VLSFORate;
	}
	public void setVLSFORate(Double vLSFORate) {
		VLSFORate = vLSFORate;
	}
	public Double getHSFORate() {
		return HSFORate;
	}
	public void setHSFORate(Double hSFORate) {
		HSFORate = hSFORate;
	}
	public Double getMGORate() {
		return MGORate;
	}
	public void setMGORate(Double mGORate) {
		MGORate = mGORate;
	}
	public String getMgo5() {
		return mgo5;
	}
	public void setMgo5(String mgo5) {
		this.mgo5 = mgo5;
	}
	public String getLsmgo() {
		return lsmgo;
	}
	public void setLsmgo(String lsmgo) {
		this.lsmgo = lsmgo;
	}
	public String getMgohighsulphurdiffStatus() {
		return mgohighsulphurdiffStatus;
	}
	public void setMgohighsulphurdiffStatus(String mgohighsulphurdiffStatus) {
		this.mgohighsulphurdiffStatus = mgohighsulphurdiffStatus;
	}
	public String getMgohighsulphur() {
		return mgohighsulphur;
	}
	public void setMgohighsulphur(String mgohighsulphur) {
		this.mgohighsulphur = mgohighsulphur;
	}

	private String mgohighsulphur;
	private String mopssulphur;
	private String sulphurmgo;
	
	
	public String getSulphurmgo() {
		return sulphurmgo;
	}
	public void setSulphurmgo(String sulphurmgo) {
		this.sulphurmgo = sulphurmgo;
	}
	public String getMopssulphur() {
		return mopssulphur;
	}
	public void setMopssulphur(String mopssulphur) {
		this.mopssulphur = mopssulphur;
	}
	public String getGoppmsulphur() {
		return goppmsulphur;
	}
	public void setGoppmsulphur(String goppmsulphur) {
		this.goppmsulphur = goppmsulphur;
	}

	private String goppmsulphur;


	public String getLowsulphurdiffStatus() {
		return lowsulphurdiffStatus;
	}
	public void setLowsulphurdiffStatus(String lowsulphurdiffStatus) {
		this.lowsulphurdiffStatus = lowsulphurdiffStatus;
	}
	public String getHighsulphurdiffStatus() {
		return highsulphurdiffStatus;
	}
	public void setHighsulphurdiffStatus(String highsulphurdiffStatus) {
		this.highsulphurdiffStatus = highsulphurdiffStatus;
	}
	public String getMgsulphurdiffStatus() {
		return mgsulphurdiffStatus;
	}
	public void setMgsulphurdiffStatus(String mgsulphurdiffStatus) {
		this.mgsulphurdiffStatus = mgsulphurdiffStatus;
	}
	public Double getLowsulpharQtyPsa() {
		return lowsulpharQtyPsa;
	}
	public void setLowsulpharQtyPsa(Double lowsulpharQtyPsa) {
		this.lowsulpharQtyPsa = lowsulpharQtyPsa;
	}
	public Double getLowsulpharQtyAefuj() {
		return lowsulpharQtyAefuj;
	}
	public void setLowsulpharQtyAefuj(Double lowsulpharQtyAefuj) {
		this.lowsulpharQtyAefuj = lowsulpharQtyAefuj;
	}
	public Double getAvgAefuj() {
		return avgAefuj;
	}
	public void setAvgAefuj(Double avgAefuj) {
		this.avgAefuj = avgAefuj;
	}
	public Double getAvgPsa() {
		return avgPsa;
	}
	public void setAvgPsa(Double avgPsa) {
		this.avgPsa = avgPsa;
	}
	public String getWeekno() {
		return weekno;
	}
	public void setWeekno(String weekno) {
		this.weekno = weekno;
	}
	
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getDaily() {
		return daily;
	}
	public void setDaily(String daily) {
		this.daily = daily;
	}

	public String getDate1() {
		return date1;
	}
	public void setDate1(String date1) {
		this.date1 = date1;
	}

	private boolean success;
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getHighsulphur() {
		return highsulphur;
	}
	public void setHighsulphur(String highsulphur) {
		this.highsulphur = highsulphur;
	}
	public String getLowsulphur() {
		return lowsulphur;
	}
	public void setLowsulphur(String lowsulphur) {
		this.lowsulphur = lowsulphur;
	}
	public String getMgsulphur() {
		return mgsulphur;
	}
	public void setMgsulphur(String mgsulphur) {
		this.mgsulphur = mgsulphur;
	}
	public String getBunkerCode() {
		return bunkerCode;
	}
	public void setBunkerCode(String bunkerCode) {
		this.bunkerCode = bunkerCode;
	}
	public String getDiffStatus() {
		return diffStatus;
	}
	public void setDiffStatus(String diffStatus) {
		this.diffStatus = diffStatus;
	}
	private String lowsulphur;
	private String mgsulphur;
	private String bunkerCode;



	public String getVoyage() {
		// TODO Auto-generated method stub
		return null;
	}
}
