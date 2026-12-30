<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">Request Approval</div>
  <div class="panel-body">
  <div class="row" ng-if = "customerDetails.status == 'APPROVED'">
  <fieldset>
   <div class="form-group" >
   <label for="inputPassword" class="control-label col-md-5">Approve Date <span style="color: red;">*</span></label>
				<div class="col-md-5" style="margin-left: -26%;">
					<div class="input-group input-append date">
					<ng-bs3-datepicker data-ng-model="customerDetails.approveDate" id="app_date" name="Approve Date" friendly-name="Approve Date" validation="required" />
					</div>
				</div>
			</div>	
			<br>
	<div class="form-group">
						<label class="col-md-5 control-label" style="margin-left: -57%; margin-top: 5%;"> Approved By <span
							style="color: red;">*</span></label>
						<div class="col-md-5" style="margin-left: 16%; margin-top: 4%;">
							<input type="text" class="form-control input-sm"
								name="Approved By" ng-model="customerDetails.approvedBy"
								id="approvedBy" validation="required"
								friendly-name="Approved By">
						</div>
					</div>
       </fieldset>
       </div>
       <div class="row" ng-if = "customerDetails.status == 'REJECTED'">
  <fieldset>
			<div class="form-group">
   <label for="inputPassword" class="control-label col-md-5">Rejected Date <span style="color: red;">*</span></label>
				<div class="col-md-5" style="margin-left: -26%;">
					<div class="input-group input-append date">
					<ng-bs3-datepicker data-ng-model="customerDetails.rejDate" id="rej_date" name="Rejected Date" friendly-name="Rejected Date" validation="required" />
					</div>
				</div>
			</div>
				<br>
	        <div class="form-group">
	<label class="col-md-5 control-label" style="margin-left: -57%; margin-top: 5%;"> Rejected By <span style="color: red;">*</span></label>
					<div class="col-md-5" style="margin-left: 16%; margin-top: 4%;">
						<input type="text" class="form-control input-sm" name="Rejected By" ng-model="customerDetails.rejectedBy" id="rejectedBy" validation="required" friendly-name="Rejected By">
						</div>
					</div>
       </fieldset>
       </div>	
			<div class="form-group" ng-if = "customerDetails.status == 'WAITING'">
   <label for="inputPassword" class="control-label col-md-5">Information Required <span style="color: red;">*</span></label>
				<div class="col-md-5" style="margin-left: -26%;">
					 <textarea ng-model="customerDetails.informationReq" name="InformationRequired" class="form-control input-sm resize"
          validation="required" friendly-name="Information Required" id="informationReq" ></textarea>
				</div>
			</div>  <br>							
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="sendApprovalPricing()" ng-if = "customerDetails.status == 'APPROVED'">
       <i class="fa fa-check"></i>
       To Pricing
      </button>
      
       <button ng-model="add" class="btn btn-info" type="submit" class="btn btn-success" ng-click="sendApprovalPricing()" ng-if = "customerDetails.status == 'REJECTED'">
       <i class="fa fa-check"></i>
       OK
      </button>
      
      <button ng-model="add" class="btn btn-info" type="submit" class="btn btn-success" ng-click="reqMoreInfo()" ng-if = "customerDetails.status == 'WAITING'">
       <i class="fa fa-check"></i>
       OK
      </button>
      
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
       Close
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>