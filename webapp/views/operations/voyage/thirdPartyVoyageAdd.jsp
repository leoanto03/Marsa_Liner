<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet"
	type="text/css">
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">

		<div>
			<style>
#myDIV {
	width: 100%;
	height: 45px;
	background-color: #e9dddd;
	border: 4px dashed blue;
	border-color: #dc143c;
	text-align: center;
	color: red;
	font-size: 23px;
	font-family: Arial, Helvetica, sans-serif;
	margin-top: 5px;
}

#myDIV1 {
	width: 100%;
	height: 45px;
	background-color: #27c24c21;
	border: 4px dashed blue;
	border-color: green;
	text-align: center;
	color: green;
	font-size: 23px;
	font-family: Arial, Helvetica, sans-serif;
	margin-top: 5px;
}
</style>

			<div id="myDIV" ng-if="!voyagecheck && (isEdit==true || isView==true)" >
				<h4>Port Sequence Mismatch in Booking/Loading</h4>
			</div>
			<div id="myDIV1" ng-if="voyagecheck && (isEdit==true || isView==true)">
				<h4>Port Sequence Matching with Booking/Loading</h4>
			</div>
		</div>
		<tabset justified="true" class="tab-container">
	   <tab heading="Voyage">
		<div class="panel-body">
			<form class="form-horizontal" name="bookingRequestForm" role="form"
				ng-submit="saveThirdPartyVoyage();" novalidate>
				<div class="row m-t-sm">
					<div class="col-sm-3 col-xs-6 ">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text"
									ng-if="!isView">Flag<span style="color: red;">*</span></label> <label
									class="col-md-5 control-label  vessel-text font-bold"
									ng-if="isView">Flag</label>
								<div class="col-md-7"
									ng-if="(thirdPartyHeader.companyCode === '' || thirdPartyHeader.companyCode === undefined || thirdPartyHeader.companyCode === null) && !isEdit && !isView">
									<selectivity list="companyList"
										property="thirdPartyHeader.companyCode" id="companyCode"></selectivity>
								</div>
								<div class="col-md-7"
									ng-if="(thirdPartyHeader.companyCode != '' && thirdPartyHeader.companyCode != undefined && thirdPartyHeader.companyCode != null) && !isEdit && !isView">
									<selectivity list="companyList"
										property="thirdPartyHeader.companyCode" id="companyCode"></selectivity>
								</div>
								<div class="col-md-7" ng-if="flagIsExits && isEdit && !isView">
									<input type="text" readOnly="readonly"
										data-ng-model="thirdPartyHeader.companyCode"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
								<div class="col-md-7"
									ng-if="!flagIsExits && isEdit && !isView">
									<selectivity list="companyList"
										property="thirdPartyHeader.companyCode" id="companyCode"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.companyCode}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Schedule
									Start Date<span style="color: red;">*</span>
								</label> <label class="col-md-5 control-label font-bold" ng-if="isView">Schedule
									Start Date</label>
								<div class="col-md-7" ng-if="!isView">
									<!-- <bootstrapdatetimepicker  property="thirdPartyHeader.schStartDate" id="sch_start_date"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker
										data-ng-model="thirdPartyHeader.schStartDate"
										date-format="DD/MM/YYYY HH:mm" id="sch_start_date" />
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.schStartDate}}</label>
								</div>
							</div>
							
							
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView && thirdPartyHeader.activityCode == 'A0003'">PIC of Finalizing Purchase Rate<span style="color: red;">*</span>
								</label> 
								<label class="col-md-5 control-label font-bold" ng-if="isView && thirdPartyHeader.activityCode == 'A0003'">PIC of Finalizing Purchase Rate</label>
								<div class="col-md-7" ng-if="!isView  && thirdPartyHeader.activityCode == 'A0003'">
									<input type="text" id="picFinalizing_PQ" data-ng-model="thirdPartyHeader.picfinalizingPQ" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
								<div class="col-md-7" ng-if="isView  && thirdPartyHeader.activityCode == 'A0003'">
									<label class="control-label">{{thirdPartyHeader.picfinalizingPQ}}</label>
								</div>
							</div>
							
							

							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Charter Hire Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Charter Hire Cost</label>
            <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.hireCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.hireCost}}</label>
			</div>
           </div>
         
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Proforma Insurance</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Proforma Insurance</label>
            <div class="col-md-7 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.proformaInsurance" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.proformaInsurance}}</label>
			</div>
            </div>
          
          
             
               <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Charter Liability  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">Charter Liability  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.charterLiability" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.charterLiability}}</label>
			</div>
           </div> -->


							<!-- <div class="form-group">
								<label class="col-md-5 control-label  vessel-text"
									ng-if="!isView">Vessel</label> <label
									class="col-md-5 control-label  vessel-text font-bold"
									ng-if="isView">Vessel</label>
								<div class="col-md-7"
									ng-if="isEdit === false && isView ===false">
									<selectivity list="vesselList1"
										property="thirdPartyHeader.vesselCode1" id="vessel_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isEdit">
									<input type="text" readOnly="readonly"
										data-ng-model="thirdPartyHeader.vesselName1"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.vesselName1}}</label>
								</div>
							</div> -->

							<!-- <div class="form-group">
        <label class="col-md-5 control-label" ng-if="!isView">Previous Voyage</label>
         <label class="col-md-5 control-label font-bold" ng-if="isView">Previous Voyage</label>
        <div class="col-md-7" ng-if="!isView">
     	<selectivity list="voyageList1" property="thirdPartyHeader.voyageNo" id="voyageNo"></selectivity>
        </div>
          <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.voyageNo}}</label>
			</div>
       </div> -->

							<!--  <div class="form-group" ng-if="thirdPartyHeader.voyageNo !=''">

								<label class="col-md-5 control-label"> Is First Voyage</label>
								<div class="col-md-7">
									<div class="input-group" >
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="thirdPartyHeader.isFirstVoyage" ng-disabled= "true" > <i></i>
										</label> <label class="control-label"></label>
									</div>
								</div>
							</div> 
							 <div class="form-group" ng-if="thirdPartyHeader.voyageNo ==''">

								<label class="col-md-5 control-label"> Is First Voyage</label>
								<div class="col-md-7">
									<div class="input-group" >
										<label class="i-checks m-b-none"> <input
											type="checkbox" ng-model="thirdPartyHeader.isFirstVoyage"  > <i></i>
										</label> <label class="control-label"></label>
									</div>
								</div>
							</div>  -->

							<div class="form-group"
								ng-if="thirdPartyHeader.voyageNo !='' || thirdPartyHeader.voyageNo !=''">
								<label class="col-md-5 control-label"> Is First Voyage </label>
								<div class="col-md-7">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											id="isMandatory" checked="checked" class="checkbox style-0"
											ng-true-value="'Y'" ng-false-value="'N'" name="isMandatory"
											ng-model="thirdPartyHeader.isFirstVoyage" ng-disabled="true">
											<i></i>
										</label>
									</div>
								</div>
							</div>
							<div class="form-group" ng-if="thirdPartyHeader.voyageNo ==''">
								<label class="col-md-5 control-label"> Is First Voyage </label>
								<div class="col-md-7">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											id="isMandatory" checked="checked" class="checkbox style-0"
											ng-true-value="'Y'" ng-false-value="'N'" name="isMandatory"
											ng-model="thirdPartyHeader.isFirstVoyage"> <i></i>
										</label>
									</div>
								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-3 col-xs-6 ">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text"
									ng-if="!isView">Vessel<span style="color: red;">*</span></label>
								<label class="col-md-5 control-label  vessel-text font-bold"
									ng-if="isView">Vessel</label>
								<div class="col-md-7"
									ng-if="!isEdit && !isView">
									<selectivity list="vesselList"
										property="thirdPartyHeader.vesselCode" id="vessel_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isEdit && !isView">
									<input type="text" readOnly="readonly"
										data-ng-model="thirdPartyHeader.vesselName"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
								<div class="col-md-7" ng-if="!isEdit && isView">
									<label class="control-label">{{thirdPartyHeader.vesselCode}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Schedule
									End Date<span style="color: red;">*</span>
								</label> <label class="col-md-5 control-label font-bold" ng-if="isView">Schedule
									End Date</label>
								<div class="col-md-7" ng-if="!isView">
									<!-- <bootstrapdatetimepicker  property="thirdPartyHeader.schEndDate" id="sch_end_date"></bootstrapdatetimepicker> -->
									<ng-bs3-datepicker data-ng-model="thirdPartyHeader.schEndDate"
										date-format="DD/MM/YYYY HH:mm" id="sch_end_date" />
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.schEndDate}}</label>
								</div>
							</div>

							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Total Agency Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Total Agency Cost</label>
            <div class="col-md-7 inputGroupContainer" ng-if=!isView>
            <input type="text" data-ng-model="thirdPartyHeader.agencyCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.agencyCost}}</label>
			</div>
            </div>
            
             <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">GO-RV Bunker Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">GO-RV Bunker Cost</label>
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.gobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
             <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.gobunkerCost}}</label>
			</div>
           </div>
           
           
                  <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">AWRP  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">AWRP  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.awrp" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.awrp}}</label>
			</div>
           </div> -->

							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Previous
									Voyage</label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">Previous Voyage</label>
								<div class="col-md-7" ng-if="!isView">
									<selectivity list="voyageList1"
										property="thirdPartyHeader.voyageNo" id="voyageNo"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.voyageNo}}</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Proforma
									Days</label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">Proforma Days</label>
								<div class="col-md-2 inputGroupContainer" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.proformaDays"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										placeholder="Days" ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"
										style="width: 50px;"></input>
								</div>
								<div class="col-md-2 inputGroupContainer" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.proformaHours"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										placeholder="Hours" ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"
										style="width: 50px;"></input>
								</div>
								<div class="col-md-2 inputGroupContainer" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.proformaMins"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										placeholder="Min" ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"
										style="width: 50px;"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.proformaDays}}
										Days {{thirdPartyHeader.proformaHours}} Hours
										{{thirdPartyHeader.proformaMins}} Mins</label>
								</div>
							</div>

							<div class="form-group">
								<label class="col-md-5 control-label">NEXT VOYAGE AVAILABLE
								</label>
								<div class="col-md-7" style="padding-left: 10%;">
									<div class="radio">
										<label> <input type="radio" class="radiobox style-0"
											ng_model="thirdPartyHeader.isLastVoyage"
											value="Y" id="isLast" name="Last Voyage" checked="checked">
											<span>Yes</span>
										</label> <label style="margin-left: 18%;"> <input type="radio" class="radiobox style-0"
											ng_model="thirdPartyHeader.isLastVoyage" value="N"
											id="isLast" name="Last Voyage" >
											<span>No</span>
										</label>
									</div>
								</div>

							</div>

						</fieldset>
					</div>
					<div class="col-sm-3 col-xs-6 ">
						<fieldset>

							<div class="form-group hidden-group">
								<label class="col-md-5 control-label" ng-if="!isView">Service<span
									style="color: red;">*</span></label> <label
									class="col-md-5 control-label font-bold" ng-if="isView">Service<span
									style="color: red;">*</span></label>
								<div class="col-md-7"
									ng-if="isEdit === false && isView === false">
									<selectivity list="serviceList"
										property="thirdPartyHeader.sectorId" id="service_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isEdit">
									<input type="text" readOnly="readonly"
										data-ng-model="thirdPartyHeader.sectorId"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.sectorId}}</label>
								</div>
							</div>


							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">FO-RV Bunker Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">FO-RV Bunker Cost</label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="thirdPartyHeader.foBunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.foBunkerCost}}</label>
			</div>
           </div>
           
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Misc Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Misc Cost</label>
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.miscCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.miscCost}}</label>
			</div>
           </div> -->

							<div class="form-group ">
								<label class="col-md-5 control-label" ng-if="!isView">Vessel
									Operator<span style="color: red;">*</span>
								</label> <label class="col-md-5 control-label font-bold" ng-if="isView">Vessel
									Operator</label>
								<div class="col-md-7" ng-if="!isView">
									<selectivity list="mloShortNameList"
										property="thirdPartyHeader.mloShortName" id="mlo_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.mloShortName}}</label>
								</div>
							</div>


							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Add Comm  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">Add Comm  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.addComm" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.addComm}}</label>
			</div>
           </div>
           
           <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">VLSFO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">VLSFO-RV Bunker Cost <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="thirdPartyHeader.vlsfobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.vlsfobunkerCost}}</label>
			</div>
           </div>  -->

							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Created By</label>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.createdBy}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Created Date</label>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.createdDate}}</label>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-3 col-xs-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Activity
									Type<span style="color: red;">*</span>
								</label> <label class="col-md-5 control-label font-bold" ng-if="isView">Activity
									Type<span style="color: red;">*</span>
								</label>
								<div class="col-md-7"
									ng-if="isEdit === false && isView === false">
									<selectivity list="activityTypes"
										property="thirdPartyHeader.activityCode" id="activity_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isEdit">
									<input type="text" readonly="readonly"
										data-ng-model="thirdPartyHeader.activityName" id=activity_id
										class="form-control input-sm ng-pristine ng-valid ng-touched">
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.activityName}}</label>
								</div>
							</div>

							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Proforma Port Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Proforma Port Cost</label>
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.portCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.portCost}}</label>
			</div>
           </div>
       
         <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Other Expenses</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Other Expenses</label>
            <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.otherExpenses" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			    <label class="control-label">{{thirdPartyHeader.otherExpenses}}</label>
			</div>
           </div> -->

							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">Reason</label>
								<label class="col-md-5 control-label font-bold" ng-if="isView">Reason</label>
								<div class="col-md-7" ng-if="!isView">
									<selectivity list="reasonList"
										property="thirdPartyHeader.reasonId" id="reason_id"></selectivity>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.reasonId}}</label>
								</div>
							</div>

							<!-- <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">EWRI  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">EWRI  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="thirdPartyHeader.ewri" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.ewri}}</label>
			</div>
           </div>
           
           <div class="form-group">     
            <label class="col-md-5 control-label" ng-if="!isView">LSMGO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">LSMGO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="thirdPartyHeader.lsmgobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{thirdPartyHeader.lsmgobunkerCost}}</label>
			</div>
           </div> -->

							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Modified By</label>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.modifiedBy}}</label>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Modified Date</label>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.modifiedDate}}</label>
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				
				
				<!-- -------------------- Bound allocation fields ----------------------- -->


				<div class="row m-b-md">


					<!-- -------------- Column for Total Tues heading ----------- -->

					<div class="col-12">
						<h5 class="text-lg text-danger font-bold m-l-md">Total Tues</h5>
					</div>


					<!-- -------------- Column for Total Tues form controls --------------- -->
					<div class="col-12">

						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">EB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">EB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.ebAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.ebAllocation}}</label>
								</div>
							</div>
						</div>

						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">WB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">WB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.wbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.wbAllocation}}</label>
								</div>
							</div>
						</div>

						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">NB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">NB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.nbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.nbAllocation}}</label>
								</div>
							</div>
						</div>

						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">SB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">SB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.sbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.sbAllocation}}</label>
								</div>
							</div>
						</div>

					</div>


					<!-- -------------- Column for Weight Heading -->

					<div class="col-12">
						<h5 class="text-lg text-danger font-bold m-l-md">Weight</h5>
					</div>


					<!-- -------------- Column for Weight Heading form controls -->
					<div class="col-12">
						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">EB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">EB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.ebAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.ebAllocationWeight}}</label>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">WB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">WB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.wbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.wbAllocationWeight}}</label>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">NB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">NB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.nbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.nbAllocationWeight}}</label>
								</div>
							</div>
						</div>
						<div class="col-sm-3 col-xs-6 ">
							<div class="form-group">
								<label class="col-md-5 control-label" ng-if="!isView">SB
									Allocation </label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">SB Allocation </label>
								<div class="col-md-7" ng-if="!isView">
									<input type="text"
										data-ng-model="thirdPartyHeader.sbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{thirdPartyHeader.sbAllocationWeight}}</label>
								</div>
							</div>
						</div>
					</div>


				</div>


				<!-- --------- ---------------- -->
				
				
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div style="overflow: inherit; height: auto; width: 100%">
							<div id="dateTimepicker" style="display: none"></div>
							<div id="thirdParty" class="handsontable scheduleVoyageTable"></div>
						</div>
					</div>
				</div>
				<div class="form-actions">
					<div class="row m-t-sm">
						<div class="col-sm-12 col-md-4 col-lg-6">
							<div class="form-group hidden-group">
								<label class="col-md-5 control-label" ng-if="!isView">Total
									Port Stay Time</label> <label class="col-md-5 control-label font-bold"
									ng-if="isView">Total Port Stay Time</label>
								<div class="col-md-3">
									<input type="text" id="portTime"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
							</div>
						</div>
						<div class="col-sm-12 col-md-4 col-lg-6">
							<div class="form-group hidden-group">
								<label class="col-md-7 control-label" ng-if="!isView">Total
									Steaming Time</label> <label class="col-md-7 control-label font-bold"
									ng-if="isView">Total Steaming Time</label>
								<div class="col-md-3">
									<input type="text" id="steamingTime"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
							</div>
						</div>
					</div>
					<div class="row">
						<div class="col-sm-12 col-md-4 col-lg-4"></div>
						<div class="col-sm-12 col-md-4 col-lg-4">
							<div class="form-group hidden-group">
								<label class="col-md-4 control-label" ng-if="!isView">Total
									Voyage Time</label> <label class="col-md-4 control-label font-bold"
									ng-if="isView">Total Voyage Time</label>
								<div class="col-md-7">
									<input type="text" id="voyageTime"
										class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
								</div>
							</div>
						</div>

						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" id="save" type="submit"
									ng-click="validated=true" type="submit">
									<i class="fa fa-save"></i> Save
								</button>
								<!--  Added Export button -->
								<security:authorize access="hasRole('${form_code}_${invoice_alloc}')">
								<button class="btn btn-primary " id="excel_export"
									ng-click="exportData();" type="button">
									<i class="fa fa-save"></i> Export Excel
								</button>
								</security:authorize>
								<!--  -------------------- -->
									<a id="tbPdfExport" style="display:none" href="assets/excelDocument/thirdpartyvoyage.xls" download="thirdpartyvoyage.xls"></a>
								<button class="btn btn-danger " type="button" id="cancel"
									ng-model="cancel" ng-click="cancel();">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
			</form>
		</div>
	</div></tab>
	<tab heading="Vessel Allocation">
 <form class="form-horizontal" name="vesselSectorForm" role="form"  novalidate>
      <div class="well"  >
       <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
         <div>
          <div class="row ">
           <fieldset>
            <div class="col-sm-12 col-md-4 col-lg-4">
             <div class="form-group">
              <label class="col-md-6 control-label">
               From Date
               <span style="color: red;">*</span>
              </label>
              <div class="col-md-6">
               <ng-bs3-datepicker data-ng-model="vesselSectorData.vesFromDate" property="vesselSectorData.vesFromDate" id="vesFromDate" name="vesFromDate"
                validation="required" date-format="DD/MM/YYYY" friendly-name="From Date" form-name="vesselSectorForm"/>
              </div>
             </div>
            </div>
            <div class="col-sm-12 col-md-4 col-lg-4">
             <div class="form-group">
              <label class="col-md-6 control-label">
               To Date
               <span style="color: red;">*</span>
              </label>
              <div class="col-md-6">
               <ng-bs3-datepicker property="vesselSectorData.vesToDate" ng-model="vesselSectorData.vesToDate" id="vesToDate" name="vesToDate"
                validation="required" date-format="DD/MM/YYYY" friendly-name="To Date" form-name="vesselSectorForm"></ng-bs3-datepicker>
              </div>
             </div>
            </div>
           </fieldset>
          </div>
          <div class="row m-t-sm">
           <div class="col-md-12">
            <table class="table table-striped b-t b-light">
             <thead>
              <tr>
               <th class="width_1">SELECT</th>
               <th class="width_1">S.No</th>
               <th class="width_6 text-center">
                JV Partner Account
                <span style="color: red;">*</span>
               </th>
               <th class="width_3 text-center">
                Total Teus
                <span style="color: red;">*</span>
               </th>
               <th class="width_3 text-center">
                Weight
                <span style="color: red;">*</span>
               </th>
               <th class="width_3 text-center">
                Percentage
                <span style="color: red;">*</span>
               </th>
              </tr>
             </thead>
             <tbody ng-repeat="(tIndex, vesselAllocation) in vesselSectorData.vesselTab" >
              <tr>
               <td>
                <label class="i-checks m-b-none">
                 <input type="checkbox" ng-model="vesselAllocation.select" id="section{{tIndex}}">
                 <i></i>
                </label>
               </td>
               <td>
                <label for="serialNo" class="control-label col-xs-4">{{tIndex+1}}</label>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <selectivity list="jvPartnerList" property="vesselAllocation.customerCode" id="customerCode{{tIndex}}" name="{{ 'customerCode' + tIndex }}"
                   form-name="vesselSectorForm" ng-model="vesselAllocation.customerCode" validation="required"
                   friendly-name="{{ 'Row' + (tIndex+1) + '(JV Partner Account)'}}"></selectivity>
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" id="totalTeus{{tIndex}}" name="{{ 'totalTeus' + tIndex }}" 
                  data-ng-model="vesselAllocation.totalTeus" property="vesselAllocation.totalTeus" validation="required|numeric"
                   friendly-name="{{ 'Row' + (tIndex+1) + '(Total Teus)'}}" form-name="vesselSectorForm" />
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" id="weight{{tIndex}}" name="{{ 'weight' + tIndex }}"
                   data-ng-model="vesselAllocation.weight" property="vesselAllocation.weight" validation="required|numeric"
                   friendly-name="{{ 'Row' + (tIndex+1) + '(Weight)'}}" form-name="vesselSectorForm" />
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" id="percentage{{tIndex+1}}" name="{{ 'percentage' + tIndex }}"
                   property="vesselAllocation.percentage" data-ng-model="vesselAllocation.percentage"
                   validation="required|numeric" form-name="vesselSectorForm"
                   friendly-name="{{ 'Row' + (tIndex+1) + '(Percentage)'}}" />
                 </div>
                </div>
               </td>
              </tr>
             </tbody>
            </table>
            <div class="padding-right-5">
             <button ng-click="addRowVesselAlloc(vesselSectorData.vesselTab)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
              <i class="fa fa-plus"></i>
             </button>
             <button ng-click="removeRow(vesselSectorData.vesselTab,'V')" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
              <i class="fa  fa-trash-o"></i>
             </button>
             <div></div>
            </div>
           </div>
          </div>
         </div>
        </div>
       </div>
      </div>
        <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
      <button ng-model="add" class="btn btn-success ng-pristine ng-valid ng-scope ng-touched" ng-if="!vesselSectorData.isEdit" type="button" ng-click="saveVoyagePriority(vesselSectorForm,vesselSectorData,'V')" style="">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
    </form>
      </tab>
  <tab heading="Priority Allocation" >
  <form class="form-horizontal" name="priorityAllocForm" role="form"  novalidate>
      <div class="well">
       <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
         <div>
          <div class="row padding-top-15">
           <div class="col-md-12">
            <table class="table table-striped b-t b-light">
             <thead>
              <tr>
               <th class="width_1">SELECT</th>
               <th class="width_1">S.No</th>
               <th class="width_4">Customer</th>
               <th class="width_4 text-center">
                POL
               </th>
               <th class="width_4 text-center">
                Total Teus
               </th>
               <th class="width_4 text-center">
                Weight
               </th>
               <th class="width_4 text-center">
                Percentage
               </th>
              </tr>
             </thead>
             <tbody ng-repeat="(trIndex, priorityAllocation) in vesselSectorData.priorityTab">
              <tr>
               <td>
                <label class="i-checks m-b-none">
                 <input type="checkbox" ng-model="priorityAllocation.select" id="section{{trIndex}}">
                 <i></i>
                </label>
               </td>
               <td>
                <label for="serialNo" class="control-label col-xs-4">{{trIndex+1}}</label>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <selectivity list="customerList" property="priorityAllocation.customerCode"  
                   ng-model="priorityAllocation.customerCode" 
                   id="customerCode{{tIndex+1}}" name="{{ 'customerCode' + tIndex }}"
                   form-name="priorityAllocForm"  validation="required"
                   friendly-name="{{ 'Row' + (tIndex+1) + '(Customer)'}}"
                  ></selectivity>
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <selectivity list="polList" property="priorityAllocation.pol" id="pol{{trIndex+1}}" name="{{ 'polCode' + trIndex }}"
                    ng-model="priorityAllocation.pol" ></selectivity>
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" name="totalTeus" data-ng-model="priorityAllocation.totalTeus" 
                    property="priorityAllocation.totalTeus" ng-pattern-restrict="{{numExp}}"/>
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" name="weight" data-ng-model="priorityAllocation.weight" 
                    property="priorityAllocation.weight" ng-pattern-restrict="{{numExp}}"/>
                 </div>
                </div>
               </td>
               <td>
                <div class="row">
                 <div class="col-xs-12">
                  <input type="text" class="text-right form-control input-sm" name="percentage" data-ng-model="priorityAllocation.percentage" 
                   property="priorityAllocation.percentage" ng-pattern-restrict="{{numExp}}"/>
                 </div>
                </div>
               </td>
              </tr>
             </tbody>
            </table>
            <div class="padding-right-5">
             <button ng-click="addRowPriority(vesselSectorData.priorityTab)" class="btn btn-sm btn-info" tooltip="Add Row" type="button">
              <i class="fa fa-plus"></i>
             </button>
             <button ng-click="removeRow(vesselSectorData.priorityTab,'P')" class="btn btn-sm btn-danger" type="button" tooltip="Delete">
              <i class="fa  fa-trash-o"></i>
             </button>
             <div></div>
            </div>
           </div>
          </div>
         </div>
        </div>
       </div>
      </div>
      <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <!-- ngIf: !vesselSectorData.isEdit --><button ng-model="add" class="btn btn-success ng-pristine ng-valid ng-scope ng-touched" ng-if="!vesselSectorData.isEdit" type="button" ng-click="saveVoyagePriority(priorityAllocForm,vesselSectorData,'C')" style="">
        <i class="fa fa-save"></i>
        Save
       </button><!-- end ngIf: !vesselSectorData.isEdit -->
       <!-- ngIf: vesselSectorData.isEdit -->
       <button class="btn btn-danger" type="reset" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
    </form>
	   </tab>
	
</tabset>

</div>
	

</div>
