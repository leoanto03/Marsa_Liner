<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<link href="/css/schedule-voyage-handson.css" rel="stylesheet" type="text/css">
<input type="hidden" value="${form_code}" id="form_code_id">
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
		 <div class="panel-heading panel-heading-form font-bold">
		   <ol class="breadcrumb inline-block padding-left-0">
		    <li>
		     <a>Operations</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.finance.controlscreen">Voyage</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.finance.controlscreen.customer">Plan Voyage</a>
		    </li>
		    <li>
		     <a x-ui-sref="app.finance.controlscreen.customer-add">Add</a>
		    </li>
		   </ol>
		  </div>
		  <marquee style="color: #FF4500;font-weight: 400;" onmouseover="this.stop();" onmouseout="this.start();" scrolldelay="125">
		Latest Changes:- Included 
		Option to insert ports in between,except ports where loading has already been approved.</i>
		</marquee>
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

			<div id="myDIV" ng-if="!voyagecheck && (isEdit==true || isView==true)">
				<h4>Port Sequence Mismatch in Booking/Loading</h4>
			</div>
			<div id="myDIV1" ng-if="voyagecheck && (isEdit==true || isView==true)">
				<h4>Port Sequence Matching with Booking/Loading</h4>
			</div>
		</div>


		<tabset justified="true" class="tab-container">
	   <tab heading="Voyage">
