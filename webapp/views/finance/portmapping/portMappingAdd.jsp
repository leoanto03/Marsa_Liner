<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel panel-default">
			<div class="panel-body">
				<form class="form-horizontal" name="portMapAddForm" role="form"
					novalidate>
					<div class="row">
						<div class="col-sm-12 col-md-12 col-lg-9 col-lg-offset-1">
							<fieldset>
								<div class="form-group">
									<label class="col-md-3 control-label"> Vendor Code <span
										style="color: red;">*</span>
									</label> <label class="col-md-0 control-label"> </label>
									<div class="col-md-3" ng-if="vendorValidateData.isEdit">
										<selectivity list="vendorList"
											ng-model="vendorPortMap.vendorCode"
											property="vendorPortMap.vendorCode" id="vendor_code"
											disabled="true" object="vendorCode" name="vendor_code"
											validation="required" friendly-name="vendorCode"
											form-name="portMapAddForm"></selectivity>
									</div>
									<div class="col-md-3" ng-if="!vendorValidateData.isEdit">
										<selectivity list="vendorList"
											ng-model="vendorPortMap.vendorCode"
											property="vendorPortMap.vendorCode" id="vendor_code"
											object="vendorCode" name="vendor_code" validation="required"
											friendly-name="vendorCode" form-name="portMapAddForm"></selectivity>
									</div>
									<label class="col-md-3 control-label"> Port <span
										style="color: red;">*</span>
									</label>
									<div class="col-md-3">
										<ui-select multiple ng-model="vendorPortMap.mulPort"
											ng-property="vendorPortMap.mulPort"
											search-enabled="searchEnabled" ng-disabled="disabled"
											id="mulPort" friendly-name="Port" validation="required"
											form-name="portMapAddForm" theme="select2" name="mulPort"
											style="width: 300px;"> <ui-select-match
											placeholder="Select...">{{$item.portName}}
										</ui-select-match> <ui-select-choices
											repeat="r.portId as r in portList| filter: $select.search">{{r.portId}}
										</ui-select-choices> </ui-select>
									</div>
								</div>
							</fieldset>
						</div>
					</div>
					<div class="form-actions">
						<div class="row">
							<div class="col-md-12">
								<button class="btn btn-success"
									ng-if="!vendorValidateData.isEdit" type="submit"
									data-ng-click="validate(portMapAddForm, vendorPortMap, vendorValidateData)"
									type="submit">
									<i class="fa fa-save"></i> Save
								</button>
								<button class="btn btn-success"
									ng-if="vendorValidateData.isEdit" type="submit"
									data-ng-click="validate(portMapAddForm, vendorPortMap, vendorValidateData)"
									type="submit">
									<i class="fa fa-save"></i> Update
								</button>
								<button class="btn btn-danger" ng-click="cancel()" type="button">
									<i class="fa fa-close"></i> Cancel
								</button>
							</div>
						</div>
					</div>
				</form>
			</div>
		</div>
	</div>
</div>