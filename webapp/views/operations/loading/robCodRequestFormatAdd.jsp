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
											form-name="RobCodForm"></selectivity>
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
											form-name="RobCodForm"></selectivity>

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
											form-name="RobCodForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Container
										Number <span style="color: red;">*</span>
									</label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.container" maxlength="500" name="Container"
											validation="required|pattern=/^(([A-Z]{4}[0-9]{7})(,\s*[A-Z]{4}[0-9]{7})*)$/:alt=Container No. not valid"
											friendly-name="container" />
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
											friendly-name="remarks">
          </textarea>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">COD Fee <span
										style="color: red;">*</span>
									</label>

									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.codFee" place-holder="0.00"
											ng-if=" userDetails.userId =='M001'|| userDetails.userId == 'E180'|| userDetails.userId == 'E868' || userDetails.userId == 'E367' ||  userDetails.userId == 'E582' ||  userDetails.userId == 'E794'  "
											maxlength="50" name="codFee" validation="required"
											style="text-align: right;" friendly-name="COD Fee" /> <input
											type="text" class="form-control input-sm "
											ng-model="rob.codFee" place-holder="0.00"
											ng-if="userDetails.userId !='E180' && userDetails.userId != 'E868' &&  userDetails.userId !='M001' &&  userDetails.userId !='E367' &&  userDetails.userId !='E582'&&  userDetails.userId != 'E794'"
											maxlength="50" name="codFee" validation="required"
											style="text-align: right;" friendly-name="COD Fee"
											disabled="true" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-6 control-label">Slot Account</label>
									<div class="col-md-6">
										<selectivity list="slotList" id="slot" name=slotId
											property="rob.slot" validation="required"
											friendly-name="Slot" ng-model="rob.slot"
											form-name="RobCodForm"></selectivity>
									</div>
								</div>

								<div class="form-group">
									<label class="col-md-6 control-label">Empty/Laden </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.emptyLaden" maxlength="50" name="emptyLaden"
											friendly-name="emptyLaden" />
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
												ng-model="rob.unit40" />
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
									<!-- <div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.robCost"
											maxlength="50" name="robCost" validation="required"
											friendly-name="Rob Cost" style="text-align: right" />
											</div> -->
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.robCost"
											ng-if="userDetails.userId =='E367' || userDetails.userId =='M001' || userDetails.userId =='E180' || userDetails.userId == 'E868' || userDetails.userId =='E582' || userDetails.userId =='E794' "
											maxlength="50" name="robCost" validation="required"
											friendly-name="Rob Cost" style="text-align: right" /> <input
											type="text" class="form-control input-sm "
											ng-model="rob.robCost"
											ng-if="userDetails.userId !='E367' &&  userDetails.userId !='M001' &&  userDetails.userId !='E180' && userDetails.userId != 'E868' && userDetails.userId !='E582' && userDetails.userId !='E794'"
											maxlength="50" name="robCost" ng-disabled="true"
											style="text-align: right" />
									</div>
								</div>

								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Voyage <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-6">

										<selectivity list="voyageList" id="voyageNo" name=voyageNo
											property="rob.voyageNo" validation="required"
											object="trnewObj" friendly-name="Voyage"
											ng-model="rob.voyageNo" form-name="RobCodForm"></selectivity>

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
											form-name="RobCodForm"></selectivity>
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
											friendly-name="Vessel Sailing Date" validation="required" />
									</div>
								</div>
								<div class="form-group">
								<label class="control-label col-md-6 col-lg-6"> Wo no: <span
									style="color: red;"> </span>
								</label>
								<div class="col-md-6 ">
									<input type="text" class="form-control input-sm"
										name="woNo" ng-model="rob.woNo"
										validation="required" friendly-name="Wo No">
								</div>
							</div>

								<div class="form-group">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Chargeable to

									</label>
									<div class="col-md-6">
										<select class="form-control input-sm" ng-model="rob.charge">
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
										<selectivity list="payerList" id="payer" name="payer"
											property="rob.payer" validation="required"
											friendly-name="Payer" ng-model="rob.payer"
											form-name="RobCodForm"></selectivity>
									</div>
								</div>

								<div class="form-group" ng-if="rob.charge == 3 ">
									<label class="control-label col-md-6 col-lg-6">Payer </label>

									<div class="col-md-6">
										<selectivity list="payerList" id="payer" name="payer"
											property="rob.payer"
											friendly-name="Payer" ng-model="rob.payer"
											form-name="RobCodForm"></selectivity>
									</div>
								</div>

								<div class="form-group"  ng-if="!userDetails.agent && rob.isEdit">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Trade /
										Operation <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<select class="form-control input-sm" ng-model="rob.trade">
											<option value="">Select</option>
											<option value="1">Approve</option>
											<option value="2">Reject</option>

										</select>

									</div>
								</div>
								<div class="form-group"  ng-if="!userDetails.agent && rob.isEdit">
									<label for="inputPassword"
										class="control-label col-md-6 col-lg-6"> Approver
										comments </label>
									<div class="col-md-6">
										<textarea class="form-control input-sm "
											ng-model="rob.comments" maxlength="250" name="comments"
											friendly-name="comments">
          </textarea>
									</div>
								</div>
								
								<div class="form-group form-group-label-left">
									<label class="col-md-6 control-label">Vessel Optr.</label>
									<div class="col-md-6">{{rob.vslOptr}}</div>
								</div>
														
								<div class="form-group">
									<label class="control-label col-md-6 col-lg-6">File
										Upload <span style="color: red;"></span>
									</label>
									<div class="col-md-6">
										<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												friendly-name="File Upload" form-name="RobCodForm"
												onchange="angular.element(this).scope().uploadFile(this)" />

											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
								</div>
								<div class="control-label col-md-6 col-lg-6">
									<div class="" ng-repeat="(tIndex, filelist) in rob.files">
										<a id="tbnewExport{{tIndex}}" style="display: none"
											href="/MARSALINER/filePath/{{filelist.filename}}"
											download="{{filelist.filename}}"></a>
										<div ng-if="filelist.robid!=''">
											{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
												style="color: green">{{filelist.filename}}</a>
										</div>

										<div ng-if="filelist.robid==''">
											{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
											<button class="btn btn-default input-sm" type="button"
												ng-click="deleteuploadfiles(filelist.filename)"
												data-toggle="tooltip" title="Delete file">
												<i class="fa fa-trash"></i>
											</button>
										</div>

									</div>
								</div>
								
								<!-- <div class="form-group">
									<label class="control-label col-md-6 col-lg-6">wo no: </label>
									<div class="col-md-6">
										<input type="text" class="form-control input-sm "
											ng-model="rob.woNo" maxlength="50" name="woNo"
											friendly-name="woNo" />
									</div>
								</div> -->
							</fieldset>
						</div>
					</div>

				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success" ng-if="!rob.isEdit" type="button"
								class="btn btn-success" ng-click="save(RobCodForm,rob)">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success" ng-if="rob.isEdit" type="button"
								class="btn btn-success" ng-click="update(RobCodForm,rob)">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-info" type="button" ng-click="reset()">
								<i class="fa fa-undo"></i> Reset
							</button>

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