<!-- <div class="panel panel-default"> -->
		<!-- <div class="form-header font-bold">Plan Voyage  </div> -->
	  <div class="panel-body">
		  <form class="form-horizontal" name="bookingRequestForm" role="form" ng-submit="validatePlanVoyage(vesselSectorData);" novalidate>
         <div class="row m-t-sm">
	   <div class="col-sm-3 col-xs-6 ">
          <fieldset>
           
           <!-- <div class="form-group">
            <label class="col-md-5 control-label  vessel-text" ng-if="!isView">Flag  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Flag  <span style="color: red;">*</span></label>
           
            <div class="col-md-7" ng-if="isEdit === false && isView === false">
	            <selectivity list="companyList" property="planVoyageHeader.companyCode" id="vessel_id"></selectivity>
            </div>
			<div class="col-md-7" ng-if="isEdit">
			   <input type="text" readOnly="readonly" data-ng-model="planVoyageHeader.companyCode" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
			</div>
			<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.companyCode}}</label>
			</div>
           </div> -->
           
             <div class="form-group">
         
         
            <label class="col-md-5 control-label" ng-if="!isView">Schedule Start Date  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Schedule Start Date  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <!--  <bootstrapdatetimepicker  property="planVoyageHeader.schStartDate" id="sch_start_date"></bootstrapdatetimepicker> -->
              <ng-bs3-datepicker data-ng-model="planVoyageHeader.schStartDate" date-format="DD/MM/YYYY HH:mm" id="sch_start_date"
        />
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.schStartDate}}</label>
			</div>
           </div>
           
             <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Charter Hire Cost<span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Charter Hire Cost  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.hireCost" class="form-control input-sm ng-pristine ng-valid ng-touched"  oninput="this.value = this.value.replace(/[^0-9]/g, '')" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.hireCost}}</label>
			</div>
           </div>
           
             <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Proforma Insurance</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Proforma Insurance</label>
            <div class="col-md-7 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.proformaInsurance" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.proformaInsurance}}</label>
			</div>
            </div>
         
            
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">EWRI  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">EWRI  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.ewri" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.ewri}}</label>
			</div>
           </div>
           
            <div class="form-group hidden-group">
            <label class="col-md-5 control-label" ng-if="!isView">Next Voyage Service</label>
               <label class="col-md-5 control-label font-bold" ng-if="isView">Next Voyage Service</label>
             <div class="col-md-7" ng-if="isEdit ===false && isView === false">
            <selectivity list="nextserviceList" property="planVoyageHeader.nextsectorId" id="nextservice_id"></selectivity>
            </div>
             <div class="col-md-7" ng-if="isEdit">
             <!-- <selectivity list="nextserviceList" property="planVoyageHeader.nextsectorId" id="nextservice_id"></selectivity> -->
			   <input type="text" readOnly="readonly" data-ng-model="planVoyageHeader.nextsectorId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input> 
			</div>
			 <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.nextsectorId}}</label>
			</div>
           </div>
         
           <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">THC Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">THC Cost <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="planVoyageHeader.thcCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.thcCost}}</label>
			</div>
           </div> 
           
           <div class="form-group">
           <label class="col-md-5 control-label" ng-if="!isView">IPA STEVEDORING <span
									style="color: red;">*</span></label>
           <label class="col-md-5 control-label font-bold" ng-if="isView">IPA STEVEDORING</label>
           <div class="col-md-7" ng-if="!isView" >
             <input type="text" data-ng-model="planVoyageHeader.ipaSteve" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.ipaSteve}}</label>
			</div>
           </div>
             
            
          </fieldset>
         </div>
         <div class="col-sm-3 col-xs-6 ">
          <fieldset>
             <div class="form-group">
            <label class="col-md-5 control-label  vessel-text" ng-if="!isView">Vessel  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Vessel  <span style="color: red;">*</span></label>
           
            <div class="col-md-7" ng-if="isEdit === false && isView === false">
	            <selectivity list="vesselList" property="planVoyageHeader.vesselCode" id="vessel_id"></selectivity>
            </div>
			<div class="col-md-7" ng-if="isEdit">
			   <input type="text" readOnly="readonly" data-ng-model="planVoyageHeader.vesselName" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
			</div>
			<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.vesselName}}</label>
			</div>
           </div>
         
           <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Schedule End Date  <span style="color: red;">*</span></label>
              <label class="col-md-5 control-label font-bold" ng-if="isView">Schedule End Date  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
            <!-- <bootstrapdatetimepicker  property="planVoyageHeader.schEndDate" id="sch_end_date"></bootstrapdatetimepicker> -->
            <ng-bs3-datepicker data-ng-model="planVoyageHeader.schEndDate" date-format="DD/MM/YYYY HH:mm" id="sch_end_date"
        />
            </div>
             <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.schEndDate}}</label>
			</div>
           </div>
            
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Total Agency Cost</label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">Total Agency Cost</label>
            <div class="col-md-7 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.agencyCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7 inputGroupContainer" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.agencyCost}}</label>
			</div>
            </div>
            
              <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">GO-RV Bunker Cost    <span style="color: red;">*</span></label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">GO-RV Bunker Cost    <span style="color: red;">*</span></label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.gobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.gobunkerCost}}</label>
			</div>
           </div>
           
          
             <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Charter Liability  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">Charter Liability  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.charterLiability" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.charterLiability}}</label>
			</div>
           </div>
           
                 
           
           <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Proforma Days</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Proforma Days</label>
            <div class="col-md-2 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.proformaDays" class="form-control input-sm ng-pristine ng-valid ng-touched" placeholder="Days"  ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"  style="width: 50px;"></input>
            </div>
             <div class="col-md-2 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.proformaHours" class="form-control input-sm ng-pristine ng-valid ng-touched" placeholder="Hours" ng-pattern-restrict="^\d+(?:\.\d{0,0})?$"  style="width: 50px;"></input>
            </div>
             <div class="col-md-2 inputGroupContainer" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.proformaMins" class="form-control input-sm ng-pristine ng-valid ng-touched" placeholder="Min" ng-pattern-restrict="^\d+(?:\.\d{0,0})?$" style="width: 50px;"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.proformaDays}} Days {{planVoyageHeader.proformaHours}} Hours {{planVoyageHeader.proformaMins}} Mins</label>
			</div>
            </div>

							<div class="form-group" ng-if="isView==false">
								<label class="col-md-5 control-label">Previous
									Voyage<span style="color: red;">*</span></label>
								<div class="col-md-7" ng-if="!isView">
									<selectivity list="voyageList1"
										property="planVoyageHeader.voyageNo" id="voyageNo"></selectivity>
								</div>
								<label class="col-md-5 control-label  vessel-text">Is
									First Voyage</label>
								<div class="col-md-7">
									<input type="checkbox" class="checkbox style-0"
										checked="checked"
										ng-click="preVoyageValidation(planVoyageHeader.preVoyageRequired)"
										name="preVoyageRequired"
										ng-model="planVoyageHeader.preVoyageRequired"> <i></i>
								</div>
							</div>

							<div class="form-group" ng-if="isView==true">
								<label class="col-md-5 control-label font-bold" >Previous Voyage</label> 
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.voyageNo}}</label>
								</div>
							</div>

							<div class="form-group">
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Created By </label>
           	
           	<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.createdBy}}</label>
			</div>
           </div>
           
             <div class="form-group">
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Created Date </label>
           
			<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.createdDate}}</label>
			</div>
           </div>
           
          </fieldset>
         </div>
         <div class="col-sm-3 col-xs-6 ">
          <fieldset>
          
           <div class="form-group hidden-group">
            <label class="col-md-5 control-label" ng-if="!isView">Service  <span style="color: red;">*</span></label>
               <label class="col-md-5 control-label font-bold" ng-if="isView">Service  <span style="color: red;">*</span></label>
             <div class="col-md-7" ng-if="isEdit ===false && isView === false">
            <selectivity list="serviceList" property="planVoyageHeader.sectorId" id="service_id"></selectivity>
            </div>
             <div class="col-md-7" ng-if="isEdit">
			   <input type="text" readOnly="readonly" data-ng-model="planVoyageHeader.sectorId" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
			</div>
			 <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.sectorId}}</label>
			</div>
           </div>
           
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">FO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">FO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="planVoyageHeader.foBunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.foBunkerCost}}</label>
			</div>
           </div>
        
         <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Misc Cost</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Misc Cost</label>
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.miscCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
             <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.miscCost}}</label>
			</div>
           </div>
           
           <div class="form-group ">
            <label class="col-md-5 control-label" ng-if="!isView">Vessel Operator  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Vessel Operator  <span style="color: red;">*</span></label>
             <div class="col-md-7" ng-if="!isView">
            <selectivity list="mloShortNameList" property="planVoyageHeader.mloShortName" id="mlo_id"></selectivity>
            </div>
			 <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.mloShortName}}</label>
			</div>
           </div>
        
          <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">AWRP  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">AWRP  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.awrp" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.awrp}}</label>
			</div>
           </div>
           
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">VLSFO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">VLSFO-RV Bunker Cost <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="planVoyageHeader.vlsfobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.vlsfobunkerCost}}</label>
			</div>
           </div>         
                
             <div class="form-group">
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Modified By </label>
           	
           	<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.modifiedBy}}</label>
			</div>
           </div>
           
             <div class="form-group">
            <label class="col-md-5 control-label  vessel-text font-bold" ng-if="isView">Modified Date </label>
           
			<div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.modifiedDate}}</label>
			</div>
           </div>
          </fieldset>
         </div>
         <div class="col-sm-3 col-xs-6">
         
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Activity Type  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Activity Type  <span style="color: red;">*</span></label>
             <div class="col-md-7" ng-if="isEdit ===false && isView ===false">
            <selectivity list="activityTypes" property="planVoyageHeader.activityCode" id="activity_id"></selectivity>
            </div>
             <div class="col-md-7" ng-if="isEdit">
             <input type="text" readonly="readonly" data-ng-model="planVoyageHeader.activityName" id=activity_id class="form-control input-sm ng-pristine ng-valid ng-touched">
             </div>
             <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.activityName}}</label>
			</div>
           </div>
           
           
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Proforma Port Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Proforma Port Cost  <span style="color: red;">*</span></label>
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.portCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.portCost}}</label>
			</div>
           </div>
       
           <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Other Expenses</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Other Expenses</label>
            <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.otherExpenses" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^[0-9\.]+$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.otherExpenses}}</label>
			</div>
           </div>
           
            <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Reason</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Reason</label>
            <div class="col-md-7" ng-if="!isView">
            <selectivity list="reasonList" property="planVoyageHeader.reasonId" id="reason_id"></selectivity>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.reasonId}}</label>
			</div>
           </div>
            
                <div class="form-group">
            <label class="col-md-5 control-label" ng-if="!isView">Add Comm  </label>
             <label class="col-md-5 control-label font-bold" ng-if="isView">Add Comm  </label>
          
             <div class="col-md-7" ng-if="!isView">
            <input type="text" data-ng-model="planVoyageHeader.addComm" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.addComm}}</label>
			</div>
           </div>
           
           <div class="form-group">     
            <label class="col-md-5 control-label" ng-if="!isView">LSMGO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">LSMGO-RV Bunker Cost  <span style="color: red;">*</span></label>
            <div class="col-md-7" ng-if="!isView">
             <input type="text" data-ng-model="planVoyageHeader.lsmgobunkerCost" class="form-control input-sm ng-pristine ng-valid ng-touched" ng-pattern-restrict="^(?!.*\..*\.)[0-9\.]{1,10}$"></input>
            </div>
            <div class="col-md-7" ng-if="isView">
			  <label class="control-label">{{planVoyageHeader.lsmgobunkerCost}}</label>
			</div>
           </div>
           
           
            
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
										data-ng-model="planVoyageHeader.ebAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.ebAllocation}}</label>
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
										data-ng-model="planVoyageHeader.wbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.wbAllocation}}</label>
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
										data-ng-model="planVoyageHeader.nbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.nbAllocation}}</label>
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
										data-ng-model="planVoyageHeader.sbAllocation"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.sbAllocation}}</label>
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
										data-ng-model="planVoyageHeader.ebAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.ebAllocationWeight}}</label>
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
										data-ng-model="planVoyageHeader.wbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.wbAllocationWeight}}</label>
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
										data-ng-model="planVoyageHeader.nbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.nbAllocationWeight}}</label>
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
										data-ng-model="planVoyageHeader.sbAllocationWeight"
										class="form-control input-sm ng-pristine ng-valid ng-touched"
										ng-pattern-restrict="^[0-9\.]+$"></input>
								</div>
								<div class="col-md-7" ng-if="isView">
									<label class="control-label">{{planVoyageHeader.sbAllocationWeight}}</label>
								</div>
							</div>
						</div>
					</div>


				</div>


				<!-- --------- ---------------- -->


