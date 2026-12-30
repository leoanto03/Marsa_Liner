<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<style>

</style>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form " >
	<%@include file="/views/layout/panel-header-form.jsp"%>
   <div class="panel-body">
  <form name="insClaimForm" method="post" class="form-horizontal" novalidate>
  <div class="row pl2pc pr10pc">
	    <div class="col-sm-12 col-md-12 col-lg-12">
	    	 <div class="col-md-4">
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Fin Year <span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			       	 <select class="form-control input-sm" ng-model="insClaimsModelData.finYear" ng-options="yr.id as yr.text for yr in finYearList" name="FinYear"
			         friendly-name="FinYear" validation="required">
			         </select>
			        <!-- <input type="text" class="form-control input-sm" name="FinYear" ng-model="insClaimsModelData.finYear" ng-disabled="true" /> -->
			       </div>
			     </div>
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Claim Ref No<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm" name="Claim Ref No" ng-model="insClaimsModelData.insClaimRefNo" 
			        friendly-name="Claim Ref No" validation="required" />
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Total Loss<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Total Loss" name="Total Loss" ng-model="insClaimsModelData.totalLoss"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type" >
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Club Reimbursement<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Club Reimbursement" name="Club Reimbursement" ng-model="insClaimsModelData.clubReimbursement"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type">
			       </div>
			     </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Marsa Loss<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Marsa Loss" name="Simatech Loss" ng-model="insClaimsModelData.simatechLoss"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type">
			       </div>
			      </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Total Estimation<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" id="txttotalEstimation" class="form-control input-sm text-right" friendly-name="Total Estimation" name="Total Estimation" ng-model="insClaimsModelData.totalEstimation"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type">
			       </div>
			      </div>
	    	 </div>
	    	 <div class="col-md-4">
	    	 
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Claim outstanding<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Claim outstanding" name="Claim outstanding" ng-model="insClaimsModelData.claimOutstanding"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type">
			       </div>
			      </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Survey Fees<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Survey Fees" name="Survey Fees" ng-model="insClaimsModelData.surveyFees"
			         validation="required|pattern=/^-?[0-9]\d*(\.\d+)?$/:alt=Should be Numeric Type">
			       </div>
			      </div>
			      
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Club<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <select class="form-control input-sm" ng-model="insClaimsModelData.clubCode" ng-options="club.clubCode as club.clubName for club in clubList" name="Club Name"
			         friendly-name="Club Name" validation="required">
			          <option value="">Select</option> 
			         </select>
			       </div>
			     </div>
			     
			    <div class="form-group">
			       <label class="col-md-5 control-label">Remarks<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <textarea rows="5" cols="5" class="form-control input-sm" ng-model="insClaimsModelData.remarks"
			         name="Remarks" friendly-name="Remarks" validation="required"></textarea>
			       </div>
			    </div>
	    	 </div>
	    	 <div class="col-md-4">
	    	 	<div class="form-group">
			       <label class="col-md-5 control-label">Vessel <span style="color: red;"> *</span></label>
			       <!-- <div class="col-md-7">
			         <selectivity list="claimVesselList" property="insClaimsModelData.vesselCode" id="cmbVesselCode"
			        form-name="insClaimForm"  validation="required" friendly-name="Vessel"
			        name="Vessel" ng-model="insClaimsModelData.vesselCode"></selectivity>		
			       </div> -->
			       <div class="col-md-7 inputGroupContainer">
						<div class="input-group">
							<input type="text" class="form-control input-sm" id="txtClaimVessel" name="Claim Vessel"  
							ng-model="insClaimsModelData.claimVessel"  validation="required" friendly-name="Claim Vessel" 												
								typeahead="ac.id as ac.text for ac in claimVesselList| filter:$viewValue |limitTo:10"  
								typeahead-min-length='1' typeahead-input-formatter="fetchSelectedClaimVessel($model,insClaimsModelData)" />	
							
				          	<span class="input-group-addon add-on input-sm" ng-click="addClaimVessel(insClaimsModelData.claimVessel)" >
				           		<span class="fa fa-plus"></span>
				          	</span>
				        </div> 
						
					</div>
			     </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Incident Date<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <ng-bs3-datepicker ng-model="insClaimsModelData.incidentDate" id="txtincidentDate" name="Incident Date" friendly-name="Incident Date" 	
			        validation="required"/>
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Status</label>
			       <div class="col-md-7">
			        <select class="form-control input-sm" ng-model="insClaimsModelData.statusCode" ng-options="status.id as status.text for status in statusList" name="Status Name"
			         friendly-name="Status Name" validation="required">
			         <option value="">Select</option> 
			         </select>
			       </div>
			    </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Claims / Descriptions<span style="color: red;"> *</span></label>
			       <div class="col-md-7">
			        <textarea rows="5" cols="5" class="form-control input-sm" ng-model="insClaimsModelData.claimsDesc" name="Claims Descriptions" 
			        friendly-name="Claims Descriptions"
			         validation="required"></textarea>
			       </div>
			     </div>
	    	 </div>
	    </div> <!-- /col-sm-12, col-md-12, col-lg-12 -->     
    </div> <!-- /row -->
  <div class="form-actions">
     <div class="row">
      <div class="row text-center">
      <!-- <div class="col-md-3 pull-right"> -->
       <button ng-if="!isUpdate" class="btn btn-success" type="button" ng-click="save(insClaimForm,insClaimsModelData)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-if="isUpdate" class="btn btn-success" type="button" ng-click="update(insClaimForm,insClaimsModelData)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <!--  <button ng-if="!isUpdate" class="btn btn-info" type="button" ng-click="reset()">
        <i class="fa fa-undo"></i>
        Reset
       </button>   -->      
       <button class="btn btn-danger" type="button" ng-click="cancel()">
        <i class="fa fa-undo"></i>
        Clear
       </button>       
      </div>
     </div>
    </div></form>
   <div class="table-responsive " style="border: 0px solid red" st-table="displayedCollection" st-safe-src="rowCollection">
    <table class="table table-striped b-t b-light table-hover dataTable no-footer" style="border: 0px solid Red">
     <thead class="dataTables-Main-Head">
      <tr>
       <th class="width_1" style="border: 0px solid Red">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       <th class="sorting width_8" st-sort="finYear">Fin Year</th>
       <th class="sorting width_5" st-sort="clubName">Club</th>
       <th class="sorting width_8" st-sort="vesselName">Vessel</th>
       <th class="sorting width_12" st-sort="insClaimRefNo">Reference Number</th>
       <th class="sorting width_10" st-sort="incidentDate1">Incident Date</th>
       <th class="sorting width_8" st-sort="totalLoss">Total Loss</th>
       <th class="sorting width_15" st-sort="clubReimbursement">Club Reimbursement</th>
       <th class="sorting width_10" st-sort="simatechLoss">Marsa Loss</th>
       <th class="sorting width_5" st-sort="statusName">Status</th>
       <th class="width_5">Action</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objItem in displayedCollection">
       <td class="width_1">
        <label class="i-checks m-b-none">
         <input type="checkbox" name="post[]">
         <i></i>
        </label>
       </td>
       <td class="width_8" data-ng-bind="objItem.finYear"></td>
       <td class="width_5" data-ng-bind="objItem.clubName"></td>
       <td class="width_8" data-ng-bind="objItem.claimVessel"></td>
       <td class="width_12" data-ng-bind="objItem.insClaimRefNo"></td>
       <td class="width_10" data-ng-bind="objItem.incidentDate"></td>
       <td class="width_8 text-right" data-ng-bind="objItem.totalLoss"></td>
       <td class="width_15 text-right" data-ng-bind="objItem.clubReimbursement"></td>
       <td class="width_10 text-right" data-ng-bind="objItem.simatechLoss"></td>
       <td class="width_5" data-ng-bind="objItem.statusName"></td>
       <td class="td-actions width_5 text-left">
        <security:authorize access="hasRole('${form_code}_${modify}')">
         <span>
          <i class="fa  fa-pencil text-success text" data-ng-click="editRow(objItem.insClaimRefId)"></i>
         </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
         <span>
          <i class="fa  fa-trash-o text-danger text" data-ng-click="deleteRow(objItem.insClaimRefId)"></i>
         </span>
        </security:authorize>
       </td>
      </tr>
     </tbody>
    </table>
   </div>
   <%-- <footer class="panel-footer">
    <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
   </footer>
   </form> --%>
  </div> <!-- /panel-body -->
  
  <!-- wrapper-md -->
 </div>
 <!-- Panel Body close -->
</div>
