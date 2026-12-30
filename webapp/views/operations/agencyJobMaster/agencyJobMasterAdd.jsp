<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="agencyForm" novalidate>
				<div class="row">
					<div class="col-sm-2 col-md-2 col-lg-2">
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Job Name<span style="color: red;">*</span>
								</label>
								<div class="col-md-6" ng-if="!agencyJobBean.isEdit" style="border: 0px solid red">
									<input type="text" class="form-control"
										ng-model="agencyJobBean.agencyJobName" id="agencyJobName"
										validation="required" name="agencyJobName"
										friendly-name="Agency Name" />
								</div>
								<div class="col-md-6" ng-if="agencyJobBean.isEdit" style="border: 0px solid red">
									<input type="text" class="form-control"
										ng-model="agencyJobBean.agencyJobName" id="agencyJobName"
										validation="required" name="agencyJobName"
										friendly-name="Agency Name" disabled/>
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Job Category</label>
								<div class="col-md-6">
									<select class="form-control" ng-model="agencyJobBean.agencyJobCategory">
										<option value="PORT HUSBANDRY">PORT HUSBANDRY</option>
										<option value="CARGO RELATED">CARGO RELATED</option>
									</select>
								</div>
							</div>							
						</fieldset>
					</div>
					<div class="col-sm-4 col-md-4 col-lg-4">
						<fieldset>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Actual Cost</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right" onkeypress='return event.charCode >= 48 && event.charCode <= 57'
										ng-model="agencyJobBean.actualCost" name="Actual Cost" />
								</div>
							</div>
							<div class="form-group">
								<label for="inputPassword"
									class="control-label col-md-6 col-lg-6">Revenue</label>
								<div class="col-md-6">
									<input type="text" class="form-control text-right" onkeypress='return event.charCode >= 48 && event.charCode <= 57'
										ng-model="agencyJobBean.revenue" name="Revenue" />
								</div>
							</div>
						</fieldset>
					</div>
					<div class="col-sm-2 col-md-2 col-lg-2">
					</div>
				</div>
				<div class="form-actions">
					<div class="row">
						<div class="col-md-12">
							<button ng-model="add" class="btn btn-success"
								ng-if="!agencyJobBean.isEdit"
								data-ng-click="saveForm(agencyForm,agencyJobBean)"
								type="submit">
								<i class="fa fa-save"></i> Save
							</button>
							<button class="btn btn-success"
								ng-if="agencyJobBean.isEdit" id="update"
								data-ng-click="updateForm(agencyForm,agencyJobBean)"
								type="submit">
								<i class="fa fa-save"></i> Update
							</button>
							<button class="btn btn-danger" type="reset" data-ng-click="cancel()">
								<i class="fa fa-close"></i> Cancel
							</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>