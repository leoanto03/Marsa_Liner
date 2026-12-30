<style>
.ui-select-bootstrap .pull-left {
	float: left !important;
}

.ngdialog-content {
	width: 50% !important;
	bottom: 160px !important;
	margin: 0 auto !important;
}
</style>
<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form ">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form name="stackcostForm" class="form-horizontal" novalidate>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Customer</label>
								<div class="col-md-7">
									<div class="input-group">

										<selectivity list="mloList" property="stackcost.mlo"
											id="mlo_id" ng-model="stackcost.mlo" name="mlo_id"
											validation="required" friendly-name="CUSTOMER"
											form-name="stackcostForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('MLO')" style="margin-top: -4px"
												ng-disabled="disabled">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>

								</div>
							</div>



							<div class="form-group ">
								<label class="col-md-5 control-label">M20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.m20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">D20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.d20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">OOG20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.oog20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">R20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.r20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">RI20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.ri20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>


							<div class="form-group ">
								<label class="col-md-5 control-label">IMCO 20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.imco20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label"> IMCO 5.1 / 5.2 20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.imco5120"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>



						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group ">
								<label class="col-md-5 control-label">Payer</label>
								<div class="col-md-7">
									<div class="input-group">
										<selectivity list="payerList" property="stackcost.payer"
											id="payer_id" ng-model="stackcost.payer" name="payer_id"
											validation="required" friendly-name="PAYER"
											form-name="stackcostForm" disabled="disabled"></selectivity>
										<span class="input-group-btn ">
											<button class="btn btn-info input-sm" type="button"
												ng-click="clearData('PAYER')" style="margin-top: -4px"
												ng-disabled="disabled">
												<i class="fa fa-times"></i>
											</button>
										</span>
									</div>



								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">M40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.m40"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">D40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.d40"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">OOG40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.oog40"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">R40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.r40"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">RI20</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.ri20"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">IMCO 40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.imco40"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label"> IMCO 5.1 / 5.2 40</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.imco5140"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<!-- <div class="form-group ">
								<label class="col-md-5 control-label">ACTIVITY TYPE</label>
								<div class="col-md-7">

									<select ng-model="stackcost.activitytype" class="form-control"
										style="width: 150px" ng-disabled="disabled">
										<option value="FULL">FULL</option>
										<option value="ONE SIDE ACTIVITY">One Side Activity</option>
									</select>

								</div>
							</div> -->

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>
							<div class="form-group">
								<label class="col-md-5 control-label">Valid From </label>
								<div class="col-md-7 inputGroupContainer">
									<div class="input-group input-append date" id="validFromDate">
										<input type="text" class="form-control input-sm"
											name="validFrom" id="validFrom"
											ng-model="stackcost.validfrom" placeholder='dd/mm/yyyy'
											ng-disabled="disabled" /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>
							<div class="form-group ">
								<label class="col-md-5 control-label">M45</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.m45"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

							<div class="form-group ">
								<label class="col-md-5 control-label">D45</label>
								<div class="col-md-7">

									<input type="text" ng-model="stackcost.d45"
										class="form-control input-sm text-right"
										ng-disabled="disabled">

								</div>
							</div>

						</fieldset>
					</div>
					<div class="col-sm-12 col-md-3 col-lg-3">
						<fieldset>

							<div class="form-group">
								<label class="col-md-5 control-label">Valid To </label>
								<div class="col-md-6 inputGroupContainer">
									<div class="input-group input-append date" id="validToDate">
										<input type="text" class="form-control input-sm"
											name="validTo" id="validTo" ng-model="stackcost.validto"
											placeholder='dd/mm/yyyy' /> <span
											class="input-group-addon add-on"> <span
											class="glyphicon glyphicon-calendar"></span>
										</span>
									</div>
								</div>
							</div>

						</fieldset>
					</div>


				</div>
				<div class="row book-widget-row">
					<div class="col-sm-12 col-md-3 col-lg-3">
						<div class="form-group ">
							<label class="col-md-5 control-label">ACTIVITY TYPE</label>
							<div class="col-md-7">

								<select ng-model="stackcost.activitytype" class="form-control"
									style="width: 150px" ng-disabled="disabled">
									<option value="FULL">FULL</option>
									<option value="ONE SIDE ACTIVITY">One Side Activity</option>
									<option value="EXPORT"> EXPORT</option>
								</select>

							</div>
						</div>
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">

						<div class="form-group">
							<label class="col-md-3 control-label">File Upload </label>
							<div class="col-md-7">
								<div class="input-group">
									<input type="file" class="form-control btn-primary"
										name="excelfile"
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
					</div>
					<div class="col-sm-12 col-md-4 col-lg-4">
						<div class="" ng-repeat="(tIndex, filelist) in stackcost.files">
							<a id="tbnewExport{{tIndex}}" style="display: none"
								href="{{filelist.filepath}}/{{filelist.filename}}"
								download="{{filelist.filename}}"></a>
							<div ng-if="filelist.quotation!=''">
								{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
									style="color: green">{{filelist.filename}}</a>
							</div>

							<div ng-if="filelist.quotation==''">
								{{tIndex+1}} ) <a style="color: green">{{filelist.filename}}</a>
								<button class="btn btn-default input-sm" type="button"
									ng-click="deleteuploadfiles(filelist.filename)"
									data-toggle="tooltip" title="Delete file">
									<i class="fa fa-trash"></i>
								</button>
							</div>

						</div>
					</div>
				</div>
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-12">
						<div class="content">
							<div class="form-actions">
								<div class="row">
									<div class="col-md-12">
										<button class="btn btn-success" type="button" ng-if="!edit"
											ng-click="submit()">
											<i class="fa fa-save"></i> Save
										</button>
										<button class="btn btn-success" type="button" ng-if="edit"
											ng-click="submitupdate()">
											<i class="fa fa-save"></i> Update
										</button>
										<button class="btn btn-danger" ng-click="cancel()"
											type="button">
											<i class="fa fa-close"></i> Cancel
										</button>
									</div>
								</div>
							</div>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>

</div>
