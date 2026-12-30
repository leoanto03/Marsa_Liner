<div class="wrapper-md">
	<div class="panel panel-default panel-default-form">
		<%@include file="/views/layout/panel-header-form.jsp"%>
		<div class="panel-body">
			<form class="form-horizontal" name="surchargeMasterForm" novalidate
				method="post">
				<div class="row">
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group" ng-if="surchargeData.isEdit">
								<label class="col-md-4 control-label"> Surcharge Code </label> <label
									class="col-md-1 control-label">{{surchargeData.surchargeCode}}</label>
								<div class="col-md-5">
									<input type="hidden" class="form-control input-sm"
										name="surchargeCode" ng-if="!surchargeData.isEdit"
										ng-model="surchargeData.surchargeCode">
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"> Surcharge Name<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<!--  <input type="text" class="form-control input-sm" name="surchargeName"  ng-model="surchargeData.surchargeName" validation="required" friendly-name="Surcharge Name"> -->

									<input type="text" class="form-control input-sm"
										id="txtSurchargeName" name="surchargeName"
										ng-model="surchargeData.surchargeName" validation="required"
										friendly-name="Surcharge Name" form-name="surchargeMasterForm"
										typeahead="ac.surchargeName as ac.surchargeName for ac in surchargeList| filter:$viewValue |limitTo:10"
										typeahead-min-length='1'
										typeahead-input-formatter="fetchSelectedSurchargeName($model,surchargeData)" />
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"> Short Name<span
									style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<input type="text" class="form-control input-sm" id="shortName"
										name="shortName" ng-model="surchargeData.shortName"
										validation="required" friendly-name="Short Name"
										form-name="surchargeMasterForm" />
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Account Head Name
									<span style="color: red;">*</span>
								</label>
								<div class="col-md-5">
									<selectivity list="accountList"
										property="surchargeData.accountHeadCode" id="accountHeadCode"
										ng-model="surchargeData.accountHeadCode"
										name="accountHeadCode" form-name="surchargeMasterForm"
										validation="required" friendly-name="Account Head Name"></selectivity>
								</div>


							</div>

							<div class="form-group">
								<label class="control-label col-md-4"> Description <span
									style="color: red;">*</span>
								</label>

								<div class="col-md-5">
									<textarea name="description"
										ng-model="surchargeData.description" validation="required"
										friendly-name="Description" form-name="surchargeMasterForm"
										class="form-control input-sm resize-none" rows="2"></textarea>
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label"> Active </label>
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" name="isActive"
											ng-model="surchargeData.isActive"> <i></i>
										</label>
									</div>
								</div>
							</div>


						</fieldset>
					</div>
					<div class="col-sm-12 col-md-12 col-lg-6">
						<fieldset>
							<div class="form-group">
								<label class="col-md-4 control-label">Row ID</label>
								<div class="col-md-5">
									<input type="text" class="text-right form-control input-sm"
										name="rowId" ng-model="surchargeData.rowId" placeholder="0">
								</div>
							</div>


							<div class="form-group">
								<label class="col-md-4 control-label">Surcharge
									Declaration</label>

								<div class="col-md-5">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" checked="checked" name="surDeclrn"
											ng_model="surchargeData.surDeclrn" value="Y"
											checked="checked"> <i></i> Yes
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" ng_model="surchargeData.surDeclrn"
											value="N" checked="checked" name="surDeclrn"> <i></i>
											No
										</label>
									</div>
								</div>

							</div>

							<div class="form-group">
								<label class="col-md-4 control-label">Local Charges
									Identification</label>
								<div class="col-md-5">
									<div class="radio radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0" checked="checked"
											name="locChargeIdfn" ng-model="surchargeData.locChargeIdfn"
											value="Y" checked="checked"> <i></i> Yes
										</label>
									</div>
									<div class="radio  radio-inline">
										<label class="i-checks"> <input type="radio"
											class="radiobox style-0"
											ng-model="surchargeData.locChargeIdfn" value="N"
											checked="checked" name="locChargeIdfn"> <i></i> No
										</label>
									</div>
								</div>


							</div>

							<div class="form-group">
								<label class="col-md-4 control-label"> Default </label>
								<div class="col-md-5">
									<div class="checkbox">
										<label class="i-checks"> <input type="checkbox"
											class="checkbox style-0" name="isDefault"
											ng-model="surchargeData.isDefault"> <i></i>
										</label>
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

							<button ng-model="add" class="btn btn-success"
								ng-if="!surchargeData.isEdit" type="button"
								ng-click="save(surchargeMasterForm,surchargeData)">
								<i class="fa fa-save"></i> Save
							</button>

							<button ng-model="add" class="btn btn-success"
								ng-if="surchargeData.isEdit" type="button"
								ng-click="update(surchargeMasterForm,surchargeData)">
								<i class="fa fa-save"></i> Update
							</button>


							<button class="btn btn-danger" ng-click="cancel()" type="button">Cancel</button>
						</div>
					</div>
				</div>
			</form>
		</div>
	</div>
</div>

