<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">Declaration</div>
  <div class="panel-body">
   <div><b>I/We hereby confirm that the above information provided to you is true and correct to the best of our knowledge.</b></div><br>
   <div><b>I/We acknowledge that if the information provided is found to be false or misleading then the business relationship may be annuat your discretion.</b></div><br>
   <div><b>I/We hereby agree to provide any additional information/documentation that may be required.</b></div><br>
   <div class="form-group">
   <label for="inputPassword" class="control-label col-md-5">Request Date <span style="color: red;">*</span></label>
				<div class="col-md-5" style="margin-left: -26%;">
					<div class="input-group input-append date">
					<ng-bs3-datepicker data-ng-model="customerDetails.requestDate" id="req_date" name="Request Date" friendly-name="Request Date" validation="required" />
					</div>
				</div>
			</div>		<br>							
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button ng-model="add" class="btn btn-success" type="submit" class="btn btn-success" ng-click="sendApproval()">
       <i class="fa fa-check"></i>
       Send For Approval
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