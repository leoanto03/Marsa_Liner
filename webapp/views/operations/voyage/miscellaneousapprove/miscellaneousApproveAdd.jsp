<%@ taglib prefix="security"
	uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="miscellaneousApproveAddForm"
					role="form" novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-4 control-label"> Vessel <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="vesselList"
											property="miscellaneousApprove.vesselCode" id="vessel_code"
											name="vessel_code" ng-model="miscellaneousApprove.vesselCode"
											validation="required" friendly-name="Vessel Code"
											object="vesselCode" form-name="miscellaneousApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Voyage <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="voyageList"
											property="miscellaneousApprove.voyageCode" id="voyage_code"
											name="voyage_code" ng-model="miscellaneousApprove.voyageCode"
											validation="required" friendly-name="Voyage Code"
											object="voyageCode" form-name="miscellaneousApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Port Code <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="portList"
											property="miscellaneousApprove.portCode" id="port_code"
											name="port_code" ng-model="miscellaneousApprove.portCode"
											validation="required" friendly-name="Port Code"
											object="portCode" form-name="miscellaneousApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Expense Type <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<selectivity list="expenseList"
											property="miscellaneousApprove.expenseCode" id="expense_code"
											name="expense_code"
											ng-model="miscellaneousApprove.expenseCode"
											validation="required" friendly-name="Expense Type"
											object="expenseCode" form-name="miscellaneousApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Currency<span
										style="color: red;"> *</span></label>
									<div class="col-md-5">
										<selectivity list="currencyList"
											property="miscellaneousApprove.currencyCode"
											id="currencyCode" name="currencyCode"
											ng-model="miscellaneousApprove.currencyCode"
											validation="required" friendly-name="Currency"
											form-name="miscellaneousApproveAddForm"></selectivity>
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Exchange Rate<span
										style="color: red;"> *</span></label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="exgRate" name="exgRate"
											form-name="miscellaneousApproveAddForm"
											ng-blur="calculateExchageRateHdr(miscellaneousApprove.exchangeRate)"
											ng-pattern-restrict="^\d+(?:\.\d{0,3})?$"
											ng-model="miscellaneousApprove.exchangeRate"
											validation="required" friendly-name="Exchange Rate" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label">Expense Amount
										(Local)<span style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="tcAmount" name="tcAmount"
											ng-model="miscellaneousApprove.tcAmount"
											form-name="miscellaneousApproveAddForm"
											ng-keyup="tcToBcHdrAmtCalculation(miscellaneousApprove.tcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=TC Amount Should be 2 digit|required"
											step="0.01" friendly-name="TC Amount" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> Expense Amount
										(USD) <span style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<input type="text" class="form-control input-sm text-right"
											id="bcAmount" name="bcAmount"
											ng-model="miscellaneousApprove.bcAmount"
											form-name="miscellaneousApproveAddForm"
											ng-blur="bcToTcHdrAmtCalculation(miscellaneousApprove.bcAmount)"
											validation="pattern=/^[0-9-]+(\.[0-9-]{1,2})?$/:alt=BC Amount Should be 2 digit|required"
											step="0.01" friendly-name="BC Amount" />
									</div>
								</div>
								<div class="form-group">
									<label class="col-md-4 control-label"> File Upload <span
										style="color: red;"> *</span>
									</label>
									<div class="col-md-5">
										<div class="input-group">
											<input type="file" class="form-control btn-primary"
												name="excelfile" ng-model="excelfile"
												onchange="angular.element(this).scope().uploadFile(this)" />
											<span class="input-group-btn ">
												<button class="btn btn-info input-sm" type="button"
													ng-disabled="miscellaneousApprove.addblock"
													ng-click="adduploadfiles()" data-toggle="tooltip"
													title="Add File">
													<i class="fa fa-plus"></i>
												</button>
											</span>
										</div>
									</div>
								</div>
								<div class="form-group">
									<div class="col-md-9">
										<div class=""
											ng-repeat="(tIndex, filelist) in miscellaneousApprove.files">
											<a id="tbnewExport{{tIndex}}" style="display: none"
												href="{{filelist.filepath}}/{{filelist.filename}}"
												download="{{filelist.filename}}"></a>
											<div ng-if="filelist.invoiceno!=''"
												style="padding-left: 368px;">
												{{tIndex+1}} ) <a ng-click="downloadNewFile(tIndex)"
													style="color: green">{{filelist.filename}}</a>
											</div>

											<div ng-if="filelist.invoiceno==''"
												style="padding-left: 368px;">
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
							</fieldset>
						</div>
					</div>
					<br>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success" type="submit"
									data-ng-click="validate(miscellaneousApproveAddForm, miscellaneousApprove, miscellaneousApproveValidateData)">
									<i class="fa fa-save"></i> Save
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
								<button class="btn btn-info" type="button" ng-click="reset()">
									<i class="fa fa-undo"></i> Reset
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>