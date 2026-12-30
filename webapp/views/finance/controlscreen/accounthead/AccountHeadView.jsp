<style>
 table.dataTable thead .sorting:after { 
   content: ""; 
 } 
 select{ 
 -webkit-appearance: none; 
   padding: 0; 
  text-indent: 8px; 
   padding : 0 !important; 
 } 
 .input-group-addon{ 
 display:none !important; 
 }
 .form-control[disabled], .form-control[readonly], fieldset[disabled] .form-control 


 { 
  background-color:white !important; 
  border:0px !important; 
 } 
 .b-grey{ 
 border:0px !important;
}
</style>

<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<div class="panel-heading panel-heading-form font-bold">
			<ol class="breadcrumb inline-block padding-left-0">
				<li><a>Finance</a></li>
				<li><a x-ui-sref="app.master.controlscreen">Control Screen</a>
				</li>
				<li><a x-ui-sref="app.finance.controlscreen.subgroupaccount">Account
						Head</a></li>
				<li><a
					x-ui-sref="app.finance.controlscreen.subgroupaccountform">View</a></li>
			</ol>
		</div>
		<div class="panel-body">
			<form  class="form-horizontal" name="SubGroupAccountForm"  novalidate
				method="POST">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group">
									<label class="col-md-4 control-label">Group Name </label> 
									<label
										class="col-md-5 control-label" ng-if="accountHeadData.edit" style="text-align:left">{{accountHeadData.subGroupAccountName}}</label>
										<!--  <selectivity list="ownerList" property="vesselMasterData.vendorCode" ng-model="vesselMasterData.vendorCode"
             name="vendorCode"  friendly-name="vendorCode" validation="required" ></selectivity> -->
								</div>
										<div class="form-group" ng-if="accountHeadData.accountHeadCode.startsWith('40') || accountHeadData.accountHeadCode.startsWith('50') || accountHeadData.accountHeadCode.startsWith('60') || accountHeadData.accountHeadCode.startsWith('70')  || accountHeadData.accountHeadCode.startsWith('80') || accountHeadData.accountHeadCode.startsWith('90')">
									<label for="inputPassword" class="control-label col-md-4">P&L Grouping Name 
									</label>
									<div class="col-md-5">
										<select class="form-control input-sm" ng-model="accountHeadData.subGroupCode" id="subGroupCode"
										ng-options="cur.id as cur.text for cur in subGroupList"></select>
										 
									</div>
								</div>
								
								<div class="form-group" ng-if="accountHeadData.edit">
									<label class="col-md-4 control-label">Account Head Code </label> <label
										class="col-md-1 control-label" ng-if="accountHeadData.edit" style="text-align:left">{{accountHeadData.accountHeadCode}}</label>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Account Head Name </label> 
										<label
										class="col-md-5 control-label" ng-if="accountHeadData.edit" style="text-align:left">{{accountHeadData.accountHeadName}}</label>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Active </label>
									<div class="col-md-3">
										<div class="checkbox">
											<input type="text" class="text-left form-control input-sm" id="isActive" ng-if="accountHeadData.acctHeadStatusView=='true'"
											value="Yes" name="isActive">
											<input type="text" class="text-left form-control input-sm" id="isActive" ng-if="accountHeadData.acctHeadStatusView=='false'"
											value="No" name="isActive">
										</div>
									</div>
								</div>
								
								<div class="form-group">
									<label class="col-md-4 control-label">Company </label> 
										<label
										class="col-md-5 control-label" ng-if="accountHeadData.edit" style="text-align:left">{{accountHeadData.companyName1}}</label>
								</div>
								
								
								        <div class="form-group">
        <label class="col-md-4 control-label">Created By</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedBy" ng-model="surchargeData.modifiedBy:" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{accountHeadData.createdBy}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">Created Date</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedDate" ng-model="surchargeData.modifiedDate" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{accountHeadData.createdDate}}</label>
        </div>
       </div>
							</fieldset>
						</div>
						<div class="col-sm-6 col-md-6 col-lg-6">
							<fieldset ng-disabled="viewDisable">
								<div class="form-group">
									<label class="col-md-4 control-label"> Type </label>
									<div class="col-md-5">
										<select class="form-control input-sm" name="type"
											ng-model="accountHeadData.type" required>
											<!-- ng-change="onChangeport(distanceData.fromPort,distanceData.toPort)" -->
											<option value="">--Select--</option>
											<option value="A">Administrative Related</option>
											<option value="P">Operating Related</option>
											<option value="Q">Quantity Related</option>
											<option value="O">Others</option>
										</select>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Account
										Head Description </label>
									<div class="col-md-5">
										<textarea ng-model="accountHeadData.description"
											name="description"
											class="custom-scroll width_100 resize-none" rows="2" required>
		            </textarea>
									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword" class="control-label col-md-4">Currency
									</label>
									<div class="col-md-5">
										<select class="form-control input-sm" ng-model="accountHeadData.currencyCode" id="currencyCode"
										ng-options="cur.id as cur.text for cur in currencyList"></select>
										 
									</div>
								</div>
								
								
								<div class="form-group">
									<label class="col-md-4 control-label"> Service Type<span
										style="color: red;"></span> </label>
									<div class="col-md-5">
										<select class="form-control input-sm" name="serviceType"
											ng-model="accountHeadData.serviceType" friendly-name="ServiceType">											
											<option value="">--Select--</option>
											<option value="Freight Service">Freight Service</option>
											<option value="Freight Related Service">Freight Related Service</option>
											<option value="Agency Service">Agency Service</option>
											<option value="Miscellaneous Service">Miscellaneous Service</option>
											
										</select>
									</div>
								</div>
								
								        <div class="form-group">
        <label class="col-md-4 control-label">ModifiedBy</label>
        <div class="col-md-5">
<!--          <input type="text" class="text-left form-control input-sm"
          name="modifiedBy" ng-model="surchargeData.modifiedBy:" > -->
           <label class="col-md-12 control-label" style="text-align: left;">{{accountHeadData.modifiedBy}}</label>
        </div>
       </div>
        <div class="form-group">
        <label class="col-md-4 control-label">ModifiedDate</label>
        <div class="col-md-5">

           <label class="col-md-12 control-label" style="text-align: left;">{{accountHeadData.modifiedDate}}</label>
        </div>
       </div>
       
   <!--      <div class="form-group">
        <label class="col-md-4 control-label">GUCOA</label>
        <div class="col-md-5">

           <label class="col-md-12 control-label" style="text-align: left;">{{accountHeadData.gucoa}}</label>
        </div>
       </div> -->
							</fieldset>
						</div>
					</div>
					<div class="col-sm-12">
						<label class="col-md-2 control-label">Attributes :</label>
					</div>
					<div class="col-sm-12">
						<br>
						<div class="col-sm-2"></div>
						<div class="col-sm-9" id="checkboxDiv">
							<div class="form-group">
								<div class="form-group">
									<label id="checkboxLabel" ng-repeat="obj in attributeList"
										class="col-sm-3"> <input type="checkbox"
										checklist-model="accountHeadData.lAttributes"
										checklist-value="obj.attributeName" ng-disabled="viewDisable">
										{{obj.attributeName}}
									</label><br>
								</div>
							</div>
						</div>
					</div>
				</div>
				<!-- /row -->
				<br>

				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">

							<button class="btn btn-danger" type="reset"
								class="btn btn-success" ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>

						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

