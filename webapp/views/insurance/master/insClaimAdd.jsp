<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <form name="insClaimForm" method="post" class="form-horizontal" novalidate>
    <div class="row pl2pc pr10pc">
	    <div class="col-sm-12 col-md-12 col-lg-12">
	    	 <div class="col-md-4">
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Claim Ref No</label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm" name="Claim Ref No" ng-model="insClaimBean.insClaimRefNo">
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Total Loss</label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Total Loss" name="Total Loss" ng-model="insClaimBean.totalLoss"
			         validation="float">
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Club Reimbursement</label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Club Reimbursement" name="Club Reimbursement"
			         ng-model="insClaimBean.clubReimbursement" validation="float">
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Remarks</label>
			       <div class="col-md-7">
			        <textarea rows="2" cols="5" class="form-control input-sm" ng-model="insClaimBean.remarks" name="Remarks" friendly-name="Remarks" validation="required"></textarea>
			       </div>
			     </div>
	    	 </div>
	    	 <div class="col-md-4">
	    	 	 <div class="form-group">
			       <label class="col-md-5 control-label">Club</label>
			       <div class="col-md-7">
			        <select class="form-control input-sm" ng-model="insClaimBean.clubCode" ng-options="club.clubCode as club.clubName for club in clubList" name="Club Name"
			         friendly-name="Club Name" validation="required"></select>
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Status</label>
			       <div class="col-md-7">
			        <select class="form-control input-sm" ng-model="insClaimBean.statusCode" ng-options="status.id as status.text for status in statusList" name="Status Name"
			         friendly-name="Status Name" validation="required"></select>
			       </div>
			    </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Marsa Loss</label>
			       <div class="col-md-7">
			        <input type="text" class="form-control input-sm text-right" friendly-name="Marsa Loss" name="Simatech Loss" ng-model="insClaimBean.simatechLoss"
			         validation="float">
			       </div>
			      </div>
			      
	    	 </div>
	    	 <div class="col-md-4">
	    	 	<div class="form-group">
			       <label class="col-md-5 control-label">Vessel</label>
			       <div class="col-md-7">
			        <select class="form-control input-sm" ng-model="insClaimBean.vesselCode" ng-options="vessel.id as vessel.text for vessel in vesselList" name="Vessel Name"
			         friendly-name="Vessel Name" validation="required"></select>
			       </div>
			     </div>
			      <div class="form-group">
			       <label class="col-md-5 control-label">Incident Date</label>
			       <div class="col-md-7">
			        <ng-bs3-datepicker data-ng-model="insClaimBean.incidentDate" />
			       </div>
			     </div>
			     <div class="form-group">
			       <label class="col-md-5 control-label">Claims / Descriptions</label>
			       <div class="col-md-7">
			        <textarea rows="2" cols="5" class="form-control input-sm" ng-model="insClaimBean.claimsDesc" name="Claims Descriptions" 
			        friendly-name="Claims Descriptions"
			         validation="required"></textarea>
			       </div>
			     </div>
	    	 </div>
	    </div> <!-- /col-sm-12, col-md-12, col-lg-12 -->     
     
     
    </div> <!-- /row -->
    <div class="table-responsive clear">
    	<table class="table table-striped b-t b-light">
	        <thead>
	          <tr>
	            <th colspan=1 class="width_1"></th>
	            <th colspan=1 class="width_10 text-center">Claim Ref No</th>
	            <th colspan=1 class="width_13 text-center">Club</th>
	            <th colspan=1 class="width_15 text-center">Vessel</th>
	            <th colspan=1 class="width_13 text-center">Total Loss</th>
	            <th colspan=1 class="width_13 text-center">Club Reimbursement</th>
	            <th colspan=1 class="width_8 text-center">Marsa Loss</th>
	            <th colspan=1 class="width_8 text-center">Incident Date</th>
	            <th colspan=1 class="width_10 text-center">Status</th>
	            <th colspan=1 class=" width_10 text-center">Claims / Descriptions</th>
	            <th colspan=1 class=" width_10 text-center">Remarks</th>
	            <th colspan=1 class="width_1"></th>
	          </tr>
	        </thead>
	        <tbody  ng-repeat="(trIndex, row) in insClaimsModelData.claimstables">
	        	<tr>
		            <td><label class="i-checks m-b-none"> <input type="checkbox" ng-model="row.select" id="section{{trIndex}}"><i></i></label></td>
		            <td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <input type="text" class="form-control input-sm" id="companyCode{{trIndex}}" name="Claim Ref No{{trIndex}}" 
			              		 ng-model="row.insClaimRefNo" />
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <select class="form-control input-sm" ng-model="row.clubCode" 
			              		 ng-options="club.clubCode as club.clubName for club in clubList" name="Club Name"
         						friendly-name="Club Name" validation="required"></select>
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		  <select class="form-control input-sm" ng-model="row.vesselCode" 
			              		  ng-options="vessel.id as vessel.text for vessel in vesselList" name="Vessel Name"
         						friendly-name="Vessel Name" validation="required"></select>
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <input type="text" class="form-control input-sm text-right" name="Total Loss" ng-model="row.totalLoss" 
			              		 friendly-name="Total Loss" />
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		  <input type="text" class="form-control input-sm text-right" name="Club Reimbursement"
       							  ng-model="row.clubReimbursement" />
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		  <input type="text" class="form-control input-sm text-right" name="Simatech Loss" ng-model="row.simatechLoss" />
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <ng-bs3-datepicker data-ng-model="row.incidentDate" />
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <select class="form-control input-sm" ng-model="row.statusCode" ng-options="status.id as status.text for status in statusList" name="Status Name"
         							validation="required"></select>
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		  <textarea rows="7" class="form-control input-sm" ng-model="row.claimsDesc" name="Claims Descriptions" friendly-name="Claims Descriptions">
			              		  </textarea>
		        			</div>
		        		</div>
		        	</td>
		        	<td class="padding-both-side-2">
		            	<div class="row">
		            		<div class="col-xs-12">
			              		 <textarea rows="8" class="form-control input-sm" ng-model="row.remarks" name="Remarks" friendly-name="Remarks" validation="required">
			              		 </textarea>
		        			</div>
		        		</div>
		        	</td>
	        	</tr>
	        </tbody>
        </table>
    </div>
    <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       <button ng-if="!isUpdate" class="btn btn-success" type="button" ng-click="save(vesselMasterForm,vesselMasterData)">
        <i class="fa fa-save"></i>
        Save
       </button>
       <button ng-if="isUpdate" class="btn btn-success" type="button" ng-click="update(vesselMasterForm,vesselMasterData)">
        <i class="fa fa-save"></i>
        Update
       </button>
       <button type="button" class="btn btn-danger" ng-click="cancel()">
        <i class="fa fa-close"></i>
        Cancel
       </button>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>