<div class="row">
      <div class="col-sm-12 col-md-12 col-lg-12">
         <div style="overflow: inherit; height: auto; width: 100%">
         <div id="dateTimepicker" style="display:none">
         </div>
       <div id="planVoyage" class="handsontable scheduleVoyageTable"></div>
      </div>
     </div>
     <div class="col-md-5 m-t-lg" style="color:red;" ng-if="handsonData.length > 0">
      * Please select "Next Voyage" flag for ports only applicable for next voyage<br>
 	  * To Change Voyage Sequence Number please change the same in Schedule
     </div>
     </div>
    <div class="form-actions">
         <div class="row m-t-sm">
	   <div class="col-sm-12 col-md-4 col-lg-6">
	    <div class="form-group hidden-group">
            <label class="col-md-5 control-label" ng-if="!isView">Total Port Stay Time</label>
            <label class="col-md-5 control-label font-bold" ng-if="isView">Total Port Stay Time</label>
             <div class="col-md-3" >
            <input type="text"   id="portTime" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
            
           </div>
	   </div>
	   <div class="col-sm-12 col-md-4 col-lg-6">
	    <div class="form-group hidden-group">
            <label class="col-md-7 control-label" ng-if="!isView">Total Steaming Time</label>
            <label class="col-md-7 control-label font-bold" ng-if="isView">Total Steaming Time</label>
             <div class="col-md-3" >
            <input type="text"  id="steamingTime" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
             
           </div>
	   </div>
	   </div>
	   <div class="row">
	   <div class="col-sm-12 col-md-4 col-lg-4"></div>
	    <div class="col-sm-12 col-md-4 col-lg-4">
	    <div class="form-group hidden-group">
            <label class="col-md-4 control-label" ng-if="!isView">Total Voyage Time</label>
            <label class="col-md-4 control-label font-bold" ng-if="isView">Total Voyage Time</label>
             <div class="col-md-7" >
            <input type="text" id="voyageTime" class="form-control input-sm ng-pristine ng-valid ng-touched"></input>
            </div>
             
           </div>
	   </div>
	   
     <div class="row">
      <div class="col-md-12">
       <security:authorize access="hasAnyRole('${form_code}_${add}','${form_code}_${modify}')">
       <button class="btn btn-success " id="save" type="submit" ng-click="validated=true" type="submit">
        <i class="fa fa-save"></i>
        Save
       </button>
       </security:authorize>
            <a id="tbPdfExport" stype="display:none" href="/assets/excelDocument/scheduleVoyage.xls" download="scheduleVoyage.xls"></a>
       <button class="btn btn-danger " type="button" id="cancel" ng-model="cancel" ng-click="cancel();">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
    </form>
