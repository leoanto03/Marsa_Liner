<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="RobCodForm" novalidate>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>

								<div class="form-group">
									<label class="col-md-6 control-label">Customer Name <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<selectivity list="customerList" id="customer" name=customer
											property="rob.customer" ng-model="rob.customer"
											validation="required" friendly-name="Customer Name"
											form-name="RobCodForm" disabled="true"></selectivity>
										<!-- <input type="text" class="form-control input-sm " ng-model="rob.customer" 
         maxlength="50" name="customer" validation="required"
          friendly-name="customer" 
           /> -->
									</div>
								</div>
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Vessel <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<selectivity list="vesselList" id="vesselId" name=vesselId
											property="rob.vesselId" validation="required"
											friendly-name="Vessel" ng-model="rob.vesselId"
											form-name="RobCodForm" disabled="true"></selectivity>

									</div>
								</div>

								<!--   <div class="form-group">
        <label class="col-md-6 control-label"> Vessel/Voyage</label>
        <div class="col-md-6">
        <input type="text" class="form-control input-sm " ng-model="rob.vessel" 
         maxlength="50" name="vessel"
          friendly-name="vessel" 
           />
        </div>
       </div> -->


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> From Port <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<selectivity list="polList" id="fromPort" name=fromPort
											property="rob.fromPort" validation="required"
											friendly-name="From Port" ng-model="rob.fromPort"
											form-name="RobCodForm" disabled="true"></selectivity>
									</div>
								</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Container
										Number <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.container" maxlength="50" name="Container"
											validation="required" friendly-name="container" disabled="true"/>
									</div>
								</div>



								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> ROB / COD
										Reason <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<textarea class="form-control input-sm "
											ng-model="rob.robReason" maxlength="250" name="remarks"
											friendly-name="remarks" disabled="true">
          </textarea>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-6 control-label">COD Fee <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.codFee" place-holder="0.00" maxlength="50"
											name="codFee" validation="required"
											style="text-align: right;" friendly-name="COD Fee" disabled="true"/>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">Slot Account</label>
									<div class="col-md-6">
										<selectivity list="slotList" id="slot" name=slotId
											property="rob.slot" validation="required"
											friendly-name="Slot" ng-model="rob.slot"
											form-name="RobCodForm" disabled="true"></selectivity>
									</div>
								</div>


								<div class="form-group">
									<label class="col-md-6 control-label">Empty/Laden </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.emptyLaden" maxlength="50" name="emptyLaden"
											friendly-name="emptyLaden" disabled="true"/>
									</div>
								</div>

								<div class="form-group">
									<label class="control-label col-md-6 col-lg-6">Units</label>
									<div class="col-md-6">
										<div class="row">
											<!-- <div class="col-md-3 custom-col-md-3 pull-left "> -->
											<label class="col-md-3 custom-col-md-3 pull-left ">20'</label>
											<input type="text" class="col-md-2 input-sm" id="unit20"
												ng-model="rob.unit20" />
											<!-- </div>
											<div class="col-md-3 custom-col-md-3 pull-left"> -->
											<label class="col-md-3 custom-col-md-3 pull-left ">40'</label>
											<input type="text" class="col-md-2 input-sm" id="unit40"
												ng-model="rob.unit40" disabled="true"/>
											<!-- </div> -->
										</div>
									</div>
								</div>


							</fieldset>
						</div>
						<div class="col-sm-5 col-md-5 col-lg-5">
							<fieldset>



								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> ROB Cost or
										Restow Cost <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.robCost"
											ng-if="userDetails.userId=='E583'
         || userDetails.userId =='E367'  " 
											maxlength="50" name="robCost" validation="required"
											friendly-name="Rob Cost" style="text-align: right" disabled="true"/>
										<input type="text" class="form-control input-sm "
											ng-model="rob.robCost"
											ng-if="userDetails.userId!='E583'
         && userDetails.userId !='E367'"
											maxlength="50" name="robCost" ng-disabled="true"
											style="text-align: right" disabled="true"/>
									</div>
								</div>



								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Voyage <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">

										<selectivity list="voyageList" id="voyageNo" name=voyageNo
											property="rob.voyageNo" validation="required"
											friendly-name="Voyage" ng-model="rob.voyageNo"
											form-name="RobCodForm" disabled="true"></selectivity>

									</div>
								</div>



								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> To Port <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<selectivity list="podList" id="toPort" name=toPort
											property="rob.toPort" validation="required"
											friendly-name="To Port" ng-model="rob.toPort"
											form-name="RobCodForm" disabled="true"></selectivity>
									</div>
								</div>



								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6">Vessel Sailing
										Date<span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<ng-bs3-datepicker data-ng-model="rob.sailingDate"
											id="sailingDate" name="sailingDate"
											form-name="generalInvoiceForm"
											friendly-name="Vessel Sailing Date" validation="required" disabled="true"/>
									</div>
								</div>
								<div class="form-group">
								<label class="control-label col-md-6 col-lg-6"> Wo no: <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6 ">
									<input type="text" class="form-control input-sm"
										name="woNo" ng-model="rob.woNo"
										validation="required" friendly-name="Wo No" disabled="true">
								</div>
							</div>


								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Chargeable to

									</label>
									<div class="col-md-6">
										<select class="form-control input-sm" ng-model="rob.charge" disabled="true">
											<option value="">Select</option>
											<option value="1">Customer</option>
											<option value="2">Agent</option>
											<option value="3">MARSALINER</option>

										</select>

									</div>
								</div>

								<div class="form-group"
									ng-if="rob.charge == 1 || rob.charge == 2 ">
									<label class="control-label col-md-6 col-lg-6">Payer <span
										style="color: red;">*</span>
									</label>
									<!-- <label class="control-label col-md-6 col-lg-6" 
						ng-if ="rob.charge == '3'" >Payer
						<span style="color: red;"></span>
						</label> -->
									<div class="col-md-6">
										<selectivity list="payerList" id="payer" name=payer
											property="rob.payer" validation="required"
											friendly-name="Payer" ng-model="rob.payer"
											form-name="RobCodForm" disabled="true"></selectivity>

									</div>





								</div>






								<div class="form-group"
									ng-if="rob.charge == 3 ">
									<label class="control-label col-md-6 col-lg-6">Payer </label>
									
									<div class="col-md-6">
									
										<selectivity list="payerList" ng-model="rob.payer" disabled="true"></selectivity>

									</div>


								</div>





								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Trade /
										Operation <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<select class="form-control input-sm" ng-model="rob.trade" disabled="true">
											<option value="">Select</option>
											<option value="1">Approve</option>
											<option value="2">Reject</option>

										</select>


									</div>
								</div>
								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Approver
										comments </label>
									<div class="col-md-6">
										<textarea class="form-control input-sm "
											ng-model="rob.comments" maxlength="250" name="comments"
											friendly-name="comments" disabled="true">
          </textarea>
									</div>
								</div>
								
								
								<div class="form-group">
							<label class="control-label col-md-6 col-lg-6">Attached Files</label>
							<div class="col-md-6" ng-repeat="(tIndex, filelist) in rob.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
											href="/MARSALINER/filePath/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>

											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)" style="color:green">{{filelist.filename}}</a>
											<br>
							
							</div>
							</div>
							




							</fieldset>
						</div>
					</div>

				</div>
				 <div class="form-actions">
     <div class="row">
      <div class="col-md-12">
       
       
       <button class="btn btn-danger" type="reset" class="btn btn-success"  ng-click="cancel()">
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