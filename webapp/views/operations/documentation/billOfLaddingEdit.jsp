<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="BillOfLaddingForm">
				<div class="row">
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6">BL Number</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="billNo"
										ng-model="BillOfLaddingBean.billNo" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Customer Name
								</label>
								<div class="col-md-6" style="border: 0px solid red">
									<input type="text" class="form-control input-sm" name="mloName"
										ng-model="BillOfLaddingBean.mloName" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Shipper's Ref.
								</label>
								<div class="col-md-6" style="border: 0px solid red">
									<input type="text" class="form-control input-sm"
										name="shipper1" ng-model="BillOfLaddingBean.shipper1" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Consignee ( if
									"To Order" so indicate ) </label> <label class="col-md-1 control-label"></label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="consignee" ng-model="BillOfLaddingBean.consignee"readonly>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Voyage </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="voyage"
										ng-model="BillOfLaddingBean.voyage" readonly>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Pod </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="pod"
										ng-model="BillOfLaddingBean.pod" readonly>
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> FPod </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="fpod"
										ng-model="BillOfLaddingBean.fpod" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Frieght To Be
									Paid </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="fright"
										ng-model="BillOfLaddingBean.fright">
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Marks And
									Numbers </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="marksandnumbers"
										ng-model="BillOfLaddingBean.marksandnumbers">
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Description of
									Goods & Pkgs. </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="descofgoods" ng-model="BillOfLaddingBean.descofgoods">
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Consignee
									Area </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="consigneeMloArea" data-ng-model="BillOfLaddingBean.consigneeMloArea">
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label class="col-md-6 control-label"> BL Date </label>
								<div class="col-md-6">
									<ng-bs3-datepicker data-ng-model="BillOfLaddingBean.billDate"
										name="billDate" name="billDate" id="billDate"
										object="billDate" readonly />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label"> Shipper <span
									style="color: red;">*</span>
								</label>
								<div class="col-md-6">
									<selectivity list="shipperList"
										property="BillOfLaddingBean.shipper"
										ng-model="BillOfLaddingBean.shipper" id="shipper"
										validation="required" name="Shipper" friendly-name="Shipper"
										form-name="BillOfLaddingForm"></selectivity>
									<!-- <input type="text" class="form-control input-sm" name="shipper" ng-model="BillOfLaddingBean.shipper" validation="required" name="Shipper"
          friendly-name="Shipper"> -->
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Notify Party</label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left"
										ng-model="BillOfLaddingBean.notify" maxlength="20"
										name="notify"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> Service </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="service"
										ng-model="BillOfLaddingBean.service" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Place Of
									Delivery</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm" name="place"
										ng-model="BillOfLaddingBean.place" readonly>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">No Of Bills Of
									Ladding</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right"
										ng-model="BillOfLaddingBean.nobillofladding" maxlength="20"
										name="bPay" />
								</div>
							</div>
							<div class="form-group" id="leaveDate">
								<label class="col-md-6 control-label">No of Packages or
									Shipping Units</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="noofpackers" ng-model="BillOfLaddingBean.noofpackers">
								</div>
							</div>
							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6">Gross
									Weight</label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="grossweight" ng-model="BillOfLaddingBean.grossweight">
								</div>
							</div>
							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6">Consignee
									Address <span style="color: red;">*</span></label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left" id="consigneeMloAddr"
										validation="required" friendly-name="Consignee MLO Address"
										data-ng-model="BillOfLaddingBean.consigneeMloAddr"
										 name="consigneeMloAddr"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label class="control-label col-md-6 col-lg-6">Consignee
									Address1</label>
								<div class="col-md-6">
									<textarea rows="1" cols="35" class="form-control text-left"
										data-ng-model="BillOfLaddingBean.consigneeMloAddr1"
										 name="consigneeMloAddr1"></textarea>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Consignee
									Country </label>
								<div class="col-md-6">
										<selectivity list="countryList" data-ng-model="BillOfLaddingBean.consigneeMloCountry"
										 property="BillOfLaddingBean.consigneeMloCountry" id="consigneeMloCountry"
         								></selectivity>
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Sailing Date</label>
								<div class="col-md-6">
									<ng-bs3-datepicker data-ng-model="BillOfLaddingBean.sailDate"
										name="sailDate" name="sailDate" id="sailDate"
										object="sailDate" readonly />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Loading Number</label>
								<div class="col-md-6">

									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.loading" maxlength="50"
										name="loading" readonly />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Vessel</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.vessel" maxlength="50"
										name="vessel" readonly />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">POL</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.pol" maxlength="50" name="pol"
										readonly />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Pre Carriage By</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.carriage" maxlength="50"
										name="carriage" readonly />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6"> F/Agent Name &
									Ref add </label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.agent" maxlength="50" name="agent" />
								</div>
							</div>
							<div class="form-group">
								<label class="col-md-6 control-label">Value of Receipt</label>
								<div class="col-md-6">
									<input type="text" class="form-control"
										ng-model="BillOfLaddingBean.valueReceipt" maxlength="50"
										name="valueReceipt" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Measurement</label>
								<div class="col-md-6">
									<textarea type="text" class="form-control" ng-model="BillOfLaddingBean.mesurement" name="mesurement" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Consignee
									Tel Office No </label>
								<div class="col-md-6">
									<input type="text" class="form-control input-sm"
										name="consigneeMloTelex" data-ng-model="BillOfLaddingBean.consigneeMloTelex">
								</div>
							</div>
						</fieldset>
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button class="btn btn-success"
								data-ng-click="update(BillOfLaddingBean,BillOfLaddingForm)"
								type="submit">
								<i class="fa fa-save"></i> Update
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