</div>
<!-- </div> -->
 <div class="row">
	 	<div class="col-sm-12 col-md-12 col-lg-12">		 	     
	        <span class ="padding-left-10">
		 		<a class="btn btn-primary btn-sm" data-ng-click="algorithmView()"> Algorithm </a>	         	
	        </span>
        </div>
	 </div>
</div>
</tab>
 <tab heading="Vessel Allocation">
 <form class="form-horizontal" name="vesselSectorForm" role="form"  novalidate>
      <div class="well"  >
       <div class="row">
        <div class="col-sm-12 col-md-12 col-lg-12">
         <div>
          <div class="row ">
           <fieldset>
            <div class="col-sm-12 col-md-5 col-lg-4">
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
           <div class="col-sm-12 col-md-6 col-lg-10">
											<fieldset>												
													 <div class="form-group col-md-5 col-lg-4">
														<label class="col-md-10 control-label">EB
															Allocation</label>
															</div>
															<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.ebAllocation"
																name="ebAllocation" friendly-name="EB Allocation"
																validation="numeric" id="ebAllocation" />
														</div>
														</div>
														<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.ebAllocationWeight"
																name="ebAllocationWeight" friendly-name="EB Allocation Weight"
																validation="numeric" id="ebAllocationWeight" />
														</div>
														</div>
													  <div class="form-group col-md-5 col-lg-4">
														<label class="col-md-10 control-label">WB
															Allocation</label>
															</div>
															<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.wbAllocation"
																name="wbAllocation" friendly-name="WB Allocation"
																validation="numeric" id="wbAllocation" />
														</div>	
														</div>
														<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.wbAllocationWeight"
																name="wbAllocationWeight" friendly-name="WB Allocation Weight"
																validation="numeric" id="wbAllocationWeight" />
														</div>
														</div>
														<div class="form-group col-md-5 col-lg-4">												
													<label class="col-md-10 control-label">NB Allocation</label>
													</div>
															<div class="form-group col-md-5 col-lg-4">
													<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
														<input type="text" class="form-control input-sm"
															data-ng-model="vesselSectorData.nbAllocation"
															name="nbAllocation" friendly-name="NB Allocation"
															validation="numeric" id="nbAllocation" />
													</div>
													</div>
													<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.nbAllocationWeight"
																name="nbAllocationWeight" friendly-name="NB Allocation Weight"
																validation="numeric" id="nbAllocationWeight" />
														</div>
														</div>
													<div class="form-group col-md-5 col-lg-4">
													<label class="col-md-10 control-label">SB Allocation</label>
													</div>
															<div class="form-group col-md-5 col-lg-4">
													<div class="col-md-7 inputGroupContainer"><span>Total Tues</span>
														<input type="text" class="form-control input-sm"
															data-ng-model="vesselSectorData.sbAllocation"
															name="sbAllocation" friendly-name="SB Allocation"
															validation="numeric" id="sbAllocation" />
													</div> 
												</div>	
												<div class="form-group col-md-5 col-lg-4">
														<div class="col-md-7 inputGroupContainer"><span>Weight</span>
															<input type="text" class="form-control input-sm"
																data-ng-model="vesselSectorData.sbAllocationWeight"
																name="sbAllocationWeight" friendly-name="SB Allocation Weight"
																validation="numeric" id="sbAllocationWeight" />
														</div>
														</div> 								
										</fieldset>
										</div>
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
      <security:authorize access="hasAnyRole('${form_code}_${add}','${form_code}_${modify}')">
      <button ng-model="add" class="btn btn-success ng-pristine ng-valid ng-scope ng-touched" ng-if="!vesselSectorData.isEdit" type="button" ng-click="saveVoyagePriority(vesselSectorForm,vesselSectorData,'V')" style="">
        <i class="fa fa-save"></i>
        Save
       </button>
      </security:authorize>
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
       <security:authorize access="hasAnyRole('${form_code}_${add}','${form_code}_${modify}')">
       <!-- ngIf: !vesselSectorData.isEdit --><button ng-model="add" class="btn btn-success ng-pristine ng-valid ng-scope ng-touched" ng-if="!vesselSectorData.isEdit" type="button" ng-click="saveVoyagePriority(priorityAllocForm,vesselSectorData,'C')" style="">
        <i class="fa fa-save"></i>
        Save
       </button><!-- end ngIf: !vesselSectorData.isEdit -->
       </security:authorize>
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
<script type="text/ng-template" id="algorithmModal">
<div class="modal-header"> Voyage Creation Algorithm</div>
<div class="row">
<div class="width_90 m-n-auto">
	<iframe title=' Voyage Creation Algorithm' class='' 
        width='625' height='500' src='assets/algorithm_Docs/Voyage_Creation_Algorithm.pdf'
         allowfullscreen='true' frameborder='0' align="center"></iframe>
</div>
</div>
<div class="modal-footer">
	<button class="btn btn-danger" ng-click="closeHelpDialog()">Close</button>
</div>
</script> 